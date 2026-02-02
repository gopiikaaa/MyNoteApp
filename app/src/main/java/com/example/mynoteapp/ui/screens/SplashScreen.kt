package com.example.mynoteapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.mynoteapp.R
import com.example.mynoteapp.ui.theme.PurpleGrey80
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController) {

    LaunchedEffect(Unit) {
        delay(3000)
        navController.navigate("home") {
            popUpTo("splash") { inclusive = true }
        }
    }

    val colorScheme = MaterialTheme.colorScheme

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PurpleGrey80)
            .systemBarsPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.weight(1f))

            // App name
            Text(
                text = "Notezy",
                style = MaterialTheme.typography.displayLarge.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                ),
                color = colorScheme.onTertiary
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Smart notes for smart ideas",
                style = MaterialTheme.typography.bodyMedium,
                color = colorScheme.onPrimary
            )

            Spacer(modifier = Modifier.height(36.dp))

            // Illustration
            Image(
                painter = painterResource(id = R.drawable.notzey),
                contentDescription = "Notes Illustration",
                modifier = Modifier
                    .height(220.dp)
                    .fillMaxWidth(),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(36.dp))

            // Emphasis text
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = colorScheme.surface,
                tonalElevation = 2.dp
            ) {
                Text(
                    text = "All your ideas in one place",
                    style = MaterialTheme.typography.titleMedium,
                    color = colorScheme.primary,
                    modifier = Modifier.padding(
                        horizontal = 28.dp,
                        vertical = 16.dp
                    )
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "Getting things ready…",
                style = MaterialTheme.typography.labelMedium,
                color = colorScheme.tertiary,
                modifier = Modifier.padding(bottom = 24.dp)
            )
        }
    }
}
