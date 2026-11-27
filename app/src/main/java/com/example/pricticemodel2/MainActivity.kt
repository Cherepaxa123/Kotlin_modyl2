package com.example.pricticemodel2

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Scaffold(Modifier.fillMaxSize()) { padding ->
                    // Для проверки на устройстве показан экран заданий 8 и 10;
                    // остальные задания смотрятся через @Preview.
                    Column(
                        Modifier
                            .padding(padding)
                            .verticalScroll(rememberScrollState())
                    ) {
                        Hello("Артём")
                        ButtonExample(onClick = {})
                        TextExamples()
                        CartScreen()
                    }
                }
            }
        }
    }
}

// ======================= Задание 1 =======================
@Composable
fun Hello(name: String?, modifier: Modifier = Modifier) {
    Text(
        name?.let { "Привет, $it!" } ?: "Имя не задано",
        modifier = modifier
    )
}

@Preview(name = "Имя Роман", showBackground = true)
@Composable
fun HelloNamePreview() {
    Hello(name = "Роман", modifier = Modifier.padding(16.dp))
}

@Preview(name = "Имя null", showBackground = true)
@Composable
fun HelloNullPreview() {
    Hello(name = null, modifier = Modifier.padding(16.dp))
}

// ======================= Задание 2 =======================
@Preview(
    name = "portrait", showSystemUi = true,
    device = Devices.PHONE, apiLevel = 37
)
@Preview(
    name = "landscape", showSystemUi = true,
    device = "spec:width=410dp,height=890dp,orientation=landscape",
    apiLevel = 37
)
@Preview(
    name = "round", showSystemUi = true,
    showBackground = true, backgroundColor = 0xFFFFFF00,
    device = "spec:width=200dp,height=200dp,isRound=true",
    apiLevel = 37
)
@Composable
fun ScreenPreviews() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Hello(name = "Роман")
    }
}

// ======================= Задание 3 =======================
// Один строковый ресурс (strings.xml -> compose_description), три варианта отображения
@Composable
fun TextExamples(modifier: Modifier = Modifier) {
    val green = Color(0xFF7CFC4F)
    Column(modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(24.dp)) {
        // 1. Курсив, зелёный цвет, выравнивание по центру
        Text(
            text = COMPOSE_TEXT,
            modifier = Modifier.fillMaxWidth(),
            color = green,
            fontSize = 24.sp,
            fontStyle = FontStyle.Italic,
            textAlign = TextAlign.Center,
            lineHeight = 34.sp
        )
        // 2. Одна строка, многоточие при переполнении
        Text(
            text = COMPOSE_TEXT,
            modifier = Modifier.fillMaxWidth(),
            fontSize = 22.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        // 3. Подчёркивание, фон, крупный шрифт
        Text(
            text = COMPOSE_TEXT,
            modifier = Modifier
                .fillMaxWidth()
                .background(green),
            color = Color.Black,
            fontSize = 36.sp,
            textDecoration = TextDecoration.Underline,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(name = "Три варианта текста", showBackground = true)
@Composable
fun TextExamplesPreview() {
    TextExamples()
}

// ======================= Задание 4 =======================
@Composable
fun ButtonExample(onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(2.dp, Color.Gray),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 4.dp
        ),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.LightGray,
            contentColor = Color.Black
        )
    ) { Text("Кнопка") }
}

@Preview(name = "Кнопка", showBackground = true)
@Composable
fun ButtonExamplePreview() {
    ButtonExample(onClick = {}, modifier = Modifier.padding(16.dp))
}

// ======================= Задание 5 =======================
@Composable
fun InitialsBadge(modifier: Modifier = Modifier) {
    Box(
        modifier
            .fillMaxWidth()
            .height(100.dp)
            .background(Color.Gray)
            .padding(vertical = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            Modifier
                .fillMaxHeight()
                .aspectRatio(1f)
                .background(Color(0xFF415F91), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text("РВ", fontSize = 24.sp, color = Color.White)
        }
    }
}

@Preview(name = "Инициалы", showBackground = true)
@Composable
fun InitialsBadgePreview() {
    InitialsBadge()
}

// ======================= Задание 6 =======================
// Круг в правом верхнем углу чёрного контейнера 240 x 120 dp
@Composable
fun CircleInCorner() {
    Box(
        Modifier
            .size(width = 240.dp, height = 120.dp)
            .background(Color.Black)
    ) {
        Image(
            painter = rememberVectorPainter(CircleVector),
            contentDescription = "Круг",
            modifier = Modifier.align(Alignment.TopEnd)
        )
    }
}

// Изображение растянуто по синему контейнеру и окрашено в фиолетовый
@Composable
fun StretchedTintedCircle() {
    Box(
        Modifier
            .size(width = 240.dp, height = 120.dp)
            .background(Color.Blue)
    ) {
        Image(
            painter = rememberVectorPainter(CircleVector),
            contentDescription = "Растянутый круг",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds,
            colorFilter = ColorFilter.tint(Color(0xFF9C27B0))
        )
    }
}

@Preview(name = "Круг и растянутое изображение", showBackground = true)
@Composable
fun CirclesPreview() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        CircleInCorner()
        StretchedTintedCircle()
    }
}

