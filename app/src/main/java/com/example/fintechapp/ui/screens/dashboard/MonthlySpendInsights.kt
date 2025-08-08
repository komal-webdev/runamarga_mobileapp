package com.example.fintechapp.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material3.Card
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fintechapp.ui.theme.DeepBlue
import kotlin.math.pow

@Composable
fun MonthlySpendingInsights() {
    val spendingData = listOf(
        SpendingCategory("Food", 6200, Color(0xFFEF5350)),
        SpendingCategory("Bills", 4200, Color(0xFF42A5F5)),
        SpendingCategory("Shopping", 3500, Color(0xFFAB47BC)),
        SpendingCategory("Travel", 2640, Color(0xFF66BB6A))
    )
    val maxAmount = spendingData.maxOf { it.amount }
    Spacer(modifier = Modifier.height(10.dp))
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Monthly Spending",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.Black
            )

            Text(
                text = "July 1 - July 31",
                fontSize = 14.sp,
                color = Color.Gray,
                modifier = Modifier.padding(top = 2.dp, bottom = 12.dp)
            )

            Text(
                text = "₹18,540.00",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(16.dp))

            spendingData.forEach {
                SpendingCategoryRow(category = it, maxAmount = maxAmount)
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

data class SpendingCategory(val name: String, val amount: Int, val color: Color)

@Composable
fun SpendingCategoryRow(category: SpendingCategory, maxAmount: Int) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .background(category.color, shape = CircleShape)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(category.name, fontSize = 14.sp, color = Color.Black)
            }

            Text(
                text = "₹${category.amount}",
                fontSize = 14.sp,
                color = Color.DarkGray
            )
        }

        LinearProgressIndicator(
            progress = category.amount.toFloat() / maxAmount,
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(50)),
            color = category.color,
            trackColor = Color(0xFFE0E0E0)
        )
    }
}

