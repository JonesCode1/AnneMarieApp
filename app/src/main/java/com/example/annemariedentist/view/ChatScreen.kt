package com.example.annemariedentist.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

data class Besked(
    val tekst: String,
    val fraKlinik: Boolean
)

@Composable
fun ChatScreen(navController: NavController) {

    var inputTekst by remember { mutableStateOf("") }
    val beskeder   = remember {
        mutableStateListOf(
            Besked("Hej! Hvad kan vi hjælpe dig med?", fraKlinik = true),
            Besked("Jeg vil gerne booke en tid til kontrol", fraKlinik = false),
            Besked("Selvfølgelig! Vi har ledige tider i uge 28. Passer mandag d. 7/7 kl. 10:00?", fraKlinik = true)
        )
    }

    val listState  = rememberLazyListState()
    val scope      = rememberCoroutineScope()

    fun sendBesked() {
        val tekst = inputTekst.trim()
        if (tekst.isEmpty()) return
        beskeder.add(Besked(tekst, fraKlinik = false))
        inputTekst = ""
        scope.launch {
            listState.animateScrollToItem(beskeder.lastIndex)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BlueMain)
    ) {

        // ── Topbar ────────────────────────────────────────────────
        Row(
            modifier         = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector        = Icons.Default.ArrowBack,
                    contentDescription = "Tilbage",
                    tint               = Color.White
                )
            }
            Text(
                text       = "Kontakt klinikken",
                color      = Color.White,
                fontSize   = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // ── Beskedliste ───────────────────────────────────────────
        LazyColumn(
            state          = listState,
            modifier       = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(beskeder) { besked ->
                BeskedBoble(besked)
            }
        }

        // ── Input-felt ────────────────────────────────────────────
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0x30000000))
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TextField(
                value         = inputTekst,
                onValueChange = { inputTekst = it },
                placeholder   = {
                    Text(
                        "Skriv en besked...",
                        color    = Color.White.copy(alpha = 0.5f),
                        fontSize = 14.sp
                    )
                },
                modifier = Modifier.weight(1f),
                shape    = RoundedCornerShape(24.dp),
                colors   = TextFieldDefaults.colors(
                    focusedContainerColor   = Color.White.copy(alpha = 0.2f),
                    unfocusedContainerColor = Color.White.copy(alpha = 0.2f),
                    focusedTextColor        = Color.White,
                    unfocusedTextColor      = Color.White,
                    focusedIndicatorColor   = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor             = Color.White
                ),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                keyboardActions = KeyboardActions(onSend = { sendBesked() }),
                singleLine      = true
            )

            IconButton(
                onClick  = { sendBesked() },
                modifier = Modifier
                    .size(48.dp)
                    .background(Color.White, shape = RoundedCornerShape(50))
            ) {
                Icon(
                    imageVector        = Icons.Default.Send,
                    contentDescription = "Send",
                    tint               = BlueMain
                )
            }
        }
    }
}

// ── Beskedboble ───────────────────────────────────────────────────
@Composable
fun BeskedBoble(besked: Besked) {
    Row(
        modifier              = Modifier.fillMaxWidth(),
        horizontalArrangement = if (besked.fraKlinik) Arrangement.Start else Arrangement.End
    ) {
        Card(
            shape    = RoundedCornerShape(
                topStart     = 16.dp,
                topEnd       = 16.dp,
                bottomStart  = if (besked.fraKlinik) 4.dp else 16.dp,
                bottomEnd    = if (besked.fraKlinik) 16.dp else 4.dp
            ),
            colors   = CardDefaults.cardColors(
                containerColor = if (besked.fraKlinik)
                    Color.White.copy(alpha = 0.2f)
                else
                    Color.White
            ),
            modifier = Modifier.widthIn(max = 260.dp)
        ) {
            Text(
                text      = besked.tekst,
                color     = if (besked.fraKlinik) Color.White else BlueDark,
                fontSize  = 14.sp,
                modifier  = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                lineHeight = 20.sp
            )
        }
    }
}