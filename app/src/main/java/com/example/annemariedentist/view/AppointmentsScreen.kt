package com.example.annemariedentist.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

data class Aftale(
    val titel: String,
    val dato: String,
    val tidspunkt: String,
    val kommende: Boolean = true
)

val aftaler = listOf(
    Aftale("Visdomstand",  "06/07/26", "10:00", kommende = true),
    Aftale("Check up",     "01/01/27", "09:30", kommende = false),
    Aftale("Check up",     "06/04/27", "10:00", kommende = false)
)

@Composable
fun AppointmentsScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BlueMain)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        // ── Tilbage-knap ──────────────────────────────────────────
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector        = Icons.Default.ArrowBack,
                    contentDescription = "Tilbage",
                    tint               = Color.White
                )
            }
            Text(
                text     = "Back",
                color    = Color.White,
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // ── Titel ─────────────────────────────────────────────────
        Text(
            text       = "Dine aftaler",
            color      = Color.White,
            fontSize   = 26.sp,
            fontWeight = FontWeight.Bold,
            modifier   = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // ── Kalender (simpel uge-visning) ─────────────────────────
        KalenderKort()

        Spacer(modifier = Modifier.height(12.dp))

        // ── Aftalekort ────────────────────────────────────────────
        aftaler.forEach { aftale ->
            AftalekortItem(aftale)
            Spacer(modifier = Modifier.height(10.dp))
        }

        Spacer(modifier = Modifier.height(8.dp))

        // ── Book ny aftale-knap ───────────────────────────────────
        Button(
            onClick  = { },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape  = RoundedCornerShape(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White
            )
        ) {
            Text(
                text       = "+ Book ny aftale",
                color      = BlueMain,
                fontSize   = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}

// ── Kalender-kort ─────────────────────────────────────────────────
@Composable
fun KalenderKort() {

    val dage    = listOf("M", "T", "O", "T", "F", "L", "S")
    val numre   = listOf("30", "1", "2", "3", "4", "5", "6")
    val iDagIdx = 1 // Tirsdag d. 1 er fremhævet — tilpas til faktisk dato

    Card(
        shape  = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text       = "Juli 2026",
                color      = BlueMain,
                fontSize   = 14.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                dage.forEach { dag ->
                    Text(
                        text     = dag,
                        fontSize = 11.sp,
                        color    = Color.Gray
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                numre.forEachIndexed { index, num ->
                    if (index == iDagIdx) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier         = Modifier
                                .size(28.dp)
                                .background(BlueMain, shape = RoundedCornerShape(50))
                        ) {
                            Text(
                                text     = num,
                                color    = Color.White,
                                fontSize = 12.sp
                            )
                        }
                    } else {
                        Text(
                            text     = num,
                            fontSize = 12.sp,
                            color    = if (index == 0) Color.LightGray else Color.DarkGray
                        )
                    }
                }
            }
        }
    }
}

// ── Enkelt aftalekort ─────────────────────────────────────────────
@Composable
fun AftalekortItem(aftale: Aftale) {

    Card(
        shape  = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {

            // Blå venstreklant – kun på kommende aftale
            if (aftale.kommende) {
                Box(
                    modifier = Modifier
                        .width(5.dp)
                        .height(80.dp)
                        .background(
                            BlueMain,
                            shape = RoundedCornerShape(topStart = 20.dp, bottomStart = 20.dp)
                        )
                )
            }

            Column(
                modifier = Modifier
                    .padding(
                        start  = if (aftale.kommende) 14.dp else 20.dp,
                        top    = 14.dp,
                        bottom = 14.dp,
                        end    = 20.dp
                    )
                    .fillMaxWidth()
            ) {
                Text(
                    text       = aftale.titel,
                    fontSize   = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color      = BlueDark
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text     = "${aftale.dato} · ${aftale.tidspunkt}",
                    fontSize = 13.sp,
                    color    = Color.Gray
                )
                if (aftale.kommende) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text     = "Anne-Marie Dabelsteen",
                        fontSize = 12.sp,
                        color    = BlueMain
                    )
                }
            }
        }
    }
}