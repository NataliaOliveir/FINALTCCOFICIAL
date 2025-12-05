package com.hidratech.app

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.myapplication.Destinations
import com.example.myapplication.R


val ScreenGreen = Color(0xFF04493E)
val TextLight = Color(0xFFFFFFFF)
val TextDark = Color(0xFF04493E)



@Composable
fun TelaDicasRegar(navController: NavHostController) {
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { visible = true }

    val flashcards = listOf(
        FlashCardDataRega(
            title = " A importância da Rega correta",
            content = "A rega é um dos cuidados mais cruciais no cuidado com o jardim. Saber quando e quanto regar faz toda a diferença para manter suas plantas saudáveis."
        ),
        FlashCardDataRega(
            title = "Evite o excesso de água ",
            content = "Regar demais pode causar apodrecimento das raízes e doenças fúngicas. O segredo está no equilíbrio e na observação das condições do solo."
        ),
        FlashCardDataRega(
            title = "Conheça duas espécies",
            content = "Cada planta tem uma necessidade hídrica diferente. Pesquise sobre suas espécies e ajuste a frequência e o volume da rega conforme o ambiente."
        ),
        FlashCardDataRega(
            title = "O melhor horário para regar",
            content = "Prefira regar pela manhã ou no final da tarde, quando a evaporação é menor e a absorção da água é mais eficiente"
        ),
        FlashCardDataRega(
            title = "Rega Inteligente",
            content = "Sistemas automatizados e sensores de umidade ajudam a otimizar o consumo de água e manter o jardim sempre saudável."
        )
    )

    Scaffold(
        topBar = { TopBarRega(navController) },
        bottomBar = { BottomBarRega(navController, Destinations.TELA_DICAS_ENERGIA) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(ScreenGreen)
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {

            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(animationSpec = tween(700))
            ) {
                Text(
                    text = "DICAS DE REGA ESSENCIAIS: A CHAVE PARA PLANTAS SAUDÁVEIS E SEM ESTRESSE",
                    style = TextStyle(
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextLight,
                        textAlign = TextAlign.Center
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                )
            }


            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(230.dp)
                    .padding(horizontal = 20.dp)
                    .shadow(4.dp, RoundedCornerShape(16.dp))
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {

                Image(
                    painter = painterResource(id = R.drawable.imagemregar),
                    contentDescription = "Pessoa plantando uma muda",
                    contentScale = ContentScale.Crop,

                    modifier = Modifier.fillMaxSize()
                )
            }



            Spacer(modifier = Modifier.height(36.dp))


            Text(
                text = "Explore os temas:",
                color = TextLight,
                fontWeight = FontWeight.SemiBold,
                fontSize = 18.sp,
                modifier = Modifier.padding(start = 24.dp, bottom = 12.dp)
            )

            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(horizontal = 20.dp)
            ) {
                items(flashcards) { card ->
                    FlashCardCarouselRega(card)
                }
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}



@Composable
fun TopBarRega(navController: NavHostController) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)
            .background(ScreenGreen)
            .border(1.dp, Color.Black)
            .shadow(2.dp),
        contentAlignment = Alignment.Center
    ) {
        IconButton(
            onClick = { navController.popBackStack() },
            modifier = Modifier.align(Alignment.CenterStart).padding(start = 8.dp)
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = "Voltar",
                tint = TextLight
            )
        }


        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.hidra),
                contentDescription = "Logo Hidratech",
                modifier = Modifier.size(60.dp).padding(end = 12.dp)
            )
            Text(
                text = "HIDRATECH",
                color = TextLight,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
        }
    }
}

@Composable
fun BottomBarRega(navController: NavHostController, currentRoute: String) {
    val shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)
            .border(1.dp, Color.Black, shape)
            .shadow(8.dp, shape),
        color = ScreenGreen,
        shape = shape
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {

            BottomNavItemRega(Icons.Outlined.Add, false) {
                navController.navigate(Destinations.NOVA_PLANTA)
            }


            BottomNavItemRega(Icons.Outlined.Notifications, false) {
                navController.navigate(Destinations.TELA_NOTIFICACOES)
            }


            BottomNavItemRega(Icons.Outlined.Home, false) {
                navController.navigate(Destinations.TELA_ADICIONAR)
            }


            BottomNavItemRega(Icons.Outlined.Person, false) {
                navController.navigate(Destinations.TELA_PERFIL)
            }
        }
    }
}


@Composable
fun BottomNavItemRega(icon: ImageVector, isSelected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(48.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color.Transparent)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = if (isSelected) {
                when (icon) {
                    Icons.Outlined.Add -> Icons.Filled.Add
                    Icons.Outlined.Notifications -> Icons.Filled.Notifications
                    Icons.Outlined.Home -> Icons.Filled.Home
                    Icons.Outlined.Person -> Icons.Filled.Person
                    else -> icon
                }
            } else icon,
            contentDescription = null,
            tint = if (isSelected) Color.White else Color(0x99FFFFFF),
            modifier = Modifier.size(if (isSelected) 32.dp else 28.dp)
        )
    }
}

data class FlashCardDataRega(val title: String, val content: String)

@Composable
fun FlashCardCarouselRega(data: FlashCardDataRega) {
    var expanded by remember { mutableStateOf(false) }
    val rotation by animateFloatAsState(if (expanded) 180f else 0f, animationSpec = tween(300))
    val interactionSource = remember { MutableInteractionSource() }

    Card(
        modifier = Modifier
            .width(280.dp)
            .animateContentSize(animationSpec = spring(Spring.DampingRatioMediumBouncy))
            .clickable(
                interactionSource = interactionSource,
                indication = null
            ) { expanded = !expanded },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

            Text(
                text = data.title,
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextDark
                ),
                modifier = Modifier.padding(bottom = 8.dp)
            )


            AnimatedVisibility(
                visible = expanded,
                enter = fadeIn(tween(300)) + expandVertically(tween(300), expandFrom = Alignment.Top),
                exit = fadeOut(tween(300)) + shrinkVertically(tween(300), shrinkTowards = Alignment.Top)
            ) {
                Text(
                    text = data.content,
                    style = TextStyle(fontSize = 14.sp, color = Color.DarkGray, lineHeight = 20.sp),
                    modifier = Modifier.padding(top = 4.dp, bottom = 8.dp)
                )
            }


            Row(
                horizontalArrangement = Arrangement.End,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = if (!expanded) 4.dp else 0.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = if (expanded) "Fechar" else "Expandir",
                    tint = TextDark,
                    modifier = Modifier.size(24.dp).rotate(rotation)
                )
            }
        }
    }
}