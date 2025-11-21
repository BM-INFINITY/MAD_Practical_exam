package com.example.exam

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TechConferenceScreen(modifier: Modifier = Modifier) {

    var selectedCategory by remember { mutableStateOf("ALL") }

    val scheduleList = listOf(
        Triple("9:00 AM", "Opening Ceremony", "ALL"),
        Triple("11:00 AM", "Keynote Session", "KEYNOTE"),
        Triple("1:00 PM", "Android Workshop", "WORKSHOP"),
        Triple("3:00 PM", "Networking Event", "NETWORKING")
    )

    val filteredList =
        if (selectedCategory == "ALL") scheduleList
        else scheduleList.filter { it.third == selectedCategory }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(Color(0xFFF7F7F7))
    ) {

        // ---------------- HEADER IMAGE ----------------
        Image(
            painter = painterResource(id = R.drawable.header_img),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        // ---------------- TITLE ----------------
        Text(
            text = "Tech Conference 2025",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Text(
            text = "Mehsana, Gujarat · 2.5 km",
            fontSize = 14.sp,
            color = Color.Gray,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        // ---------------- SPEAKERS ----------------
        Text(
            text = "Featured Speakers",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(start = 16.dp)
        ) {
            SpeakerCard("Dr. Emily Chen", "AI Researcher")
            SpeakerCard("Jake Wharton", "Android GDE")
            SpeakerCard("Sarah Connor", "Security Expert")
        }

        Spacer(modifier = Modifier.height(20.dp))

        // ---------------- SCHEDULE TITLE ----------------
        Text(
            text = "Schedule",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        // ---------------- FILTER CHIPS ----------------
        FilterChips(
            selected = selectedCategory,
            onSelect = { selectedCategory = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // ---------------- FILTERED SCHEDULE ITEMS ----------------
        filteredList.forEach { (time, title, category) ->
            ScheduleCard(time, title, category)
            Spacer(modifier = Modifier.height(12.dp))
        }

        Spacer(modifier = Modifier.height(100.dp)) // space above sticky footer
    }
}


// ---------------- SPEAKER CARD ----------------
@Composable
fun SpeakerCard(name: String, role: String) {
    Column(
        modifier = Modifier
            .width(140.dp)
            .padding(end = 12.dp)
            .background(Color.White, RoundedCornerShape(16.dp))
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(id = R.drawable.avatar),
            contentDescription = null,
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(name, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        Text(role, fontSize = 12.sp, color = Color.Gray)
    }
}


// ---------------- FILTER CHIPS ----------------
@Composable
fun FilterChips(selected: String, onSelect: (String) -> Unit) {
    val categories = listOf("ALL", "KEYNOTE", "WORKSHOP", "NETWORKING")

    Row(
        modifier = Modifier
            .horizontalScroll(rememberScrollState())
            .padding(start = 16.dp)
    ) {
        categories.forEach { text ->

            val isSelected = text == selected

            Box(
                modifier = Modifier
                    .padding(end = 10.dp)
                    .border(
                        1.dp,
                        if (isSelected) Color(0xFF7B61FF) else Color.LightGray,
                        RoundedCornerShape(30.dp)
                    )
                    .background(
                        if (isSelected) Color(0x337B61FF) else Color.Transparent,
                        RoundedCornerShape(30.dp)
                    )
                    .padding(horizontal = 18.dp, vertical = 8.dp)
                    .clickable { onSelect(text) }
            ) {
                Text(
                    text,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (isSelected) Color(0xFF7B61FF) else Color.Black
                )
            }
        }
    }
}


// ---------------- SCHEDULE CARD ----------------
@Composable
fun ScheduleCard(time: String, title: String, category: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .background(Color(0xFFF1EFFF), RoundedCornerShape(20.dp))
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Column {
            Text(
                text = time,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF8B52FF)   // purple time
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2A2A2A)
            )

            Text(
                text = category,
                fontSize = 12.sp,
                color = Color.Gray
            )
        }

        // Dropdown Arrow (right side)
        Text(
            text = "⌄",   // simple arrow
            fontSize = 22.sp,
            color = Color.Gray
        )
    }
}



// ---------------- STICKY FOOTER ----------------
@Composable
fun FooterButtons() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        // Buy Tickets Button
        Box(
            modifier = Modifier
                .weight(1f)
                .height(55.dp)
                .background(Color(0xFF1E5BFF), RoundedCornerShape(30.dp))
                .clickable { },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Buy Tickets",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        // Calendar Button
        Box(
            modifier = Modifier
                .weight(1f)
                .height(55.dp)
                .border(2.dp, Color(0xFF1E5BFF), RoundedCornerShape(30.dp))
                .background(Color.White, RoundedCornerShape(30.dp))
                .clickable { },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Calendar",
                color = Color(0xFF1E5BFF),
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
@Composable
fun LoadingScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F7F7)),
        contentAlignment = Alignment.Center
    ) {

        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            androidx.compose.material3.CircularProgressIndicator(
                color = Color(0xFF6A00FF),
                strokeWidth = 4.dp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Loading Event Data...",
                fontSize = 16.sp,
                color = Color.Gray
            )
        }
    }
}
