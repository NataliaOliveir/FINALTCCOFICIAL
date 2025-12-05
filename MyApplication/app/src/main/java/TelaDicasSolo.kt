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


val GreenLightSolo = Color(0xFFFAFBF9)
val GreenDarkSolo = Color(0xFF04493E)
val BackgroundGraySolo = Color(0xFF04493E)
val AccentGreenSolo = Color(0xFF04493E)
val CardWhiteSolo = Color(0xFFFFFFFF)
val BorderColorSolo = Color(0xFF1A1A1A)
val ShadowColorSolo = Color(0x1A000000)

@Composable
fun TelaDicasSolo(navController: NavHostController) {
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { visible = true }

    val flashcards = listOf(
        FlashCardDataSolo(
            title = "🌞 A importância da luz solar",
            content = "Um solo bem cuidado é a base para qualquer jardim próspero e cheio de vida. Ele não é apenas o suporte físico para as plantas, mas também a fonte vital de nutrientes e umidade que elas precisam para crescer saudáveis e fortes."
        ),
        FlashCardDataSolo(
            title = "⚡ Energia solar como aliada",
            content = "Ignorar a preparação do solo é como tentar construir uma casa sem uma fundação sólida: os resultados podem ser desanimadores. Mas não se preocupe, preparar o solo não precisa ser uma tarefa complicada."
        ),
        FlashCardDataSolo(
            title = "💧 Irrigação automatizada",
            content = "Com algumas dicas simples de adubação e manejo, você pode transformá-lo em um ambiente fértil e acolhedor para suas plantas."
        ),
    )

    Scaffold(
        topBar = { TopBarSolo(navController) },
        bottomBar = { BottomBarSolo(navController, Destinations.TELA_DICAS_ENERGIA) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundGraySolo)
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {

            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(animationSpec = tween(700))
            ) {
                Text(
                    text = "Energia Solar no Jardim: Cultivando Sustentabilidade com o Sol",
                    style = TextStyle(
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = GreenLightSolo,
                        textAlign = TextAlign.Center
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 24.dp)
                )
            }

            // CORREÇÃO: O Image foi movido para DENTRO do Box
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp) // Defina a altura desejada aqui
                    .padding(horizontal = 20.dp)
                    .shadow(
                        elevation = 8.dp,
                        shape = RoundedCornerShape(20.dp),
                        clip = true,
                        ambientColor = ShadowColorSolo,
                        spotColor = ShadowColorSolo
                    )
                    .clip(RoundedCornerShape(20.dp))
                    .background(CardWhiteSolo)
                    .border(1.dp, BorderColorSolo.copy(alpha = 0.08f), RoundedCornerShape(20.dp)),
                contentAlignment = Alignment.Center
            ) {
                // Image foi movido para aqui, dentro do Box, e corrigido para preencher o Box
                Image(
                    painter = painterResource(id = R.drawable.jardim),
                    contentDescription = "Pessoa plantando uma muda",
                    contentScale = ContentScale.Crop,
                    // Use fillMaxSize() para que a imagem preencha todo o Box e herde o clip
                    modifier = Modifier.fillMaxSize()
                )
            }



            Spacer(modifier = Modifier.height(36.dp))

            Text(
                text = "Explore os temas",
                color = GreenLightSolo,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                modifier = Modifier.padding(start = 24.dp, bottom = 16.dp)
            )

            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(horizontal = 20.dp)
            ) {
                items(flashcards) { card ->
                    FlashCardCarouselSolo(card)
                }
            }

            Spacer(modifier = Modifier.height(48.dp))
        }
    }
}


