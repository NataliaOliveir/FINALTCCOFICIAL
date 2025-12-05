package com.hidratech.app

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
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


val GreenDark = Color(0xFF04493E)
val ImageScreenGreen = Color(0xFF04493E)
val ImageTextLight = Color(0xFFFFFFFF)

@Composable
fun TelaDicasEnergia(navController: NavHostController) {
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { visible = true }

    val flashcards = listOf(
        FlashCardData(
            title = "🌞 A importância da luz solar",
            content = "Aproveitar a luz do sol no seu jardim vai muito além de garantir o crescimento das plantas. Ela é essencial para um ambiente saudável e sustentável."
        ),
        FlashCardData(
            title = "⚡ Energia solar como aliada",
            content = "Com a crescente busca por soluções sustentáveis, a energia solar surge como uma aliada poderosa, oferecendo benefícios práticos e ecológicos."
        ),
        FlashCardData(
            title = "💧 Irrigação automatizada",
            content = "Imagine um sistema que utiliza a energia do sol para irrigar suas plantas, otimizando o uso da água e fortalecendo o desenvolvimento vegetal."
        ),
        FlashCardData(
            title = "🌿 Tecnologia verde",
            content = "A energia solar pode ser integrada ao seu espaço verde, transformando-o em um oásis de eficiência e respeito ao meio ambiente."
        ),
        FlashCardData(
            title = "🌎 Um futuro sustentável",
            content = "Descubra as vantagens e as diversas formas de aplicar essa tecnologia, cultivando não apenas plantas, mas também um futuro mais verde."
        )
    )

    Scaffold(
        topBar = { TopBar(navController) },
        bottomBar = { BottomBar(navController, Destinations.TELA_DICAS_ENERGIA) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(ImageScreenGreen)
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
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = ImageTextLight,
                        textAlign = TextAlign.Center
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                )
            }

            Image(
                painter = painterResource(id = R.drawable.placasolar),
                contentDescription = "Pessoa plantando uma muda",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .height(230.dp)
                    .clip(RoundedCornerShape(16.dp))
            )

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "Explore os temas:",
                color = ImageTextLight,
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
                    FlashCardCarousel(card)
                }
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}


@Composable
fun TopBar(navController: NavHostController) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)
            .background(ImageScreenGreen)
            .border(1.dp, Color.Black)
            .shadow(2.dp),
        contentAlignment = Alignment.Center
    ) {


        IconButton(
            onClick = { navController.popBackStack() },
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(start = 8.dp)
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = "Voltar",
                tint = ImageTextLight
            )
        }


        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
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
                color = ImageTextLight,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
        }
    }
}

@Composable
fun BottomBar(navController: NavHostController, currentRoute: String) {
    val shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)
            .border(1.dp, Color.Black, shape)
            .shadow(8.dp, shape),
        color = ImageScreenGreen,
        shape = shape
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {

            BottomNavItem(Icons.Outlined.Add, false) {
                navController.navigate(Destinations.NOVA_PLANTA)
            }

            BottomNavItem(Icons.Outlined.Notifications, false) {
                navController.navigate(Destinations.TELA_NOTIFICACOES)
            }

            BottomNavItem(Icons.Outlined.Home, false) {
                navController.navigate(Destinations.TELA_ADICIONAR)
            }

            BottomNavItem(Icons.Outlined.Person, false) {
                navController.navigate(Destinations.TELA_PERFIL)
            }
        }
    }
}


@Composable
fun BottomNavItem(icon: ImageVector, isSelected: Boolean, onClick: () -> Unit) {

    Box(
        modifier = Modifier
            .size(50.dp)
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
            modifier = Modifier.size(if (isSelected) 32.dp else 30.dp)
        )
    }
}

data class FlashCardData(val title: String, val content: String)

@Composable
fun FlashCardCarousel(data: FlashCardData) {
    var expanded by remember { mutableStateOf(false) }
    val rotation by animateFloatAsState(if (expanded) 180f else 0f, animationSpec = tween(300))

    Card(
        modifier = Modifier
            .width(180.dp)
            .height(if (expanded) 220.dp else 100.dp)
            .clickable { expanded = !expanded },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = if (expanded) Arrangement.SpaceBetween else Arrangement.Top
        ) {
            Text(
                text = data.title,
                style = TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = GreenDark
                )
            )

            AnimatedVisibility(
                visible = expanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Text(
                    text = data.content,
                    style = TextStyle(fontSize = 14.sp, color = Color.DarkGray, lineHeight = 20.sp),
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            if (!expanded) {
                Spacer(modifier = Modifier.weight(1f))
            }

            Row(
                horizontalArrangement = Arrangement.End,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = "Expandir",
                    tint = GreenDark,
                    modifier = Modifier
                        .size(24.dp)
                        .rotate(rotation)
                )
            }
        }
    }
}