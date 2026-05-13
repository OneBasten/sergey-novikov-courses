package com.example.sergey_novikov_courses.ui.login

import android.content.Intent
import android.net.Uri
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sergey_novikov_courses.R
import com.example.sergey_novikov_courses.ui.theme.ButtonGreen
import com.example.sergey_novikov_courses.ui.theme.LightGray
import com.example.sergey_novikov_courses.ui.theme.OkOrange
import com.example.sergey_novikov_courses.ui.theme.VkBlue


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LoginScreen(onLoginSuccess: () -> Unit = {}) {
    var emailState by rememberSaveable {
        mutableStateOf("")
    }
    var passwordState by rememberSaveable {
        mutableStateOf("")
    }

    val context = LocalContext.current
    val focusManager = LocalFocusManager.current

    val isEmailValid = remember(emailState) {
        val emailRegex = Regex("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")
        emailState.isNotEmpty() && emailRegex.matches(emailState)
    }

    val isPasswordValid = passwordState.isNotEmpty()

    val isLoginButtonEnabled = isEmailValid && isPasswordValid

    val filteredEmail = emailState.filter { it !in 'а'..'я' && it !in 'А'..'Я' && it != 'ё' && it != 'Ё' }
    if (filteredEmail != emailState) {
        emailState = filteredEmail
    }

    Surface(
        color = Color.Black,
        modifier = Modifier
            .fillMaxSize()
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) {
                focusManager.clearFocus()
            }
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 20.dp, bottom = 45.dp)
            ) {
                Text(
                    text = "Вход",
                    color = Color.White,
                    fontSize = 40.sp
                )
            }


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 20.dp, bottom = 10.dp)
            ) {
                Text(
                    text = "Email",
                    color = Color.White,
                    fontSize = 20.sp
                )
            }

            BasicTextField(
                value = emailState,
                onValueChange = { emailState = it },
                singleLine = true,
                cursorBrush = SolidColor(Color.White),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .height(45.dp)
                    .background(
                        color = LightGray,
                        shape = RoundedCornerShape(30.dp)
                    )
                    .padding(horizontal = 12.dp),
                textStyle = TextStyle(color = Color.White),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                decorationBox = { innerTextField ->
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        if (emailState.isEmpty()) {
                            Text(
                                text = "example@gmail.com",
                                color = Color.Gray
                            )
                        }
                        innerTextField()
                    }
                }
            )

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 20.dp, bottom = 10.dp)
            ) {
                Text(
                    text = "Пароль",
                    color = Color.White,
                    fontSize = 20.sp
                )
            }

            BasicTextField(
                value = passwordState,
                onValueChange = { passwordState = it },
                singleLine = true,
                cursorBrush = SolidColor(Color.White),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .height(45.dp)
                    .background(
                        color = LightGray,
                        shape = RoundedCornerShape(30.dp)
                    )
                    .padding(horizontal = 12.dp),
                textStyle = TextStyle(color = Color.White),
                decorationBox = { innerTextField ->
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        if (passwordState.isEmpty()) {
                            Text(
                                text = "Введите пароль",
                                color = Color.Gray
                            )
                        }
                        innerTextField()
                    }
                }
            )

            Spacer(modifier = Modifier.height(30.dp))

            Button(
                onClick = onLoginSuccess,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .height(40.dp)
                ,
                enabled = isLoginButtonEnabled,
                colors = ButtonDefaults.buttonColors(
                    containerColor = ButtonGreen,
                    disabledContainerColor = Color(0xFFCEDCEC)
                )
            ) {
                Text(
                    text = "Вход",
                    color = if (isLoginButtonEnabled) Color.White else Color.Black
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 30.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Нет аккаунта? ",
                        color = Color.White,
                        fontSize = 14.sp
                    )
                    Text(
                        text = "Регистрация",
                        color = Color(0xFF12B956),
                        fontSize = 14.sp,
                        modifier = Modifier.clickable {
                        }
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Забыл пароль",
                    color = Color(0xFF12B956),
                    fontSize = 14.sp,
                    modifier = Modifier.clickable {
                    }
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 30.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = {
                        val intent = Intent(Intent.ACTION_VIEW,
                            Uri.parse("https://vk.com/"))
                        context.startActivity(intent)
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = VkBlue
                    )
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.vk_logo),
                        contentDescription = "ВК",
                        modifier = Modifier.size(24.dp)
                    )
                }

                Spacer(modifier = Modifier.width(10.dp))

                Button(
                    onClick = {
                        val intent = Intent(Intent.ACTION_VIEW,
                            Uri.parse("https://ok.ru/"))
                        context.startActivity(intent)
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = OkOrange
                    )
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ok_orange_compact),
                        contentDescription = "ВК",
                        modifier = Modifier.size(24.dp)
                    )
                }
                }
            }
        }
    }

