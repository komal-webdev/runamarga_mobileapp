package com.example.fintechapp.ui.screens

import LoanSummaryTiles
import PuzzleLoanSelector

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.fintechapp.ui.components.*
import com.example.fintechapp.ui.components.dashboard.LoanCompareCard

import com.example.fintechapp.ui.components.dashboard.TopFeatureRow

import com.example.fintechapp.ui.theme.DeepBlue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    val scrollState = rememberScrollState()

    val gradientBackground = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF3C82EC), // Light Blue top
            Color.White // White bottom
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradientBackground)
    ) {
        // 🔹 Blur overlay on top of gradient
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(Color.White.copy(alpha = 0.1f)) // subtle transparent white
                .blur(80.dp) // adjust blur radius to your liking
        )

        // 🔹 Main UI content (Scaffold)
        Scaffold(
            containerColor = Color.Transparent,
            topBar = { HomeTopNavBar() }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(scrollState)
            ) {
                Spacer(modifier = Modifier.height(16.dp))
                TopFeatureRow()
                Spacer(modifier = Modifier.height(16.dp))
                LoanCompareCard()
                Spacer(modifier = Modifier.height(20.dp))
                LoanSummaryTiles()
                Spacer(modifier = Modifier.height(20.dp))

                PuzzleLoanSelector()
                Spacer(modifier = Modifier.height(28.dp))

                AppFooter()
                Spacer(modifier = Modifier.height(60.dp))
            }
        }
    }
}

@Composable
fun LoginSheetContent(onContinue: () -> Unit) {
    var phoneNumber by remember { mutableStateOf("") }
    var showFields by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AnimatedVisibility(visible = showFields) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Default.Phone,
                    contentDescription = "Phone Icon",
                    tint = DeepBlue,
                    modifier = Modifier.size(50.dp)
                )

                Text(
                    text = "Login to Continue",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(top = 16.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        AnimatedVisibility(visible = showFields) {
            Column {
                Text(
                    text = "Enter your phone number",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                OutlinedTextField(
                    value = phoneNumber,
                    onValueChange = { phoneNumber = it.take(10) },
                    label = { Text("Mobile Number") },
                    leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null) },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),
                    shape = RoundedCornerShape(12.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "By continuing, you agree to our Terms & Privacy Policy.",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                    modifier = Modifier.padding(horizontal = 16.dp),
                    lineHeight = 16.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = onContinue,
                    enabled = phoneNumber.length == 10,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Continue")
                }
            }
        }
    }
}