// ======================= Задание 7 =======================
data class Contact(
    val name: String,
    val patronymic: String,
    val surname: String,
    val phone: String?,
    val address: String
)

val sampleContacts = listOf(
    Contact("Евгений", "Андреевич", "Лукашин", "+7 495 495 95 95", "г. Москва, 3-я улица Строителей, д. 25, кв. 12"),
    Contact("Василий", "Егорович", "Кузякин", null, "Ивановская область, дер. Крутово, д. 4"),
    Contact("Людмила", "Прокофьевна", "Калугина", "+7 495 788 78 78", "Москва, Большая Никитская, д. 43, кв. 290")
)

// Вариант 1: один контакт в Column
@Composable
fun ContactColumn(contact: Contact, modifier: Modifier = Modifier) {
    Column(modifier.padding(16.dp)) {
        Text("Имя: ${contact.name}", fontSize = 20.sp)
        Text("Отчество: ${contact.patronymic}", fontSize = 20.sp)
        Text("Фамилия: ${contact.surname}", fontSize = 20.sp)
        Text("Мобильный телефон: ${contact.phone ?: "---"}", fontSize = 20.sp)
        Text("Адрес: ${contact.address}", fontSize = 20.sp)
    }
}

// Вариант 2: список контактов в Column
@Composable
fun ContactsList(contacts: List<Contact>, modifier: Modifier = Modifier) {
    Column(modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        contacts.forEach { c ->
            Column(
                Modifier
                    .fillMaxWidth()
                    .background(Color.LightGray)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Имя: ${c.name}", fontSize = 20.sp)
                Text("Отчество: ${c.patronymic}", fontSize = 20.sp)
                Text("Фамилия: ${c.surname}", fontSize = 20.sp)
                Text("Мобильный телефон: ${c.phone ?: "---"}", fontSize = 20.sp, textAlign = TextAlign.Center)
                Text("Адрес: ${c.address}", fontSize = 20.sp, textAlign = TextAlign.Center)
            }
        }
    }
}

// Вариант 3: Row — контакт и изображение звезды справа
@Composable
fun ContactRow(contact: Contact, modifier: Modifier = Modifier) {
    Row(
        modifier
            .fillMaxWidth()
            .padding(16.dp)
            .background(Color.LightGray)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Имя: ${contact.name}", fontSize = 20.sp)
            Text("Отчество: ${contact.patronymic}", fontSize = 20.sp)
            Text("Фамилия: ${contact.surname}", fontSize = 20.sp)
            Text("Мобильный телефон: ${contact.phone ?: "---"}", fontSize = 20.sp, textAlign = TextAlign.Center)
            Text("Адрес: ${contact.address}", fontSize = 20.sp, textAlign = TextAlign.Center)
        }
        Image(
            painter = rememberVectorPainter(StarVector),
            contentDescription = "Избранный контакт",
            modifier = Modifier.size(32.dp)
        )
    }
}

@Preview(name = "Column · контакт", showBackground = true)
@Composable
fun ContactColumnPreview() {
    ContactColumn(sampleContacts[0])
}

@Preview(name = "Column · список", showBackground = true)
@Composable
fun ContactsListPreview() {
    ContactsList(sampleContacts)
}

@Preview(name = "Row · контакт и изображение", showBackground = true)
@Composable
fun ContactRowPreview() {
    ContactRow(sampleContacts[0])
}

// ======================= Задание 8 =======================
const val DAILY_NORM_ML = 1500
const val GLASS_ML = 250

