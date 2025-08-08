package com.example.fintechapp.ui.screens.dashboard

import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fintechapp.ui.theme.DeepBlue

@Composable
fun DashboardHeader(userName: String = "Prasanna") {
    Column(modifier = Modifier
        .fillMaxWidth()
        .padding(top = 30.dp, start = 20.dp, end = 20.dp, bottom = 0.dp)) {

        Text(
            text = "Hi, $userName 👋",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

    }
}