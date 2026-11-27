package com.mohamed.fastphonenet

import android.content.Intent
import android.net.VpnService
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.util.concurrent.TimeUnit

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
            .background(Brush.verticalGradient(colors = listOf(Color(0xFF2196F3), Color(0xFF9C27B0)))),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Fast PhoneNet", fontSize = 34.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                "من تطوير المبرمج محمد إبراهيم",
                fontSize = 18.sp,
                color = Color.White,
                textAlign = TextAlign.Center
            )
        }
    }
}

data class ToolItem(val title: String, val description: String, val route: String, val icon: ImageVector)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    val tools = listOf(
        ToolItem("اختبار سرعة النت", "قياس سرعة التحميل والرفع", "speed_test", Icons.Default.PlayArrow),
        ToolItem("اختبار الـ Ping", "قياس زمن استجابة الشبكة", "ping_test", Icons.Default.Search),
        ToolItem("فحص وتفعيل DNS", "اختبار واختيار أسرع DNS", "dns_changer", Icons.Default.Settings),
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
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text("اختر الأداة التي تريدها:", fontSize = 16.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(bottom = 8.dp))
            }
            items(tools) { tool ->
                ToolCard(tool = tool, onClick = { navController.navigate(tool.route) })
            }
        }
    }
}

@Composable
fun ToolCard(tool: ToolItem, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)) {
        Row(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(tool.icon, contentDescription = tool.title, tint = Color(0xFF2196F3), modifier = Modifier.size(40.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(tool.title, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Text(tool.description, fontSize = 13.sp, color = Color.Gray)
            }
            Icon(Icons.Default.ArrowForward, contentDescription = "Open", tint = Color(0xFF2196F3))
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
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF2196F3), titleContentColor = Color.White)
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) { content() }
    }
}

@Composable
fun SpeedTestScreen(navController: NavController) {
    var speed by remember { mutableStateOf("0.00") }
    var isTesting by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    ScreenScaffold("اختبار سرعة النت", navController) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("$speed Mbps", fontSize = 40.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2196F3))
                Text("سرعة التحميل", fontSize = 14.sp, color = Color.Gray)
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = {
                if (isTesting) return@Button
                isTesting = true
                speed = "جاري القياس..."
                scope.launch(Dispatchers.IO) {
                    val result = measureDownloadSpeed()
                    withContext(Dispatchers.Main) {
                        speed = String.format("%.2f", result)
                        isTesting = false
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !isTesting
        ) { Text(if (isTesting) "جاري الاختبار..." else "بدء الاختبار") }
    }
}

suspend fun measureDownloadSpeed(): Double {
    return try {
        val client = OkHttpClient.Builder().connectTimeout(15, TimeUnit.SECONDS).readTimeout(15, TimeUnit.SECONDS).build()
        val request = Request.Builder().url("https://speed.cloudflare.com/__down?bytes=5000000").build()
        val startTime = System.nanoTime()
        val response = client.newCall(request).execute()
        val body = response.body ?: return 0.0
        val bytes = body.bytes()
        val endTime = System.nanoTime()
        val durationSeconds = (endTime - startTime) / 1_000_000_000.0
        if (durationSeconds <= 0) return 0.0
        (bytes.size * 8) / durationSeconds / 1_000_000.0
    } catch (e: Exception) { 0.0 }
}

