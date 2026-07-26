package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Help
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.CategoryEntity
import com.example.data.WordPairEntity

// Beautiful modern dark gradient palette for party atmosphere (Apple Liquid Glass Theme)
private val SlateDark = Color(0xFF0A0C16) // Deep cosmic midnight blue-black
private val SlateMedium = Color(0xFF15192E) // Deep semi-transparent space glass surface
private val SurfaceMedium = Color(0xFF232B4C) // Medium glossy space container
private val NeonRed = Color(0xFFFF4B72) // Vibrant glossy Rose
private val NeonOrange = Color(0xFFFF9F43) // Vibrant glossy Amber Orange
private val NeonBlue = Color(0xFF00C3FF) // Vibrant glossy Cyan/Blue
private val MutedText = Color(0xFF8B9BB4) // Muted Soft Blue-Gray Text

// Language display helpers
fun CategoryEntity.displayName(lang: String): String {
    return when (lang) {
        "ar" -> nameAr
        "fr" -> if (nameFr.isNotEmpty()) nameFr else nameEn
        else -> nameEn
    }
}

fun WordPairEntity.displayWord(lang: String): String {
    return when (lang) {
        "ar" -> wordAr
        "fr" -> if (wordFr.isNotEmpty()) wordFr else wordEn
        else -> wordEn
    }
}

fun WordPairEntity.displayHint(lang: String): String {
    return when (lang) {
        "ar" -> hintAr
        "fr" -> if (hintFr.isNotEmpty()) hintFr else hintEn
        else -> hintEn
    }
}

fun PlayerRole.displayCategory(lang: String): String {
    return when (lang) {
        "ar" -> categoryNameAr
        "fr" -> if (categoryNameFr.isNotEmpty()) categoryNameFr else categoryNameEn
        else -> categoryNameEn
    }
}

fun PlayerRole.displayWord(lang: String): String {
    return when (lang) {
        "ar" -> secretWordAr
        "fr" -> if (secretWordFr.isNotEmpty()) secretWordFr else secretWordEn
        else -> secretWordEn
    }
}

fun PlayerRole.displayHint(lang: String): String {
    return when (lang) {
        "ar" -> hintAr
        "fr" -> if (hintFr.isNotEmpty()) hintFr else hintEn
        else -> hintEn
    }
}

// Apple "Liquid Glass" modifiers and components
fun Modifier.liquidGlass(
    containerColor: Color = SlateMedium,
    shape: RoundedCornerShape = RoundedCornerShape(24.dp)
): Modifier = this.then(
    Modifier
        .background(
            Brush.verticalGradient(
                colors = listOf(
                    containerColor.copy(alpha = 0.95f),
                    containerColor.copy(alpha = 0.85f)
                )
            ),
            shape = shape
        )
        .border(
            BorderStroke(
                1.dp,
                Brush.verticalGradient(
                    listOf(
                        Color.White.copy(alpha = 0.22f),
                        Color.White.copy(alpha = 0.05f)
                    )
                )
            ),
            shape = shape
        )
)

@Composable
fun LiquidGlassButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = NeonRed,
    contentColor: Color = Color.White,
    enabled: Boolean = true,
    content: @Composable RowScope.() -> Unit
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = contentColor,
            disabledContainerColor = containerColor.copy(alpha = 0.2f),
            disabledContentColor = Color.White.copy(alpha = 0.3f)
        ),
        shape = RoundedCornerShape(28.dp),
        contentPadding = PaddingValues(0.dp),
        modifier = modifier
            .height(56.dp)
            .clip(RoundedCornerShape(28.dp))
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        containerColor.copy(alpha = 0.95f),
                        containerColor.copy(alpha = 0.80f),
                        containerColor.copy(alpha = 0.90f)
                    )
                )
            )
            .border(
                BorderStroke(
                    1.2.dp,
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.45f),
                            Color.White.copy(alpha = 0.1f)
                        )
                    )
                ),
                shape = RoundedCornerShape(28.dp)
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            content()
        }
    }
}

@Composable
fun OutlinedLiquidGlassButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    borderColor: Color = Color.White.copy(alpha = 0.4f),
    contentColor: Color = Color.White,
    content: @Composable RowScope.() -> Unit
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = contentColor
        ),
        shape = RoundedCornerShape(28.dp),
        contentPadding = PaddingValues(0.dp),
        modifier = modifier
            .height(56.dp)
            .clip(RoundedCornerShape(28.dp))
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.08f),
                        Color.White.copy(alpha = 0.02f)
                    )
                )
            )
            .border(
                BorderStroke(
                    1.dp,
                    Brush.verticalGradient(
                        colors = listOf(
                            borderColor,
                            borderColor.copy(alpha = 0.1f)
                        )
                    )
                ),
                shape = RoundedCornerShape(28.dp)
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            content()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameAppContent(viewModel: GameViewModel) {
    val language by viewModel.language.collectAsState()
    val currentScreen by viewModel.currentScreen.collectAsState()

    // Determine layout direction based on selected language
    val layoutDirection = if (language == "ar") LayoutDirection.Rtl else LayoutDirection.Ltr

    CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = SlateDark
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .systemBarsPadding()
            ) {
                // Background ambient glow
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.radialGradient(
                                colors = listOf(NeonRed.copy(alpha = 0.12f), Color.Transparent),
                                radius = 1000f
                            )
                        )
                )

                // Current Screen Selector
                when (currentScreen) {
                    is GameScreen.MainMenu -> MainMenuScreen(viewModel, language)
                    is GameScreen.Setup -> SetupScreen(viewModel, language)
                    is GameScreen.PassAndPlay -> PassAndPlayScreen(viewModel, language)
                    is GameScreen.Timer -> TimerScreen(viewModel, language)
                    is GameScreen.Results -> ResultsScreen(viewModel, language)
                    is GameScreen.CategoryManager -> CategoryManagerScreen(viewModel, language)
                }
            }
        }
    }
}

