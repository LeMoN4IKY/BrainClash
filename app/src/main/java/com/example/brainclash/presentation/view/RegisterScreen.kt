package com.example.brainclash.presentation.view

import android.R.attr.fontFamily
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
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.layout
import androidx.compose.ui.unit.offset
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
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


private data class textField(
    val value: String,
    val text: String,
    val onValueChange: (String) -> Unit,
    val password: Boolean = false
)
@Composable
fun RegisterScreen(controller: NavController, sessionManager: SessionManager, viewModel: AuthViewModel = viewModel())
{
    val context = LocalContext.current

    var name by rememberSaveable { mutableStateOf("") }

    var seName by rememberSaveable { mutableStateOf("") }

    var email by rememberSaveable { mutableStateOf("") }

    var phone by rememberSaveable { mutableStateOf("") }

    var password by rememberSaveable { mutableStateOf("") }

    var confirmPassword by rememberSaveable { mutableStateOf("") }

    var phoneStart by rememberSaveable { mutableStateOf("") }

    val errorMessage by viewModel.errorMessage.collectAsStateWithLifecycle()

    errorMessage?.let {
        LaunchedEffect(errorMessage)
        {
            Toast.makeText(context, errorMessage, Toast.LENGTH_SHORT).show()
            viewModel.clearPassword()
        }
    }
    val focusManager = LocalFocusManager.current


    val listTopTextField = listOf(
        textField(name, "Full Name",  {name = it}),
        textField(seName, "User Name", {seName = it})
    )

    val listBottomTextField = listOf(
        textField(email, "Email", {email = it}),
        textField(password,"Password", {password = it},true),
        textField(confirmPassword, "Confirm Password", {confirmPassword = it},true))

    Column(Modifier
        .fillMaxSize()
        .background(White)
        .clickable(
        interactionSource = remember { MutableInteractionSource() },
        indication = null
    ) { focusManager.clearFocus() })
    {
        Column(
            Modifier.fillMaxWidth().weight(1f).verticalScroll(
                rememberScrollState()
            )
        )
        {
            Column(Modifier.fillMaxWidth().padding(horizontal = 27.dp))
            {
                Image(
                    painter = painterResource(R.drawable.register),
                    contentDescription = null,
                    contentScale = ContentScale.FillWidth,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Column(Modifier.fillMaxWidth().padding(horizontal = 52.dp))
            {

                Spacer(Modifier.height(20.dp))

                Text(
                    "Create Account", color = PinkLight,
                    fontSize = 26.sp, fontWeight = FontWeight.ExtraBold,
                    fontFamily = Poppins
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    "Hi, kindly fill in the form to proceed\ncombat", color = Dark,
                    fontSize = 14.sp,
                    fontFamily = Poppins
                )

                Spacer(Modifier.height(20.dp))

                listTopTextField.forEach { (value, text, onValueChange, isPassword) ->
                    DryTextField(
                        value = value,
                        onValueChange = onValueChange,
                        text = text,
                        isPassword = isPassword
                    )

                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                )
                {
                    DryTextField(
                        value = phoneStart,
                        onValueChange = { phoneStart = it },
                        text = "+234",
                        isPassword = false,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(0.3f)

                    )

                    DryTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        text = "Your Phone",
                        isPassword = false,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(0.7f)

                    )
                }

                listBottomTextField.forEach { (value, text, onValueChange, isPassword) ->
                    DryTextField(
                        value = value,
                        onValueChange = onValueChange,
                        text = text,
                        isPassword = isPassword
                    )

                }

                Spacer(Modifier.height(40.dp))

            }
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally)
        {
            DryButton(
                onClick = {
                    if (password != confirmPassword){
                        Toast.makeText(context, "Пароли не совпадают", Toast.LENGTH_LONG).show()
                    }
                    else {
                        viewModel.register(
                            name.trim(), email.trim(), password.trim(),
                            onSuccess = {
                                name = ""
                                seName = ""
                                email = ""
                                password = ""
                                confirmPassword = ""
                                phone = ""
                                phoneStart = ""
                                controller.navigate("LandingScreen") {
                                    popUpTo("RegisterScreen") {
                                        inclusive = true
                                    }
                                }
                            }, sessionManager = sessionManager
                        )

                    }
                },
                text = "Create Account",
                modifier = Modifier.padding(horizontal = 40.dp)
            )

            Spacer(Modifier.height(23.dp))

            Text("Connect With:" , color = PinkLight, fontSize = 14.sp,
                fontWeight = FontWeight.ExtraBold, lineHeight = 7.sp,
                fontFamily = Poppins)

            Spacer(Modifier.height(7.dp))

            Row(verticalAlignment = Alignment.CenterVertically)
            {
                Box(
                    Modifier.size(35.dp).clip(CircleShape).background(googleButton)
                        .clickable(onClick = {}),
                    contentAlignment = Alignment.Center
                )
                {
                    Image(
                        painter = painterResource(R.drawable.google),
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(Modifier.width(15.dp))

                Box(
                    Modifier.size(35.dp).clip(CircleShape).background(facebookButton)
                        .clickable(onClick = {}),
                    contentAlignment = Alignment.Center

                )
                {
                    Image(
                        painter = painterResource(R.drawable.facebook),
                        contentDescription = null,
                        modifier = Modifier.size(15.dp)
                    )
                }

            }

            Spacer(Modifier.height(24.dp))

            Text("Already have an account?", color = Dark, fontSize = 12.sp,
                lineHeight = 10.sp,
                fontFamily = Poppins,
                fontWeight = FontWeight.Normal)

            Text(
                "Login", color = PinkLight, fontSize = 12.sp, fontWeight = FontWeight.Bold,
                fontFamily = Poppins,
                modifier = Modifier.clickable { controller.navigate("LoginScreen") }
            )
        }
    }

}
