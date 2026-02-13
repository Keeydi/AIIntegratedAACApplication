package com.aac.ai_integratedaacapplication.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aac.ai_integratedaacapplication.ui.components.SenyGradientBackground
import com.aac.ai_integratedaacapplication.ui.components.SenyGradientButton
import com.aac.ai_integratedaacapplication.ui.theme.SenyOrange
import com.aac.ai_integratedaacapplication.ui.theme.SenyTextDark
import com.aac.ai_integratedaacapplication.ui.theme.SenyYellow

@Composable
fun LanguageSelectionScreen(
    onNext: () -> Unit,
    onEnglish: () -> Unit = {},
    onFilipino: () -> Unit = {}
) {
    SenyGradientBackground {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(28.dp)
                    .clip(MaterialTheme.shapes.extraLarge)
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Modern icon – globe-style placeholder (no "CLIPART" text)
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(SenyYellow, SenyOrange)
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "◉",
                        color = androidx.compose.ui.graphics.Color.White,
                        fontSize = 36.sp
                    )
                }
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "Select your language",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = SenyTextDark,
                    letterSpacing = (-0.3).sp
                )
                Spacer(modifier = Modifier.height(24.dp))
                // Language options – clean cards with subtle border
                LanguageOption(
                    emoji = "🇵🇭",
                    label = "Filipino",
                    onClick = onFilipino
                )
                Spacer(modifier = Modifier.height(12.dp))
                LanguageOption(
                    emoji = "🇺🇸",
                    label = "English",
                    onClick = onEnglish
                )
                Spacer(modifier = Modifier.height(28.dp))
                SenyGradientButton(
                    text = "Next",
                    onClick = onNext,
                    showArrow = true
                )
            }
        }
    }
}

@Composable
private fun LanguageOption(
    emoji: String,
    label: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            ),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            Text(
                text = emoji,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.size(16.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
                color = SenyTextDark
            )
        }
    }
}
