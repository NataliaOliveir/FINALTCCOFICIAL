@file:OptIn(ExperimentalMaterial3Api::class)
package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

@Composable
fun TelaLogin(navController: NavHostController) {

    val auth = FirebaseAuth.getInstance()
    val db = FirebaseDatabase.getInstance().getReference("usuarios")

    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    var erro by remember { mutableStateOf("") }

    // Controle do olho automático
    var senhaVisivel by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF04493E))
            .padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Image(
            painter = painterResource(id = R.drawable.hidra),
            contentDescription = stringResource(id = R.string.app_name),
            modifier = Modifier.size(200.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            textStyle = TextStyle(color = Color.White),
            label = { Text("Email", color = Color.White) },
            placeholder = { Text("Digite seu email", color = Color.White) },
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.outlinedTextFieldColors(
                focusedBorderColor = Color.White,
                unfocusedBorderColor = Color.White,
                cursorColor = Color.White
            )
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = senha,
            onValueChange = { senha = it },
            textStyle = TextStyle(color = Color.White),
            label = { Text("Senha", color = Color.White) },
            placeholder = { Text("Digite sua senha", color = Color.White) },
            modifier = Modifier.fillMaxWidth(),

            // Alterna entre mostrar e esconder
            visualTransformation = if (senhaVisivel) VisualTransformation.None else PasswordVisualTransformation(),

            trailingIcon = {
                IconButton(onClick = { senhaVisivel = !senhaVisivel }) {
                    Icon(
                        imageVector = if (senhaVisivel) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                        contentDescription = "Mostrar ou ocultar senha",
                        tint = Color.White
                    )
                }
            },

            colors = TextFieldDefaults.outlinedTextFieldColors(
                focusedBorderColor = Color.White,
                unfocusedBorderColor = Color.White,
                cursorColor = Color.White
            )
        )

        if (erro.isNotEmpty()) {
            Spacer(Modifier.height(12.dp))
            Text(erro, color = Color.Red)
        }

        Spacer(Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Esqueceu a senha?",
                color = Color.White,
                fontSize = 13.sp,
                modifier = Modifier.clickable {
                    navController.navigate(Destinations.TELA_MUDAR_SENHA)
                }
            )
            Text(
                text = "Mudar senha",
                color = Color.White,
                fontSize = 13.sp,
                modifier = Modifier.clickable {
                    navController.navigate(Destinations.TELA_MUDAR_SENHA)
                }
            )
        }

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = {

                if (email.isBlank() || senha.isBlank()) {
                    erro = "Preencha todos os campos!"
                    return@Button
                }

                auth.signInWithEmailAndPassword(email, senha)
                    .addOnSuccessListener {

                        val uid = auth.currentUser!!.uid

                        val update = mapOf(
                            "ultimoLogin" to System.currentTimeMillis(),
                            "status" to "online"
                        )

                        db.child(uid).updateChildren(update)

                        navController.navigate(Destinations.TELA_ADICIONAR) {
                            popUpTo(Destinations.TELA_LOGIN) { inclusive = true }
                        }
                    }
                    .addOnFailureListener {
                        erro = "Email ou senha incorretos"
                    }

            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4B640A)),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("Entrar", color = Color.White)
        }

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Não tem conta? Cadastre-se!",
            color = Color.White,
            modifier = Modifier.clickable {
                navController.navigate(Destinations.TELA_CADASTRAR)
            }
        )
    }
}
