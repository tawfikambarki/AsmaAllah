@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.asmaallah

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.compose.NavHost
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AsmaApp()
        }
    }
}

////////////////////////////////////////////////////////////
// 🎨 Theme إسلامي داخل MainActivity

private val IslamicColorScheme = lightColorScheme(
    primary = Color(0xFF1B5E20),      // أخضر داكن
    onPrimary = Color.White,
    secondary = Color(0xFF6D4C41),    // بني
    onSecondary = Color.White,
    tertiary = Color(0xFFFFC107),     // ذهبي
    onTertiary = Color.Black,
    background = Color(0xFFB5E77E),   // أخضر فاتح جدًا
    surface = Color.White
)

////////////////////////////////////////////////////////////

@Composable
fun AsmaApp() {
    MaterialTheme(colorScheme = IslamicColorScheme) {

        val navController = rememberNavController()

        NavHost(navController = navController, startDestination = "home") {

            composable("home") {
                HomeScreen { navController.navigate("names") }
            }

            composable("names") {
                NamesScreen(navController)
            }

            composable(
                "details/{name}",
                arguments = listOf(navArgument("name") { type = NavType.StringType })
            ) { backStackEntry ->
                val name = backStackEntry.arguments?.getString("name") ?: ""
                DetailsScreen(name) { navController.popBackStack() }
            }
        }
    }
}

////////////////////////////////////////////////////////////

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onNext: () -> Unit) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("الرئيسية", color = MaterialTheme.colorScheme.onPrimary) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                actions = { ShareAppButton() }
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            Button(
                onClick = onNext,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.onSecondary
                )
            ) {
                Text("اقرأ أسماء الله الحسنى")
            }
        }
    }
}

////////////////////////////////////////////////////////////

@Composable
fun ShareAppButton() {
    val context = LocalContext.current
    IconButton(onClick = {
        val intent = Intent(Intent.ACTION_SEND)
        intent.type = "text/plain"
        intent.putExtra(Intent.EXTRA_TEXT, "حمل تطبيق أسماء الله الحسنى الآن ❤️")
        context.startActivity(Intent.createChooser(intent, "مشاركة عبر"))
    }) {
        Icon(Icons.Default.Share, contentDescription = "Share")
    }
}

