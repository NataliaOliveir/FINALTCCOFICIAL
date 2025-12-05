package com.example.myapplication.telas

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.myapplication.Destinations
import com.example.myapplication.R
import com.hidratech.app.BottomNavItemSolo

@Composable
fun notificacao(navController: NavHostController) {
    val backgroundColor = Color(0xFF004D40)

    Scaffold(
        containerColor = backgroundColor,
        topBar = {
            HeaderBar(onBackClick = { navController.popBackStack() })
        },
        bottomBar = {
            BottomNavigationBar(
                navController = navController,
                currentRoute = Destinations.TELA_NOTIFICACOES
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            NotificationCard(
                icon = Icons.Default.WaterDrop,
                iconTint = Color(0xFF2196F3),
                title = "Umidade do Solo",
                subtitle = "Alerta: Solo muito seco",
                onClick = { navController.navigate(Destinations.TELA_UMIDADE) }
            )

            NotificationCard(
                icon = Icons.Default.WbSunny,
                iconTint = Color(0xFFFFC107),
                title = "Luminosidade",
                subtitle = "Luz solar adequada",
                onClick = { navController.navigate(Destinations.TELA_LUMINOSIDADE) }
            )

            NotificationCard(
                icon = Icons.Default.Thermostat,
                iconTint = Color(0xFFF44336),
                title = "Temperatura",
                subtitle = "Temperatura ideal: 24°C",
                onClick = { navController.navigate(Destinations.TELA_TEMPERATURA) }
            )

            NotificationCard(
                icon = Icons.Default.Grass,
                iconTint = Color(0xFF4CAF50),
                title = "Rega Programada",
                subtitle = "Próxima rega em 2 horas",
                onClick = { navController.navigate(Destinations.TELA_REGA) }
            )

        }
    }
}

@Composable
fun HeaderBar(onBackClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(Color(0xFF003B32))
            .border(2.dp, Color.Black)
    ) {

        IconButton(
            onClick = onBackClick,
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(start = 8.dp)
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = "Voltar",
                tint = Color.White,
                modifier = Modifier.size(28.dp)
            )
        }


        Row(
            modifier = Modifier.align(Alignment.Center),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.hidra),
                contentDescription = "Logo Hidratech",
                modifier = Modifier.size(40.dp)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "HIDRATECH",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun NotificationCard(
    icon: ImageVector,
    iconTint: Color,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .border(2.dp, Color.Black, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = iconTint,
                modifier = Modifier.size(40.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {

                Text(
                    text = title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black   // ⬅️  deixado preto
                )

                Text(
                    text = subtitle,
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }

            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = Color.Gray,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}

@Composable
fun BottomNavigationBar(
    navController: NavHostController,
    currentRoute: String
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp),
        color = Color(0xFF003B32),
        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .border(
                    width = 2.dp,
                    color = Color.Black,
                    shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
                )
                .padding(horizontal = 32.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {

            BottomNavItemSolo(Icons.Outlined.Add, isSelected = false, onClick = {
                navController.navigate(Destinations.NOVA_PLANTA)
            })

            NavigationIconButton(
                icon = Icons.Outlined.Notifications,
                filledIcon = Icons.Filled.Notifications,
                description = "Notificações",
                isActive = currentRoute == Destinations.TELA_NOTIFICACOES,
                onClick = { navController.navigate(Destinations.TELA_NOTIFICACOES) }
            )

            BottomNavItemSolo(Icons.Outlined.Home, isSelected = false, onClick = {
                navController.navigate(Destinations.TELA_ADICIONAR)
            })


            BottomNavItemSolo(Icons.Outlined.Person, isSelected = false, onClick = {
                navController.navigate(Destinations.TELA_PERFIL)
            })

        }
    }
}

@Composable
fun NavigationIconButton(
    icon: ImageVector,
    filledIcon: ImageVector,
    description: String,
    isActive: Boolean,
    onClick: () -> Unit
) {
    IconButton(
        onClick = onClick,
        modifier = Modifier.size(48.dp)
    ) {
        Icon(
            imageVector = if (isActive) filledIcon else icon,
            contentDescription = description,
            tint = Color.White,
            modifier = Modifier.size(30.dp)
        )
    }
}