@Composable
fun TopBarSolo(navController: NavHostController) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp)
            .shadow(
                elevation = 6.dp,
                shape = RoundedCornerShape(0.dp),
                ambientColor = ShadowColorSolo,
                spotColor = ShadowColorSolo
            ),
        color = BackgroundGraySolo,
        shape = RoundedCornerShape(0.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .border(2.dp, Color.Black, RoundedCornerShape(0.dp)),
            contentAlignment = Alignment.Center
        ) {
            IconButton(
                onClick = { navController.popBackStack() },
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(start = 12.dp)
                    .size(48.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Voltar",
                    tint = GreenLightSolo,
                    modifier = Modifier.size(28.dp)
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.align(Alignment.Center)
            ) {

                Image(
                    painter = painterResource(id = R.drawable.hidra),
                    contentDescription = "Logo Hidratech",
                    modifier = Modifier
                        .size(60.dp)
                        .padding(end = 12.dp)
                )
                Text(
                    text = "HIDRATECH",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Box(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 12.dp)
                    .size(48.dp)
            )
        }
    }
}

@Composable
fun BottomBarSolo(navController: NavHostController, currentRoute: String) {
    val shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(76.dp)
            .shadow(
                elevation = 12.dp,
                shape = shape,
                ambientColor = ShadowColorSolo,
                spotColor = ShadowColorSolo
            ),
        color = BackgroundGraySolo,
        shape = shape
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(76.dp)
                .border(1.dp, Color.Black, shape)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {

                BottomNavItemSolo(Icons.Outlined.Add, isSelected = false, onClick = {
                    navController.navigate(Destinations.NOVA_PLANTA)
                })


                BottomNavItemSolo(Icons.Outlined.Notifications, isSelected = false, onClick = {
                    navController.navigate(Destinations.TELA_NOTIFICACOES)
                })


                BottomNavItemSolo(Icons.Outlined.Home, isSelected = false, onClick = {
                    navController.navigate(Destinations.TELA_ADICIONAR)
                })


                BottomNavItemSolo(Icons.Outlined.Person, isSelected = false, onClick = {
                    navController.navigate(Destinations.TELA_PERFIL)
                })
            }
        }
    }
}

@Composable
fun BottomNavItemSolo(icon: ImageVector, isSelected: Boolean, onClick: () -> Unit) {

    Box(
        modifier = Modifier
            .size(56.dp)

            .clip(RoundedCornerShape(14.dp))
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
            modifier = Modifier.size(if (isSelected) 32.dp else 30.dp)
        )
    }
}


data class FlashCardDataSolo(val title: String, val content: String)

@Composable
fun FlashCardCarouselSolo(data: FlashCardDataSolo) {
    var expanded by remember { mutableStateOf(false) }
    val rotation by animateFloatAsState(if (expanded) 180f else 0f, animationSpec = tween(300))
    val interactionSource = remember { MutableInteractionSource() }

    Card(
        modifier = Modifier
            .width(280.dp)
            .shadow(
                elevation = 10.dp,
                shape = RoundedCornerShape(18.dp),
                ambientColor = ShadowColorSolo,
                spotColor = ShadowColorSolo,
                clip = false
            )
            .animateContentSize(animationSpec = spring(Spring.DampingRatioMediumBouncy))
            .clickable(
                interactionSource = interactionSource,
                indication = null
            ) { expanded = !expanded },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhiteSolo),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Text(
                text = data.title,
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = GreenDarkSolo
                ),
                modifier = Modifier.padding(bottom = 12.dp)
            )

            AnimatedVisibility(
                visible = expanded,
                enter = fadeIn(tween(300)) + expandVertically(tween(300), expandFrom = Alignment.Top),
                exit = fadeOut(tween(300)) + shrinkVertically(tween(300), shrinkTowards = Alignment.Top)
            ) {
                Text(
                    text = data.content,
                    style = TextStyle(
                        fontSize = 14.sp,
                        color = Color(0xFF5F5F5F),
                        lineHeight = 21.sp,
                        fontWeight = FontWeight.Normal
                    ),
                    modifier = Modifier.padding(bottom = 12.dp)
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
                    tint = AccentGreenSolo,
                    modifier = Modifier
                        .size(26.dp)
                        .rotate(rotation)
                )
            }
        }
    }
}