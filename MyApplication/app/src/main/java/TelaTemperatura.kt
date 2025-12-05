package com.example.myapplication.telas

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.outlined.Apps
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.rounded.ArrowBackIosNew
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.myapplication.Destinations
import com.example.myapplication.R


val ForestDarkTemp = Color(0xFF003B32)
val ThinBlackBorderTemp = Color.Black

@Composable
fun TelaTemperatura(navController: NavHostController) {
    Scaffold(
        topBar = { AppHeaderTemp(navController) },
        containerColor = ForestDarkTemp
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {


            Text(
                text = "Tomate Cereja",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp, bottom = 60.dp)
            )


            TemperatureAlertBox()

            Spacer(modifier = Modifier.weight(1f))
        }
    }
}


@Composable
fun AppHeaderTemp(navController: NavHostController) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .border(2.dp, ThinBlackBorderTemp)
            .background(ForestDarkTemp)
    ) {


        Row(
            modifier = Modifier
                .fillMaxHeight()
                .padding(start = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector = Icons.Rounded.ArrowBackIosNew,
                    contentDescription = "Voltar",
                    tint = Color.White
                )
            }
        }


        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.hidra),
                contentDescription = "Logo Hidratech",
                modifier = Modifier.size(35.dp)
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
fun TemperatureAlertBox() {

    Box(
        modifier = Modifier
            .fillMaxWidth(0.78f)
            .shadow(12.dp, RoundedCornerShape(40.dp))
            .border(2.dp, Color(0xFFDCE7C6), RoundedCornerShape(40.dp))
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
                text = "Alerta de Temperatura",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(10.dp))


            Icon(
                painter = painterResource(id = R.drawable.thermometer),
                contentDescription = null,
                tint = Color(0xFFE57373),
                modifier = Modifier.size(90.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))


            Text(
                text = "O ambiente está abaixo da temperatura ideal.\nMantenha a planta em um local mais aquecido.",
                fontSize = 15.sp,
                color = Color.Black,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            Box(
                modifier = Modifier
                    .background(Color(0xFFFFD6D6), RoundedCornerShape(20.dp))
                    .padding(horizontal = 20.dp, vertical = 10.dp)
            ) {
                Text(
                    text = "Temperatura atual: 13%",
                    fontSize = 15.sp,
                    color = Color.Black
                )
            }

            Spacer(modifier = Modifier.height(25.dp))


            Button(
                onClick = {  },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE57373)
                ),
                shape = RoundedCornerShape(50.dp),
                modifier = Modifier.height(45.dp)
            ) {
                Text(
                    text = "Ver cuidados no frio",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

