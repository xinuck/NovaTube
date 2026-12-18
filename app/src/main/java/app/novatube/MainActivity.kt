
package app.novatube

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF101014)
private val SurfaceColor = Color(0xFF1B1B22)
private val Accent = Color(0xFFB69CFF)
private val SecondaryText = Color(0xFF9998A5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NovaTubeApp()
        }
    }
}

@Composable
fun NovaTubeApp() {
    var selectedTab by remember { mutableIntStateOf(0) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Accent,
            background = Background,
            surface = SurfaceColor
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Nova",
                    color = Color.White,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Tube",
                    color = Accent,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.weight(1f))
                Text(
                    "⌕",
                    color = Color.White,
                    fontSize = 30.sp,
                    modifier = Modifier.clickable { }
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                when (selectedTab) {
                    0 -> HomeScreen()
                    1 -> CenterMessage("Shorts")
                    2 -> CenterMessage("Создание")
                    3 -> CenterMessage("Профиль")
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SurfaceColor)
                    .navigationBarsPadding()
                    .padding(vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                NavItem("⌂", "Главная", selectedTab == 0) {
                    selectedTab = 0
                }
                NavItem("▷", "Shorts", selectedTab == 1) {
                    selectedTab = 1
                }
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(Accent, CircleShape)
                        .clickable { selectedTab = 2 },
                    contentAlignment = Alignment.Center
                ) {
                    Text("+", color = Background, fontSize = 30.sp)
                }
                NavItem("◉", "Профиль", selectedTab == 3) {
                    selectedTab = 3
                }
            }
        }
    }
}

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp)
    ) {
        Text(
            "Для вас",
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(Modifier.height(18.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp)
                .background(
                    SurfaceColor,
                    RoundedCornerShape(18.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "Здесь будут видео",
                color = SecondaryText,
                fontSize = 15.sp
            )
        }

        Spacer(Modifier.height(14.dp))

        Text(
            "Рекомендации появятся здесь",
            color = SecondaryText,
            fontSize = 14.sp
        )
    }
}

@Composable
fun CenterMessage(title: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(title, color = Color.White, fontSize = 23.sp)
    }
}

@Composable
fun NavItem(
    icon: String,
    title: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        Text(
            icon,
            color = if (selected) Accent else SecondaryText,
            fontSize = 23.sp
        )
        Text(
            title,
            color = if (selected) Accent else SecondaryText,
            fontSize = 11.sp
        )
    }
}
