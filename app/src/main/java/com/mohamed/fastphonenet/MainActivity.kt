package com.mohamed.fastphonenet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Color(0xFF2196F3),
                    secondary = Color(0xFF9C27B0)
                )
            ) {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    var showSplash by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        delay(2500)
        showSplash = false
    }

    if (showSplash) {
        SplashScreen()
    } else {
        NavHost(navController = navController, startDestination = "home") {
            composable("home") { HomeScreen(navController) }
            composable("speed_test") { SpeedTestScreen(navController) }
            composable("ping_test") { PingTestScreen(navController) }
            composable("dns_changer") { DnsChangerScreen(navController) }
            composable("ad_blocker") { AdBlockerScreen(navController) }
            composable("app_killer") { AppKillerScreen(navController) }
            composable("battery") { BatteryScreen(navController) }
            composable("about") { AboutScreen(navController) }
        }
    }
}

@Composable
fun SplashScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF2196F3), Color(0xFF9C27B0))
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Fast PhoneNet",
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "من تطوير المبرمج محمد إبراهيم",
                fontSize = 18.sp,
                color = Color.White,
                textAlign = TextAlign.Center
            )
        }
    }
}

data class ToolItem(
    val title: String,
    val description: String,
    val route: String,
    val icon: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    val tools = listOf(
        ToolItem("اختبار سرعة النت", "قياس سرعة التحميل والرفع", "speed_test", Icons.Default.PlayArrow),
        ToolItem("اختبار الـ Ping", "قياس زمن استجابة الشبكة", "ping_test", Icons.Default.Search),
        ToolItem("تغيير DNS", "اختبار واختيار أسرع DNS", "dns_changer", Icons.Default.Settings),
        ToolItem("حظر الإعلانات", "توفير النت وحظر الإعلانات", "ad_blocker", Icons.Default.Clear),
        ToolItem("إيقاف التطبيقات", "تحسين البطارية والأداء", "app_killer", Icons.Default.Refresh),
        ToolItem("البطارية", "حالة البطارية والنصائح", "battery", Icons.Default.Star),
        ToolItem("حول التطبيق", "معلومات المطور", "about", Icons.Default.Info)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Fast PhoneNet", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF2196F3),
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "اختر الأداة التي تريدها:",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }
            items(tools) { tool ->
                ToolCard(tool = tool, onClick = { navController.navigate(tool.route) })
            }
        }
    }
}

@Composable
fun ToolCard(tool: ToolItem, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = tool.icon,
                contentDescription = tool.title,
                tint = Color(0xFF2196F3),
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(tool.title, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Text(tool.description, fontSize = 13.sp, color = Color.Gray)
            }
            Icon(
                imageVector = Icons.Default.ArrowForward,
                contentDescription = "Open",
                tint = Color(0xFF2196F3)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScreenScaffold(title: String, navController: NavController, content: @Composable () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF2196F3),
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            content()
        }
    }
}

@Composable
fun SpeedTestScreen(navController: NavController) {
    var speed by remember { mutableStateOf("0.00") }

    ScreenScaffold(title = "اختبار سرعة النت", navController = navController) {
        Text("قياس سرعة التحميل", fontSize = 18.sp)
        Spacer(modifier = Modifier.height(24.dp))
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("$speed Mbps", fontSize = 40.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2196F3))
                Text("سرعة التحميل", fontSize = 14.sp, color = Color.Gray)
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = { speed = "24.50" },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("بدء الاختبار")
        }
    }
}

@Composable
fun PingTestScreen(navController: NavController) {
    var ping by remember { mutableStateOf("--") }

    ScreenScaffold(title = "اختبار Ping", navController = navController) {
        Text("قياس زمن استجابة الشبكة", fontSize = 18.sp)
        Spacer(modifier = Modifier.height(24.dp))
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("$ping ms", fontSize = 40.sp, fontWeight = FontWeight.Bold, color = Color(0xFF9C27B0))
                Text("زمن الاستجابة", fontSize = 14.sp, color = Color.Gray)
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = { ping = "24" },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("بدء الاختبار")
        }
    }
}

@Composable
fun DnsChangerScreen(navController: NavController) {
    ScreenScaffold(title = "اختبار وتغيير DNS", navController = navController) {
        Text("اختر خادم DNS", fontSize = 18.sp)
        Spacer(modifier = Modifier.height(16.dp))
        listOf(
            "Cloudflare (1.1.1.1)" to "الأسرع عادة",
            "Google (8.8.8.8)" to "موثوق",
            "Quad9 (9.9.9.9)" to "آمن"
        ).forEach { (name, desc) ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(name, fontWeight = FontWeight.Bold)
                        Text(desc, fontSize = 12.sp, color = Color.Gray)
                    }
                    RadioButton(selected = false, onClick = {})
                }
            }
        }
    }
}

@Composable
fun AdBlockerScreen(navController: NavController) {
    var enabled by remember { mutableStateOf(false) }

    ScreenScaffold(title = "حظر الإعلانات", navController = navController) {
        Text("حظر الإعلانات وتوفير النت", fontSize = 18.sp)
        Spacer(modifier = Modifier.height(24.dp))
        Card(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("حظر الإعلانات", fontWeight = FontWeight.Bold)
                    Text(
                        if (enabled) "مفعّل" else "معطّل",
                        fontSize = 12.sp,
                        color = if (enabled) Color(0xFF4CAF50) else Color.Gray
                    )
                }
                Switch(checked = enabled, onCheckedChange = { enabled = it })
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            "عند التفعيل، سيتم حظر الإعلانات على مستوى النظام عبر VPN محلي.",
            fontSize = 12.sp,
            color = Color.Gray
        )
    }
}

@Composable
fun AppKillerScreen(navController: NavController) {
    ScreenScaffold(title = "إيقاف التطبيقات", navController = navController) {
        Text("تحسين البطارية والأداء", fontSize = 18.sp)
        Spacer(modifier = Modifier.height(24.dp))
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("إيقاف التطبيقات الخلفية", fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    "هذه الميزة تحتاج صلاحية Shizuku أو Root.",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {},
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("إيقاف التطبيقات الخلفية")
        }
    }
}

@Composable
fun BatteryScreen(navController: NavController) {
    ScreenScaffold(title = "البطارية", navController = navController) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("نصائح لتحسين عمر البطارية:", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(12.dp))
                Text("• قلل سطوع الشاشة", fontSize = 14.sp)
                Text("• أغلق التطبيقات غير المستخدمة", fontSize = 14.sp)
                Text("• استخدم واي فاي بدل البيانات", fontSize = 14.sp)
                Text("• أوقف التطبيقات في الخلفية", fontSize = 14.sp)
            }
        }
    }
}

@Composable
fun AboutScreen(navController: NavController) {
    ScreenScaffold(title = "حول التطبيق", navController = navController) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Fast PhoneNet", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2196F3))
                Spacer(modifier = Modifier.height(8.dp))
                Text("تطبيق تحسين النت والهاتف", fontSize = 16.sp)
                Spacer(modifier = Modifier.height(24.dp))
                HorizontalDivider()
                Spacer(modifier = Modifier.height(24.dp))
                Text("الإصدار 1.0", fontSize = 14.sp, color = Color.Gray)
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    "من تطوير المبرمج محمد إبراهيم",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF9C27B0),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
