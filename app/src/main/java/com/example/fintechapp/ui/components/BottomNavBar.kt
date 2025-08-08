package com.example.fintechapp.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource

import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.fintechapp.R
import com.example.fintechapp.ui.theme.Bluish


@Composable
fun BottomNavBar(
    navController: NavController
) {
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.BottomCenter
    ) {
        NavigationBar(
            tonalElevation = 4.dp,
            containerColor = MaterialTheme.colorScheme.surface,
            modifier = Modifier.fillMaxWidth()
        ) {
            NavigationBarItem(
                icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                label = { Text("Home") },
                selected = false,
                onClick = { navController.navigate("home") }
            )
            NavigationBarItem(
                icon = { Icon(Icons.Default.Security, contentDescription = "Insurance") },
                label = { Text("Insurance") },
                selected = false,
                onClick = { navController.navigate("insurance") }
            )
            Spacer(modifier = Modifier.height(16.dp)) // This has no effect inside NavigationBar!
            NavigationBarItem(
                icon = { Icon(Icons.Default.QrCodeScanner, contentDescription = "Scan") },
                label = { Text("Scan To Pay") },
                selected = false,
                onClick = { navController.navigate("scan") }
            )
            NavigationBarItem(
                icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                label = { Text("Profile") },
                selected = false,
                onClick = { navController.navigate("profile") }
            )
        }

        // FIXED: Pass navController into the FloatingLoanButton
        FloatingLoanButton(navController = navController)
    }
}

@Composable
fun FloatingLoanButton(navController: NavController) {
    val infiniteTransition = rememberInfiniteTransition()
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        )
    )

    Box(
        modifier = Modifier
            .size(65.dp)
            .offset(y = -70.dp)
            .graphicsLayer(scaleX = scale, scaleY = scale)
            .shadow(elevation = 10.dp, shape = CircleShape, clip = false)
            .background(color = Bluish, shape = CircleShape)
            .clickable {
                navController.navigate("explore")
            },
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.loan_icon2),
            contentDescription = "Loan Icon",
            modifier = Modifier.size(40.dp)
        )
    }
}