////////////////////////////////////////////////////////////

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NamesScreen(navController: NavHostController) {

    var searchText by remember { mutableStateOf("") }

    // 🔹 قائمة 99 اسم + تفسير
    val namesList = listOf(
        "الله" to "الاسم الأعظم الدال على الذات الإلهية الجامعة لجميع الصفات.",
        "الرحمن" to "الواسع الرحمة الذي شملت رحمته كل الخلق.",
        "الرحيم" to "الذي يرحم عباده المؤمنين رحمة خاصة.",
        "الملك" to "المالك لكل شيء والمتصرف فيه.",
        "القدوس" to "المنزه عن كل نقص وعيب.",
        "السلام" to "السالم من العيوب والنقائص.",
        "المؤمن" to "الذي يؤمّن عباده من الخوف.",
        "المهيمن" to "الرقيب الحافظ لكل شيء.",
        "العزيز" to "الغالب الذي لا يُقهر.",
        "الجبار" to "الذي يجبر كسر عباده ويقهر الظالمين.",
        "المتكبر" to "المتعالي عن صفات الخلق.",
        "الخالق" to "الذي أوجد الخلق من العدم.",
        "البارئ" to "الذي خلق الخلق بقدرته.",
        "المصور" to "الذي أعطى كل مخلوق صورته.",
        "الغفار" to "كثير المغفرة لعباده.",
        "القهار" to "الغالب فوق عباده.",
        "الوهاب" to "كثير العطاء بلا مقابل.",
        "الرزاق" to "الذي يرزق جميع الخلق.",
        "الفتاح" to "الذي يفتح أبواب الرحمة والنصر.",
        "العليم" to "الذي يعلم كل شيء.",
        "القابض" to "الذي يضيق الرزق لمن يشاء.",
        "الباسط" to "الذي يوسع الرزق لمن يشاء.",
        "الخافض" to "الذي يخفض من يشاء.",
        "الرافع" to "الذي يرفع من يشاء.",
        "المعز" to "الذي يمنح العزة لمن يشاء.",
        "المذل" to "الذي يذل من يشاء.",
        "السميع" to "الذي يسمع كل الأصوات.",
        "البصير" to "الذي يرى كل شيء.",
        "الحكم" to "الذي يحكم بين عباده بالعدل.",
        "العدل" to "المنصف الذي لا يظلم أحدًا.",
        "اللطيف" to "الرفيق بعباده.",
        "الخبير" to "العالم ببواطن الأمور.",
        "الحليم" to "الذي لا يعجل بالعقوبة.",
        "العظيم" to "صاحب العظمة والكمال.",
        "الغفور" to "الذي يغفر الذنوب.",
        "الشكور" to "الذي يجزي على العمل القليل بالكثير.",
        "العلي" to "المرتفع فوق كل شيء.",
        "الكبير" to "العظيم الذي لا أعظم منه.",
        "الحفيظ" to "الحافظ لكل شيء.",
        "المقيت" to "الذي يعطي القوت.",
        "الحسيب" to "الكافي لعباده.",
        "الجليل" to "صاحب الجلال والعظمة.",
        "الكريم" to "كثير الخير والعطاء.",
        "الرقيب" to "المطلع على كل شيء.",
        "المجيب" to "الذي يستجيب الدعاء.",
        "الواسع" to "واسع الرحمة والعلم.",
        "الحكيم" to "الذي يضع الأمور في مواضعها.",
        "الودود" to "المحب لعباده الصالحين.",
        "المجيد" to "صاحب المجد الكامل.",
        "الباعث" to "الذي يبعث الخلق يوم القيامة.",
        "الشهيد" to "الحاضر الذي لا يغيب عنه شيء.",
        "الحق" to "الثابت الذي لا يتغير.",
        "الوكيل" to "الكفيل بأمور عباده.",
        "القوي" to "صاحب القوة الكاملة.",
        "المتين" to "الشديد الذي لا يُغلب.",
        "الولي" to "الناصر لعباده.",
        "الحميد" to "المستحق للحمد.",
        "المحصي" to "الذي أحصى كل شيء عددًا.",
        "المبدئ" to "الذي بدأ الخلق.",
        "المعيد" to "الذي يعيد الخلق بعد الموت.",
        "المحيي" to "الذي يحيي الخلق.",
        "المميت" to "الذي يميت الخلق.",
        "الحي" to "الذي له الحياة الكاملة.",
        "القيوم" to "القائم بنفسه المقيم لغيره.",
        "الواجد" to "الذي لا يعوزه شيء.",
        "الماجد" to "صاحب الشرف العظيم.",
        "الواحد" to "المنفرد بالوحدانية.",
        "الأحد" to "الذي لا شريك له.",
        "الصمد" to "المقصود في الحاجات.",
        "القادر" to "القادر على كل شيء.",
        "المقتدر" to "صاحب القدرة الكاملة.",
        "المقدم" to "الذي يقدم من يشاء.",
        "المؤخر" to "الذي يؤخر من يشاء.",
        "الأول" to "الذي ليس قبله شيء.",
        "الآخر" to "الذي ليس بعده شيء.",
        "الظاهر" to "العالي فوق كل شيء.",
        "الباطن" to "القريب العالم بالسرائر.",
        "الوالي" to "المالك المتصرف.",
        "المتعالي" to "المرتفع عن صفات الخلق.",
        "البر" to "كثير الإحسان.",
        "التواب" to "الذي يقبل التوبة.",
        "المنتقم" to "الذي يعاقب الظالمين.",
        "العفو" to "الذي يمحو الذنوب.",
        "الرؤوف" to "شديد الرحمة.",
        "مالك الملك" to "صاحب الملك كله.",
        "ذو الجلال والإكرام" to "صاحب العظمة والكرم.",
        "المقسط" to "العادل المنصف.",
        "الجامع" to "الذي يجمع الخلق.",
        "الغني" to "الذي لا يحتاج إلى أحد.",
        "المغني" to "الذي يغني من يشاء.",
        "المانع" to "الذي يمنع ما يشاء.",
        "الضار" to "الذي يقدر الضر بحكمته.",
        "النافع" to "الذي يقدر النفع بحكمته.",
        "النور" to "منوّر السماوات والأرض.",
        "الهادي" to "المرشد إلى الحق.",
        "البديع" to "خالق بلا مثال سابق.",
        "الباقي" to "الدائم الذي لا يفنى.",
        "الوارث" to "الباقي بعد فناء الخلق.",
        "الرشيد" to "المرشد إلى الصواب.",
        "الصبور" to "الذي لا يعجل بالعقوبة."
    )

    val filteredList = namesList.filter { it.first.contains(searchText) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("أسماء الله الحسنى", color = MaterialTheme.colorScheme.onPrimary) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                actions = { ShareAppButton() }
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("ابحث عن اسم...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(filteredList) { item ->
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.15f)
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { navController.navigate("details/${item.first}") }
                    ) {
                        Box(
                            modifier = Modifier.padding(20.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = item.first,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

////////////////////////////////////////////////////////////

@Composable
fun DetailsScreen(name: String, onBack: () -> Unit) {

    val meanings = mapOf(
        "الله" to "الاسم الأعظم الدال على الذات الإلهية الجامعة لجميع الصفات.",
        "الرحمن" to "الواسع الرحمة الذي شملت رحمته كل الخلق.",
        "الرحيم" to "الذي يرحم عباده المؤمنين رحمة خاصة.",
        "الملك" to "المالك لكل شيء والمتصرف فيه.",
        "القدوس" to "المنزه عن كل نقص وعيب.",
        "السلام" to "السالم من العيوب والنقائص.",
        "المؤمن" to "الذي يؤمّن عباده من الخوف.",
        "المهيمن" to "الرقيب الحافظ لكل شيء.",
        "العزيز" to "الغالب الذي لا يُقهر.",
        "الجبار" to "الذي يجبر كسر عباده ويقهر الظالمين.",
        "المتكبر" to "المتعالي عن صفات الخلق.",
        "الخالق" to "الذي أوجد الخلق من العدم.",
        "البارئ" to "الذي خلق الخلق بقدرته.",
        "المصور" to "الذي أعطى كل مخلوق صورته.",
        "الغفار" to "كثير المغفرة لعباده.",
        "القهار" to "الغالب فوق عباده.",
        "الوهاب" to "كثير العطاء بلا مقابل.",
        "الرزاق" to "الذي يرزق جميع الخلق.",
        "الفتاح" to "الذي يفتح أبواب الرحمة والنصر.",
        "العليم" to "الذي يعلم كل شيء.",
        "القابض" to "الذي يضيق الرزق لمن يشاء.",
        "الباسط" to "الذي يوسع الرزق لمن يشاء.",
        "الخافض" to "الذي يخفض من يشاء.",
        "الرافع" to "الذي يرفع من يشاء.",
        "المعز" to "الذي يمنح العزة لمن يشاء.",
        "المذل" to "الذي يذل من يشاء.",
        "السميع" to "الذي يسمع كل الأصوات.",
        "البصير" to "الذي يرى كل شيء.",
        "الحكم" to "الذي يحكم بين عباده بالعدل.",
        "العدل" to "المنصف الذي لا يظلم أحدًا.",
        "اللطيف" to "الرفيق بعباده.",
        "الخبير" to "العالم ببواطن الأمور.",
        "الحليم" to "الذي لا يعجل بالعقوبة.",
        "العظيم" to "صاحب العظمة والكمال.",
        "الغفور" to "الذي يغفر الذنوب.",
        "الشكور" to "الذي يجزي على العمل القليل بالكثير.",
        "العلي" to "المرتفع فوق كل شيء.",
        "الكبير" to "العظيم الذي لا أعظم منه.",
        "الحفيظ" to "الحافظ لكل شيء.",
        "المقيت" to "الذي يعطي القوت.",
        "الحسيب" to "الكافي لعباده.",
        "الجليل" to "صاحب الجلال والعظمة.",
        "الكريم" to "كثير الخير والعطاء.",
        "الرقيب" to "المطلع على كل شيء.",
        "المجيب" to "الذي يستجيب الدعاء.",
        "الواسع" to "واسع الرحمة والعلم.",
        "الحكيم" to "الذي يضع الأمور في مواضعها.",
        "الودود" to "المحب لعباده الصالحين.",
        "المجيد" to "صاحب المجد الكامل.",
        "الباعث" to "الذي يبعث الخلق يوم القيامة.",
        "الشهيد" to "الحاضر الذي لا يغيب عنه شيء.",
        "الحق" to "الثابت الذي لا يتغير.",
        "الوكيل" to "الكفيل بأمور عباده.",
        "القوي" to "صاحب القوة الكاملة.",
        "المتين" to "الشديد الذي لا يُغلب.",
        "الولي" to "الناصر لعباده.",
        "الحميد" to "المستحق للحمد.",
        "المحصي" to "الذي أحصى كل شيء عددًا.",
        "المبدئ" to "الذي بدأ الخلق.",
        "المعيد" to "الذي يعيد الخلق بعد الموت.",
        "المحيي" to "الذي يحيي الخلق.",
        "المميت" to "الذي يميت الخلق.",
        "الحي" to "الذي له الحياة الكاملة.",
        "القيوم" to "القائم بنفسه المقيم لغيره.",
        "الواجد" to "الذي لا يعوزه شيء.",
        "الماجد" to "صاحب الشرف العظيم.",
        "الواحد" to "المنفرد بالوحدانية.",
        "الأحد" to "الذي لا شريك له.",
        "الصمد" to "المقصود في الحاجات.",
        "القادر" to "القادر على كل شيء.",
        "المقتدر" to "صاحب القدرة الكاملة.",
        "المقدم" to "الذي يقدم من يشاء.",
        "المؤخر" to "الذي يؤخر من يشاء.",
        "الأول" to "الذي ليس قبله شيء.",
        "الآخر" to "الذي ليس بعده شيء.",
        "الظاهر" to "العالي فوق كل شيء.",
        "الباطن" to "القريب العالم بالسرائر.",
        "الوالي" to "المالك المتصرف.",
        "المتعالي" to "المرتفع عن صفات الخلق.",
        "البر" to "كثير الإحسان.",
        "التواب" to "الذي يقبل التوبة.",
        "المنتقم" to "الذي يعاقب الظالمين.",
        "العفو" to "الذي يمحو الذنوب.",
        "الرؤوف" to "شديد الرحمة.",
        "مالك الملك" to "صاحب الملك كله.",
        "ذو الجلال والإكرام" to "صاحب العظمة والكرم.",
        "المقسط" to "العادل المنصف.",
        "الجامع" to "الذي يجمع الخلق.",
        "الغني" to "الذي لا يحتاج إلى أحد.",
        "المغني" to "الذي يغني من يشاء.",
        "المانع" to "الذي يمنع ما يشاء.",
        "الضار" to "الذي يقدر الضر بحكمته.",
        "النافع" to "الذي يقدر النفع بحكمته.",
        "النور" to "منوّر السماوات والأرض.",
        "الهادي" to "المرشد إلى الحق.",
        "البديع" to "خالق بلا مثال سابق.",
        "الباقي" to "الدائم الذي لا يفنى.",
        "الوارث" to "الباقي بعد فناء الخلق.",
        "الرشيد" to "المرشد إلى الصواب.",
        "الصبور" to "الذي لا يعجل بالعقوبة."
    )


    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(name, color = MaterialTheme.colorScheme.onPrimary) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                actions = { ShareAppButton() }
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            Text(
                text = meanings[name] ?: "",
                fontSize = 20.sp
            )
        }
    }
}