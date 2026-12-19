package com.legops3.codigos

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

/**
 * A challenge is keyed by its normalized code so the same password is never
 * repeated in one platform cycle, even when it appears in more than one entry.
 */
data class RandomCodeChallenge(
    val id: String,
    val gameTitle: String,
    val code: String,
    val codeName: String,
    val hint: String
)

private fun normalizeRandomChallengeCode(value: String): String =
    value.uppercase().filter(Char::isLetterOrDigit)

private fun normalizeRandomChallengeName(value: String): String =
    value.lowercase().filter(Char::isLetterOrDigit)

private fun makeRandomChallengeHint(item: CodeItem): String {
    var hint = item.description.trim()
    val candidates = buildList {
        add(item.name)
        add(item.name.substringBefore("(").trim())
        add(item.name.substringAfter("(", "").substringBefore(")").trim())
        addAll(item.name.split(Regex("[^\\p{L}\\p{N}]+")))
    }.filter { it.length >= 4 }.distinct().sortedByDescending(String::length)

    candidates.forEach { token ->
        hint = Regex(Regex.escape(token), RegexOption.IGNORE_CASE).replace(hint, "____")
    }

    hint = hint.replace(Regex("\\s+"), " ").trim()
    val sentenceEnd = listOf(hint.indexOf('.'), hint.indexOf('\\n'))
        .filter { it >= 0 }
        .minOrNull()
    if (sentenceEnd != null) hint = hint.substring(0, sentenceEnd).trim()

    return hint.take(118).trim().ifBlank {
        "Este código libera algo especial neste jogo."
    }
}

/** Build one challenge for every unique real password/button sequence. */
fun buildRandomCodeChallengePool(games: List<LegoGame>): List<RandomCodeChallenge> =
    games.asSequence()
        .flatMap { game ->
            game.items.asSequence()
                .filter { it.isDigitavel && !it.isInformationOnly }
                .mapNotNull { item ->
                    val normalizedCode = normalizeRandomChallengeCode(item.code)
                    if (normalizedCode.isBlank()) {
                        null
                    } else {
                        RandomCodeChallenge(
                            id = normalizedCode,
                            gameTitle = game.title,
                            code = item.code.trim(),
                            codeName = item.name,
                            hint = makeRandomChallengeHint(item)
                        )
                    }
                }
        }
        .distinctBy(RandomCodeChallenge::id)
        .toList()

@Composable
fun RandomCodeChallengeDialog(
    challenge: RandomCodeChallenge?,
    accentColor: Color,
    cardColor: Color,
    onDismiss: () -> Unit,
    onNextChallenge: () -> Unit,
    onRestartCycle: () -> Unit,
    onCopy: (String) -> Unit
) {
    var enteredCodeName by remember(challenge?.id) { mutableStateOf("") }
    var codeNameWasChecked by remember(challenge?.id) { mutableStateOf(false) }

    val enteredNameIsCorrect = challenge != null &&
        normalizeRandomChallengeName(enteredCodeName) ==
        normalizeRandomChallengeName(challenge.codeName)

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false
        )
    ) {
        Surface(
            color = Color(0xFF101827),
            shape = RoundedCornerShape(18.dp),
            border = BorderStroke(1.dp, accentColor),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 680.dp)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(11.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "🎯 DESAFIO DE CÓDIGOS",
                        color = accentColor,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Fechar desafio",
                            tint = Color.White
                        )
                    }
                }

                if (challenge == null) {
                    Text(
                        "Você já passou por todos os códigos únicos desta plataforma. Comece um novo ciclo para sortear novamente.",
                        color = Color(0xFFE2E8F0),
                        fontSize = 13.sp,
                        lineHeight = 19.sp
                    )
                    Button(
                        onClick = onRestartCycle,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = accentColor,
                            contentColor = Color(0xFF101827)
                        )
                    ) {
                        Text("Reiniciar ciclo", fontWeight = FontWeight.Bold)
                    }
                } else {
                    Text(
                        challenge.gameTitle,
                        color = Color.White,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Código sorteado — digite este código no jogo:",
                        color = Color(0xFFCBD5E1),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold
                    )

                    Surface(
                        color = cardColor,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.75f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            challenge.code,
                            color = accentColor,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 18.dp)
                        )
                    }

                    OutlinedButton(
                        onClick = { onCopy(challenge.code) },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = accentColor
                        ),
                        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.7f))
                    ) {
                        Icon(
                            imageVector = Icons.Default.ContentCopy,
                            contentDescription = null
                        )
                        Spacer(Modifier.width(7.dp))
                        Text("Copiar código", fontWeight = FontWeight.Bold)
                    }

                    Surface(
                        color = cardColor,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.35f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            "Dica: " + challenge.hint,
                            color = Color(0xFFE2E8F0),
                            fontSize = 13.sp,
                            lineHeight = 19.sp,
                            modifier = Modifier.padding(12.dp)
                        )
                    }

                    OutlinedTextField(
                        value = enteredCodeName,
                        onValueChange = {
                            enteredCodeName = it
                            codeNameWasChecked = false
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Digite o nome deste código") },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            cursorColor = accentColor,
                            focusedBorderColor = accentColor,
                            unfocusedBorderColor = Color(0xFF64748B),
                            focusedLabelColor = accentColor,
                            unfocusedLabelColor = Color(0xFFCBD5E1)
                        )
                    )

                    Button(
                        onClick = { codeNameWasChecked = true },
                        enabled = enteredCodeName.isNotBlank(),
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = accentColor,
                            contentColor = Color(0xFF101827),
                            disabledContainerColor = accentColor.copy(alpha = 0.35f),
                            disabledContentColor = Color(0xFF64748B)
                        )
                    ) {
                        Text("Verificar nome", fontWeight = FontWeight.Bold)
                    }

                    if (codeNameWasChecked) {
                        Text(
                            if (enteredNameIsCorrect) {
                                "Nome correto!"
                            } else {
                                "Não foi dessa vez. Nome correto: " + challenge.codeName
                            },
                            color = if (enteredNameIsCorrect) {
                                Color(0xFF4ADE80)
                            } else {
                                Color(0xFFF87171)
                            },
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Button(
                        onClick = onNextChallenge,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = accentColor,
                            contentColor = Color(0xFF101827)
                        )
                    ) {
                        Text("Próximo desafio", fontWeight = FontWeight.Bold)
                    }
                }

                OutlinedButton(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color.White
                    ),
                    border = BorderStroke(1.dp, accentColor.copy(alpha = 0.8f))
                ) {
                    Text("Fechar")
                }
            }
        }
    }
}
