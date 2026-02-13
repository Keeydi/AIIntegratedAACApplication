package com.aac.ai_integratedaacapplication.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.aac.ai_integratedaacapplication.ui.theme.SenyOrange
import com.aac.ai_integratedaacapplication.ui.theme.SenyOrangeDeep
import com.aac.ai_integratedaacapplication.ui.theme.SenyOrangeRed
import com.aac.ai_integratedaacapplication.ui.theme.SenyWhite
import com.aac.ai_integratedaacapplication.ui.theme.SenyYellow
import com.aac.ai_integratedaacapplication.ui.theme.SenyYellowTop

/** Warm yellow-to-orange vertical gradient background (SenyAruga theme). */
@Composable
fun SenyGradientBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        SenyYellowTop,
                        SenyYellow,
                        SenyOrange,
                        SenyOrangeDeep,
                        SenyOrangeRed
                    )
                )
            ),
        content = content
    )
}

/** White rounded card overlaying the gradient (onboarding/content screens). */
@Composable
fun SenyWhiteCard(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .clip(RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
            .background(SenyWhite)
            .padding(24.dp),
        content = content
    )
}

/** Circular orange/yellow placeholder for logo or clipart. */
@Composable
fun SenyClipartPlaceholder(
    modifier: Modifier = Modifier,
    label: String = "CLIPART"
) {
    Box(
        modifier = modifier
            .size(120.dp)
            .clip(CircleShape)
            .background(
                Brush.verticalGradient(
                    colors = listOf(SenyYellow, SenyOrange)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            color = Color.Black,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold
        )
    }
}

/** Step indicator: horizontal line with numbered circle (e.g. step 1, 2, 3, 4). */
@Composable
fun SenyProgressIndicator(
    step: Int,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .height(4.dp)
                .fillMaxWidth(0.5f)
                .clip(RoundedCornerShape(2.dp))
                .background(Color.Black.copy(alpha = 0.2f)),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .clip(CircleShape)
                    .background(SenyOrange),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "$step",
                    color = SenyWhite,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

/** Orange gradient button with optional right arrow (Next, Begin, Save). */
@Composable
fun SenyGradientButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    showArrow: Boolean = true
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp)
            .clip(RoundedCornerShape(26.dp))
            .background(
                Brush.horizontalGradient(
                    colors = listOf(SenyOrangeDeep, SenyOrange)
                )
            )
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.Center
        ) {
            Text(
                text = text,
                color = SenyWhite,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            if (showArrow) {
                Spacer(modifier = Modifier.padding(start = 8.dp))
                Text(
                    text = "→",
                    color = SenyWhite,
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}
