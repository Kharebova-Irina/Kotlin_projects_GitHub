package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.rememberScrollableState
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout


import com.example.myapplication.R  // ← ЭТО ОБЯЗАТЕЛЬНО!



class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {

            MainApp()
        }
    }
}

@Composable
fun MainApp() {
    ClickableTile()
}

@Composable
fun ClickableTile() {
    var showText1 by remember { mutableStateOf(false) }
    var showText2 by remember { mutableStateOf(false) }
    var showText3 by remember { mutableStateOf(false) }
    val scrollState = rememberScrollState()
    Box(modifier = Modifier
        .fillMaxSize()
        .background(Color(red = 144, green = 180, blue = 144))
        .verticalScroll(scrollState)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Card(modifier = Modifier.fillMaxWidth().clickable { showText1 = !showText1 }) {
                Column(Modifier.padding(16.dp)) {
                    Text("Лиса")
                    Image(
                        bitmap = ImageBitmap.imageResource(id = R.drawable.fox),
                        contentDescription = "Лиса",
                        modifier = Modifier
                            .width(736.dp)
                            .height(736.dp)

                    )
                    if (showText1) Text(
                        "Лисица — представитель семейства псовых, в которое входят также волки, шакалы и домашние собаки.\n" +
                                "Длина тела — 60–90 см, хвоста — 40–60 см, \nвес самок — 5–8 кг, самцов — 6–10 кг.\n" +
                                "Окрас различен в разных местностях: \nпри продвижении на север лисы становятся более крупными и яркими, на юг — мелкими и более тускло окрашенными. \nНаиболее распространённый окрас — красная/огнёвка: ярко-рыжая спина, \nбелое (иногда чёрное) брюхо, тёмные лапы.\n" +
                                "Пушистый хвост выполняет не только роль руля при беге и прыжках, \nно и служит «одеялом» в холодную погоду, \nа также играет роль в визуальной коммуникации между особями.",
                    )
                }
            }
            Card(modifier = Modifier.fillMaxWidth().clickable { showText2 = !showText2 }) {
                Column(Modifier.padding(16.dp)) {
                    Text("Лев")
                    Image(
                        bitmap = ImageBitmap.imageResource(id = R.drawable.lion),
                        contentDescription = "Лев",
                        modifier = Modifier
                            .width(720.dp)
                            .height(720.dp)

                    )
                    if (showText2) Text(
                        "Самцы львов значительно крупнее самок." +
                                "Отличительная черта самцов — густая грива, которая может варьироваться по цвету от светло-русого до чёрного." +
                                "Шерсть у льва короткая и плотная, окрас варьируется от песочного до охристого и коричневого. У львят на шерсти часто встречаются пятна, которые исчезают с возрастом." +
                                "Рев льва можно услышать на расстоянии до 8 км." +
                                "Львы — одни из самых ленивых хищников, могут спать или просто отдыхать до 20 часов в сутки." +
                                "Львы получают большую часть необходимой им влаги из пищи, поэтому могут долго обходиться без воды.",
                    )
                }
            }
            Card(modifier = Modifier.fillMaxWidth().clickable{ showText3 = !showText3}){
                Column(Modifier.padding(30.dp)) {
                    Text(text = "Собака")
                    Image (
                        bitmap = ImageBitmap.imageResource(id = R.drawable.dog),
                        contentDescription = "Собака",
                        modifier = Modifier
                            .width(300.dp)
                            .height(300.dp)
                    )
                    Spacer(Modifier.padding(30.dp))
                    if (showText3)

                        Text("Обоняние собаки в 10 000 раз сильнее человеческого. В носу у собак около 300 млн обонятельных рецепторов, для сравнения у людей их всего 5–6 миллионов." +

                    "Собаки потеют только через нос (и подушечки лап): расположенные в носу железы выделяют влагу, которая при дыхании испаряется, охлаждая слизистые оболочки." +

                    "У каждой собаки уникальный отпечаток носа. Поэтому носы используют для идентификации животного." +

                    "Собаки видят мир в основном в оттенках синего и жёлтого, так как их цветовое восприятие отличается от человеческого.")
                }
            }
            Spacer(modifier = Modifier
                .padding(30.dp))
            TestApp()
        }
    }

}
@Composable
fun TestApp() {
    var showTest by remember { mutableStateOf(false) }
    var showResults by remember { mutableStateOf(false) }
    var score by remember { mutableStateOf(0) }

    if (!showTest) {
        // Главный экран с кнопкой
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Тест по общим знаниям",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            Button(
                onClick = { showTest = true },
                modifier = Modifier.width(200.dp)
            ) {
                Text("Начать тест", fontSize = 18.sp)
            }
        }
    } else if (!showResults) {
        // Экран теста
        TestScreen(
            onTestCompleted = { result ->
                score = result
                showResults = true
            }
        )
    } else {
        // Экран результатов
        ResultsScreen(
            score = score,
            onRestartClick = {
                showTest = false
                showResults = false
                score = 0
            }
        )
    }
}

@Composable
fun TestScreen(onTestCompleted: (Int) -> Unit) {
    var questionIndex by remember { mutableStateOf(0) }
    var selectedAnswer by remember { mutableStateOf<Int?>(null) }
    var answers by remember { mutableStateOf(emptyList<Int>()) }

    val questions = listOf(
        Question("Где обитают лисы?", listOf("В хвойных и смешанных лесах", "В широколиственных лесах", "В Восточной Африке"), 0),
        Question("Является ли лев плотоядным животным", listOf("Да", "Нет"), 0),
        Question("Когда человек приручил собаку?", listOf("32 тыс. лет назад", "7 тыс. лет назад", "10 тыс. лет назад"), 0)
    )

    val currentQuestion = questions[questionIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Вопрос ${questionIndex + 1} из ${questions.size}",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = currentQuestion.text,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            currentQuestion.options.forEachIndexed { index, option ->
                val isSelected = selectedAnswer == index

                Button(
                    onClick = { selectedAnswer = index },
                    colors = if (isSelected)
                        ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                    else
                        ButtonDefaults.buttonColors(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(option, fontSize = 16.sp)
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                if (selectedAnswer != null) {
                    val newAnswers = answers + selectedAnswer!!
                    answers = newAnswers

                    if (questionIndex < questions.size - 1) {
                        questionIndex++
                        selectedAnswer = null
                    } else {
                        // Подсчёт баллов
                        val finalScore = newAnswers.zip(questions.map { it.correctAnswerIndex })
                            .count { it.first == it.second }
                        onTestCompleted(finalScore)
                    }
                }
            },
            enabled = selectedAnswer != null,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text(
                text = if (questionIndex < questions.size - 1) "Далее" else "Завершить",
                fontSize = 18.sp
            )
        }
    }
}

@Composable
fun ResultsScreen(score: Int, onRestartClick: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Ваш результат: $score из 3",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        when (score) {
            3 -> Text("Отлично! 👍", fontSize = 24.sp, color = Color.DarkGray)
            2 -> Text("Хорошо! 🙂", fontSize = 24.sp, color = Color.DarkGray)
            else -> Text("Попробуйте ещё раз 😊", fontSize = 24.sp, color = Color.Red)
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onRestartClick,
            modifier = Modifier.width(200.dp)
        ) {
            Text("Пройти снова", fontSize = 18.sp)
        }
    }
}

data class Question(
    val text: String,
    val options: List<String>,
    val correctAnswerIndex: Int
)



