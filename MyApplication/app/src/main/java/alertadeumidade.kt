package com.example.myapplication.telas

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.myapplication.Destinations
import com.example.myapplication.R


@Composable
fun NavigationIconButton(
    icon: Any,
    description: String,
    isActive: Boolean,
    onClick: () -> Unit
) {
    val iconColor = if (isActive) Color.White else Color(0x99FFFFFF)
    val iconSize = if (isActive) 32.dp else 28.dp

    IconButton(onClick = onClick) {
        when (icon) {
            is Painter -> {
                Icon(
                    painter = icon,
                    contentDescription = description,
                    tint = iconColor,
                    modifier = Modifier.size(iconSize)
                )
            }
            else -> {
                Icon(
                    imageVector = icon as androidx.compose.ui.graphics.vector.ImageVector,
                    contentDescription = description,
                    tint = iconColor,
                    modifier = Modifier.size(iconSize)
                )
            }
        }
    }
}


@Composable
fun TelaUmidade(navController: NavController) {

    val fundoVerde = Color(0xFF004137)
    val headerGreen = Color(0xFF003B32)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(fundoVerde)
    ) {

        Column(
            modifier = Modifier.fillMaxSize()
        ) {


            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(70.dp)
                    .background(headerGreen)
                    .border(2.dp, Color.Black)
            ) {

                IconButton(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(start = 16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Voltar",
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }


                Row(
                    modifier = Modifier
                        .align(Alignment.Center),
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


                Box(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 16.dp)
                        .size(28.dp)
                )
            }

            Spacer(modifier = Modifier.height(40.dp))


            Text(
                text = "Tomate Cereja",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(top = 16.dp, bottom = 60.dp)
                    .align(Alignment.CenterHorizontally),
                textAlign = TextAlign.Center
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth(0.78f)
                    .align(Alignment.CenterHorizontally)
                    .shadow(12.dp, RoundedCornerShape(40.dp))
                    .border(
                        2.dp,
                        Color(0xFFDCE7C6),
                        RoundedCornerShape(40.dp)
                    )
                    .background(Color.White, RoundedCornerShape(40.dp))
            ) {

                Column(
                    modifier = Modifier.padding(horizontal = 28.dp, vertical = 22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Fechar",
                            tint = Color.Black,
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Alerta de Umidade",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Icon(
                        painter = painterResource(id = R.drawable.alerta),
                        contentDescription = null,
                        tint = Color(0xFF3BA8FF),
                        modifier = Modifier.size(90.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "O sensor detectou baixa umidade.\nRegue o solo até que fique\nlevemente úmido, evitando encharcar.",
                        fontSize = 15.sp,
                        color = Color.Black,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Box(
                        modifier = Modifier
                            .background(Color(0xFFD6ECFF), RoundedCornerShape(20.dp))
                            .padding(horizontal = 20.dp, vertical = 10.dp)
                    ) {
                        Text(
                            text = "Umidade atual: 30%",
                            fontSize = 15.sp,
                            color = Color.Black
                        )
                    }

                    Spacer(modifier = Modifier.height(25.dp))

                    Button(
                        onClick = { /* ação */ },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF3BA8FF)
                        ),
                        shape = RoundedCornerShape(50.dp),
                        modifier = Modifier.height(45.dp)
                    ) {
                        Text(
                            text = "Regar agora!",
                            color = Color.White,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                }
            }
        }
    }
}

