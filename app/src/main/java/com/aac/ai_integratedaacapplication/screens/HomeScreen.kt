package com.aac.ai_integratedaacapplication.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import com.aac.ai_integratedaacapplication.ui.theme.SenyOrange
import com.aac.ai_integratedaacapplication.ui.theme.SenyWhite
import com.aac.ai_integratedaacapplication.ui.theme.SenyYellow

@Composable
fun HomeScreen(
    onTalkNow: () -> Unit,
    onDashboard: () -> Unit,
    onSettings: () -> Unit,
    onQuit: () -> Unit
) {
    SenyGradientBackground {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(28.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Modern logo mark – gradient circle, no "LOGO" text
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    SenyWhite.copy(alpha = 0.95f),
                                    SenyWhite.copy(alpha = 0.75f)
                                )
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "✦",
                        color = SenyOrange,
                        fontSize = 36.sp
                    )
                }
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = "SenyAruga",
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = SenyWhite,
                    letterSpacing = (-0.5).sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Trust us with your communication.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = SenyWhite.copy(alpha = 0.9f),
                    letterSpacing = 0.2.sp
                )
                Spacer(modifier = Modifier.height(36.dp))
                MenuButton(label = "Talk now", showArrow = true, onClick = onTalkNow)
                Spacer(modifier = Modifier.height(12.dp))
                MenuButton(label = "Dashboard", onClick = onDashboard)
                Spacer(modifier = Modifier.height(12.dp))
                MenuButton(label = "Settings", onClick = onSettings)
                Spacer(modifier = Modifier.height(12.dp))
                MenuButton(label = "Quit", onClick = onQuit)
            }
        }
    }
}

@Composable
private fun MenuButton(
    label: String,
    onClick: () -> Unit,
    showArrow: Boolean = false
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
        color = SenyWhite,
        shadowElevation = 2.dp
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = if (showArrow) "$label →" else label,
                color = SenyOrange,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 0.2.sp
            )
        }
    }
}
