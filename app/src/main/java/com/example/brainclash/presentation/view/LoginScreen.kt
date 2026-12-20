package com.example.brainclash.presentation.view

import android.R.attr.name
import android.R.attr.password
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.brainclash.data.SessionManager
import com.example.brainclash.presentation.viewModel.AuthViewModel
import com.example.uikit.Dark
import com.example.uikit.DryButton
import com.example.uikit.DryTextField
import com.example.uikit.PinkLight
import com.example.uikit.Poppins
import com.example.uikit.R
import com.example.uikit.White
import com.example.uikit.facebookButton
import com.example.uikit.googleButton


private data class classTextField(
    val value: String,
    val text: String,
    val onValueChange: (String) -> Unit,
    val password: Boolean = false
)
@Composable
fun LoginScreen(controller: NavController, viewModel: AuthViewModel = viewModel(), sessionManager: SessionManager){


    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable {mutableStateOf("") }

    var showRecoveryNotice by remember { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current
     val listTextField = listOf(
         classTextField(
        email, "Email", {email = it}
     ),

         classTextField(
             password, "Password", {password = it}, password = true
         )

     )

    val errorMessage by viewModel.errorMessage.collectAsStateWithLifecycle()
    val context = LocalContext.current

    errorMessage?.let {
        LaunchedEffect(errorMessage)
        {
            Toast.makeText(context, errorMessage, Toast.LENGTH_SHORT).show()
            viewModel.clearPassword()
        }
    }


    Column(modifier = Modifier
        .fillMaxSize()
        .background(color = White)
        .verticalScroll(rememberScrollState())
        .clickable(
            interactionSource = remember { MutableInteractionSource() },
            indication = null
        )
        {
            focusManager.clearFocus()
        }) {

        Spacer(Modifier.height(100.dp))

        Image(
            painter = painterResource(R.drawable.loginscreen),
            contentDescription = null,
            contentScale = ContentScale.FillWidth,
            modifier = Modifier.fillMaxWidth().align(Alignment.Start).padding(end = 50.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 50.dp),
        )
        {


            Spacer(Modifier.height(40.dp))

            Text(
                "Welcome Back!",
                color = PinkLight,
                fontSize = 25.sp,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = Poppins
            )


            Spacer(Modifier.height(25.dp))
            Text("Hi, Kindly login to continue battle", color = Dark,
                fontFamily = Poppins)

            Spacer(Modifier.height(30.dp))

            listTextField.forEach { (value, text, onValueChange, isPassword) ->
                DryTextField(
                    value = value,
                    onValueChange = onValueChange,
                    text = text,
                    isPassword = isPassword
                )
            }


            Text(
                text = "Forgot Password?",
                color = Dark,
                fontSize = 12.sp,
                fontWeight = FontWeight.Normal,
                fontFamily = Poppins,
                modifier = Modifier.align(Alignment.End)
                    .clickable {
                        focusManager.clearFocus()
                        showRecoveryNotice = true
                    }
                    .padding(top = 8.dp)
            )
            if (showRecoveryNotice) {
                Text(
                    text = "Password recovery is not available yet.",
                    color = Color.Red,
                    fontSize = 12.sp,
                    modifier = Modifier.align(Alignment.End)
                )
            }

            Spacer(Modifier.height(30.dp))

            DryButton(text = "Let’s Combat!", onClick = {

                viewModel.login(
                    email = email.trim(), password = password.trim(),
                    onSuccess = {
                        email = ""
                        password = ""

                        controller.navigate("LandingScreen") {
                            popUpTo("LoginScreen") {
                                inclusive = true
                            }
                        }
                    }, sessionManager = sessionManager
                )


            })

            Spacer(Modifier.height(20.dp))

            Text(
                "Connect With:",
                color = PinkLight,
                fontSize = 14.sp,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = Poppins,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(Modifier.height(5.dp))

            Row(
                Modifier.align(Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically
            )
            {
                Box(
                    modifier = Modifier
                        .size(35.dp)
                        .clip(CircleShape)
                        .clickable(onClick = {})
                        .background(googleButton),
                    contentAlignment = Alignment.Center
                )
                {
                    Image(
                        painter = painterResource(R.drawable.google),
                        contentDescription = null,
                        modifier = Modifier.size(15.dp)
                    )
                }

                Spacer(Modifier.width(15.dp))

                Box(
                    modifier = Modifier
                        .size(35.dp)
                        .clip(CircleShape)
                        .clickable(onClick = {})
                        .background(facebookButton),
                    contentAlignment = Alignment.Center
                )
                {
                    Image(
                        painter = painterResource(R.drawable.facebook),
                        contentDescription = null,
                        modifier = Modifier.size(10.dp)
                    )
                }
            }

            Spacer(Modifier.height(25.dp))

            Text(
                "Don’t have an account?",
                fontSize = 12.sp,
                color = Dark,
                fontWeight = FontWeight.Normal,
                modifier = Modifier.align(Alignment.CenterHorizontally),
                lineHeight = 12.sp,
                fontFamily = Poppins
            )



            Text(
                "Create Account",
                color = PinkLight,
                fontSize = 12.sp,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = Poppins,
                modifier = Modifier.align(Alignment.CenterHorizontally).clickable(onClick = {
                    controller.navigate("RegisterScreen")
                })
            )


        }
    }

}
