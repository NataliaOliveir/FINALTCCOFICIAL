package com.example.myapplication.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.myapplication.Destinations
import com.example.myapplication.R
import com.google.firebase.auth.FirebaseAuth

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun telamudarsenha(navController: NavHostController) {

    val auth = FirebaseAuth.getInstance()
    val user = auth.currentUser


    var email by remember { mutableStateOf(user?.email ?: "") }

    var erro by remember { mutableStateOf("") }
    var mensagem by remember { mutableStateOf("") }
    var carregando by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF003B32))
            .padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Image(
            painter = painterResource(id = R.drawable.hidra),
            contentDescription = stringResource(id = R.string.app_name),
            modifier = Modifier.size(100.dp)
        )

        Spacer(Modifier.height(20.dp))

        Text(
            text = "Redefinir senha",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Spacer(Modifier.height(20.dp))


        if (user == null) {
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Digite seu e-mail") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    unfocusedBorderColor = Color.White,
                    focusedBorderColor = Color.White,
                    focusedLabelColor = Color.White,
                    unfocusedLabelColor = Color.White,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    cursorColor = Color.White
                )
            )
        } else {
            Text(
                text = "Enviar link para o e-mail:\n$email",
                color = Color.White,
                fontSize = 16.sp,
                modifier = Modifier.padding(bottom = 16.dp),
            )
        }

        if (erro.isNotEmpty()) {
            Spacer(Modifier.height(10.dp))
            Text(text = erro, color = Color.Red)
        }

        if (mensagem.isNotEmpty()) {
            Spacer(Modifier.height(10.dp))
            Text(text = mensagem, color = Color.Green)
        }

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {

                erro = ""
                mensagem = ""

                if (email.isBlank()) {
                    erro = "Digite um e-mail válido!"
                    return@Button
                }

                carregando = true

                FirebaseAuth.getInstance()
                    .sendPasswordResetEmail(email)
                    .addOnCompleteListener { task ->
                        carregando = false
                        if (task.isSuccessful) {
                            mensagem = "Enviamos um link de redefinição para $email"
                        } else {
                            erro = task.exception?.message ?: "Erro inesperado!"
                        }
                    }
            },
            enabled = !carregando,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6B8E23)),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                if (carregando) "Enviando..." else "Enviar link de redefinição",
                color = Color.White
            )
        }

        Spacer(Modifier.height(20.dp))

        TextButton(onClick = {
            navController.navigate(Destinations.TELA_LOGIN) {
                popUpTo(0) { inclusive = true }
            }
        }) {
            Text("Voltar ao login", color = Color.White)
        }
    }
}