// ------------------- SCREEN: MAIN MENU -------------------
@Composable
fun MainMenuScreen(viewModel: GameViewModel, lang: String) {
    var showRulesDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Top Language Switcher Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            Button(
                onClick = {
                    val nextLang = when (lang) {
                        "en" -> "ar"
                        "ar" -> "fr"
                        else -> "en"
                    }
                    viewModel.setLanguage(nextLang)
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                shape = RoundedCornerShape(20.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                modifier = Modifier
                    .testTag("language_toggle_button")
                    .liquidGlass(containerColor = SlateMedium.copy(alpha = 0.6f), shape = RoundedCornerShape(20.dp))
            ) {
                Icon(Icons.Default.Language, contentDescription = "Language", tint = NeonBlue)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = BilingualStrings.getString("language_toggle", lang),
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Center Hero Logo Branding
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.Center
        ) {
            // Stylized Icon representation
            Box(
                modifier = Modifier
                    .size(130.dp)
                    .background(
                        Brush.verticalGradient(listOf(NeonRed, NeonOrange)),
                        shape = RoundedCornerShape(36.dp)
                    )
                    .border(
                        BorderStroke(1.5.dp, Color.White.copy(alpha = 0.4f)),
                        shape = RoundedCornerShape(36.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                // Outer highlight simulating glass refraction shine
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(2.dp)
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.White.copy(alpha = 0.35f), Color.Transparent, Color.Black.copy(alpha = 0.2f))
                            ),
                            shape = RoundedCornerShape(34.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text("🕵️", fontSize = 68.sp)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = BilingualStrings.getString("app_title", lang),
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Pass & Play Multi-player Party Game",
                fontSize = 14.sp,
                color = MutedText,
                textAlign = TextAlign.Center
            )
        }

        // Bottom Menu Action Buttons
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LiquidGlassButton(
                onClick = { viewModel.navigateTo(GameScreen.Setup) },
                containerColor = NeonRed,
                contentColor = Color.White,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("start_game_button")
            ) {
                Text(
                    text = BilingualStrings.getString("start_game", lang),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            OutlinedLiquidGlassButton(
                onClick = { showRulesDialog = true },
                borderColor = Color.White.copy(alpha = 0.25f),
                contentColor = Color.White,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("rules_button")
            ) {
                Icon(Icons.AutoMirrored.Default.Help, contentDescription = "Rules", tint = NeonOrange)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = BilingualStrings.getString("rules", lang),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }

    // Rules Dialog Box
    if (showRulesDialog) {
        Dialog(onDismissRequest = { showRulesDialog = false }) {
            Card(
                colors = CardDefaults.cardColors(containerColor = SlateMedium),
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = BilingualStrings.getString("rules_page_title", lang),
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    LazyColumn(
                        modifier = Modifier
                            .weight(1f, fill = false)
                            .padding(vertical = 8.dp)
                    ) {
                        item {
                            Text(
                                text = BilingualStrings.getString("rules_intro", lang),
                                fontSize = 14.sp,
                                color = MutedText,
                                modifier = Modifier.padding(bottom = 16.dp)
                            )
                        }
                        item {
                            RuleItem(
                                title = BilingualStrings.getString("rule_1_title", lang),
                                desc = BilingualStrings.getString("rule_1_desc", lang)
                            )
                        }
                        item {
                            RuleItem(
                                title = BilingualStrings.getString("rule_2_title", lang),
                                desc = BilingualStrings.getString("rule_2_desc", lang)
                            )
                        }
                        item {
                            RuleItem(
                                title = BilingualStrings.getString("rule_3_title", lang),
                                desc = BilingualStrings.getString("rule_3_desc", lang)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = { showRulesDialog = false },
                        colors = ButtonDefaults.buttonColors(containerColor = NeonBlue),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = BilingualStrings.getString("close", lang),
                            color = SlateDark,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun RuleItem(title: String, desc: String) {
    Column(modifier = Modifier.padding(bottom = 12.dp)) {
        Text(text = title, fontWeight = FontWeight.Bold, color = NeonOrange, fontSize = 15.sp)
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = desc, color = Color.White, fontSize = 13.sp, lineHeight = 18.sp)
    }
}

// ------------------- SCREEN: SETUP (LOBBY) -------------------
@Composable
fun SetupScreen(viewModel: GameViewModel, lang: String) {
    val categories by viewModel.categories.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val playerCount by viewModel.playerCount.collectAsState()
    val playerNames by viewModel.playerNames.collectAsState()
    val hintsEnabled by viewModel.hintsEnabled.collectAsState()
    val warningMessageKey by viewModel.setupWarningMessage.collectAsState()

    Scaffold(
        topBar = {
            @OptIn(ExperimentalMaterial3Api::class)
            TopAppBar(
                title = { Text(BilingualStrings.getString("start_game", lang), color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { viewModel.navigateTo(GameScreen.MainMenu) }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = SlateDark)
            )
        },
        containerColor = SlateDark
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Category Selector Section Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = BilingualStrings.getString("category_select", lang),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    TextButton(
                        onClick = { viewModel.navigateTo(GameScreen.CategoryManager) },
                        modifier = Modifier.testTag("edit_categories_button")
                    ) {
                        Text(
                            text = BilingualStrings.getString("edit_categories", lang),
                            color = NeonBlue,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            // Category Horizontal Selection Cards
            item {
                if (categories.isEmpty()) {
                    Text(text = "No categories found", color = MutedText)
                } else {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        categories.forEach { cat ->
                            val isSelected = selectedCategory?.id == cat.id
                            val displayName = cat.displayName(lang)

                            Card(
                                onClick = { viewModel.setSelectedCategory(cat) },
                                colors = CardDefaults.cardColors(
                                    containerColor = if (isSelected) NeonRed else SlateMedium
                                ),
                                border = if (isSelected) BorderStroke(1.5.dp, Color.White) else BorderStroke(1.dp, Color.White.copy(alpha = 0.12f)),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .width(110.dp)
                                    .testTag("category_card_${cat.id}")
                            ) {
                                Column(
                                    modifier = Modifier
                                        .padding(vertical = 12.dp, horizontal = 8.dp)
                                        .fillMaxWidth(),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(text = cat.emoji, fontSize = 28.sp)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = displayName,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Player Count Multi-button selector
            item {
                Text(
                    text = BilingualStrings.getString("player_count", lang),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FilledIconButton(
                        onClick = { if (playerCount > 3) viewModel.updatePlayerCount(playerCount - 1) },
                        colors = IconButtonDefaults.filledIconButtonColors(containerColor = SlateMedium),
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(Icons.Default.Remove, contentDescription = "Decrease", tint = Color.White)
                    }

                    Text(
                        text = "$playerCount",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = NeonOrange
                    )

                    FilledIconButton(
                        onClick = { if (playerCount < 12) viewModel.updatePlayerCount(playerCount + 1) },
                        colors = IconButtonDefaults.filledIconButtonColors(containerColor = SlateMedium),
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Increase", tint = Color.White)
                    }
                }
            }

            // Imposter Hint Config Toggle
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = SlateMedium),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = BilingualStrings.getString("enable_hints", lang),
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 16.sp
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = BilingualStrings.getString("enable_hints_desc", lang),
                                color = MutedText,
                                fontSize = 12.sp
                            )
                        }

                        Switch(
                            checked = hintsEnabled,
                            onCheckedChange = { viewModel.toggleHintsEnabled(it) },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = NeonBlue,
                                checkedTrackColor = NeonBlue.copy(alpha = 0.4f)
                            ),
                            modifier = Modifier.testTag("hints_toggle_switch")
                        )
                    }
                }
            }

            // Player Names Form title
            item {
                Text(
                    text = BilingualStrings.getString("player_names", lang),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            // Text inputs for each player name
            items(playerNames.size) { index ->
                val name = playerNames[index]
                OutlinedTextField(
                    value = name,
                    onValueChange = { viewModel.updatePlayerName(index, it) },
                    label = { Text("${BilingualStrings.getString("player", lang)} ${index + 1}") },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = NeonBlue,
                        unfocusedBorderColor = Color.White.copy(alpha = 0.2f),
                        focusedLabelColor = NeonBlue,
                        unfocusedLabelColor = MutedText
                    ),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("player_input_$index")
                )
            }

            // Warnings block
            item {
                warningMessageKey?.let { key ->
                    Text(
                        text = BilingualStrings.getString(key, lang),
                        color = NeonRed,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    )
                }
            }

            // Start Game CTA Button
            item {
                LiquidGlassButton(
                    onClick = { viewModel.startGameRound() },
                    containerColor = NeonRed,
                    contentColor = Color.White,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 24.dp)
                        .testTag("confirm_start_button")
                ) {
                    Text(
                        text = BilingualStrings.getString("start_game", lang),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

// ------------------- SCREEN: PASS & PLAY (PHONE SEQUENCE) -------------------
@Composable
fun PassAndPlayScreen(viewModel: GameViewModel, lang: String) {
    val assignedRoles by viewModel.assignedRoles.collectAsState()
    val currentPassPlayerIndex by viewModel.currentPassPlayerIndex.collectAsState()
    val isPassWordRevealed by viewModel.isPassWordRevealed.collectAsState()
    val hintsEnabled by viewModel.hintsEnabled.collectAsState()

    val totalPlayers = assignedRoles.size
    if (currentPassPlayerIndex >= totalPlayers) return

    val currentPlayer = assignedRoles[currentPassPlayerIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Status Bar Top indicator
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = BilingualStrings.getString("pass_phone_title", lang),
                fontSize = 14.sp,
                color = NeonOrange,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "${currentPassPlayerIndex + 1} / $totalPlayers",
                fontSize = 12.sp,
                color = MutedText
            )
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { (currentPassPlayerIndex + 1).toFloat() / totalPlayers.toFloat() },
                color = NeonOrange,
                trackColor = SlateMedium,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(CircleShape)
            )
        }

        // Mid-reveal transition block
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(vertical = 32.dp),
            contentAlignment = Alignment.Center
        ) {
            if (!isPassWordRevealed) {
                // HIDE / WAITING CARD - instructions to pass the phone
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                        .liquidGlass(containerColor = SlateMedium)
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            Icons.Default.PhoneAndroid,
                            contentDescription = "Pass Phone",
                            tint = NeonBlue,
                            modifier = Modifier.size(72.dp)
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                        Text(
                            text = BilingualStrings.getString("pass_phone_to", lang),
                            fontSize = 16.sp,
                            color = MutedText
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = currentPlayer.name,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                // REVEAL CARD - role and words details revealed
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                        .liquidGlass(containerColor = SlateMedium)
                        .border(
                            BorderStroke(2.dp, if (currentPlayer.isImposter) NeonRed else NeonBlue),
                            shape = RoundedCornerShape(24.dp)
                        )
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = currentPlayer.name,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = MutedText
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = BilingualStrings.getString("role", lang),
                            fontSize = 14.sp,
                            color = Color.White.copy(alpha = 0.6f)
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        val roleTitle = if (currentPlayer.isImposter) {
                            BilingualStrings.getString("imposter", lang)
                        } else {
                            BilingualStrings.getString("civilian", lang)
                        }

                        Text(
                            text = roleTitle,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (currentPlayer.isImposter) NeonRed else NeonBlue
                        )

                        Spacer(modifier = Modifier.height(28.dp))

                        // Category label
                        val displayCatName = currentPlayer.displayCategory(lang)
                        Text(
                            text = "${BilingualStrings.getString("category", lang)}: $displayCatName",
                            fontSize = 14.sp,
                            color = NeonOrange,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .background(NeonOrange.copy(alpha = 0.12f), RoundedCornerShape(12.dp))
                                .border(BorderStroke(1.dp, NeonOrange.copy(alpha = 0.25f)), RoundedCornerShape(12.dp))
                                .padding(horizontal = 16.dp, vertical = 8.dp)
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        // Word revealing block
                        if (currentPlayer.isImposter) {
                            if (hintsEnabled) {
                                Text(
                                    text = BilingualStrings.getString("hint", lang),
                                    fontSize = 14.sp,
                                    color = MutedText
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = currentPlayer.displayHint(lang),
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    textAlign = TextAlign.Center
                                )
                            } else {
                                // If hints are disabled: hide hint and show Category
                                Text(
                                    text = currentPlayer.displayCategory(lang),
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    textAlign = TextAlign.Center
                                )
                            }
                        } else {
                            // Civilian
                            Text(
                                text = BilingualStrings.getString("secret_word", lang),
                                fontSize = 14.sp,
                                color = MutedText
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = currentPlayer.displayWord(lang),
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }

        // CTA bottom actions
        if (!isPassWordRevealed) {
            LiquidGlassButton(
                onClick = { viewModel.revealPassWord() },
                containerColor = NeonBlue,
                contentColor = SlateDark,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("tap_to_reveal_button")
            ) {
                Text(
                    text = BilingualStrings.getString("tap_reveal", lang),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        } else {
            LiquidGlassButton(
                onClick = { viewModel.hideAndAdvancePassWord() },
                containerColor = SlateMedium,
                contentColor = Color.White,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("got_it_hide_button")
            ) {
                Text(
                    text = BilingualStrings.getString("hide_word", lang),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

// ------------------- SCREEN: TIMER & DISCUSSION -------------------
@Composable
fun TimerScreen(viewModel: GameViewModel, lang: String) {
    val assignedRoles by viewModel.assignedRoles.collectAsState()
    val timerSeconds by viewModel.timerSeconds.collectAsState()
    val isTimerRunning by viewModel.isTimerRunning.collectAsState()

    var showImposterGuessDialog by remember { mutableStateOf(false) }
    var showVotingScreen by remember { mutableStateOf(false) }

    // Format remaining seconds into MM:SS
    val minutes = timerSeconds / 60
    val seconds = timerSeconds % 60
    val timerString = String.format("%02d:%02d", minutes, seconds)

    if (showVotingScreen) {
        VotingInterface(viewModel, lang, onBack = { showVotingScreen = false })
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Header instructions
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = BilingualStrings.getString("timer_title", lang),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = BilingualStrings.getString("timer_desc", lang),
                    fontSize = 13.sp,
                    color = MutedText,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            // Big Timer Counter with adjustments
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Decrease timer button (-15 seconds)
                    FilledIconButton(
                        onClick = { viewModel.adjustTimer(-15) },
                        colors = IconButtonDefaults.filledIconButtonColors(containerColor = SlateMedium),
                        modifier = Modifier.size(48.dp)
                    ) {
                        Text("-15", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }

                    // Display Clock
                    Text(
                        text = timerString,
                        fontSize = 64.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (timerSeconds <= 30) NeonRed else NeonOrange,
                        fontFamily = FontFamily.Monospace,
                        modifier = Modifier.testTag("countdown_timer_text")
                    )

                    // Increase timer button (+15 seconds)
                    FilledIconButton(
                        onClick = { viewModel.adjustTimer(15) },
                        colors = IconButtonDefaults.filledIconButtonColors(containerColor = SlateMedium),
                        modifier = Modifier.size(48.dp)
                    ) {
                        Text("+15", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Pause / Play toggle
                IconButton(
                    onClick = {
                        if (isTimerRunning) viewModel.stopTimer() else viewModel.startTimer()
                    },
                    modifier = Modifier
                        .size(56.dp)
                        .background(SlateMedium, CircleShape)
                ) {
                    Icon(
                        imageVector = if (isTimerRunning) Icons.Default.Pause else Icons.Default.PlayArrow,
                        contentDescription = "Pause/Play",
                        tint = NeonBlue,
                        modifier = Modifier.size(32.dp)
                    )
                }

                if (timerSeconds == 0) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = BilingualStrings.getString("timer_elapsed", lang),
                        color = NeonRed,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }

            // Reminding names of players
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = BilingualStrings.getString("player_names", lang),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MutedText
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Scrollable lists of active players
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(assignedRoles) { player ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .liquidGlass(containerColor = SlateMedium, shape = RoundedCornerShape(16.dp))
                                .padding(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.Person, contentDescription = null, tint = NeonBlue)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = player.name,
                                    color = Color.White,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Bottom CTA Buttons
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                LiquidGlassButton(
                    onClick = { showImposterGuessDialog = true },
                    containerColor = NeonRed,
                    contentColor = Color.White,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("imposter_guess_button")
                ) {
                    Text(
                        text = BilingualStrings.getString("imposter_guess_btn", lang),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                OutlinedLiquidGlassButton(
                    onClick = {
                        viewModel.stopTimer()
                        showVotingScreen = true
                    },
                    borderColor = Color.White.copy(alpha = 0.25f),
                    contentColor = Color.White,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("end_game_vote_button")
                ) {
                    Text(
                        text = BilingualStrings.getString("end_game_vote", lang),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }

    // Imposter Guess Dialogue Box
    if (showImposterGuessDialog) {
        var guessInput by remember { mutableStateOf("") }
        Dialog(onDismissRequest = { showImposterGuessDialog = false }) {
            Card(
                colors = CardDefaults.cardColors(containerColor = SlateMedium),
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = BilingualStrings.getString("imposter_guess_dialog_title", lang),
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = BilingualStrings.getString("imposter_guess_dialog_desc", lang),
                        fontSize = 14.sp,
                        color = MutedText,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    OutlinedTextField(
                        value = guessInput,
                        onValueChange = { guessInput = it },
                        placeholder = { Text(BilingualStrings.getString("guess_word_placeholder", lang)) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = NeonRed,
                            unfocusedBorderColor = Color.White.copy(alpha = 0.2f),
                            focusedLabelColor = NeonRed,
                            unfocusedLabelColor = MutedText
                        ),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("imposter_guess_input")
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedButton(
                            onClick = { showImposterGuessDialog = false },
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.3f)),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(text = BilingualStrings.getString("cancel", lang))
                        }

                        Button(
                            onClick = {
                                if (guessInput.isNotBlank()) {
                                    showImposterGuessDialog = false
                                    viewModel.submitImposterGuess(guessInput)
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = NeonRed),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("submit_guess_button")
                        ) {
                            Text(text = BilingualStrings.getString("submit_guess", lang), color = Color.White)
                        }
                    }
                }
            }
        }
    }
}

// ------------------- VOTING INTERFACE -------------------
@Composable
fun VotingInterface(viewModel: GameViewModel, lang: String, onBack: () -> Unit) {
    val assignedRoles by viewModel.assignedRoles.collectAsState()
    var selectedVotedPlayerName by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = BilingualStrings.getString("vote_imposter", lang),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = BilingualStrings.getString("who_is_imposter", lang),
                fontSize = 14.sp,
                color = MutedText,
                textAlign = TextAlign.Center
            )
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(assignedRoles) { player ->
                val isSelected = selectedVotedPlayerName == player.name
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .liquidGlass(containerColor = if (isSelected) NeonRed else SlateMedium, shape = RoundedCornerShape(16.dp))
                        .border(
                            BorderStroke(
                                1.5.dp,
                                if (isSelected) Color.White else Color.White.copy(alpha = 0.12f)
                            ),
                            shape = RoundedCornerShape(16.dp)
                        )
                        .clickable { selectedVotedPlayerName = player.name }
                        .padding(20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.Person,
                                contentDescription = null,
                                tint = if (isSelected) Color.White else NeonBlue,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = player.name,
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        RadioButton(
                            selected = isSelected,
                            onClick = { selectedVotedPlayerName = player.name },
                            colors = RadioButtonDefaults.colors(
                                selectedColor = Color.White,
                                unselectedColor = MutedText
                            )
                        )
                    }
                }
            }
        }

        LiquidGlassButton(
            onClick = {
                if (selectedVotedPlayerName.isNotBlank()) {
                    viewModel.submitVoteOutcome(selectedVotedPlayerName)
                }
            },
            containerColor = if (selectedVotedPlayerName.isNotBlank()) NeonOrange else SlateMedium.copy(alpha = 0.4f),
            contentColor = if (selectedVotedPlayerName.isNotBlank()) SlateDark else MutedText,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("submit_vote_button")
        ) {
            Text(
                text = BilingualStrings.getString("submit_vote", lang),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// ------------------- SCREEN: RESULTS -------------------
@Composable
fun ResultsScreen(viewModel: GameViewModel, lang: String) {
    val winnerTeam by viewModel.winnerTeam.collectAsState()
    val winReason by viewModel.winReason.collectAsState()
    val secretWordEn by viewModel.secretWordForRound.collectAsState()
    val secretWordAr by viewModel.secretWordForRoundAr.collectAsState()
    val secretWordFr by viewModel.secretWordForRoundFr.collectAsState()
    val actualImposterName by viewModel.actualImposterName.collectAsState()

    val secretWord = when (lang) {
        "ar" -> secretWordAr
        "fr" -> secretWordFr
        else -> secretWordEn
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Header
        Text(
            text = BilingualStrings.getString("results_title", lang),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MutedText
        )

        // Huge Victory Card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(vertical = 32.dp)
                .liquidGlass(containerColor = SlateMedium, shape = RoundedCornerShape(24.dp))
                .border(
                    BorderStroke(2.dp, if (winnerTeam == WinnerTeam.Civilians) NeonBlue else NeonRed),
                    shape = RoundedCornerShape(24.dp)
                )
                .padding(32.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Large emoji indicator
                Text(
                    text = if (winnerTeam == WinnerTeam.Civilians) "👤🏆" else "🕵️🏆",
                    fontSize = 64.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Title Winner
                val victoryKey = if (winnerTeam == WinnerTeam.Civilians) "civilians_win" else "imposter_win"
                Text(
                    text = BilingualStrings.getString(victoryKey, lang),
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (winnerTeam == WinnerTeam.Civilians) NeonBlue else NeonRed,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Detailed win reason description
                val reasonKey = when (winReason) {
                    WinReason.ImposterGuessedCorrect -> "imposter_guess_correct"
                    WinReason.ImposterGuessedWrong -> "imposter_guess_wrong"
                    WinReason.CiviliansVotedCorrect -> "civilians_voted_correct"
                    WinReason.CiviliansVotedWrong -> "civilians_voted_wrong"
                    null -> "results_title"
                }

                Text(
                    text = BilingualStrings.getString(reasonKey, lang),
                    fontSize = 16.sp,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    lineHeight = 22.sp
                )

                Spacer(modifier = Modifier.height(32.dp))

                HorizontalDivider(color = Color.White.copy(alpha = 0.1f))

                Spacer(modifier = Modifier.height(24.dp))

                // Imposter name reveal
                Text(
                    text = BilingualStrings.getString("imposter_was", lang),
                    fontSize = 14.sp,
                    color = MutedText
                )
                Text(
                    text = actualImposterName,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = NeonRed
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Secret word reveal
                Text(
                    text = BilingualStrings.getString("secret_word_was", lang),
                    fontSize = 14.sp,
                    color = MutedText
                )
                Text(
                    text = secretWord,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = NeonBlue
                )
            }
        }

        // Action Menu Buttons bottom
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            LiquidGlassButton(
                onClick = { viewModel.startGameRound() },
                containerColor = NeonRed,
                contentColor = Color.White,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("play_again_button")
            ) {
                Text(
                    text = BilingualStrings.getString("play_again", lang),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            OutlinedLiquidGlassButton(
                onClick = { viewModel.navigateTo(GameScreen.MainMenu) },
                borderColor = Color.White.copy(alpha = 0.25f),
                contentColor = Color.White,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("main_menu_button")
            ) {
                Text(
                    text = BilingualStrings.getString("back_to_menu", lang),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

// ------------------- SCREEN: CATEGORY MANAGER (CRUD) -------------------
@Composable
fun CategoryManagerScreen(viewModel: GameViewModel, lang: String) {
    val categories by viewModel.categories.collectAsState()
    val selectedCategoryInManager by viewModel.selectedCategoryInManager.collectAsState()
    val wordPairsForSelectedCategory by viewModel.wordPairsForSelectedCategory.collectAsState()

    var showCreateCatDialog by remember { mutableStateOf(false) }
    var showAddWordDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            @OptIn(ExperimentalMaterial3Api::class)
            TopAppBar(
                title = { Text(BilingualStrings.getString("manager_title", lang), color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { viewModel.navigateTo(GameScreen.Setup) }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                actions = {
                    IconButton(
                        onClick = { showCreateCatDialog = true },
                        modifier = Modifier.testTag("create_category_btn")
                    ) {
                        Icon(Icons.Default.CreateNewFolder, contentDescription = "Create Category", tint = NeonBlue)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = SlateDark)
            )
        },
        containerColor = SlateDark
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp)
        ) {
            // Horizontal row of Categories to inspect
            Text(
                text = BilingualStrings.getString("category", lang),
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = MutedText,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                categories.forEach { cat ->
                    val isInspected = selectedCategoryInManager?.id == cat.id
                    val displayName = cat.displayName(lang)

                    Card(
                        onClick = { viewModel.inspectCategory(cat) },
                        colors = CardDefaults.cardColors(
                            containerColor = if (isInspected) NeonBlue else SlateMedium
                        ),
                        border = if (isInspected) BorderStroke(1.5.dp, Color.White) else BorderStroke(1.dp, Color.White.copy(alpha = 0.12f)),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .width(110.dp)
                            .testTag("manager_category_card_${cat.id}")
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(vertical = 12.dp, horizontal = 4.dp)
                                .fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(text = cat.emoji, fontSize = 24.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = displayName,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isInspected) SlateDark else Color.White,
                                textAlign = TextAlign.Center,
                                maxLines = 1
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Details and lists of words inside category
            selectedCategoryInManager?.let { selectedCat ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${BilingualStrings.getString("word_list", lang)} (${if (lang == "ar") selectedCat.nameAr else selectedCat.nameEn})",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Row {
                        IconButton(
                            onClick = { showAddWordDialog = true },
                            modifier = Modifier.testTag("add_word_pair_btn")
                        ) {
                            Icon(Icons.Default.Add, contentDescription = "Add Word", tint = NeonBlue)
                        }

                        // Allow deletion of entire category if custom
                        if (selectedCat.isCustom) {
                            var showDeleteCatConfirm by remember { mutableStateOf(false) }
                            IconButton(
                                onClick = { showDeleteCatConfirm = true },
                                modifier = Modifier.testTag("delete_category_btn")
                            ) {
                                Icon(Icons.Default.Delete, contentDescription = "Delete Category", tint = NeonRed)
                            }

                            if (showDeleteCatConfirm) {
                                Dialog(onDismissRequest = { showDeleteCatConfirm = false }) {
                                    Card(
                                        colors = CardDefaults.cardColors(containerColor = SlateMedium),
                                        shape = RoundedCornerShape(16.dp),
                                        modifier = Modifier.padding(16.dp)
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(20.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Text(
                                                text = BilingualStrings.getString("delete_cat_confirm", lang),
                                                fontWeight = FontWeight.Bold,
                                                color = Color.White,
                                                fontSize = 16.sp
                                            )
                                            Spacer(modifier = Modifier.height(20.dp))
                                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                                Button(
                                                    onClick = { showDeleteCatConfirm = false },
                                                    colors = ButtonDefaults.buttonColors(containerColor = SlateDark),
                                                    modifier = Modifier.weight(1f)
                                                ) {
                                                    Text(text = BilingualStrings.getString("cancel", lang), color = Color.White)
                                                }
                                                Button(
                                                    onClick = {
                                                        showDeleteCatConfirm = false
                                                        viewModel.deleteCategoryInManager(selectedCat)
                                                    },
                                                    colors = ButtonDefaults.buttonColors(containerColor = NeonRed),
                                                    modifier = Modifier.weight(1f)
                                                ) {
                                                    Text(text = BilingualStrings.getString("delete", lang), color = Color.White)
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Words LazyColumn List
                if (wordPairsForSelectedCategory.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = BilingualStrings.getString("empty_category", lang),
                            color = MutedText,
                            textAlign = TextAlign.Center
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(wordPairsForSelectedCategory) { pair ->
                            Card(
                                colors = CardDefaults.cardColors(containerColor = SlateMedium),
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.05f))
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "${BilingualStrings.getString("secret_word", lang)}: ${if (lang == "ar") pair.wordAr else pair.wordEn}",
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White,
                                            fontSize = 14.sp
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = "${BilingualStrings.getString("hint", lang)}: ${if (lang == "ar") pair.hintAr else pair.hintEn}",
                                            color = NeonOrange,
                                            fontSize = 12.sp
                                        )
                                    }

                                    IconButton(
                                        onClick = { viewModel.deleteWordPairFromCategory(pair) },
                                        modifier = Modifier.testTag("delete_word_pair_btn_${pair.id}")
                                    ) {
                                        Icon(Icons.Default.Delete, contentDescription = "Delete Pair", tint = NeonRed)
                                    }
                                }
                            }
                        }
                    }
                }
            } ?: run {
                // If no category is selected inside manager, instruct user
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Select a Category above to inspect or edit words.",
                        color = MutedText,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }

    // Modal dialogue: Create Category
    if (showCreateCatDialog) {
        var catNameEn by remember { mutableStateOf("") }
        var catNameAr by remember { mutableStateOf("") }
        var catNameFr by remember { mutableStateOf("") }
        var catEmoji by remember { mutableStateOf("🎮") }

        Dialog(onDismissRequest = { showCreateCatDialog = false }) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .liquidGlass(containerColor = SlateMedium, shape = RoundedCornerShape(24.dp))
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = BilingualStrings.getString("create_cat_title", lang),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    OutlinedTextField(
                        value = catNameEn,
                        onValueChange = { catNameEn = it },
                        label = { Text(BilingualStrings.getString("cat_name_en", lang)) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = NeonBlue,
                            unfocusedBorderColor = Color.White.copy(alpha = 0.2f),
                            focusedLabelColor = NeonBlue,
                            unfocusedLabelColor = MutedText
                        ),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("cat_name_en_input")
                    )

                    OutlinedTextField(
                        value = catNameAr,
                        onValueChange = { catNameAr = it },
                        label = { Text(BilingualStrings.getString("cat_name_ar", lang)) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = NeonBlue,
                            unfocusedBorderColor = Color.White.copy(alpha = 0.2f),
                            focusedLabelColor = NeonBlue,
                            unfocusedLabelColor = MutedText
                        ),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("cat_name_ar_input")
                    )

                    OutlinedTextField(
                        value = catNameFr,
                        onValueChange = { catNameFr = it },
                        label = { Text(BilingualStrings.getString("cat_name_fr", lang)) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = NeonBlue,
                            unfocusedBorderColor = Color.White.copy(alpha = 0.2f),
                            focusedLabelColor = NeonBlue,
                            unfocusedLabelColor = MutedText
                        ),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("cat_name_fr_input")
                    )

                    OutlinedTextField(
                        value = catEmoji,
                        onValueChange = { catEmoji = it },
                        label = { Text(BilingualStrings.getString("emoji_label", lang)) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = NeonBlue,
                            unfocusedBorderColor = Color.White.copy(alpha = 0.2f),
                            focusedLabelColor = NeonBlue,
                            unfocusedLabelColor = MutedText
                        ),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("cat_emoji_input")
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedLiquidGlassButton(
                            onClick = { showCreateCatDialog = false },
                            borderColor = Color.White.copy(alpha = 0.25f),
                            contentColor = Color.White,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(text = BilingualStrings.getString("cancel", lang))
                        }

                        LiquidGlassButton(
                            onClick = {
                                if (catNameEn.isNotBlank() && catNameAr.isNotBlank() && catNameFr.isNotBlank() && catEmoji.isNotBlank()) {
                                    viewModel.addCustomCategory(catNameEn, catNameAr, catNameFr, catEmoji) {
                                        showCreateCatDialog = false
                                    }
                                }
                            },
                            containerColor = NeonBlue,
                            contentColor = SlateDark,
                            modifier = Modifier.weight(1f).testTag("save_category_btn")
                        ) {
                            Text(text = BilingualStrings.getString("add", lang), fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }

    // Modal dialogue: Add Word Pair
    if (showAddWordDialog) {
        var wordEn by remember { mutableStateOf("") }
        var wordAr by remember { mutableStateOf("") }
        var wordFr by remember { mutableStateOf("") }
        var hintEn by remember { mutableStateOf("") }
        var hintAr by remember { mutableStateOf("") }
        var hintFr by remember { mutableStateOf("") }

        Dialog(onDismissRequest = { showAddWordDialog = false }) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .liquidGlass(containerColor = SlateMedium, shape = RoundedCornerShape(24.dp))
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = BilingualStrings.getString("add_word_pair_title", lang),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    OutlinedTextField(
                        value = wordEn,
                        onValueChange = { wordEn = it },
                        label = { Text(BilingualStrings.getString("word_en_label", lang)) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = NeonBlue,
                            unfocusedBorderColor = Color.White.copy(alpha = 0.2f),
                            focusedLabelColor = NeonBlue,
                            unfocusedLabelColor = MutedText
                        ),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("word_en_input")
                    )

                    OutlinedTextField(
                        value = wordAr,
                        onValueChange = { wordAr = it },
                        label = { Text(BilingualStrings.getString("word_ar_label", lang)) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = NeonBlue,
                            unfocusedBorderColor = Color.White.copy(alpha = 0.2f),
                            focusedLabelColor = NeonBlue,
                            unfocusedLabelColor = MutedText
                        ),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("word_ar_input")
                    )

                    OutlinedTextField(
                        value = wordFr,
                        onValueChange = { wordFr = it },
                        label = { Text(BilingualStrings.getString("word_fr_label", lang)) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = NeonBlue,
                            unfocusedBorderColor = Color.White.copy(alpha = 0.2f),
                            focusedLabelColor = NeonBlue,
                            unfocusedLabelColor = MutedText
                        ),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("word_fr_input")
                    )

                    OutlinedTextField(
                        value = hintEn,
                        onValueChange = { hintEn = it },
                        label = { Text(BilingualStrings.getString("hint_en_label", lang)) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = NeonBlue,
                            unfocusedBorderColor = Color.White.copy(alpha = 0.2f),
                            focusedLabelColor = NeonBlue,
                            unfocusedLabelColor = MutedText
                        ),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("hint_en_input")
                    )

                    OutlinedTextField(
                        value = hintAr,
                        onValueChange = { hintAr = it },
                        label = { Text(BilingualStrings.getString("hint_ar_label", lang)) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = NeonBlue,
                            unfocusedBorderColor = Color.White.copy(alpha = 0.2f),
                            focusedLabelColor = NeonBlue,
                            unfocusedLabelColor = MutedText
                        ),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("hint_ar_input")
                    )

                    OutlinedTextField(
                        value = hintFr,
                        onValueChange = { hintFr = it },
                        label = { Text(BilingualStrings.getString("hint_fr_label", lang)) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = NeonBlue,
                            unfocusedBorderColor = Color.White.copy(alpha = 0.2f),
                            focusedLabelColor = NeonBlue,
                            unfocusedLabelColor = MutedText
                        ),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("hint_fr_input")
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedLiquidGlassButton(
                            onClick = { showAddWordDialog = false },
                            borderColor = Color.White.copy(alpha = 0.25f),
                            contentColor = Color.White,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(text = BilingualStrings.getString("cancel", lang))
                        }

                        LiquidGlassButton(
                            onClick = {
                                if (wordEn.isNotBlank() && wordAr.isNotBlank() && wordFr.isNotBlank() && hintEn.isNotBlank() && hintAr.isNotBlank() && hintFr.isNotBlank()) {
                                    viewModel.addWordPairToCategory(wordEn, wordAr, wordFr, hintEn, hintAr, hintFr) {
                                        showAddWordDialog = false
                                    }
                                }
                            },
                            containerColor = NeonBlue,
                            contentColor = SlateDark,
                            modifier = Modifier.weight(1f).testTag("save_word_pair_btn")
                        ) {
                            Text(text = BilingualStrings.getString("add", lang), fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
