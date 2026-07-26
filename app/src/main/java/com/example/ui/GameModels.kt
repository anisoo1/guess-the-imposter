package com.example.ui

sealed class GameScreen {
    object MainMenu : GameScreen()
    object Setup : GameScreen()
    object PassAndPlay : GameScreen()
    object Timer : GameScreen()
    object Results : GameScreen()
    object CategoryManager : GameScreen()
}

enum class WinnerTeam {
    Civilians,
    Imposter
}

enum class WinReason {
    ImposterGuessedCorrect,
    ImposterGuessedWrong,
    CiviliansVotedCorrect,
    CiviliansVotedWrong
}

data class PlayerRole(
    val name: String,
    val isImposter: Boolean,
    val secretWordEn: String,
    val secretWordAr: String,
    val secretWordFr: String = "",
    val hintEn: String,
    val hintAr: String,
    val hintFr: String = "",
    val categoryNameEn: String,
    val categoryNameAr: String,
    val categoryNameFr: String = ""
)