@Composable
fun PingTestScreen(navController: NavController) {
    var ping by remember { mutableStateOf("--") }
    var isTesting by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    ScreenScaffold("اختبار Ping", navController) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("$ping ms", fontSize = 40.sp, fontWeight = FontWeight.Bold, color = Color(0xFF9C27B0))
                Text("زمن الاستجابة", fontSize = 14.sp, color = Color.Gray)
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = {
                if (isTesting) return@Button
                isTesting = true
                ping = "جاري القياس..."
                scope.launch(Dispatchers.IO) {
                    val result = measurePing()
                    withContext(Dispatchers.Main) {
                        ping = if (result > 0) result.toString() else "فشل"
                        isTesting = false
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !isTesting
        ) { Text(if (isTesting) "جاري الاختبار..." else "بدء اختبار Ping") }
    }
}

suspend fun measurePing(): Long {
    return withContext(Dispatchers.IO) {
        try {
            val start = System.currentTimeMillis()
            val socket = java.net.Socket()
            socket.connect(java.net.InetSocketAddress("8.8.8.8", 443), 3000)
            val elapsed = System.currentTimeMillis() - start
            socket.close()
            elapsed
        } catch (e: Exception) { -1L }
    }
}

data class DnsResult(val name: String, val ip: String, val time: Long)

suspend fun testDnsResponse(ip: String): Long {
    return withContext(Dispatchers.IO) {
        try {
            val start = System.currentTimeMillis()
            val socket = java.net.Socket()
            socket.connect(java.net.InetSocketAddress(ip, 53), 2000)
            val elapsed = System.currentTimeMillis() - start
            socket.close()
            elapsed
        } catch (e: Exception) { 9999L }
    }
}

@Composable
fun DnsChangerScreen(navController: NavController) {
    val context = LocalContext.current
    var results by remember { mutableStateOf<List<DnsResult>>(emptyList()) }
    var isTesting by remember { mutableStateOf(false) }
    var activeDns by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()

    val vpnPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == android.app.Activity.RESULT_OK) {
            Toast.makeText(context, "تم منح الإذن، اضغط تفعيل مرة أخرى", Toast.LENGTH_LONG).show()
        }
    }

    fun activateDns(primary: String, secondary: String) {
        val intent = VpnService.prepare(context)
        if (intent != null) {
            vpnPermissionLauncher.launch(intent)
            Toast.makeText(context, "وافق على إذن VPN ثم اضغط تفعيل مرة أخرى", Toast.LENGTH_LONG).show()
        } else {
            val serviceIntent = Intent(context, MyVpnService::class.java).apply {
                putExtra("DNS1", primary)
                putExtra("DNS2", secondary)
            }
            context.startService(serviceIntent)
            activeDns = primary
            Toast.makeText(context, "تم تفعيل DNS: $primary", Toast.LENGTH_SHORT).show()
        }
    }

    ScreenScaffold("فحص واختيار DNS", navController) {
        Button(
            onClick = {
                if (isTesting) return@Button
                isTesting = true
                results = emptyList()
                scope.launch(Dispatchers.IO) {
                    val dnsList = listOf(
                        DnsResult("Cloudflare", "1.1.1.1", 0),
                        DnsResult("Google", "8.8.8.8", 0),
                        DnsResult("Quad9", "9.9.9.9", 0),
                        DnsResult("OpenDNS", "208.67.222.222", 0),
                        DnsResult("AdGuard", "94.140.14.14", 0)
                    )
                    val tested = dnsList.map { it.copy(time = testDnsResponse(it.ip)) }.sortedBy { it.time }
                    withContext(Dispatchers.Main) {
                        results = tested
                        isTesting = false
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !isTesting
        ) { Text(if (isTesting) "جاري الفحص..." else "فحص جميع خوادم DNS") }

        Spacer(modifier = Modifier.height(16.dp))

        results.forEachIndexed { index, dns ->
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(if (index == 0) "⭐ ${dns.name}" else dns.name, fontWeight = FontWeight.Bold)
                        Text(dns.ip, fontSize = 12.sp, color = Color.Gray)
                        Text(
                            "${dns.time} ms",
                            fontSize = 12.sp,
                            color = when {
                                dns.time < 50 -> Color(0xFF4CAF50)
                                dns.time < 100 -> Color(0xFFFF9800)
                                else -> Color.Red
                            }
                        )
                    }
                    Button(
                        onClick = { activateDns(dns.ip, "8.8.8.8") },
                        enabled = activeDns != dns.ip
                    ) { Text(if (activeDns == dns.ip) "مفعّل ✓" else "تفعيل") }
                }
            }
        }
    }
}

@Composable
fun AdBlockerScreen(navController: NavController) {
    var enabled by remember { mutableStateOf(false) }
    ScreenScaffold("حظر الإعلانات", navController) {
        Text("حظر الإعلانات وتوفير النت", fontSize = 18.sp)
        Spacer(modifier = Modifier.height(24.dp))
        Card(modifier = Modifier.fillMaxWidth()) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("حظر الإعلانات", fontWeight = FontWeight.Bold)
                    Text(if (enabled) "مفعّل" else "معطّل", fontSize = 12.sp, color = if (enabled) Color(0xFF4CAF50) else Color.Gray)
                }
                Switch(checked = enabled, onCheckedChange = { enabled = it })
            }
        }
    }
}

@Composable
fun AppKillerScreen(navController: NavController) {
    ScreenScaffold("إيقاف التطبيقات", navController) {
        Text("تحسين البطارية والأداء", fontSize = 18.sp)
        Spacer(modifier = Modifier.height(24.dp))
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("إيقاف التطبيقات الخلفية", fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text("هذه الميزة تحتاج صلاحية Shizuku أو Root.", fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}

@Composable
fun BatteryScreen(navController: NavController) {
    ScreenScaffold("البطارية", navController) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("نصائح لتحسين عمر البطارية:", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(12.dp))
                Text("• قلل سطوع الشاشة", fontSize = 14.sp)
                Text("• أغلق التطبيقات غير المستخدمة", fontSize = 14.sp)
                Text("• استخدم واي فاي بدل البيانات", fontSize = 14.sp)
            }
        }
    }
}

@Composable
fun AboutScreen(navController: NavController) {
    ScreenScaffold("حول التطبيق", navController) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Fast PhoneNet", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2196F3))
                Spacer(modifier = Modifier.height(8.dp))
                Text("تطبيق تحسين النت والهاتف", fontSize = 16.sp)
                Spacer(modifier = Modifier.height(24.dp))
                HorizontalDivider()
                Spacer(modifier = Modifier.height(24.dp))
                Text("الإصدار 1.0", fontSize = 14.sp, color = Color.Gray)
                Spacer(modifier = Modifier.height(24.dp))
                Text("من تطوير المبرمج محمد إبراهيم", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF9C27B0), textAlign = TextAlign.Center)
            }
        }
    }
}
