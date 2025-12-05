package com.example.myapplication


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController




data class PlantModel(
    val id: String,
    val name: String,
    val imageResId: Int,
    val destination: String
)

data class ArticleModel(
    val title: String,
    val description: String,
    val iconResId: Int,
    val destination: String
)

@Composable
fun telaAdicionar(
    navController: NavController
) {
    val HeaderDark = Color(0xFF04493E)
    val AccentGreen = Color(0xFF04493E)
    val LightBG = Color(0xFFE0E5DF)
    val CardLight = Color.White
    val ArticleIconBG = Color(0xFFE8F5E9)

    val plants = remember {
        mutableStateListOf(
            PlantModel("1", "Tomate Cereja", R.drawable.tomate, Destinations.TELA_TOMATE_CEREJA)
        )
    }

    val articles = remember {
        mutableStateListOf(
            ArticleModel("Preparando o Solo", "Um solo bem cuidado é essencial. Descubra formas simples de adubar ", R.drawable.jardim, Destinations.TELA_DICAS_SOLO),
            ArticleModel("Energia Solar no Jardim", "Aprenda sobre o uso de energia solar e como ela apoia a irrigação ", R.drawable.energia, Destinations.TELA_DICAS_ENERGIA),
            ArticleModel("Dicas de Rega", "A água faz diferença. Saiba excessos ou falta de irrigação.", R.drawable.dica, Destinations.TELA_DICAS_REGAR)
        )
    }

    Scaffold(
        bottomBar = { BottomNavigationBar(navController, currentRoute = Destinations.TELA_ADICIONAR) },
        containerColor = LightBG
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = paddingValues.calculateBottomPadding())
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .background(Color(0xFF003B32))
                    .border(2.dp, Color.Black)
            ) {


                Row(
                    modifier = Modifier.align(Alignment.Center),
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
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }


            Surface(
                modifier = Modifier
                    .fillMaxWidth(),
                shape = RoundedCornerShape(0.dp),
                color = HeaderDark,
                shadowElevation = 8.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 20.dp)
                ) {
                    Text(
                        text = "Minhas Plantas",
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        color = CardLight,
                        letterSpacing = 0.5.sp
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        if (plants.isNotEmpty()) {
                            PlantCard(
                                plant = plants.first(),
                                AccentGreen = AccentGreen,
                                onClick = { navController.navigate(plants.first().destination) },
                                modifier = Modifier.weight(1f)
                            )
                        }

                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = CardLight),
                            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(160.dp)
                                .clickable { navController.navigate(Destinations.NOVA_PLANTA) }
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.fillMaxSize()
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Add,
                                        contentDescription = "Adicionar planta",
                                        tint = AccentGreen,
                                        modifier = Modifier.size(52.dp)
                                    )
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = "Adicionar Planta",
                                        color = AccentGreen,
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 14.sp,
                                        letterSpacing = 0.3.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }


            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(LightBG),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text(
                        text = "Dicas e artigos",
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        color = AccentGreen,
                        letterSpacing = 0.5.sp,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }

                items(articles) { article ->
                    ArticleItem(
                        article = article,
                        AccentGreen = AccentGreen,
                        ArticleIconBG = ArticleIconBG,
                        onClick = { navController.navigate(article.destination) }
                    )
                }
            }
        }
    }
}

@Composable
fun PlantCard(
    plant: PlantModel,
    AccentGreen: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = modifier
            .height(160.dp)
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = plant.imageResId),
                contentDescription = plant.name,
                modifier = Modifier.size(85.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = plant.name,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = AccentGreen,
                letterSpacing = 0.3.sp
            )
        }
    }
}

@Composable
fun ArticleItem(
    article: ArticleModel,
    AccentGreen: Color,
    ArticleIconBG: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // ⭐ ÍCONE CIRCULAR PREENCHIDO COMPLETAMENTE
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .background(ArticleIconBG),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = article.iconResId),
                    contentDescription = article.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape)
                )
            }

            Spacer(modifier = Modifier.width(18.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = article.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = AccentGreen,
                    letterSpacing = 0.3.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = article.description,
                    fontSize = 13.sp,
                    color = Color.Gray,
                    lineHeight = 18.sp,
                    maxLines = 2
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Abrir Artigo",
                tint = AccentGreen,
                modifier = Modifier.size(26.dp)
            )
        }
    }
}

@Composable
fun BottomNavigationBar(navController: NavController, currentRoute: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(
                color = Color(0xFF003B32),
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
            )
            .border(
                width = 2.dp,
                color = Color.Black,
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
            )
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {

        NavigationIconButton(
            icon = Icons.Outlined.Notifications,
            description = "Notificações",
            isActive = currentRoute == Destinations.TELA_NOTIFICACOES,
            onClick = {
                navController.navigate(Destinations.TELA_NOTIFICACOES) {
                    launchSingleTop = true
                }
            }
        )

        NavigationIconButton(
            icon = Icons.Filled.Home,
            description = "Home",
            isActive = currentRoute == Destinations.TELA_ADICIONAR,
            onClick = {
                navController.navigate(Destinations.TELA_ADICIONAR) {
                    launchSingleTop = true
                }
            }
        )

        NavigationIconButton(
            icon = Icons.Outlined.Person,
            description = "Perfil",
            isActive = currentRoute == Destinations.TELA_PERFIL,
            onClick = {
                navController.navigate(Destinations.TELA_PERFIL) {
                    launchSingleTop = true
                }
            }
        )
    }
}

@Composable
fun NavigationIconButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    description: String,
    isActive: Boolean,
    onClick: () -> Unit
) {
    Icon(
        imageVector = icon,
        contentDescription = description,
        tint = if (isActive) Color.White else Color(0x99FFFFFF),
        modifier = Modifier
            .size(28.dp)
            .clickable(onClick = onClick)
    )
}