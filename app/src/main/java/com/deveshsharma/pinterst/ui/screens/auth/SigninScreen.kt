package com.deveshsharma.pinterst.ui.screens.auth

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.RemoveRedEye
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.deveshsharma.pinterst.HomeActivity
import com.deveshsharma.pinterst.R
import com.deveshsharma.pinterst.ui.components.CustomTextField
import com.deveshsharma.pinterst.ui.components.GradientButton
import com.deveshsharma.pinterst.ui.components.OAuthButton
import com.deveshsharma.pinterst.ui.theme.AppBlack
import com.deveshsharma.pinterst.ui.theme.AppWhite
import com.deveshsharma.pinterst.ui.theme.BrandPink
import com.deveshsharma.pinterst.ui.theme.AppLightGray

@Composable
fun SignInScreen(viewModel: AuthViewModel = viewModel()){

    val context = LocalContext.current
    val googleAuthUiClient = remember { GoogleAuthUiClient(context) }

    val scrollState = rememberScrollState(0)
    var email by rememberSaveable {
        mutableStateOf("")
    }
    var password by rememberSaveable {
        mutableStateOf("")
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBlack)
            .verticalScroll(scrollState)
            .padding(bottom = 50.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Box(
            contentAlignment = Alignment.Center,
        ) {
            Image(painter = painterResource(R.drawable.brand_logo), contentDescription = "Brand Logo")
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.align(Alignment.BottomCenter)
            ) {
                Text("Pinora", fontSize = 42.sp, color = AppWhite)
                Text(
                    text = buildAnnotatedString {
                        append("Discover")
                        withStyle(style = SpanStyle( color = BrandPink)) { // Pinkish color
                            append(" ideas ")
                        }
                        append(". Share")
                        withStyle(style = SpanStyle( color = BrandPink)){
                            append(" moments")
                        }
                        append(".")
                    },
                    color = AppWhite
                )

            }

        }

        Column(
            modifier = Modifier.padding(top = 30.dp, bottom = 30.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Welcome Back", fontSize = 20.sp, color = AppWhite)
            Text("Sign in to continue", color  = AppLightGray)
        }
        Column(
            modifier = Modifier.
            fillMaxSize()
                .padding(bottom = 50.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            CustomTextField(
                email,
                {
                    email = it
                },
                "Email",
                leadingIcon = Icons.Default.Email
            )

            Spacer(modifier = Modifier.height(20.dp))

            CustomTextField(password, {
                password = it
            }, "Password",
                leadingIcon = Icons.Default.Lock,
                trailingIcon = Icons.Filled.RemoveRedEye,

            )
            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = buildAnnotatedString {
                    append("")
                    withStyle(style = SpanStyle( color = BrandPink)) { // Pinkish color
                        append("Forgot Password?")
                    }
                },
                color = AppWhite,
                fontSize = 16.sp,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth(0.8f)
            )
            Spacer(modifier = Modifier.height(20.dp))
            GradientButton("Sign In") {
                viewModel.onSignIn(email, password){
                    context.startActivity(Intent(context, HomeActivity::class.java))
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
            Text("OR", color =  AppWhite)
            Spacer(modifier = Modifier.height(10.dp))
            OAuthButton("Sign in with Google"){
                viewModel.onGoogleSignUp(googleAuthUiClient) {
                    context.startActivity(Intent(context, HomeActivity::class.java))
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            OAuthButton("Sign in with Github"){
                viewModel.onGithubSignUp(context){
                    context.startActivity(Intent(context, HomeActivity::class.java))
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = buildAnnotatedString {
                    append("Don't have account? ")
                    withStyle(style = SpanStyle( color = BrandPink)) { // Pinkish color
                        append("Sign up")
                    }
                },
                color = AppWhite,
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(0.8f)
            )

        }
    }
}
