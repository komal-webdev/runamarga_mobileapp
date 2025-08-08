package com.example.fintechapp.ui.screens.dashboard

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.lerp
import com.example.fintechapp.R
import com.example.fintechapp.ui.screens.DotsIndicator
import com.google.accompanist.pager.ExperimentalPagerApi
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.PagerState
import com.google.accompanist.pager.rememberPagerState
import kotlinx.coroutines.delay
import kotlin.math.absoluteValue



@OptIn(ExperimentalPagerApi::class)
@Composable
fun ArcLoanPicker() {
    val loans = listOf(
        LoanProduct("Personal Loan", R.drawable.outline_person_2_24, "₹5L-₹25L", "10.5%", Color(0xFF6A1B9A), Color(0xFF9C27B0)),
        LoanProduct("Business Loan", R.drawable.outline_earbud_case_24, "₹10L-₹50L", "12%", Color(0xFF0277BD), Color(0xFF4FC3F7)),
        LoanProduct("Home Loan", R.drawable.baseline_home_24, "₹20L-₹1Cr", "8.4%", Color(0xFF2E7D32), Color(0xFF66BB6A))
    )

    var selectedIndex by remember { mutableStateOf(1) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Choose Your Loan",
            style = MaterialTheme.typography.headlineSmall.copy(
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp)
        ) {
            Row(
                modifier = Modifier
                    .align(Alignment.Center)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                loans.forEachIndexed { index, loan ->
                    val isSelected = index == selectedIndex
                    val scale by animateFloatAsState(
                        targetValue = if (isSelected) 1.2f else 0.9f,
                        animationSpec = tween(500),
                        label = "scaleAnim"
                    )

                    val yOffset by animateFloatAsState(
                        targetValue = if (isSelected) (-20).dp.value else 10.dp.value,
                        animationSpec = tween(500),
                        label = "yOffset"
                    )

                    Box(
                        modifier = Modifier
                            .graphicsLayer {
                                scaleX = scale
                                scaleY = scale
                                translationY = yOffset * density
                            }
                            .clip(CircleShape)
                            .background(Brush.verticalGradient(listOf(loan.primaryColor, loan.secondaryColor)))
                            .size(90.dp)
                            .clickable { selectedIndex = index },
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = loan.iconRes),
                            contentDescription = loan.name,
                            modifier = Modifier.size(40.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        AnimatedVisibility(visible = true) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                val loan = loans[selectedIndex]
                Text(
                    text = loan.name,
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                )
                Spacer(modifier = Modifier.height(8.dp))
                LoanFeatureItem("Amount", loan.amount, Color.Black)
                LoanFeatureItem("Interest", loan.interestRate, Color.Black)
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { /* Apply logic */ },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = loan.primaryColor,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Apply Now", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}


@Composable
fun LoanFeatureItem(label: String, value: String, textColor: Color) {
    Row(
        modifier = Modifier.padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .background(color = textColor.copy(alpha = 0.5f), shape = CircleShape)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = "$label:", color = textColor.copy(alpha = 0.8f), modifier = Modifier.weight(1f))
        Text(text = value, color = textColor, fontWeight = FontWeight.SemiBold)
    }
}

data class LoanProduct(
    val name: String,
    val iconRes: Int,
    val amount: String,
    val interestRate: String,
    val primaryColor: Color,
    val secondaryColor: Color
)