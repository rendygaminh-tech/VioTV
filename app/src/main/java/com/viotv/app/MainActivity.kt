package com.viotv.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF090910)
private val CardColor = Color(0xFF171722)
private val Purple = Color(0xFF9865FF)
private val White = Color(0xFFF5F3FF)
private val Muted = Color(0xFF9995A8)

data class Channel(
    val name: String,
    val category: String,
    val description: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VioTVApp()
        }
    }
}

@Composable
fun VioTVApp() {
    var selectedTab by remember { mutableIntStateOf(0) }
    var search by remember { mutableStateOf("") }

    val channels = listOf(
        Channel("Channel 01", "Entertainment", "Tambahkan sumber siaran resmi"),
        Channel("Channel 02", "News", "Tambahkan sumber siaran resmi"),
        Channel("Channel 03", "Sports", "Tambahkan sumber siaran resmi"),
        Channel("Channel 04", "Movies", "Tambahkan sumber siaran resmi")
    )

    Scaffold(
        containerColor = Background,
        bottomBar = {
            NavigationBar(
                containerColor = CardColor,
                contentColor = White
            ) {
                val tabs = listOf(
                    "Home" to Icons.Default.Home,
                    "Live TV" to Icons.Default.Tv,
                    "Favorit" to Icons.Default.Favorite,
                    "Profil" to Icons.Default.Person
                )

                tabs.forEachIndexed { index, tab ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = {
                            Icon(tab.second, contentDescription = tab.first)
                        },
                        label = { Text(tab.first) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Purple,
                            selectedTextColor = Purple,
                            unselectedIconColor = Muted,
                            unselectedTextColor = Muted,
                            indicatorColor = Purple.copy(alpha = 0.15f)
                        )
                    )
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
                .padding(padding)
        ) {
            when (selectedTab) {
                0 -> HomeScreen(channels, search) { search = it }
                1 -> LiveScreen(channels)
                2 -> SimpleScreen("Favorit", "Channel favorit kamu akan muncul di sini.")
                3 -> SimpleScreen("Profil", "Selamat datang di VioTV.")
            }
        }
    }
}

@Composable
fun HomeScreen(
    channels: List<Channel>,
    search: String,
    onSearchChange: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("VioTV", color = White, fontSize = 29.sp,
                        fontWeight = FontWeight.ExtraBold)
                    Text("Your entertainment space",
                        color = Muted, fontSize = 12.sp)
                }
                Icon(
                    Icons.Default.AccountCircle,
                    contentDescription = "Profile",
                    tint = Purple,
                    modifier = Modifier.size(38.dp)
                )
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF24183E)
                )
            ) {
                Column(
                    modifier = Modifier.padding(22.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("WELCOME TO VIOTV",
                        color = Purple, fontSize = 11.sp,
                        fontWeight = FontWeight.Bold)
                    Text("All your favorite TV\nin one place.",
                        color = White, fontSize = 25.sp,
                        fontWeight = FontWeight.Bold)
                    Text("Nikmati siaran televisi resmi favoritmu.",
                        color = Muted, fontSize = 12.sp)
                }
            }
        }

        item {
            OutlinedTextField(
                value = search,
                onValueChange = onSearchChange,
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Cari channel...", color = Muted) },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = null,
                        tint = Purple)
                },
                singleLine = true,
                shape = RoundedCornerShape(15.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = White,
                    unfocusedTextColor = White,
                    focusedBorderColor = Purple,
                    unfocusedBorderColor = CardColor,
                    cursorColor = Purple
                )
            )
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Popular Channels", color = White,
                    fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("LIVE TV", color = Purple,
                    fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
        }

        items(channels.filter {
            it.name.contains(search, ignoreCase = true) ||
            it.category.contains(search, ignoreCase = true)
        }) { channel ->
            ChannelCard(channel)
        }
    }
}

@Composable
fun LiveScreen(channels: List<Channel>) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text("Live Television", color = White,
            fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Text("Pilih channel untuk ditonton",
            color = Muted, fontSize = 13.sp)
        Spacer(Modifier.height(20.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(channels) { channel ->
                ChannelCard(channel)
            }
        }
    }
}

@Composable
fun ChannelCard(channel: Channel) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(17.dp),
        colors = CardDefaults.cardColors(containerColor = CardColor)
    ) {
        Row(
            modifier = Modifier.padding(15.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .background(
                        Purple.copy(alpha = 0.15f),
                        RoundedCornerShape(13.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Tv, contentDescription = null,
                    tint = Purple, modifier = Modifier.size(28.dp))
            }

            Spacer(Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(channel.name, color = White,
                    fontWeight = FontWeight.Bold)
                Text(channel.category, color = Muted, fontSize = 12.sp)
                Text(channel.description, color = Muted, fontSize = 10.sp)
            }

            Icon(Icons.Default.PlayCircle,
                contentDescription = "Play",
                tint = Purple,
                modifier = Modifier.size(30.dp))
        }
    }
}

@Composable
fun SimpleScreen(title: String, description: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(Icons.Default.Tv, contentDescription = null,
            tint = Purple, modifier = Modifier.size(55.dp))
        Spacer(Modifier.height(16.dp))
        Text(title, color = White, fontSize = 24.sp,
            fontWeight = FontWeight.Bold)
        Text(description, color = Muted, fontSize = 13.sp)
    }
}

