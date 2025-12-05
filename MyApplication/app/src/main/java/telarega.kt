package com.example.myapplication.telas

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.navigation.NavController
import com.example.myapplication.R
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.GridView


@Composable
fun BottomNavButton(
    icon: Painter,
    description: String,
    isActive: Boolean,
    onClick: () -> Unit
) {
    val iconColor = if (isActive) Color.White else Color(0xFFC8C8C8)

    IconButton(onClick = onClick) {
        Icon(
            painter = icon,
            contentDescription = description,
            tint = iconColor,
            modifier = Modifier.size(24.dp)
        )
    }
}


@Composable
fun telarega(navController: NavController) {

    val fundoVerde = Color(0xFF004137)
    val headerGreen = Color(0xFF003B32)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(fundoVerde)
    ) {

        Column(modifier = Modifier.fillMaxSize()) {


            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .background(headerGreen)
                    .border(1.dp, Color.Black)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxHeight()
                        .padding(start = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Voltar",
                        tint = Color.White,
                        modifier = Modifier
                            .size(28.dp)
                            .clickable { navController.popBackStack() }
                    )
                }

                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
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
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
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
                    .fillMaxWidth(0.82f)
                    .align(Alignment.CenterHorizontally)
                    .shadow(10.dp, RoundedCornerShape(35.dp))
                    .background(Color.White, RoundedCornerShape(35.dp))
                    .border(2.dp, Color(0xFFC9D7C4), RoundedCornerShape(35.dp))
            ) {

                Column(
                    modifier = Modifier.padding(horizontal = 26.dp, vertical = 22.dp),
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
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Spacer(modifier = Modifier.height(12.dp))


                    Image(
                        painter = painterResource(id = R.drawable.rega),
                        contentDescription = "Regador",
                        modifier = Modifier.size(95.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "É hora de regar sua planta de\nacordo com o cronograma\nconfigurado.",
                        fontSize = 16.sp,
                        color = Color.Black,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(22.dp))

                    Box(
                        modifier = Modifier
                            .background(Color(0xFFDFF1AE), RoundedCornerShape(20.dp))
                            .padding(horizontal = 22.dp, vertical = 10.dp)
                    ) {
                        Text(
                            text = "Última rega:       07h40",
                            fontSize = 15.sp,
                            color = Color.Black,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Spacer(modifier = Modifier.height(25.dp))

                    Button(
                        onClick = { /* ação */ },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFC2E68C)
                        ),
                        shape = RoundedCornerShape(50.dp),
                        modifier = Modifier
                            .height(48.dp)
                            .fillMaxWidth(0.7f)
                    ) {
                        Text(
                            text = "Confirmar rega",
                            color = Color.Black,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                }
            }
        }
    }
}