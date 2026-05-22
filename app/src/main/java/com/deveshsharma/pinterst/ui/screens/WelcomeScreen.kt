package com.deveshsharma.pinterst.ui.screens

import android.content.Intent
import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.deveshsharma.pinterst.R
import com.deveshsharma.pinterst.SigninActivity
import com.deveshsharma.pinterst.SignupActivity
import com.deveshsharma.pinterst.ui.theme.AppBlack
import com.deveshsharma.pinterst.ui.theme.AppGray
import com.deveshsharma.pinterst.ui.theme.AppLightGray
import com.deveshsharma.pinterst.ui.theme.AppWhite
import com.deveshsharma.pinterst.ui.theme.BrandPink
import com.deveshsharma.pinterst.ui.theme.GradientEnd
import com.deveshsharma.pinterst.ui.theme.GradientStart

@Composable
fun WelcomeScreen() {
    val context = LocalContext.current
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    // Vibrant gradient matching the image
    val primaryGradient = Brush.horizontalGradient(
        colors = listOf(GradientStart, GradientEnd)
    )

    Box(modifier = Modifier
        .fillMaxSize()
        .background(AppBlack)) {

        Image(
            painter = painterResource(id = R.drawable.brand_logo),
            contentDescription = null,
            modifier = Modifier.fillMaxSize().alpha(0.5f),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Color.Transparent, AppBlack.copy(alpha = 0.8f), AppBlack),
                        startY = 300f
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 30.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = if (isLandscape) Arrangement.Top else Arrangement.Center
        ) {
            if (isLandscape) Spacer(modifier = Modifier.height(20.dp))

            // Logo
            Image(
                painter = painterResource(id = R.drawable.brand_logo),
                contentDescription = "Pinora Logo",
                modifier = Modifier.size(if (isLandscape) 80.dp else 120.dp)
            )

            Text(
                text = "Pinora",
                fontSize = 42.sp,
                color = AppWhite,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Box(modifier = Modifier
                .width(30.dp)
                .height(3.dp)
                .background(primaryGradient, RoundedCornerShape(2.dp)))

            Spacer(modifier = Modifier.height(20.dp))

            TaglineText("Discover ", "ideas.")
            TaglineText("Share ", "moments.")

            Spacer(modifier = Modifier.height(30.dp))

            // Pagination Dots (Visual only)
            Row {
                Dot(active = true, gradient = primaryGradient)
                Dot(active = false)
                Dot(active = false)
            }

            Spacer(modifier = Modifier.height(if (isLandscape) 20.dp else 60.dp))

            // 4. Buttons
            Button(
                onClick = { context.startActivity(Intent(context, SignupActivity::class.java)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .background(primaryGradient, RoundedCornerShape(28.dp)),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
            ) {
                Text("Get Started", color = AppWhite, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            }

            TextButton(
                onClick = { context.startActivity(Intent(context, SigninActivity::class.java)) },
                modifier = Modifier.padding(10.dp)
                .align(Alignment.CenterHorizontally)
                    .fillMaxWidth()
            ) {
                Text("Log In", color = AppLightGray, fontSize = 16.sp)
            }

            if (isLandscape) Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun TaglineText(prefix: String, highlighted: String) {
    Text(
        text = buildAnnotatedString {
            append(prefix)
            withStyle(style = SpanStyle(color = BrandPink)) { // Pinkish color
                append(highlighted)
            }
        },
        color = AppWhite,
        fontSize = 18.sp
    )
}

@Composable
fun Dot(active: Boolean, gradient: Brush? = null) {
    Box(
        modifier = Modifier
            .padding(4.dp)
            .size(8.dp)
            .clip(RoundedCornerShape(50))
            .background(if (active) Color.Transparent else AppGray.copy(alpha = 0.5f))
            .then(if (active && gradient != null) Modifier.background(gradient) else Modifier)
    )
}