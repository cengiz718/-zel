package com.bilgebahce.feature.games

import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import com.bilgebahce.core.data.audio.SoundPlayer
import com.bilgebahce.core.data.repository.CurriculumRepository
import com.bilgebahce.core.data.review.ReviewStore
import com.bilgebahce.core.model.Question
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlin.math.abs
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bilgebahce.core.data.audio.TtsHelper
import com.bilgebahce.core.data.repository.ProfileRepository
import com.bilgebahce.core.ui.BilgeColors
import com.bilgebahce.core.ui.adaptiveClickable
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GamesViewModel @Inject constructor(
    private val profileRepository: ProfileRepository,
    val ttsHelper: TtsHelper
) : ViewModel() {
    fun rewardGameStars(stars: Int) {
        viewModelScope.launch {
            val id = profileRepository.activeProfileId.first().takeIf { it > 0 } ?: 1L
            profileRepository.addStars(id, stars)
        }
    }
}

private enum class MiniGameMode { MENU, BALLOON_POP, MEMORY_CARDS, PUZZLE, REVIEW }

@Composable
fun GamesScreen(
    onBack: () -> Unit,
    viewModel: GamesViewModel = hiltViewModel()
) {
    var mode by remember { mutableStateOf(MiniGameMode.MENU) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(
                onClick = { if (mode == MiniGameMode.MENU) onBack() else mode = MiniGameMode.MENU },
                modifier = Modifier.adaptiveClickable {
                    if (mode == MiniGameMode.MENU) onBack() else mode = MiniGameMode.MENU
                }
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Geri")
            }
            Text("Eğitici Mini Oyunlar 🎮", style = MaterialTheme.typography.headlineMedium)
        }
        Spacer(modifier = Modifier.height(16.dp))

        when (mode) {
            MiniGameMode.MENU -> {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(160.dp)
                            .adaptiveClickable { mode = MiniGameMode.BALLOON_POP },
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(16.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("🎈", style = MaterialTheme.typography.headlineMedium)
                            Text("Sayı Balonu Patlatma", style = MaterialTheme.typography.titleLarge)
                            Text("Doğru sonucu seç, balonu patlat!", style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(160.dp)
                            .adaptiveClickable { mode = MiniGameMode.MEMORY_CARDS },
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(16.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("🃏", style = MaterialTheme.typography.headlineMedium)
                            Text("Kelime Hafıza Oyunu", style = MaterialTheme.typography.titleLarge)
                            Text("Aynı kartları eşleştir!", style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(160.dp)
                            .adaptiveClickable { mode = MiniGameMode.PUZZLE },
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(16.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("🧩", style = MaterialTheme.typography.headlineMedium)
                            Text("Hayvan Yapbozu", style = MaterialTheme.typography.titleLarge)
                            Text("Parçaları doğru sıraya diz!", style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .height(160.dp)
                            .adaptiveClickable { mode = MiniGameMode.REVIEW },
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(16.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("🔁", style = MaterialTheme.typography.headlineMedium)
                            Text("Genel Tekrar", style = MaterialTheme.typography.titleLarge)
                            Text("Unuttuklarını tekrar et!", style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
            }

            MiniGameMode.BALLOON_POP -> {
                BalloonPopGame(
                    onWin = {
                        viewModel.rewardGameStars(4)
                        viewModel.ttsHelper.speak("Harikasın! Tüm balonları patlattın!")
                    }
                )
            }

            MiniGameMode.MEMORY_CARDS -> {
                MemoryMatchGame(
                    onWin = {
                        viewModel.rewardGameStars(5)
                        viewModel.ttsHelper.speak("Süper hafıza! Tüm kartları eşleştirdin!")
                    }
                )
            }

            MiniGameMode.PUZZLE -> {
                SlidingPuzzleGame(
                    onWin = {
                        viewModel.rewardGameStars(3)
                        viewModel.ttsHelper.speak("Harika! Yapbozu tamamladın!")
                    }
                )
            }

            MiniGameMode.REVIEW -> {
                ReviewGame()
            }
        }
    }
}

@Composable
private fun BalloonPopGame(onWin: () -> Unit) {
    val rounds = listOf(
        Triple("3 + 4 = ?", listOf(6, 7, 9, 5), 7),
        Triple("5 + 5 = ?", listOf(8, 12, 10, 9), 10),
        Triple("9 - 3 = ?", listOf(6, 5, 7, 4), 6)
    )
    var roundIdx by remember { mutableIntStateOf(0) }
    var feedback by remember { mutableStateOf("Doğru cevabın yazılı olduğu balona dokun veya OK'a bas!") }
    var finished by remember { mutableStateOf(false) }

    if (finished) {
        Text("🎉 Tebrikler! +4 ⭐ kazandın!", style = MaterialTheme.typography.headlineMedium)
        return
    }

    val (prompt, options, answer) = rounds[roundIdx]
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        Text(prompt, style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(10.dp))
        Text(feedback, style = MaterialTheme.typography.bodyLarge)
        Spacer(modifier = Modifier.height(20.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            val colors = listOf(BilgeColors.SkyBlue, BilgeColors.SoftCoral, BilgeColors.MintGreen, BilgeColors.WarmAmber)
            options.forEachIndexed { idx, value ->
                Button(
                    onClick = {
                        if (value == answer) {
                            if (roundIdx + 1 < rounds.size) {
                                roundIdx++
                                feedback = "Süper! Yeni balonlar geldi!"
                            } else {
                                finished = true
                                onWin()
                            }
                        } else {
                            feedback = "Neredeyse oldu! Bir diğer balonu deneyelim."
                        }
                    },
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(containerColor = colors[idx % colors.size]),
                    modifier = Modifier.adaptiveClickable {
                        if (value == answer) {
                            if (roundIdx + 1 < rounds.size) {
                                roundIdx++
                                feedback = "Süper! Yeni balonlar geldi!"
                            } else {
                                finished = true
                                onWin()
                            }
                        } else {
                            feedback = "Neredeyse oldu! Bir diğer balonu deneyelim."
                        }
                    }
                ) {
                    Text("🎈 $value", color = Color.White, style = MaterialTheme.typography.titleLarge)
                }
            }
        }
    }
}

@Composable
private fun MemoryMatchGame(onWin: () -> Unit) {
    val cards = remember { listOf("🍎 Elma", "🐶 Köpek", "⭐ Yıldız", "🍎 Elma", "🐶 Köpek", "⭐ Yıldız").shuffled() }
    val revealed = remember { mutableStateListOf(false, false, false, false, false, false) }
    val matched = remember { mutableStateListOf(false, false, false, false, false, false) }
    var firstSelected by remember { mutableIntStateOf(-1) }
    var won by remember { mutableStateOf(false) }

    if (won) {
        Text("🎉 Harika Hafıza! +5 ⭐ kazandın!", style = MaterialTheme.typography.headlineMedium)
        return
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        itemsIndexed(cards) { index, label ->
            val isOpen = revealed[index] || matched[index]
            Card(
                modifier = Modifier
                    .height(110.dp)
                    .adaptiveClickable {
                        if (isOpen) return@adaptiveClickable
                        revealed[index] = true
                        if (firstSelected == -1) {
                            firstSelected = index
                        } else {
                            val prev = firstSelected
                            if (cards[prev] == cards[index]) {
                                matched[prev] = true
                                matched[index] = true
                                if (matched.all { it }) {
                                    won = true
                                    onWin()
                                }
                            } else {
                                revealed[prev] = false
                                revealed[index] = false
                            }
                            firstSelected = -1
                        }
                    },
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(if (isOpen) label else "❓", style = MaterialTheme.typography.titleLarge)
                }
            }
        }
    }
}

// ---------------- Sliding picture puzzle ----------------

private val PUZZLE_SOLVED = listOf("🐶", "🐱", "🐰", "🐮", "🐟", "🦆", "🐑", "🐦", "")

private fun shuffledPuzzle(): List<String> {
    val tiles = PUZZLE_SOLVED.toMutableList()
    var blank = tiles.indexOf("")
    repeat(120) {
        val r = blank / 3
        val c = blank % 3
        val neighbours = listOfNotNull(
            if (r > 0) blank - 3 else null,
            if (r < 2) blank + 3 else null,
            if (c > 0) blank - 1 else null,
            if (c < 2) blank + 1 else null
        )
        val next = neighbours.random()
        tiles[blank] = tiles[next]
        tiles[next] = ""
        blank = next
    }
    return if (tiles == PUZZLE_SOLVED) shuffledPuzzle() else tiles
}

@Composable
private fun SlidingPuzzleGame(onWin: () -> Unit) {
    var tiles by remember { mutableStateOf(shuffledPuzzle()) }
    var moves by remember { mutableIntStateOf(0) }
    var won by remember { mutableStateOf(false) }

    fun tap(index: Int) {
        if (won) return
        val blank = tiles.indexOf("")
        val adjacent = abs(index / 3 - blank / 3) + abs(index % 3 - blank % 3) == 1
        if (!adjacent) return
        val next = tiles.toMutableList()
        next[blank] = next[index]
        next[index] = ""
        tiles = next
        moves++
        if (next == PUZZLE_SOLVED) {
            won = true
            onWin()
        }
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Hayvanları doğru sıraya diz. Boşluğa komşu bir kareye dokun.", style = MaterialTheme.typography.bodyLarge)
        Text(if (won) "Harika! Yapbozu tamamladın! 🎉" else "Hamle: $moves", style = MaterialTheme.typography.titleMedium)
        for (row in 0..2) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                for (col in 0..2) {
                    val index = row * 3 + col
                    val piece = tiles[index]
                    Card(
                        modifier = Modifier
                            .size(96.dp)
                            .adaptiveClickable { tap(index) },
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(piece, style = MaterialTheme.typography.displaySmall)
                        }
                    }
                }
            }
        }
        Button(onClick = {
            tiles = shuffledPuzzle()
            moves = 0
            won = false
        }) {
            Text("Yeni Yapboz")
        }
    }
}

// ---------------- General review (Genel Tekrar) ----------------

@HiltViewModel
class ReviewViewModel @Inject constructor(
    private val profileRepository: ProfileRepository,
    private val curriculumRepository: CurriculumRepository,
    private val reviewStore: ReviewStore,
    val soundPlayer: SoundPlayer
) : ViewModel() {

    data class ReviewState(
        val loading: Boolean = true,
        val questions: List<Question> = emptyList(),
        val index: Int = 0,
        val score: Int = 0,
        val selected: Int? = null,
        val finished: Boolean = false
    )

    private val _state = MutableStateFlow(ReviewState())
    val state: StateFlow<ReviewState> = _state
    private var profileId: Long = 1L

    init {
        viewModelScope.launch { load() }
    }

    private suspend fun load() {
        profileId = profileRepository.activeProfileId.first().takeIf { it > 0 } ?: 1L
        val grade = profileRepository.getProfile(profileId)?.grade ?: 1
        val all = curriculumRepository.getAllQuestionsForGrade(grade)
        val wrong = reviewStore.wrongIds(profileId)
        val wrongQuestions = all.filter { it.id in wrong }.shuffled()
        val others = all.filter { it.id !in wrong }.shuffled()
        val list = (wrongQuestions + others).take(10)
        _state.value = ReviewState(loading = false, questions = list)
    }

    fun answer(index: Int) {
        val current = _state.value
        if (current.selected != null || current.finished) return
        val question = current.questions.getOrNull(current.index) ?: return
        val correct = index == question.correctIndex
        soundPlayer.play(if (correct) "correct" else "wrong")
        viewModelScope.launch { reviewStore.recordAnswer(profileId, question.id, correct) }
        _state.value = current.copy(
            selected = index,
            score = if (correct) current.score + 1 else current.score
        )
    }

    fun next() {
        val current = _state.value
        if (current.index + 1 >= current.questions.size) {
            soundPlayer.play("done")
            _state.value = current.copy(finished = true)
            if (current.score > 0) {
                viewModelScope.launch { profileRepository.addStars(profileId, current.score) }
            }
        } else {
            _state.value = current.copy(index = current.index + 1, selected = null)
        }
    }
}

@Composable
private fun ReviewGame(viewModel: ReviewViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsState()

    when {
        state.loading -> Text("Tekrar soruları hazırlanıyor...", style = MaterialTheme.typography.bodyLarge)
        state.questions.isEmpty() -> Text("Şimdilik tekrar edilecek soru yok. Harika!", style = MaterialTheme.typography.bodyLarge)
        state.finished -> Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Tekrar bitti! ${state.score} / ${state.questions.size} doğru ⭐", style = MaterialTheme.typography.headlineSmall)
            Text("Yanlış yaptığın sorular, doğru bilene kadar tekrar gelecek.", style = MaterialTheme.typography.bodyLarge)
        }
        else -> {
            val question = state.questions[state.index]
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Soru ${state.index + 1} / ${state.questions.size}", style = MaterialTheme.typography.bodyLarge)
                ReviewImage(question.imageKey)
                Text(question.questionText, style = MaterialTheme.typography.titleLarge)
                question.options.forEachIndexed { i, option ->
                    Button(
                        onClick = { viewModel.answer(i) },
                        enabled = state.selected == null,
                        modifier = Modifier.fillMaxWidth().height(56.dp)
                    ) {
                        Text(option, style = MaterialTheme.typography.titleMedium)
                    }
                }
                state.selected?.let { chosen ->
                    Text(
                        if (chosen == question.correctIndex) "Harika! ${question.explanation}"
                        else "Olsun, birlikte öğrenelim. ${question.explanation}",
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Button(onClick = { viewModel.next() }) {
                        Text("Devam ▶")
                    }
                }
            }
        }
    }
}

@Composable
private fun ReviewImage(imageKey: String) {
    if (imageKey.isBlank()) return
    val context = LocalContext.current
    val bitmap = remember(imageKey) {
        runCatching {
            context.assets.open("images/$imageKey").use { BitmapFactory.decodeStream(it) }
        }.getOrNull()
    }
    bitmap?.let {
        Image(
            bitmap = it.asImageBitmap(),
            contentDescription = null,
            modifier = Modifier.size(120.dp)
        )
    }
}
