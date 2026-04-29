package com.example.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun GalleryScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        //Header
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

        // Category
        item { CategorySection("Last card created") }
        item { CategorySection("Last year, same date") }
        item { CategorySection("Holidays") }

        // Space
        item { Spacer(modifier = Modifier.height(80.dp)) }
    }
}

@Composable
fun CategorySection(title: String) {
    Column {
        Text(
            text = title,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth(0.5f) // Ligne courte comme sur l'image
                .height(1.dp)
                .background(Color(0xFFB2EBF2)) // Couleur bleutée du trait
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Slide
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(horizontal = 8.dp)
        ) {
            items(5) { index ->
                CardPlaceholder()
            }
        }
    }
}

@Composable
fun CardPlaceholder() {
    // Design to do
    Box(
        modifier = Modifier
            .width(140.dp)
            .height(220.dp)
            .background(
                color = Color(0xFFD7CCC8), // PlaceOrder
                shape = RoundedCornerShape(24.dp)
            ),
        contentAlignment = Alignment.TopStart
    ) {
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