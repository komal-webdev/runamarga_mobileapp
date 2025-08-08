package com.example.fintechapp.ui.screens

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.launch
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.example.fintechapp.data.UserPreferences

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnboardingScreen(navController: NavController, userPreferences: UserPreferences) {
    val pages = listOf(
        OnboardingPage(
            "Journey Begins Here",
            "Track your financial path with clarity and purpose",
            "wallet.json"
        ),
        OnboardingPage(
            "Sacred Security",
            "Your transactions protected with spiritual-grade encryption",
            "security.json"
        ),
        OnboardingPage(
            "Zero Commission",
            "Enjoy transparent financial services with no hidden fees or commissions",
            "zero.json"
        )
    )

    val pagerState = rememberPagerState { pages.size }
    val coroutineScope = rememberCoroutineScope()

    // Custom colors for Runamarga brand
    val primaryColor = Color(0xFF4A6FA5)  // Deep spiritual blue
    val secondaryColor = Color(0xFFE8C547) // Golden accent
    val backgroundColor = Color(0xFFF0F8FF)  // Soft parchment background

    // Animated transition between pages
    val transition = updateTransition(pagerState.currentPage, label = "pageTransition")
    val imageScale by transition.animateFloat(
        transitionSpec = { spring(stiffness = 200f) },
        label = "imageScale"
    ) { page -> if (page == pagerState.currentPage) 1f else 0.8f }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {

        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) { page ->
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Animated icon with decorative background
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(200.dp)
                        .graphicsLayer {
                            scaleX = imageScale
                            scaleY = imageScale
                        }
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(primaryColor.copy(alpha = 0.1f), Color.Transparent),
                                radius = size.minDimension / 2
                            ))
                    }

                    val composition by rememberLottieComposition(LottieCompositionSpec.Asset(pages[page].lottieFile))
                    val progress by animateLottieCompositionAsState(composition)

                    LottieAnimation(
                        composition = composition,
                        progress = { progress },
                        modifier = Modifier.size(400.dp)
                    )

                }

                Spacer(modifier = Modifier.height(32.dp))

                // Title with decorative underline
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = pages[page].title,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = primaryColor
                    )
                    Box(
                        modifier = Modifier
                            .width(40.dp)
                            .height(2.dp)
                            .background(secondaryColor)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Subtitle with elegant typography
                Text(
                    text = pages[page].subtitle,
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    color = Color.DarkGray.copy(alpha = 0.8f),
                    modifier = Modifier.padding(horizontal = 32.dp)
                )
            }
        }

        // Custom pager indicator
        DotsIndicator(
            totalDots = pages.size,
            selectedIndex = pagerState.currentPage,
            selectedColor = primaryColor,
            unSelectedColor = primaryColor.copy(alpha = 0.3f),
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(bottom = 16.dp)
        )

        // Buttons with elevated design
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp, vertical = 24.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Skip button with subtle design
            TextButton(
                onClick = { navController.navigate("home") },
                colors = ButtonDefaults.textButtonColors(
                    contentColor = primaryColor.copy(alpha = 0.7f)
                ),
                modifier = Modifier
                    .height(48.dp)
                    .border(
                        width = 1.dp,
                        color = primaryColor.copy(alpha = 0.3f),
                        shape = RoundedCornerShape(24.dp)
                    )
            ) {
                Text("Skip Journey")
            }

            // Next/Get Started button with prominent design
            Button(
                onClick = {
                    coroutineScope.launch {
                        userPreferences.setOnboardingCompleted()
                        if (pagerState.currentPage == pages.lastIndex) {
                            navController.navigate("home") {
                                popUpTo("onboarding") { inclusive = true }
                            }
                        } else {
                            pagerState.animateScrollToPage(pagerState.currentPage + 1)
                        }
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = primaryColor,
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .height(48.dp)
                    .width(150.dp),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 4.dp,
                    pressedElevation = 8.dp
                ),
                shape = RoundedCornerShape(24.dp)
            ) {
                Text(
                    text = if (pagerState.currentPage == pages.lastIndex) "Begin Journey" else "Next",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

// Custom dot indicator component
@Composable
fun DotsIndicator(
    totalDots: Int,
    selectedIndex: Int,
    selectedColor: Color,
    unSelectedColor: Color,
    modifier: Modifier
) {
    Row(modifier = modifier) {
        repeat(totalDots) { index ->
            val color = if (index == selectedIndex) selectedColor else unSelectedColor
            val size = animateDpAsState(
                targetValue = if (index == selectedIndex) 12.dp else 8.dp,
                animationSpec = tween(durationMillis = 300)
            )

            Box(
                modifier = Modifier
                    .size(size.value)
                    .clip(CircleShape)
                    .background(color)
                    .padding(4.dp)
            )
        }
    }
}

data class OnboardingPage(
    val title: String,
    val subtitle: String,
    val lottieFile: String
)