package com.example.myapplication

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.rounded.ArrowBackIosNew
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController


val ForestGreenDark = Color(0xFF003B32)
val BlackBorderThin = Color.Black

@Composable
fun duvidas(navController: NavHostController) {
    Scaffold(
        topBar = { HeaderDuvidas(navController) },
        containerColor = ForestGreenDark
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp, vertical = 16.dp)
        ) {
            item {
                Text(
                    text = "Dúvidas Frequentes",
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 24.dp)
                )
            }

            items(faqList.size) { index ->
                FAQItem(faqList[index])
                Spacer(modifier = Modifier.height(12.dp))
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeaderDuvidas(navController: NavHostController) {
    TopAppBar(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .border(2.dp, BlackBorderThin),
        colors = TopAppBarDefaults.topAppBarColors(containerColor = ForestGreenDark),

        navigationIcon = {
            Icon(
                imageVector = Icons.Rounded.ArrowBackIosNew,
                contentDescription = "Voltar",
                tint = Color.White,
                modifier = Modifier
                    .size(28.dp)
                    .padding(start = 16.dp)
                    .clickable { navController.popBackStack() }
            )
        },

        title = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentSize(Alignment.Center),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Dúvidas",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        },

        actions = {
            Spacer(modifier = Modifier.width(48.dp))
        }
    )
}

@Composable
fun FAQItem(faq: FAQ) {
    var expandido by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .border(2.dp, Color(0xFFDCE7C6), RoundedCornerShape(16.dp))
            .background(Color.White, RoundedCornerShape(16.dp))
            .clickable { expandido = !expandido }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text(
                    text = faq.pergunta,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    modifier = Modifier.weight(1f),
                    maxLines = if (expandido) Int.MAX_VALUE else 2
                )

                Icon(
                    imageVector = if (expandido) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = null,
                    tint = ForestGreenDark,
                    modifier = Modifier.size(24.dp)
                )
            }

            if (expandido) {
                Spacer(modifier = Modifier.height(12.dp))
                Divider(color = Color(0xFFDCE7C6), thickness = 1.dp)
                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = faq.resposta,
                    fontSize = 13.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Justify
                )
            }
        }
    }
}

// MODELO DE DADOS
data class FAQ(
    val pergunta: String,
    val resposta: String
)

// LISTA DE FAQ
val faqList = listOf(
    FAQ(
        pergunta = "Como faço para cadastrar minha planta?",
        resposta = "Para cadastrar sua planta, clique no botão '+' na tela inicial, insira as informações sobre sua planta e clique em 'Salvar'."
    ),
    FAQ(
        pergunta = "Como funciona o monitoramento de umidade?",
        resposta = "Sensores monitoram a umidade do solo em tempo real e enviam alertas quando necessário."
    ),
    FAQ(
        pergunta = "Posso monitorar múltiplas plantas?",
        resposta = "Sim! Cadastre e acompanhe quantas plantas desejar."
    ),
    FAQ(
        pergunta = "Como recebo as notificações?",
        resposta = "As notificações são enviadas pelo aplicativo. Certifique-se de permitir notificações no seu dispositivo."
    ),
    FAQ(
        pergunta = "O que fazer se minha planta não estiver respondendo bem?",
        resposta = "Verifique luz, água e demais condições. Consulte detalhes da espécie na aba da planta."
    ),
    FAQ(
        pergunta = "Como alterar minha senha?",
        resposta = "Na tela de login, toque em 'Mudar senha', preencha e confirme a nova senha."
    ),
    FAQ(
        pergunta = "O aplicativo funciona offline?",
        resposta = "Funciona parcialmente: você vê dados já sincronizados, e novas atualizações aparecem quando a internet volta."
    ),
    FAQ(
        pergunta = "Como deletar uma planta?",
        resposta = "Acesse o perfil da planta e toque no ícone de lixeira para remover."
    )
)
