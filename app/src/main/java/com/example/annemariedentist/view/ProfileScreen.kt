package com.example.annemariedentist.view

import androidx.compose.foundation.background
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

@Composable
fun ProfileScreen(navController: NavController) {

    var notifikationer by remember { mutableStateOf(true) }
    var paamindelser   by remember { mutableStateOf(true) }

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
            modifier          = Modifier.fillMaxWidth()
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

        // ── Avatar + navn ─────────────────────────────────────────
        Column(
            modifier            = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier         = Modifier
                    .size(72.dp)
                    .background(
                        Color.White.copy(alpha = 0.25f),
                        shape = RoundedCornerShape(50)
                    )
            ) {
                Text(
                    text       = "JMN",
                    color      = Color.White,
                    fontSize   = 26.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text       = "Jonas M Nielsen",
                color      = Color.White,
                fontSize   = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text     = "jonas@email.dk",
                color    = Color.White.copy(alpha = 0.6f),
                fontSize = 14.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // ── Stamdata ──────────────────────────────────────────────
        ProfilKort(titel = "Stamdata") {
            ProfilRække(label = "CPR",       værdi = "••••••-••••")
            ProfilRække(label = "Telefon",   værdi = "+45 12 34 56 78")
            ProfilRække(label = "Forsikring", værdi = "Danmark", værdiFarve = BlueMain)
        }

        Spacer(modifier = Modifier.height(12.dp))

        // ── Indstillinger ─────────────────────────────────────────
        ProfilKort(titel = "Indstillinger") {

            Row(
                modifier              = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Text("Notifikationer", fontSize = 15.sp, color = BlueDark)
                Switch(
                    checked         = notifikationer,
                    onCheckedChange = { notifikationer = it },
                    colors          = SwitchDefaults.colors(
                        checkedThumbColor   = Color.White,
                        checkedTrackColor   = BlueMain,
                        uncheckedThumbColor = Color.White,
                        uncheckedTrackColor = Color.LightGray
                    )
                )
            }

            HorizontalDivider(color = Color(0xFFECECEC))

            Row(
                modifier              = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Text("Påmindelser", fontSize = 15.sp, color = BlueDark)
                Switch(
                    checked         = paamindelser,
                    onCheckedChange = { paamindelser = it },
                    colors          = SwitchDefaults.colors(
                        checkedThumbColor   = Color.White,
                        checkedTrackColor   = BlueMain,
                        uncheckedThumbColor = Color.White,
                        uncheckedTrackColor = Color.LightGray
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // ── Log ud-knap ───────────────────────────────────────────
        Button(
            onClick  = { navController.navigate("login") {
                popUpTo(0) { inclusive = true }
            }},
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape  = RoundedCornerShape(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White.copy(alpha = 0.15f)
            ),
            elevation = ButtonDefaults.buttonElevation(0.dp)
        ) {
            Text(
                text       = "Log ud",
                color      = Color(0xFFEF5350),
                fontSize   = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}

// ── Genanvendelig kortwrapper ─────────────────────────────────────
@Composable
fun ProfilKort(titel: String, indhold: @Composable ColumnScope.() -> Unit) {
    Card(
        shape    = RoundedCornerShape(20.dp),
        colors   = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp)) {
            Text(
                text       = titel,
                fontSize   = 12.sp,
                color      = Color.Gray,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(8.dp))
            indhold()
        }
    }
}

// ── Enkelt datarække ─────────────────────────────────────────────
@Composable
fun ProfilRække(
    label:      String,
    værdi:      String,
    værdiFarve: Color = BlueDark
) {
    Row(
        modifier              = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment     = Alignment.CenterVertically
    ) {
        Text(label, fontSize = 15.sp, color = Color.Gray)
        Text(værdi, fontSize = 15.sp, color = værdiFarve, fontWeight = FontWeight.Medium)
    }
    HorizontalDivider(color = Color(0xFFECECEC))
}