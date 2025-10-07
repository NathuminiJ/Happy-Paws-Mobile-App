package com.example.happypawspets.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onNavigateToLogin: () -> Unit = {}
) {
    var isAnimating by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(500)
        isAnimating = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFF8C00), // Vibrant orange
                        Color(0xFFFF7F00)  // Slightly darker orange
                    )
                )
            )
            .drawBehind {
                drawFloatingElements(this)
            }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Animated puppy illustration placeholder
            Box(
                modifier = Modifier
                    .size(200.dp)
                    .scale(if (isAnimating) 1f else 0.8f)
                    .drawBehind {
                        drawPuppyIllustration(this)
                    }
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Main headline
            Text(
                text = "Your Pet's\nFavorite Place",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1A1A1A), // Dark navy/black
                textAlign = TextAlign.Center,
                lineHeight = 38.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Subtext
            Text(
                text = "Find everything you need for happy tails\nand purrs, all in one place.",
                fontSize = 16.sp,
                color = Color(0xFF4A4A4A), // Medium-light gray
                textAlign = TextAlign.Center,
                lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.height(64.dp))

            // CTA Button
            Button(
                onClick = onNavigateToLogin,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE8610A) // Slightly darker orange for contrast
                ),
                shape = RoundedCornerShape(16.dp),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 8.dp,
                    pressedElevation = 4.dp
                )
            ) {
                Text(
                    text = "Shop Now",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }
        }
    }
}

// Simple puppy illustration using compose drawing
private fun drawPuppyIllustration(drawScope: DrawScope) {
    with(drawScope) {
        val centerX = size.width / 2
        val centerY = size.height / 2

        // Body (main oval)
        drawOval(
            color = Color(0xFFCD853F), // Sandy brown color
            topLeft = Offset(centerX - 60, centerY - 30),
            size = androidx.compose.ui.geometry.Size(120f, 80f)
        )

        // Head (circle)
        drawCircle(
            color = Color(0xFFDEB887), // Burlywood color
            radius = 40f,
            center = Offset(centerX, centerY - 50)
        )

        // Ears
        drawOval(
            color = Color(0xFFBC8F8F), // Rosy brown
            topLeft = Offset(centerX - 55, centerY - 75),
            size = androidx.compose.ui.geometry.Size(25f, 35f)
        )
        drawOval(
            color = Color(0xFFBC8F8F),
            topLeft = Offset(centerX + 30, centerY - 75),
            size = androidx.compose.ui.geometry.Size(25f, 35f)
        )

        // Eyes
        drawCircle(
            color = Color.Black,
            radius = 5f,
            center = Offset(centerX - 15, centerY - 55)
        )
        drawCircle(
            color = Color.Black,
            radius = 5f,
            center = Offset(centerX + 15, centerY - 55)
        )

        // Nose
        drawCircle(
            color = Color.Black,
            radius = 3f,
            center = Offset(centerX, centerY - 40)
        )

        // Tail (curved line effect)
        drawCircle(
            color = Color(0xFFCD853F),
            radius = 8f,
            center = Offset(centerX + 70, centerY - 10)
        )
    }
}

// Floating decorative elements
private fun drawFloatingElements(drawScope: DrawScope) {
    with(drawScope) {
        // Floating bone
        drawOval(
            color = Color(0x33FFFFFF),
            topLeft = Offset(50f, 150f),
            size = androidx.compose.ui.geometry.Size(30f, 15f)
        )

        // Floating ball
        drawCircle(
            color = Color(0x33FFFFFF),
            radius = 15f,
            center = Offset(size.width - 80, 200f)
        )

        // Floating toy
        drawOval(
            color = Color(0x33FFFFFF),
            topLeft = Offset(80f, size.height - 200f),
            size = androidx.compose.ui.geometry.Size(25f, 25f)
        )

        // More floating elements
        drawCircle(
            color = Color(0x22FFFFFF),
            radius = 10f,
            center = Offset(size.width - 120, size.height - 150f)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    SplashScreen()
}
