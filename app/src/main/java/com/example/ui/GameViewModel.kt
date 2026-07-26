package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CategoryEntity
import com.example.data.GameDatabase
import com.example.data.GameRepository
import com.example.data.WordPairEntity
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class GameViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: GameRepository

    // Screen navigation
    private val _currentScreen = MutableStateFlow<GameScreen>(GameScreen.MainMenu)
    val currentScreen: StateFlow<GameScreen> = _currentScreen.asStateFlow()

    // Language state: "en" or "ar"
    private val _language = MutableStateFlow("en")
    val language: StateFlow<String> = _language.asStateFlow()

    // Database categories
    private val _categories = MutableStateFlow<List<CategoryEntity>>(emptyList())
    val categories: StateFlow<List<CategoryEntity>> = _categories.asStateFlow()

    // Setup state
    private val _playerCount = MutableStateFlow(4)
    val playerCount: StateFlow<Int> = _playerCount.asStateFlow()

    private val _playerNames = MutableStateFlow(listOf("", "", "", ""))
    val playerNames: StateFlow<List<String>> = _playerNames.asStateFlow()

    private val _selectedCategory = MutableStateFlow<CategoryEntity?>(null)
    val selectedCategory: StateFlow<CategoryEntity?> = _selectedCategory.asStateFlow()

    private val _hintsEnabled = MutableStateFlow(true)
    val hintsEnabled: StateFlow<Boolean> = _hintsEnabled.asStateFlow()

    // Active Game state
    private val _assignedRoles = MutableStateFlow<List<PlayerRole>>(emptyList())
    val assignedRoles: StateFlow<List<PlayerRole>> = _assignedRoles.asStateFlow()

    private val _currentPassPlayerIndex = MutableStateFlow(0)
    val currentPassPlayerIndex: StateFlow<Int> = _currentPassPlayerIndex.asStateFlow()

    private val _isPassWordRevealed = MutableStateFlow(false)
    val isPassWordRevealed: StateFlow<Boolean> = _isPassWordRevealed.asStateFlow()

    // Timer state
    private val _timerSeconds = MutableStateFlow(180) // 3 minutes standard
    val timerSeconds: StateFlow<Int> = _timerSeconds.asStateFlow()

    private val _isTimerRunning = MutableStateFlow(false)
    val isTimerRunning: StateFlow<Boolean> = _isTimerRunning.asStateFlow()

    private var timerJob: Job? = null

    // Voting and outcome states
    private val _secretWordForRound = MutableStateFlow("")
    val secretWordForRound: StateFlow<String> = _secretWordForRound.asStateFlow()

    private val _secretWordForRoundAr = MutableStateFlow("")
    val secretWordForRoundAr: StateFlow<String> = _secretWordForRoundAr.asStateFlow()

    private val _secretWordForRoundFr = MutableStateFlow("")
    val secretWordForRoundFr: StateFlow<String> = _secretWordForRoundFr.asStateFlow()

    private val _secretWordHintForRound = MutableStateFlow("")
    val secretWordHintForRound: StateFlow<String> = _secretWordHintForRound.asStateFlow()

    private val _secretWordHintForRoundAr = MutableStateFlow("")
    val secretWordHintForRoundAr: StateFlow<String> = _secretWordHintForRoundAr.asStateFlow()

    private val _secretWordHintForRoundFr = MutableStateFlow("")
    val secretWordHintForRoundFr: StateFlow<String> = _secretWordHintForRoundFr.asStateFlow()

    private val _actualImposterName = MutableStateFlow("")
    val actualImposterName: StateFlow<String> = _actualImposterName.asStateFlow()

    private val _winnerTeam = MutableStateFlow<WinnerTeam?>(null)
    val winnerTeam: StateFlow<WinnerTeam?> = _winnerTeam.asStateFlow()

    private val _winReason = MutableStateFlow<WinReason?>(null)
    val winReason: StateFlow<WinReason?> = _winReason.asStateFlow()

    // Category Manager Category inspection
    private val _selectedCategoryInManager = MutableStateFlow<CategoryEntity?>(null)
    val selectedCategoryInManager: StateFlow<CategoryEntity?> = _selectedCategoryInManager.asStateFlow()

    private val _wordPairsForSelectedCategory = MutableStateFlow<List<WordPairEntity>>(emptyList())
    val wordPairsForSelectedCategory: StateFlow<List<WordPairEntity>> = _wordPairsForSelectedCategory.asStateFlow()

    // Warnings and error triggers
    private val _setupWarningMessage = MutableStateFlow<String?>(null)
    val setupWarningMessage: StateFlow<String?> = _setupWarningMessage.asStateFlow()

    init {
        val database = GameDatabase.getDatabase(application)
        repository = GameRepository(database.gameDao())

        viewModelScope.launch {
            repository.populateDefaultsIfNeeded()
            repository.allCategories.collectLatest { list ->
                _categories.value = list
                if (_selectedCategory.value == null && list.isNotEmpty()) {
                    _selectedCategory.value = list.first()
                }
            }
        }
    }

    fun setLanguage(lang: String) {
        _language.value = lang
    }

    fun navigateTo(screen: GameScreen) {
        _currentScreen.value = screen
        _setupWarningMessage.value = null
        if (screen == GameScreen.MainMenu) {
            stopTimer()
        }
    }

    // Setup Actions
    fun updatePlayerCount(count: Int) {
        _playerCount.value = count
        val currentNames = _playerNames.value.toMutableList()
        if (currentNames.size < count) {
            while (currentNames.size < count) {
                currentNames.add("")
            }
        } else if (currentNames.size > count) {
            while (currentNames.size > count) {
                currentNames.removeAt(currentNames.size - 1)
            }
        }
        _playerNames.value = currentNames
    }

    fun updatePlayerName(index: Int, name: String) {
        val currentNames = _playerNames.value.toMutableList()
        if (index in currentNames.indices) {
            currentNames[index] = name
            _playerNames.value = currentNames
        }
    }

    fun setSelectedCategory(category: CategoryEntity) {
        _selectedCategory.value = category
    }

    fun toggleHintsEnabled(enabled: Boolean) {
        _hintsEnabled.value = enabled
    }

    // Start Game logic
    fun startGameRound() {
        val cat = _selectedCategory.value
        if (cat == null) {
            _setupWarningMessage.value = "empty_words_warning"
            return
        }

        viewModelScope.launch {
            val words = repository.getWordPairsForCategoryList(cat.id)
            if (words.isEmpty()) {
                _setupWarningMessage.value = "empty_words_warning"
                return@launch
            }

            // Clean & prepare player names
            val finalNames = _playerNames.value.mapIndexed { idx, name ->
                name.trim().ifEmpty {
                    val defaultWord = BilingualStrings.getString("player", _language.value)
                    "$defaultWord ${idx + 1}"
                }
            }

            // Select random WordPair
            val wordPair = words.random()
            _secretWordForRound.value = wordPair.wordEn
            _secretWordForRoundAr.value = wordPair.wordAr
            _secretWordForRoundFr.value = wordPair.wordFr
            _secretWordHintForRound.value = wordPair.hintEn
            _secretWordHintForRoundAr.value = wordPair.hintAr
            _secretWordHintForRoundFr.value = wordPair.hintFr

            // Select random Imposter
            val imposterIdx = (0 until finalNames.size).random()
            _actualImposterName.value = finalNames[imposterIdx]

            // Create roles
            val roles = finalNames.mapIndexed { idx, pName ->
                PlayerRole(
                    name = pName,
                    isImposter = idx == imposterIdx,
                    secretWordEn = wordPair.wordEn,
                    secretWordAr = wordPair.wordAr,
                    secretWordFr = wordPair.wordFr,
                    hintEn = wordPair.hintEn,
                    hintAr = wordPair.hintAr,
                    hintFr = wordPair.hintFr,
                    categoryNameEn = cat.nameEn,
                    categoryNameAr = cat.nameAr,
                    categoryNameFr = cat.nameFr
                )
            }

            _assignedRoles.value = roles
            _currentPassPlayerIndex.value = 0
            _isPassWordRevealed.value = false
            _timerSeconds.value = 180
            _setupWarningMessage.value = null

            navigateTo(GameScreen.PassAndPlay)
        }
    }

    // Pass and Play actions
    fun revealPassWord() {
        _isPassWordRevealed.value = true
    }

    fun hideAndAdvancePassWord() {
        _isPassWordRevealed.value = false
        val nextIndex = _currentPassPlayerIndex.value + 1
        if (nextIndex < _assignedRoles.value.size) {
            _currentPassPlayerIndex.value = nextIndex
        } else {
            // All players saw their words! Start discussion/timer screen
            navigateTo(GameScreen.Timer)
            startTimer()
        }
    }

    // Timer actions
    fun startTimer() {
        _isTimerRunning.value = true
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (_isTimerRunning.value && _timerSeconds.value > 0) {
                delay(1000)
                if (_isTimerRunning.value) {
                    _timerSeconds.value -= 1
                }
            }
            if (_timerSeconds.value == 0) {
                _isTimerRunning.value = false
                // Timer elapsed: let user know we are ready to vote
            }
        }
    }

    fun stopTimer() {
        _isTimerRunning.value = false
        timerJob?.cancel()
    }

    fun adjustTimer(deltaSeconds: Int) {
        val newTime = _timerSeconds.value + deltaSeconds
        _timerSeconds.value = if (newTime < 0) 0 else newTime
    }

    // Game End Conditions
    fun submitImposterGuess(guess: String) {
        stopTimer()
        val normalizedGuess = guess.trim().lowercase()
        val correctEn = _secretWordForRound.value.trim().lowercase()
        val correctAr = _secretWordForRoundAr.value.trim().lowercase()
        val correctFr = _secretWordForRoundFr.value.trim().lowercase()

        val isCorrect = normalizedGuess == correctEn || normalizedGuess == correctAr || normalizedGuess == correctFr

        if (isCorrect) {
            _winnerTeam.value = WinnerTeam.Imposter
            _winReason.value = WinReason.ImposterGuessedCorrect
        } else {
            _winnerTeam.value = WinnerTeam.Civilians
            _winReason.value = WinReason.ImposterGuessedWrong
        }
        navigateTo(GameScreen.Results)
    }

    fun submitVoteOutcome(votedPlayerName: String) {
        stopTimer()
        val isImposterVotedOut = votedPlayerName == _actualImposterName.value

        if (isImposterVotedOut) {
            _winnerTeam.value = WinnerTeam.Civilians
            _winReason.value = WinReason.CiviliansVotedCorrect
        } else {
            _winnerTeam.value = WinnerTeam.Imposter
            _winReason.value = WinReason.CiviliansVotedWrong
        }
        navigateTo(GameScreen.Results)
    }

    fun resolveGameByTimeout() {
        // Just trigger standard vote outcome or default to civilian screen where they must vote manually
        stopTimer()
    }

    // Category Manager CRUD
    fun inspectCategory(category: CategoryEntity) {
        _selectedCategoryInManager.value = category
        viewModelScope.launch {
            repository.getWordPairsForCategory(category.id).collectLatest { list ->
                _wordPairsForSelectedCategory.value = list
            }
        }
    }

    fun addCustomCategory(nameEn: String, nameAr: String, nameFr: String = "", emoji: String, onSuccess: () -> Unit) {
        if (nameEn.isBlank() || nameAr.isBlank() || emoji.isBlank()) return
        viewModelScope.launch {
            val newCat = CategoryEntity(
                nameEn = nameEn.trim(),
                nameAr = nameAr.trim(),
                nameFr = nameFr.trim(),
                emoji = emoji.trim(),
                isCustom = true
            )
            val newId = repository.insertCategory(newCat)
            onSuccess()
            // Auto inspect newly created category
            val addedCat = newCat.copy(id = newId.toInt())
            inspectCategory(addedCat)
        }
    }

    fun deleteCategoryInManager(category: CategoryEntity) {
        viewModelScope.launch {
            repository.deleteCategory(category)
            if (_selectedCategoryInManager.value?.id == category.id) {
                _selectedCategoryInManager.value = null
                _wordPairsForSelectedCategory.value = emptyList()
            }
            if (_selectedCategory.value?.id == category.id) {
                _selectedCategory.value = _categories.value.firstOrNull { it.id != category.id }
            }
        }
    }

    fun addWordPairToCategory(wordEn: String, wordAr: String, wordFr: String = "", hintEn: String, hintAr: String, hintFr: String = "", onSuccess: () -> Unit) {
        val cat = _selectedCategoryInManager.value ?: return
        if (wordEn.isBlank() || wordAr.isBlank() || hintEn.isBlank() || hintAr.isBlank()) return
        viewModelScope.launch {
            val newPair = WordPairEntity(
                categoryId = cat.id,
                wordEn = wordEn.trim(),
                wordAr = wordAr.trim(),
                wordFr = wordFr.trim(),
                hintEn = hintEn.trim(),
                hintAr = hintAr.trim(),
                hintFr = hintFr.trim()
            )
            repository.insertWordPair(newPair)
            onSuccess()
        }
    }

    fun deleteWordPairFromCategory(wordPair: WordPairEntity) {
        viewModelScope.launch {
            repository.deleteWordPair(wordPair)
        }
    }

    override fun onCleared() {
        super.onCleared()
        stopTimer()
    }
}