@Composable
fun WaterTracker(
    modifier: Modifier = Modifier,
    initialWater: Int = 0,
    initialDays: Int = 0
) {
    var waterCount by rememberSaveable { mutableIntStateOf(initialWater) }
    var days by rememberSaveable { mutableIntStateOf(initialDays) }

    Column(
        modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Трекер воды",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF415F91)
        )
        Text(
            "$waterCount мл",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF5B5E6A)
        )
        Button(onClick = { waterCount += GLASS_ML }) {
            Text("+250 мл", fontWeight = FontWeight.Bold)
        }
        // Завершение дня
        OutlinedButton(onClick = {
            days = if (waterCount >= DAILY_NORM_ML) days + 1 else 0
            waterCount = 0
        }) {
            Text("Завершить день")
        }
        Text("Дней подряд с нормой от $DAILY_NORM_ML мл: $days")
    }
}

@Preview(name = "Начало дня", showBackground = true)
@Composable
fun WaterStartPreview() {
    WaterTracker()
}

@Preview(name = "Норма достигнута", showBackground = true)
@Composable
fun WaterGoalPreview() {
    WaterTracker(initialWater = 1500, initialDays = 2)
}

// ======================= Задание 10 =======================
const val FREE_DELIVERY_THRESHOLD = 500
const val NEW_PRODUCT_PRICE = 100

// Цены товаров. Сумма и количество вычисляются по текущему списку,
// отдельных накопительных переменных (totalSum, productSize) больше нет.
data class Cart(val prices: List<Int> = emptyList()) {
    val productSize: Int get() = prices.size
    val totalSum: Int get() = prices.sumOf { it }

    fun add(price: Int): Cart = Cart(prices + price)          // новый список
    fun removeLast(): Cart = Cart(prices.dropLast(1))         // удаляем последний
}

val CartSaver: Saver<Cart, Any> = listSaver(
    save = { it.prices },
    restore = { Cart(it) }
)

@Composable
fun CartScreen(modifier: Modifier = Modifier, initial: Cart = Cart(listOf(100, 150, 56))) {
    val context = LocalContext.current
    var cart by rememberSaveable(stateSaver = CartSaver) { mutableStateOf(initial) }

    Column(modifier.padding(24.dp)) {
        Text("Корзина магазина", style = MaterialTheme.typography.headlineLarge)
        Spacer(Modifier.height(16.dp))

        if (cart.prices.isEmpty()) {
            Text("Корзина пуста", style = MaterialTheme.typography.titleMedium)
        } else {
            cart.prices.forEachIndexed { index, price ->
                Text("Товар #${index + 1} — $price рублей", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))
            }
        }

        HorizontalDivider(Modifier.padding(vertical = 12.dp))
        Text("Товаров: ${cart.productSize}", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        Text("Товаров на сумму: ${cart.totalSum} рублей", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(16.dp))

        Button(onClick = {
            val newCart = cart.add(NEW_PRODUCT_PRICE)
            cart = newCart
            // Toast — только в обработчике клика, после расчёта новой суммы
            if (newCart.totalSum > FREE_DELIVERY_THRESHOLD) {
                Toast.makeText(context, "Доставка бесплатная!", Toast.LENGTH_SHORT).show()
            }
        }) { Text("Добавить товар") }

        // Кнопка удаления видна только при непустом списке
        if (cart.prices.isNotEmpty()) {
            Spacer(Modifier.height(12.dp))
            OutlinedButton(onClick = { cart = cart.removeLast() }) {
                Text("Удалить товар")
            }
        }
    }
}

@Preview(name = "Начальная сумма 306 рублей", showBackground = true)
@Composable
fun CartPreview() {
    CartScreen()
}

@Preview(name = "Пустая корзина", showBackground = true)
@Composable
fun EmptyCartPreview() {
    CartScreen(initial = Cart())
}

// ======================= Ресурсы прямо в коде =======================
const val COMPOSE_TEXT =
    "Jetpack Compose — это современный набор инструментов для создания пользовательского интерфейса (UI) на Android, разработанный Google"

// аналог drawable/circle.xml, 48 x 48 dp
val CircleVector: ImageVector = ImageVector.Builder(
    defaultWidth = 48.dp, defaultHeight = 48.dp, viewportWidth = 48f, viewportHeight = 48f
).addPath(
    pathData = addPathNodes("M24,24m-22,0a22,22 0,1 1,44 0a22,22 0,1 1,-44 0"),
    fill = SolidColor(Color.White)
).build()

// звезда для задания 7
val StarVector: ImageVector = ImageVector.Builder(
    defaultWidth = 24.dp, defaultHeight = 24.dp, viewportWidth = 24f, viewportHeight = 24f
).addPath(
    pathData = addPathNodes("M12,2l3.09,6.26L22,9.27l-5,4.87 1.18,6.88L12,17.77l-6.18,3.25L7,14.14 2,9.27l6.91,-1.01L12,2z"),
    fill = SolidColor(Color(0xFFF5A033))
).build()
