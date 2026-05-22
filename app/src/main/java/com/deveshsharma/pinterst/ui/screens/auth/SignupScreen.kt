package com.deveshsharma.pinterst.ui.screens.auth

import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.RemoveRedEye
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
import com.deveshsharma.pinterst.ui.theme.AppGray
import com.deveshsharma.pinterst.ui.theme.AppLightGray
import com.deveshsharma.pinterst.ui.theme.AppWhite
import com.deveshsharma.pinterst.ui.theme.BrandPink

@Composable
fun SignUpScreen(viewModel : AuthViewModel = viewModel()){
    val context = LocalContext.current
    val googleAuthUiClient = remember { GoogleAuthUiClient(context) }

    var scrollState = rememberScrollState(0)
    var username by rememberSaveable {
        mutableStateOf("")
    }
    var error by rememberSaveable() {
        mutableStateOf("")
    }
    var email by rememberSaveable {
        mutableStateOf("")
    }
    var password by rememberSaveable {
        mutableStateOf("")
    }
    var confirmPassword by rememberSaveable {
        mutableStateOf("")
    }
    var agreed by rememberSaveable {
        mutableStateOf(false)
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
            Text("Create your Account", fontSize = 20.sp, color = AppWhite)
            Text("Join Pinora and start sharing inspirations.", color  = AppLightGray)
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 50.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            CustomTextField(
                username,
                {
                    username = it
                },
                "Username",
                leadingIcon = Icons.Default.Face
            )
            Spacer(modifier = Modifier.height(20.dp))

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
                trailingIcon = Icons.Default.Face

            )


            Text(
                text = buildAnnotatedString {
                    append("Password must be ")
                    withStyle(style = SpanStyle( color = BrandPink)) { // Pinkish color
                        append("8 ")
                    }
                    append("Characters")
                },
                color = AppGray,
                fontSize = 10.sp,
                textAlign = TextAlign.Start,
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .padding(start = 20.dp)
            )

            CustomTextField(confirmPassword, {
                confirmPassword = it
            }, "Confirm Password",
                leadingIcon = Icons.Filled.Lock,
                trailingIcon = Icons.Filled.RemoveRedEye

            )

            if (error != ""){
                Text(error, color = Color.Red)
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start,
                modifier = Modifier.fillMaxWidth(0.8f)
            ) {
                Checkbox(agreed, onCheckedChange = { agreed = it })
                Text(
                    text = buildAnnotatedString {
                        append("I agree to ")
                        withStyle(style = SpanStyle(color = BrandPink)){
                            append("Terms of Service")
                        }
                        append(" and ")
                        withStyle(style = SpanStyle(color = BrandPink)){
                            append("Privacy Policy")
                        }
                    },
                    color = AppLightGray,
                    fontSize = 10.sp
                )
            }

            GradientButton("Sign Up") {
                if(password == confirmPassword){
                    viewModel.onFormSignUp(email, password, username){
                        context.startActivity(Intent(context, HomeActivity::class.java))
                    }
                }else{
                    error = "Passwords don't match";
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
            Text("OR", color =  AppWhite)
            Spacer(modifier = Modifier.height(10.dp))
            OAuthButton("Sign up with Google"){
                viewModel.onGoogleSignUp(googleAuthUiClient) {
                    context.startActivity(Intent(context, HomeActivity::class.java))
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            OAuthButton("Sign up with Github"){
                viewModel.onGithubSignUp(context){
                    context.startActivity(Intent(context, HomeActivity::class.java))
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = buildAnnotatedString {
                    append("Already have an Account? ")
                    withStyle(style = SpanStyle( color = BrandPink)) { // Pinkish color
                        append("Sign in")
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
