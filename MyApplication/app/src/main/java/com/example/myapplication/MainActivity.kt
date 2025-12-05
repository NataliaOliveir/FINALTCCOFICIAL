package com.example.myapplication


import TomateCerejanotifica
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.hidratech.telaMonitoramento
import com.example.hidratech.ui.screens.TelaNovaPlanta
import com.example.hidratech.ui.screens.TelaPerfil

import com.example.myapplication.telas.TelaTemperatura
import com.example.myapplication.telas.TelaUmidade
import com.example.myapplication.telas.notificacao
import com.example.myapplication.telas.telarega
import com.example.myapplication.ui.screens.telamudarsenha
import com.hidratech.app.TelaDicasEnergia
import com.hidratech.app.TelaDicasRegar
import com.hidratech.app.TelaDicasSolo
import telaluminosidade





class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val navController = rememberNavController()

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Destinations.TELA_LOGIN,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable(Destinations.TELA_LOGIN) {
                            TelaLogin(navController)
                        }
                        composable(Destinations.TELA_CADASTRAR) {
                            TelaCadastrar(navController)
                        }
                        composable(Destinations.Tela_Monitoramento) {
                            telaMonitoramento(navController)
                        }
                        composable(Destinations.TELA_TOMATE_CEREJA) {
                            TomateCerejanotifica(navController)
                        }
                        composable(Destinations.TELA_ADICIONAR) {
                            telaAdicionar(navController)
                        }
                        composable(Destinations.NOVA_PLANTA) {
                            TelaNovaPlanta(navController)
                        }
                        composable(Destinations.TELA_DICAS_SOLO) {
                            TelaDicasSolo(navController)
                        }
                        composable(Destinations.TELA_DICAS_ENERGIA) {
                            TelaDicasEnergia(navController)
                        }
                        composable(Destinations.TELA_DICAS_REGAR) {
                            TelaDicasRegar(navController)
                        }

                        composable(Destinations.TELA_PERFIL) {
                            TelaPerfil(navController)
                        }
                        composable(Destinations.TELA_UMIDADE){
                            TelaUmidade(navController)
                        }
                        composable(Destinations.TELA_LUMINOSIDADE) {
                            telaluminosidade(navController)
                        }
                        composable(Destinations.TELA_NOTIFICACOES) {
                            notificacao(navController)
                        }
                        composable(Destinations.TELA_TEMPERATURA){
                            TelaTemperatura(navController)
                        }
                        composable(Destinations.TELA_REGA){
                            telarega(navController)
                        }
                        composable(Destinations.TELA_MUDAR_SENHA){
                            telamudarsenha(navController)
                        }
                        composable(Destinations.Duvidas){
                            duvidas(navController)
                        }
                        composable(Destinations.TelaConfiguracao){
                            TelaConfiguracao(navController)
                        }

                    }


                }

            }
        }
    }
}






































































































































































































