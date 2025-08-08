// 🎩 Animated Puzzle-Like Loan Selector – Unique Floating Tiles Entry

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import com.example.fintechapp.R
@Composable
fun PuzzleLoanSelector() {
    val loans = listOf(
        LoanProduct("Personal Loan", R.drawable.outline_person_2_24, "₹5L-₹25L", "10.5%", Color(0xFF9575CD), Color(0xFFD1C4E9)),
        LoanProduct("Business Loan", R.drawable.outline_earbud_case_24, "₹10L-₹50L", "12%", Color(0xFF4DB6AC), Color(0xFFB2DFDB)),
        LoanProduct("Education Loan", R.drawable.baseline_home_24, "₹2L-₹25L", "8.5%", Color(0xFF7986CB), Color(0xFFC5CAE9)),
        LoanProduct("Car Loan", R.drawable.outline_earbud_case_24, "₹1L-₹15L", "9.1%", Color(0xFF81D4FA), Color(0xFFE1F5FE)),
        LoanProduct("Home Loan", R.drawable.baseline_home_24, "₹20L-₹1Cr", "8.4%", Color(0xFFA5D6A7), Color(0xFFE8F5E9)),
        LoanProduct("LAP", R.drawable.outline_person_2_24, "₹5L-₹50L", "11.0%", Color(0xFFFFCC80), Color(0xFFFFF3E0)),
        LoanProduct("Gold Loan", R.drawable.outline_earbud_case_24, "₹50K-₹5L", "10%", Color(0xFFFFF176), Color(0xFFFFFDE7)),
        LoanProduct("Credit Card", R.drawable.baseline_home_24, "₹10K-₹5L", "13%", Color(0xFFF48FB1), Color(0xFFFCE4EC))
    )

    val visibleStates = remember { loans.map { mutableStateOf(false) } }
    var selectedLoan by remember { mutableStateOf<LoanProduct?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFFF1F8E9), Color.White)))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "🎩 Pick Your Loan – Assembling...",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A237E),
            modifier = Modifier.padding(bottom = 24.dp)
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            loans.forEachIndexed { index, loan ->
                val visible = visibleStates[index]
                val rotationY by animateFloatAsState(if (visible.value) 0f else -90f, label = "rotationY")
                val scale by animateFloatAsState(if (visible.value) 1f else 0.5f, label = "scale")
                val alpha by animateFloatAsState(if (visible.value) 1f else 0f, label = "alpha")

                LaunchedEffect(index) {
                    delay(index * 120L)
                    visible.value = true
                }

                Box(
                    modifier = Modifier
                        .offset(
                            x = ((index % 3 - 1) * 110).dp,
                            y = ((index / 3 - 1) * 110).dp
                        )
                        .graphicsLayer {
                            this.rotationY = rotationY
                            this.scaleX = scale
                            this.scaleY = scale
                            this.alpha = alpha
                            this.cameraDistance = 12f * density
                        }
                ) {
                    PuzzleTile(loan = loan, onClick = { selectedLoan = loan })
                }

            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        selectedLoan?.let { loan ->
            AnimatedLoanDetails(loan = loan)
        }
    }
}

@Composable
fun PuzzleTile(loan: LoanProduct, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .size(100.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(loan.primaryColor, loan.secondaryColor)
                    ),
                    shape = RoundedCornerShape(16.dp)
                )
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = loan.iconRes),
                    contentDescription = loan.name,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.size(36.dp)
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = loan.name,
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun AnimatedLoanDetails(loan: LoanProduct) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .background(Color.White.copy(alpha = 0.95f), RoundedCornerShape(20.dp))
            .padding(vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Loan Type: ${loan.name}", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Text("Amount: ${loan.amount}", color = Color.Gray)
        Text("Interest: ${loan.interestRate}", color = Color.Gray)
        Spacer(modifier = Modifier.height(12.dp))
        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(containerColor = loan.primaryColor, contentColor = Color.White),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Apply Now", fontWeight = FontWeight.Bold)
        }
    }
}

// Data class

data class LoanProduct(
    val name: String,
    val iconRes: Int,
    val amount: String,
    val interestRate: String,
    val primaryColor: Color,
    val secondaryColor: Color
)
