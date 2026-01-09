package com.example.baraclantipcalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.NumberFormat

class MainActivity : ComponentActivity() { // Use ComponentActivity for Compose
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TipLayout()
        }
    }
}

@Composable
fun TipLayout() {
    var amountInput by remember { mutableStateOf("") }
    var tipPercentageInput by remember { mutableStateOf("") }
    var calculatedTip by remember { mutableStateOf(0.0) } // State for the calculated tip

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally, // Center content horizontally
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Calculate Tip",
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp
        )
        Spacer(modifier = Modifier.height(16.dp))


        TextField(
            value = amountInput,
            onValueChange = { newValue ->
                amountInput = newValue
                calculatedTip = calculateTip(amountInput, tipPercentageInput)
            },
            label = { Text("Bill Amount") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))


        TextField(
            value = tipPercentageInput,
            onValueChange = { newValue ->
                tipPercentageInput = newValue
                calculatedTip = calculateTip(amountInput, tipPercentageInput)
            },
            label = { Text("Tip Percentage (%)") }, // Use label
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))


        ShowTip(tipAmount = calculatedTip)
    }
}

@Composable
fun ShowTip(tipAmount: Double) {
    Text(
        text = "Tip Amount: ${NumberFormat.getCurrencyInstance().format(tipAmount)}",
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp
    )
}


private fun calculateTip(billAmountStr: String, tipPercentageStr: String): Double {
    val bill = billAmountStr.toDoubleOrNull() ?: 0.0
    val tipPercent = tipPercentageStr.toDoubleOrNull() ?: 0.0

    return bill * (tipPercent / 100)
}


