import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color

@Composable
fun LoanSummaryTiles(
    eligibleAmount: String = "₹2,50,000",
    pendingDocs: String = "3 documents"
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        SummaryTile(
            title = "Eligible Loan",
            subtitle = eligibleAmount,
            icon = Icons.Default.AccountBalance
        )
        SummaryTile(
            title = "Pending Docs",
            subtitle = pendingDocs,
            icon = Icons.Default.Description
        )
    }
}

@Composable
fun SummaryTile(title: String, subtitle: String, icon: ImageVector) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .height(90.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color(0xFF24C7E5),
                modifier = Modifier
                    .size(32.dp)
                    .padding(end = 8.dp)
            )
            Column {
                Text(text = subtitle, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text(
                    text = title,
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }
    }
}
