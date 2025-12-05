package com.example.hidratech

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController


@Composable
fun telaMonitoramento(navController: NavHostController) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Color(0xFF2E7D32),
            background = Color(0xFFD4E5B8)
        )
    ) {
        Scaffold(
            containerColor = Color(0xFFD4E5B8),
            bottomBar = { BottomNavigationBar() }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {

                TopBar(navController)


                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 32.dp)
                ) {
                    Text(
                        text = "Tomate Cereja",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2C3E2C),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text(
                        text = "10/10/25",
                        fontSize = 14.sp,
                        color = Color(0xFF4A5C4A),
                        modifier = Modifier.padding(top = 4.dp, bottom = 32.dp)
                    )


                    MonitoringCard(
                        icon = Icons.Default.WaterDrop,
                        iconColor = Color(0xFF2196F3),
                        title = "Umidade do solo",
                        status = "Solo seco - Regue agora!"
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    MonitoringCard(
                        icon = Icons.Default.WbSunny,
                        iconColor = Color(0xFFFFA726),
                        title = "Luminosidade",
                        status = "Luminosidade ideal para crescimento!"
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    MonitoringCard(
                        icon = Icons.Default.Thermostat,
                        iconColor = Color(0xFFEF5350),
                        title = "Temperatura",
                        status = "Temperatura baixa demais!"
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    MonitoringCard(
                        icon = Icons.Default.Grass,
                        iconColor = Color(0xFF66BB6A),
                        title = "Rega programada",
                        status = "Hora da rega diária!"
                    )
                }
            }
        }
    }
}

@Composable
fun TopBar(navController: NavHostController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = { navController.popBackStack() }) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = "Voltar",
                tint = Color(0xFF2C3E2C)
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Box(
            modifier = Modifier
                .size(32.dp)
                .background(Color(0xFF2E7D32), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.WaterDrop,
                contentDescription = "Logo",
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = "HIDRATECH",
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2E7D32),
            fontSize = 16.sp
        )
    }
}

@Composable
fun MonitoringCard(
    icon: ImageVector,
    iconColor: Color,
    title: String,
    status: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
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
                tint = iconColor,
                modifier = Modifier.size(28.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF2C3E2C),
                    fontSize = 16.sp
                )
                Text(
                    text = status,
                    color = Color(0xFF5C6B5C),
                    fontSize = 14.sp,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }

            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "Ver detalhes",
                tint = Color(0xFFBDBDBD)
            )
        }
    }
}

@Composable
fun BottomNavigationBar() {
    NavigationBar(
        containerColor = Color.White,
        contentColor = Color(0xFF2E7D32)
    ) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Add, contentDescription = "Adicionar") },
            selected = false,
            onClick = { }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Notifications, contentDescription = "Notificações") },
            selected = false,
            onClick = { }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            selected = true,
            onClick = { }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Person, contentDescription = "Perfil") },
            selected = false,
            onClick = { }
        )
    }
}

