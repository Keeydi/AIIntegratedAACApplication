package com.aac.ai_integratedaacapplication.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.aac.ai_integratedaacapplication.ui.components.SenyGradientBackground
import com.aac.ai_integratedaacapplication.ui.theme.SenyOrange
import com.aac.ai_integratedaacapplication.ui.theme.SenyOrangeDeep

private val categories = listOf(
    "School" to listOf("Book", "Teacher", "Class", "Homework", "Friend"),
    "Home" to listOf("Bed", "Bathroom", "Kitchen", "TV", "Door"),
    "Family" to listOf("Mom", "Dad", "Brother", "Sister", "Grandma"),
    "Food" to listOf("Eat", "Drink", "Hungry", "Water", "Snack"),
    "Emotions" to listOf("Happy", "Sad", "Tired", "Angry", "Scared"),
    "Leisure" to listOf("Play", "Game", "Music", "Outside", "Rest")
)

@Composable
fun TalkNowScreen(
    onBack: () -> Unit
) {
    var selectedCategory by remember { mutableStateOf("School") }
    val selectedSymbols = remember { mutableStateListOf<String>() }
    var sentence by remember { mutableStateOf("") }

    SenyGradientBackground {
        Column(modifier = Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SenyOrange.copy(alpha = 0.9f))
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack) {
                    Text("←", style = MaterialTheme.typography.titleLarge, color = androidx.compose.ui.graphics.Color.White)
                }
                Text(
                    text = "Talk Now",
                    style = MaterialTheme.typography.titleLarge,
                    color = androidx.compose.ui.graphics.Color.White,
                    modifier = Modifier.padding(8.dp)
                )
            }

        // Sentence display area – large readable text (AI-generated placeholder)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors().copy(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Text(
                text = sentence.ifEmpty { "Select symbols to build a sentence..." },
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(16.dp)
            )
        }

        // Selected symbols at top
        if (selectedSymbols.isNotEmpty()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                selectedSymbols.forEach { symbol ->
                    Card(
                        onClick = { selectedSymbols.remove(symbol) },
                        colors = CardDefaults.cardColors().copy(containerColor = SenyOrangeDeep),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = symbol,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }
            }
        }

        // Category tabs (simplified as row of chips)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            categories.forEach { (cat, _) ->
                val selected = cat == selectedCategory
                Card(
                    onClick = { selectedCategory = cat },
                    colors = CardDefaults.cardColors().copy(
                        containerColor = if (selected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.surfaceVariant
                    ),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text(
                        text = cat,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        style = MaterialTheme.typography.labelLarge,
                        color = if (selected) MaterialTheme.colorScheme.onPrimary
                        else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Symbol grid (PECS-style)
        val symbols = categories.find { it.first == selectedCategory }?.second.orEmpty()
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(symbols) { symbol ->
                Card(
                    onClick = {
                        selectedSymbols.add(symbol)
                        sentence = selectedSymbols.joinToString(" ")
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(72.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors()
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                            text = symbol,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
            // Speak button (Text-to-Speech) – gradient style
            com.aac.ai_integratedaacapplication.ui.components.SenyGradientButton(
                text = "Speak",
                onClick = { /* TTS: speak sentence */ },
                modifier = Modifier.padding(16.dp),
                showArrow = false
            )
        }
    }
}
