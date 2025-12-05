package com.example.myapplication

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

val ForestDark = Color(0xFF1A1A1A)
val ThinBlackBorder = Color.Black

@Composable
fun TelaConfiguracao(navController: NavHostController) {
    val auth = FirebaseAuth.getInstance()
    val dbRef = FirebaseDatabase.getInstance().getReference("usuarios")

    var nome by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var telefone by remember { mutableStateOf("") }

    var notificacoesEnabled by remember { mutableStateOf(true) }

    var loading by remember { mutableStateOf(true) }
    var editing by remember { mutableStateOf(false) }
    var mensagem by remember { mutableStateOf("") }
    var erro by remember { mutableStateOf("") }


    LaunchedEffect(key1 = auth.currentUser?.uid) {
        loading = true
        erro = ""
        mensagem = ""
        val uid = auth.currentUser?.uid
        if (uid == null) {
            erro = "Usuário não autenticado."
            loading = false
            return@LaunchedEffect
        }


        dbRef.child(uid).get()
            .addOnSuccessListener { snapshot ->
                nome = snapshot.child("nome").getValue(String::class.java) ?: ""
                email = snapshot.child("email").getValue(String::class.java) ?: (auth.currentUser?.email ?: "")
                telefone = snapshot.child("telefone").getValue(String::class.java) ?: ""
                notificacoesEnabled = snapshot.child("notificacoes").getValue(Boolean::class.java) ?: true

                loading = false
            }
            .addOnFailureListener { ex ->
                erro = "Erro ao carregar dados: ${ex.message}"
                loading = false
            }
    }

    Scaffold(
        topBar = { HeaderConfiguracao(navController) },
        containerColor = ForestDark
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 12.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .shadow(4.dp, RoundedCornerShape(12.dp)),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF2A2A2A)),
                    border = BorderStroke(1.dp, ThinBlackBorder)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Minha Conta", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)

                        Spacer(modifier = Modifier.height(12.dp))

                        if (loading) {
                            Text("Carregando...", color = Color.LightGray)
                        } else {
                            if (editing) {
                                OutlinedTextField(
                                    value = nome,
                                    onValueChange = { nome = it },
                                    label = { Text("Nome") },
                                    modifier = Modifier.fillMaxWidth(),
                                    singleLine = true
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text("Email: $email", color = Color.LightGray)
                                Spacer(modifier = Modifier.height(8.dp))
                                OutlinedTextField(
                                    value = telefone,
                                    onValueChange = { telefone = it },
                                    label = { Text("Telefone") },
                                    modifier = Modifier.fillMaxWidth(),
                                    singleLine = true
                                )
                            } else {
                                Text("Nome: $nome", color = Color.White, fontSize = 16.sp)
                                Spacer(modifier = Modifier.height(6.dp))
                                Text("Email: $email", color = Color.LightGray)
                                Spacer(modifier = Modifier.height(6.dp))
                                Text("Telefone: $telefone", color = Color.LightGray)
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            if (editing) {
                                Button(
                                    onClick = {
                                        val uid = auth.currentUser?.uid
                                        if (uid == null) {
                                            erro = "Usuário não autenticado."
                                            return@Button
                                        }
                                        val updates = mapOf<String, Any>(
                                            "nome" to nome,
                                            "telefone" to telefone,
                                            "email" to email
                                        )
                                        dbRef.child(uid).updateChildren(updates)
                                            .addOnSuccessListener {
                                                mensagem = "Dados salvos."
                                                editing = false
                                            }
                                            .addOnFailureListener { ex ->
                                                erro = "Erro ao salvar: ${ex.message}"
                                            }
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4B640A))
                                ) {
                                    Text("Salvar", color = Color.White)
                                }
                                OutlinedButton(onClick = { editing = false }) {
                                    Text("Cancelar")
                                }
                            } else {
                                Button(onClick = { editing = true }, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4B640A))) {
                                    Text("Editar", color = Color.White)
                                }
                            }
                        }
                    }
                }
            }

            item {
                ConfigItemSwitch(
                    titulo = "Notificações",
                    estado = notificacoesEnabled,
                    onChange = { novoEstado ->
                        notificacoesEnabled = novoEstado
                        val uid = auth.currentUser?.uid
                        if (uid != null) {
                            dbRef.child(uid).child("notificacoes").setValue(novoEstado)
                        }
                    }
                )
                Spacer(modifier = Modifier.height(4.dp))
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))

                OutlinedButton(
                    onClick = {
                        auth.signOut()
                        navController.navigate(Destinations.TELA_LOGIN) {
                            popUpTo(0)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text("Sair", color = Color.White)
                }
            }

            item {
                Button(
                    onClick = {
                        erro = ""
                        mensagem = ""
                        val uid = auth.currentUser?.uid
                        val user = auth.currentUser
                        if (user == null || uid == null) {
                            erro = "Usuário não autenticado."
                            return@Button
                        }

                        dbRef.child(uid).removeValue()
                            .addOnSuccessListener {
                                user.delete()
                                    .addOnSuccessListener {
                                        mensagem = "Conta excluída com sucesso."
                                        navController.navigate(Destinations.TELA_LOGIN) {
                                            popUpTo(0)
                                        }
                                    }
                                    .addOnFailureListener { ex ->
                                        erro = "Não foi possível excluir a conta do Auth: ${ex.message}. Pode ser necessário reautenticar o usuário antes de excluir."
                                    }
                            }
                            .addOnFailureListener { ex ->
                                erro = "Erro ao remover dados do banco: ${ex.message}"
                            }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8B0000)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text("Excluir Conta", color = Color.White)
                }
            }

            item {
                Spacer(modifier = Modifier.height(12.dp))
                if (mensagem.isNotEmpty()) {
                    Text(mensagem, color = Color(0xFF88FF88))
                }
                if (erro.isNotEmpty()) {
                    Text(erro, color = Color(0xFFFF8888))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeaderConfiguracao(navController: NavHostController) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(ForestDark)
            .border(BorderStroke(2.dp, ThinBlackBorder))
    ) {
        IconButton(
            onClick = { navController.popBackStack() },
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(start = 8.dp)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Voltar",
                tint = Color.White,
                modifier = Modifier.size(28.dp)
            )
        }

        Text(
            text = "Configurações",
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .align(Alignment.Center)
                .padding(top = 8.dp)
        )
    }
}

@Composable
fun ConfigItemSwitch(
    titulo: String,
    estado: Boolean,
    onChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .shadow(4.dp, RoundedCornerShape(12.dp))
            .background(Color(0xFF2A2A2A))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(titulo, color = Color.White, fontSize = 18.sp)
        Switch(checked = estado, onCheckedChange = onChange)
    }
}