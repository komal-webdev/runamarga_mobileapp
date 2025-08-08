package com.example.fintechapp.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material3.Card
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.pow

@Composable
fun ModernEMICalculatorSection() {
    var loanAmount by remember { mutableStateOf(500000f) }
    var tenure by remember { mutableStateOf(6f) }
    var interestRate by remember { mutableStateOf(9.5f) }

    val monthlyRate = interestRate / 12 / 100
    val numberOfMonths = tenure * 12

    val emi = if (monthlyRate != 0f) {
        (loanAmount * monthlyRate * (1 + monthlyRate).pow(numberOfMonths)) /
                ((1 + monthlyRate).pow(numberOfMonths) - 1)
    } else {
        loanAmount / numberOfMonths
    }

    val totalPayment = emi * numberOfMonths
    val totalInterest = totalPayment - loanAmount

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF1C1B33), Color(0xFF3B3A66))
                )
            )
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .shadow(10.dp, RoundedCornerShape(20.dp))
                .background(Color.White.copy(alpha = 0.05f), RoundedCornerShape(20.dp))
                .padding(16.dp)
        ) {
            Text(
                "EMI Calculator",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(16.dp))

            EMISummaryCard(
                monthlyEMI = "₹${emi.toInt()}",
                totalPayable = "₹${totalPayment.toInt()}"
            )

            Spacer(modifier = Modifier.height(16.dp))

            EMIBreakdownRow(
                totalInterest = "₹${totalInterest.toInt()}",
                totalPayment = "₹${totalPayment.toInt()}"
            )

            Spacer(modifier = Modifier.height(24.dp))

            EMISliderSection(
                loanAmount = loanAmount,
                onLoanChange = { loanAmount = it },
                tenure = tenure,
                onTenureChange = { tenure = it },
                interest = interestRate,
                onInterestChange = { interestRate = it }
            )

//            Spacer(modifier = Modifier.height(32.dp))

//            Button(
//                onClick = { /* Proceed */ },
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(52.dp),
//                shape = RoundedCornerShape(16.dp),
//                colors = ButtonDefaults.buttonColors(containerColor = Color.White)
//            ) {
//                Text("PROCEED", color = Color(0xFF1C1B33), fontWeight = FontWeight.Bold)
//            }
        }
    }
}

@Composable
fun EMISummaryCard(monthlyEMI: String, totalPayable: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Monthly EMI", color = Color.Gray, fontSize = 14.sp)
            Text(monthlyEMI, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(4.dp))
            Text("Total for tenure: $totalPayable", color = Color.Gray, fontSize = 14.sp)
        }
        
    }
}

@Composable
fun EMIBreakdownRow(totalInterest: String, totalPayment: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        EMIInfoCard("Interest Payable", totalInterest, modifier = Modifier.weight(1f))
        EMIInfoCard("Total Payment", totalPayment, modifier = Modifier.weight(1f))
    }
}


@Composable
fun EMIInfoCard(label: String, value: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Color(0xFF292856)),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(label, color = Color.White.copy(alpha = 0.6f), fontSize = 12.sp)
            Text(value, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
        }
    }
}


@Composable
fun EMISliderSection(
    loanAmount: Float,
    onLoanChange: (Float) -> Unit,
    tenure: Float,
    onTenureChange: (Float) -> Unit,
    interest: Float,
    onInterestChange: (Float) -> Unit
) {
    Column {
        EMISlider("Loan Amount", "₹${loanAmount.toInt()}", loanAmount, 10000f, 1000000f, onLoanChange)
        EMISlider("Tenure", "${tenure.toInt()} years", tenure, 1f, 30f, onTenureChange)
        EMISlider("Interest Rate", "${"%.1f".format(interest)}%", interest, 1f, 20f, onInterestChange)
    }
}

@Composable
fun EMISlider(
    label: String,
    valueLabel: String,
    sliderValue: Float,
    rangeStart: Float,
    rangeEnd: Float,
    onValueChange: (Float) -> Unit
) {
    Column(modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(label, color = Color.White, fontSize = 14.sp)
            Text(valueLabel, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        }

        Slider(
            value = sliderValue,
            onValueChange = onValueChange,
            valueRange = rangeStart..rangeEnd,
            colors = SliderDefaults.colors(
                thumbColor = Color.White,
                activeTrackColor = Color.White,
                inactiveTrackColor = Color.White.copy(alpha = 0.3f)
            )
        )
    }
}
