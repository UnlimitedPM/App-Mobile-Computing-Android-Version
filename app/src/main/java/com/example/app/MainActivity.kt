package com.example.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    var currentScreen by remember { mutableStateOf("home") }

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = Color(0xFFFFF1F1)) {
                NavigationBarItem(
                    selected = currentScreen == "home",
                    onClick = { currentScreen = "home" },
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = currentScreen == "create",
                    onClick = { currentScreen = "create" },
                    icon = { Icon(Icons.Default.Add, contentDescription = null) },
                    label = { Text("Create") }
                )
                NavigationBarItem(
                    selected = currentScreen == "gallery",
                    onClick = { currentScreen = "gallery" },
                    icon = { Icon(Icons.Default.Add, contentDescription = null) },
                    label = { Text("Categories") }
                )
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (currentScreen) {
                "home" -> HomeContent()
                "create" -> PlaceholderPage("Create Screen")
                "gallery" -> GalleryScreen() // gallery.kt
            }
        }
    }
}

@Composable
fun HomeContent() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Header
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                // Avatar (Welcome Marianne)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .background(Color.LightGray, CircleShape)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Welcome\nMarianne", fontSize = 12.sp, lineHeight = 14.sp)
                }

                // Title
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "Daily Card",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Your beautiful memories,\ncaptured forever",
                        fontSize = 11.sp,
                        color = Color.Gray,
                        textAlign = TextAlign.End,
                        lineHeight = 15.sp
                    )
                }
            }
        }

        //Section1
        item {
            HomeSection("Last card created", cardHeight = 300.dp, itemCount = 5)
        }

        //Section2
        item {
            HomeSection("Last year, same date", cardHeight = 220.dp, itemCount = 1)
        }

        item { Spacer(modifier = Modifier.height(40.dp)) }
    }
}

@Composable
fun HomeSection(title: String, cardHeight: androidx.compose.ui.unit.Dp, itemCount: Int) {
    Column {
        Text(title, fontSize = 14.sp, fontWeight = FontWeight.Medium)
        Box(modifier = Modifier.fillMaxWidth(0.5f).height(1.dp).background(Color(0xFFB2EBF2)))


        Spacer(modifier = Modifier.height(16.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(horizontal = 4.dp)
        ) {
            items(itemCount) {
                Box(
                    modifier = Modifier
                        .width(180.dp)
                        .height(cardHeight)
                        .background(Color(0xFFD7CCC8), RoundedCornerShape(24.dp))
                )
                {
                    // Title of section
                    Text(
                        text = "Title Text",
                        color = Color.Yellow,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun PlaceholderPage(text: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text)
    }

}

