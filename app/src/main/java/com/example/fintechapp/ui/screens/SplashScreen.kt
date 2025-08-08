package com.example.fintechapp.ui.screens

import android.annotation.SuppressLint
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PaintingStyle.Companion.Stroke
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import com.example.fintechapp.R
import com.example.fintechapp.data.UserPreferences
import com.example.fintechapp.ui.theme.DeepBlue
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.io.path.Path
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun SplashScreen(navController: NavController, userPrefs: UserPreferences) {
    val hasCompletedOnboarding by userPrefs.onboardingCompleted.collectAsState(initial = false)

    RunamargaLoader(
        navController = navController,
        destinationRoute = "Onboarding" // Your target destination
    )

    LaunchedEffect(Unit) {
        delay(3000) // Show splash for 3 seconds

        // Navigate based on onboarding status
        val destination = if (hasCompletedOnboarding) "home" else "onboarding"
        navController.navigate(destination) {
            // Clear the back stack including splash screen
            popUpTo("splash") { inclusive = true }
        }
    }
}


@SuppressLint("UnrememberedMutableState")
@Composable
fun RunamargaLoader(
    navController: NavController,
    destinationRoute: String,
    modifier: Modifier = Modifier
) {
    // Animation states
    val pathProgress = remember { Animatable(0f) }
    val textAlpha = remember { Animatable(0f) }
    val scale = remember { Animatable(0.9f) }
    val bgAlpha = remember { Animatable(0f) }
    val coroutineScope = rememberCoroutineScope()
    // Blue gradient colors
    val gradientColors = listOf(
        Color(0xFF2962FF),  // Deep blue
        Color(0xFF448AFF),  // Medium blue
        Color(0xFF82B1FF)   // Light blue
    )

    // Deep blue color for text
    val deepBlue = Color(0xFF0A1F44) // You can adjust this to match your exact deep blue

    // Start animations
    LaunchedEffect(Unit) {
        // No initial delay - start animations right away
        pathProgress.animateTo(1f, tween(1000)) // 1.2s animation

        // Parallel animations
        textAlpha.animateTo(1f, tween(300))
        scale.animateTo(1f, tween(300))

        // Navigate immediately after animations complete
        navController.navigate(destinationRoute) {
            popUpTo("splash") { inclusive = true }
        }
    }
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = bgAlpha.value * 0.05f)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.scale(scale.value)
        ) {
            // Graph Container

            // Text Content
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.alpha(textAlpha.value)
            ) {
                Text(
                    text = "Runamarga",
                    fontSize = 40.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.5.sp,
                    style = TextStyle(
                        color = Color.White,
                        shadow = Shadow(
                            color = Color.Black.copy(alpha = 0.3f),
                            offset = Offset(3f, 3f),
                            blurRadius = 8f
                        )
                    ),
                    modifier = Modifier.padding(top = 24.dp)
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    text = "Path of Finance",
                    style = TextStyle(
                        fontSize = 18.sp,
                        color = deepBlue, // Changed to deep blue
                        letterSpacing = 1.sp
                    )
                )
            }

            Spacer(Modifier.height(5.dp))

            Box(
                modifier = Modifier
                    .width(300.dp)
                    .height(200.dp) // Increased height for better graph visibility
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp)
                ) {
                    // Graph area measurements
                    val graphWidth = size.width
                    val graphHeight = size.height * 0.8f
                    val startX = 0f
                    val endX = graphWidth
                    val centerY = graphHeight / 2
                    val amplitude = graphHeight * 0.4f

                    // Draw grid lines
                    for (i in 0..4) {
                        val yPos = graphHeight * 0.25f * i
                        drawLine(
                            color = Color.LightGray.copy(alpha = 0.15f),
                            start = Offset(startX, yPos),
                            end = Offset(endX, yPos),
                            strokeWidth = 1f
                        )
                    }

                    // Create data points for line graph
                    val dataPoints = listOf(
                        0f to 0.3f,  // Start
                        0.2f to -0.8f, // Up
                        0.4f to 0.6f,  // Down
                        0.6f to -0.4f, // Up
                        0.8f to 0.7f,  // Down
                        1f to 0f     // End
                    )

                    // Convert to coordinates
                    val coordinates = dataPoints.map { (x, y) ->
                        Offset(
                            x = startX + (endX - startX) * x,
                            y = centerY + y * amplitude
                        )
                    }

                    // Build the path
                    val path = Path().apply {
                        coordinates.forEachIndexed { index, point ->
                            if (index == 0) {
                                moveTo(point.x, point.y)
                            } else {
                                lineTo(point.x, point.y)
                            }
                        }
                    }

                    // Draw background path
                    drawPath(
                        path = path,
                        color = Color.LightGray.copy(alpha = 0.2f),
                        style = Stroke(width = 3f, cap = StrokeCap.Round)
                    )

                    // Animate path drawing
                    val pathMeasure = PathMeasure().apply { setPath(path, false) }
                    val animatedPath = Path().apply {
                        pathMeasure.getSegment(
                            0f,
                            pathMeasure.length * pathProgress.value,
                            this,
                            true
                        )
                    }

                    // Draw animated path with gradient
                    drawPath(
                        path = animatedPath,
                        brush = Brush.linearGradient(gradientColors),
                        style = Stroke(width = 6f, cap = StrokeCap.Round)
                    )

                    // Draw glow effect
                    drawPath(
                        path = animatedPath,
                        brush = Brush.linearGradient(
                            colors = gradientColors.map { it.copy(alpha = 0.4f) }
                        ),
                        style = Stroke(width = 20f, cap = StrokeCap.Round),
                        alpha = 0.4f
                    )

                    // Draw data points (circles)
                    if (pathProgress.value > 0) {
                        val visiblePoints = coordinates.take(
                            (coordinates.size * pathProgress.value).toInt() + 1
                        )

                        visiblePoints.forEach { point ->
                            drawCircle(
                                color = Color.White,
                                radius = 6f,
                                center = point
                            )
                            drawCircle(
                                color = gradientColors[1],
                                radius = 12f,
                                center = point,
                                alpha = 0.3f
                            )
                        }

                        // Draw moving dot at end
                        val endPos = pathMeasure.getPosition(pathMeasure.length * pathProgress.value)
                        drawCircle(
                            color = Color.White,
                            radius = 8f,
                            center = endPos
                        )
                        drawCircle(
                            brush = Brush.radialGradient(
                                listOf(
                                    gradientColors[1].copy(alpha = 0.7f),
                                    Color.Transparent
                                )
                            ),
                            radius = 20f,
                            center = endPos
                        )
                    }
                }
            }
        }
    }
}
