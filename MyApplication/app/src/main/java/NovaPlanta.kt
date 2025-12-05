package com.example.hidratech.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.myapplication.Destinations
import com.example.myapplication.R


val GreenDark = Color(0xFF1B4D3E)
val GreenMedium = Color(0xFF04493E)
val GreenButton = Color(0xFF6B8E23)

@Composable
fun TelaNovaPlanta(navController: NavController) {
    var nome by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(GreenDark)
            .border(2.dp, Color.Black)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            TopBarNovaPlanta(navController)


            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Cadastrar Nova Planta",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(32.dp))


                Text(
                    text = "Nome",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                )


                OutlinedTextField(
                    value = nome,
                    onValueChange = { nome = it },
                    placeholder = { Text("Ex:Lírio", color = Color.Gray) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent
                    )
                )

                Spacer(modifier = Modifier.height(24.dp))


                Text(
                    text = "Tipo (Categoria)",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                )


                OutlinedTextField(
                    value = categoria,
                    onValueChange = { categoria = it },
                    placeholder = { Text("Ex:Plantas Ornamentais", color = Color.Gray) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent
                    )
                )

                Spacer(modifier = Modifier.height(32.dp))


                Text(
                    text = "Valores Ideais",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(20.dp))


                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    ValorCardNew(
                        icon = Icons.Default.WaterDrop,
                        value = "60-70%",
                        subtitle = "(Regar 1-2x/\nDia)",
                        modifier = Modifier
                            .weight(1f)
                            .height(140.dp)
                    )
                    ValorCardNew(
                        icon = Icons.Default.WbSunny,
                        value = "Alta (Sol\nPleno)",
                        subtitle = "",
                        modifier = Modifier
                            .weight(1f)
                            .height(140.dp)
                    )
                    ValorCardNew(
                        icon = Icons.Default.Thermostat,
                        value = "18-25°C",
                        subtitle = "",
                        modifier = Modifier
                            .weight(1f)
                            .height(140.dp)
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))


                Button(
                    onClick = {  },
                    colors = ButtonDefaults.buttonColors(containerColor = GreenButton),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                ) {
                    Text(
                        text = "Cadastrar",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }


            BottomBarNovaPlanta(navController)
        }
    }
}

@Composable
fun TopBarNovaPlanta(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)
            .background(GreenMedium)
            .border(2.dp, Color.Black)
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
                tint = Color.White,
                modifier = Modifier.size(28.dp)
            )
        }


        Row(
            modifier = Modifier.align(Alignment.Center),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {

            Box(
                modifier = Modifier.size(40.dp),
                contentAlignment = Alignment.Center
            ) {

                Image(
                    painter = painterResource(id = R.drawable.hidra),
                    contentDescription = "Logo Hidratech",
                    modifier = Modifier.size(250.dp)
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "HIDRATECH",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp
            )
        }
    }
}

@Composable
fun BottomBarNovaPlanta(navController: NavController) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp),
        color = GreenDark,
        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .border(
                    width = 1.dp,
                    color = Color.Black,
                    shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
                )
                .padding(horizontal = 32.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomIconPlanta(
                icon = Icons.Outlined.Add,
                isSelected = true,
                onClick = { navController.navigate(Destinations.NOVA_PLANTA) }
            )
            BottomIconPlanta(
                icon = Icons.Outlined.Notifications,
                isSelected = false,
                onClick = { navController.navigate(Destinations.TELA_NOTIFICACOES) }
            )
            BottomIconPlanta(
                icon = Icons.Outlined.Home,
                isSelected = false,
                onClick = { navController.navigate(Destinations.TELA_ADICIONAR) }
            )
            BottomIconPlanta(
                icon = Icons.Outlined.Person,
                isSelected = false,
                onClick = { navController.navigate(Destinations.TELA_PERFIL) }
            )
        }
    }
}

@Composable
fun BottomIconPlanta(icon: ImageVector, isSelected: Boolean, onClick: () -> Unit) {
    IconButton(
        onClick = onClick,
        modifier = Modifier.size(48.dp)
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

@Composable
fun ValorCardNew(
    icon: ImageVector,
    value: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .background(Color.White, RoundedCornerShape(20.dp))
            .padding(16.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = GreenDark,
            modifier = Modifier.size(40.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = value,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            textAlign = TextAlign.Center,
            lineHeight = 16.sp
        )

        if (subtitle.isNotEmpty()) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = subtitle,
                fontSize = 11.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center,
                lineHeight = 13.sp
            )
        }
    }
}