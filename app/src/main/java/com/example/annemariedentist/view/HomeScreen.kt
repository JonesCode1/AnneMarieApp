package com.example.annemariedentist.view

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

// Farver der matcher din LoginScreen
val BlueMain   = Color(0xFF1565C0)
val BlueDark   = Color(0xFF0D47A1)
val BlueBg     = Color(0xFF3D7CCE)
val LightBg    = Color(0xFFEFF9FC)

// Data til priserne
data class PriceItem(val navn: String, val pris: String)
data class PriceCategory(val titel: String, val items: List<PriceItem>)

val priceData = listOf(
    PriceCategory(
        "🦷 Fyldninger", listOf(
            PriceItem("Lille plastfyldning", "1.100 kr"),
            PriceItem("Stor plastfyldning",  "1.400 kr"),
            PriceItem("Fyldning på fortand", "1.300 kr")
        )
    ),
    PriceCategory(
        "🦷 Rodbehandling", listOf(
            PriceItem("Fortand",      "1.000 kr"),
            PriceItem("Lille kindtand", "2.600 kr"),
            PriceItem("Stor kindtand",  "4.700 kr")
        )
    ),
    PriceCategory(
        "🦷 Kroner & broer", listOf(
            PriceItem("Porcelænskrone", "6.500 kr"),
            PriceItem("Krone",          "8.500 kr"),
            PriceItem("Bro",           "18.000 kr")
        )
    )
)

@Composable
fun HomeScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BlueBg)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        // ── Back knap ────────────────────────────────────────────
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector    = Icons.Default.ArrowBack,
                    contentDescription = "Tilbage",
                    tint           = Color.White
                )
            }
            Text(
                text       = "Back",
                color      = Color.White,
                fontSize   = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // ── Titel ─────────────────────────────────────────────────
        Text(
            text       = "My appointments",
            color      = Color.White,
            fontSize   = 26.sp,
            fontWeight = FontWeight.Bold,
            modifier   = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // ── Aftaler ───────────────────────────────────────────────
        Card(
            shape  = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                listOf(
                    "1.   d. 06/07/26 – Visdomstand",
                    "2.   d. 01/01/27 – Check up",
                    "3.   d. 06/04/27 – Check up"
                ).forEach { aftale ->
                    Text(
                        text     = aftale,
                        fontSize = 15.sp,
                        color    = Color.DarkGray,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // ── Priser ────────────────────────────────────────────────
        Card(
            shape  = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = LightBg),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {

                Text(
                    text       = "Priser",
                    fontSize   = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color      = BlueDark,
                    modifier   = Modifier.align(Alignment.CenterHorizontally)
                )

                Spacer(modifier = Modifier.height(14.dp))

                priceData.forEach { kategori ->
                    AccordionItem(kategori)
                    Spacer(modifier = Modifier.height(10.dp))
                }
            }
        }

        Spacer(modifier = Modifier.height(80.dp))
    }
}

// ── Accordion komponent ───────────────────────────────────────────
@Composable
fun AccordionItem(kategori: PriceCategory) {

    var aaben by remember { mutableStateOf(false) }

    Card(
        shape  = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {

            // Header – klik for at åbne/lukke
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { aaben = !aaben }
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Text(
                    text       = kategori.titel,
                    fontSize   = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color      = BlueDark
                )
                Text(
                    text     = if (aaben) "−" else "+",
                    fontSize = 22.sp,
                    color    = BlueDark
                )
            }

            // Indhold – animeret ud/ind
            AnimatedVisibility(visible = aaben) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(LightBg)
                ) {
                    kategori.items.forEach { item ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = item.navn, color = Color.DarkGray, fontSize = 14.sp)
                            Text(text = item.pris, fontWeight = FontWeight.Bold, color = BlueDark, fontSize = 14.sp)
                        }
                        HorizontalDivider(color = Color(0xFFECECEC), thickness = 1.dp)
                    }
                }
            }
        }
    }
}