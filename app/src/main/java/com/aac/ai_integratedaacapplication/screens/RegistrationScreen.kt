package com.aac.ai_integratedaacapplication.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aac.ai_integratedaacapplication.ui.components.SenyGradientBackground
import com.aac.ai_integratedaacapplication.ui.components.SenyGradientButton
import com.aac.ai_integratedaacapplication.ui.theme.SenyOrange
import com.aac.ai_integratedaacapplication.ui.theme.SenyTextDark
import com.aac.ai_integratedaacapplication.ui.theme.SenyTextGray
import com.aac.ai_integratedaacapplication.ui.theme.SenyYellow

@Composable
fun RegistrationScreen(
    onAccountCreated: () -> Unit
) {
    var step by rememberSaveable { mutableIntStateOf(1) }
    var name by rememberSaveable { mutableStateOf("") }
    var age by rememberSaveable { mutableStateOf("") }
    var emailOrMobile by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }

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
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 24.dp)
                    .clip(MaterialTheme.shapes.extraLarge)
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Minimal step indicator – dots (1 of 4)
                StepDots(currentStep = step, totalSteps = 4)
                Spacer(modifier = Modifier.height(20.dp))
                // Modern icon – no "CLIPART" text
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(SenyYellow, SenyOrange)
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "✦",
                        color = androidx.compose.ui.graphics.Color.White,
                        fontSize = 28.sp
                    )
                }
                Spacer(modifier = Modifier.height(24.dp))

                when (step) {
                    1 -> StepContent(title = "Enter your name") {
                        OutlinedTextField(
                            value = name,
                            onValueChange = { name = it },
                            placeholder = { Text("Your name", color = SenyTextGray) },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = SenyOrange,
                                unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                                focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.2f),
                                cursorColor = SenyOrange,
                                focusedTextColor = SenyTextDark,
                                unfocusedTextColor = SenyTextDark
                            )
                        )
                    }
                    2 -> StepContent(title = "Enter your age") {
                        OutlinedTextField(
                            value = age,
                            onValueChange = { age = it },
                            placeholder = { Text("Age", color = SenyTextGray) },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            shape = RoundedCornerShape(16.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = SenyOrange,
                                unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                                focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.2f),
                                cursorColor = SenyOrange,
                                focusedTextColor = SenyTextDark,
                                unfocusedTextColor = SenyTextDark
                            )
                        )
                    }
                    3 -> StepContent(title = "Email or mobile number") {
                        OutlinedTextField(
                            value = emailOrMobile,
                            onValueChange = { emailOrMobile = it },
                            placeholder = { Text("Email or phone", color = SenyTextGray) },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                            shape = RoundedCornerShape(16.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = SenyOrange,
                                unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                                focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.2f),
                                cursorColor = SenyOrange,
                                focusedTextColor = SenyTextDark,
                                unfocusedTextColor = SenyTextDark
                            )
                        )
                    }
                    4 -> StepContent(title = "Create a password") {
                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            placeholder = { Text("Password", color = SenyTextGray) },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            visualTransformation = PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                            shape = RoundedCornerShape(16.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = SenyOrange,
                                unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                                focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.2f),
                                cursorColor = SenyOrange,
                                focusedTextColor = SenyTextDark,
                                unfocusedTextColor = SenyTextDark
                            )
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                "8–10 characters",
                                style = MaterialTheme.typography.bodySmall,
                                color = SenyTextGray
                            )
                            Text(
                                "Number and a symbol",
                                style = MaterialTheme.typography.bodySmall,
                                color = SenyTextGray
                            )
                            Text(
                                "Uppercase and lowercase",
                                style = MaterialTheme.typography.bodySmall,
                                color = SenyTextGray
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(28.dp))
                if (step < 4) {
                    SenyGradientButton(
                        text = "Next",
                        onClick = { step++ },
                        showArrow = true
                    )
                } else {
                    SenyGradientButton(
                        text = "Create account",
                        onClick = onAccountCreated,
                        showArrow = false
                    )
                }
            }
        }
    }
}

@Composable
private fun StepDots(
    currentStep: Int,
    totalSteps: Int
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(totalSteps) { index ->
            val isActive = index + 1 == currentStep
            Box(
                modifier = Modifier
                    .then(
                        if (isActive) Modifier
                            .width(24.dp)
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(SenyOrange)
                        else Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
                    )
            )
        }
    }
}

@Composable
private fun StepContent(
    title: String,
    content: @Composable () -> Unit
) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.SemiBold,
        color = SenyTextDark,
        letterSpacing = (-0.3).sp
    )
    Spacer(modifier = Modifier.height(20.dp))
    content()
}
