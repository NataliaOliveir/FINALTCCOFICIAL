import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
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


val GreenDark = Color(0xFF04493E)
val GreenMedium = Color(0xFF04493E)
val GreenButton = Color(0xFF6B8E23)
val YellowGreen = Color(0xFF000000)

@Composable
fun TomateCerejanotifica(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(GreenDark)
            .border(2.dp, Color.Black)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            TopBarNotifica(navController)


            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Tomate Cereja",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(24.dp))


                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {

                    Image(
                        painter = painterResource(id = R.drawable.tomate),
                        contentDescription = "Tomate Cereja",
                        modifier = Modifier
                            .size(180.dp)
                            .weight(1f)
                    )

                    Spacer(modifier = Modifier.width(16.dp))


                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        InfoCardCompact(
                            icon = Icons.Default.WaterDrop,
                            label = "Umidade Do Solo",
                            value = "60%",
                            valueColor = YellowGreen
                        )
                        InfoCardCompact(
                            icon = Icons.Default.WbSunny,
                            label = "Luminosidade",
                            value = "Alta",
                            valueColor = YellowGreen
                        )
                        InfoCardCompact(
                            icon = Icons.Default.Thermostat,
                            label = "Temperatura",
                            value = "25°C",
                            valueColor = YellowGreen
                        )
                    }
                }

                Spacer(modifier = Modifier.height(28.dp))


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
                    IdealCardNew(
                        icon = Icons.Default.WaterDrop,
                        value = "60-70%",
                        subtitle = "(Regar 1-2x/\nDia)",
                        modifier = Modifier
                            .weight(1f)
                            .height(140.dp)
                    )
                    IdealCardNew(
                        icon = Icons.Default.Thermostat,
                        value = "20-28°C",
                        subtitle = "",
                        modifier = Modifier
                            .weight(1f)
                            .height(140.dp)
                    )
                    IdealCardNew(
                        icon = Icons.Default.WbSunny,
                        value = "Última Rega:\n28/09 Às\n20:15",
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
                        text = "Irrigar Agora",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }


            BottomBarNotifica(navController)
        }
    }
}

@Composable
fun TopBarNotifica(navController: NavController) {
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
                modifier = Modifier.size(60.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.hidra),
                    contentDescription = "Logo Hidratech",
                    modifier = Modifier.size(60.dp)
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
fun BottomBarNotifica(navController: NavController) {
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
            BottomIcon(
                icon = Icons.Outlined.Add,
                isSelected = false,
                onClick = { navController.navigate(Destinations.NOVA_PLANTA) }
            )
            BottomIcon(
                icon = Icons.Filled.Notifications,
                isSelected = true,
                onClick = { navController.navigate(Destinations.TELA_NOTIFICACOES) }
            )
            BottomIcon(
                icon = Icons.Outlined.Home,
                isSelected = false,
                onClick = { navController.navigate(Destinations.TELA_ADICIONAR) }
            )
            BottomIcon(
                icon = Icons.Outlined.Person,
                isSelected = false,
                onClick = { navController.navigate(Destinations.TELA_PERFIL) }
            )
        }
    }
}

@Composable
fun BottomIcon(icon: ImageVector, isSelected: Boolean, onClick: () -> Unit) {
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
fun InfoCardCompact(
    icon: ImageVector,
    label: String,
    value: String,
    valueColor: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(12.dp))
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = GreenDark,
            modifier = Modifier.size(28.dp)
        )

        Spacer(modifier = Modifier.width(10.dp))

        Column {
            Text(
                text = label,
                fontSize = 12.sp,
                color = Color.Black,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = value,
                fontSize = 16.sp,
                color = valueColor,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun IdealCardNew(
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