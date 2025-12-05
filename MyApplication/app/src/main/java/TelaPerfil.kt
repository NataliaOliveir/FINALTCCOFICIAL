package com.example.hidratech.ui.screens

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.util.Base64
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.launch
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Grass
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.myapplication.Destinations
import com.example.myapplication.R
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import java.io.ByteArrayOutputStream
import kotlin.math.max

// 🎨 Cores do Perfil
private val GreenDarkPerfil = Color(0xFF1B4D3E)
private val GreenMediumPerfil = Color(0xFF04493E)
private val GreenLightPerfil = Color(0xFF6B8E6B)
private val GreenCardPerfil = Color(0xFFB8D4A8)

data class UserProfile(
    val nome: String = "",
    val email: String = "",
    val fotoUrl: String = "",
    val totalPlantas: Int = 0
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaPerfil(navController: NavController) {
    val context = LocalContext.current
    val auth = Firebase.auth
    val firestore = Firebase.firestore

    var userProfile by remember { mutableStateOf<UserProfile?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var isUploadingPhoto by remember { mutableStateOf(false) }

    var showCropDialog by remember { mutableStateOf(false) }
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }
    var capturedBitmap by remember { mutableStateOf<Bitmap?>(null) }

    var showBottomSheet by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState()

    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    // --- FUNÇÃO DE UPLOAD ---
    fun uploadBitmap(bitmap: Bitmap) {
        scope.launch {
            isUploadingPhoto = true
            showBottomSheet = false
            try {
                val base64 = bitmapToBase64(bitmap)
                if (base64.isNotEmpty()) {
                    val fotoUrl = "data:image/jpeg;base64,$base64"
                    auth.currentUser?.uid?.let { userId ->
                        firestore.collection("usuarios")
                            .document(userId)
                            .set(mapOf("fotoUrl" to fotoUrl), SetOptions.merge())
                            .await()
                    }
                    userProfile = userProfile?.copy(fotoUrl = fotoUrl)
                    snackbarHostState.showSnackbar("Foto atualizada com sucesso")
                } else {
                    snackbarHostState.showSnackbar("Erro ao processar a foto")
                }
            } catch (e: Exception) {
                snackbarHostState.showSnackbar("Erro: ${e.message}")
            } finally {
                isUploadingPhoto = false
                selectedImageUri = null
                capturedBitmap = null
            }
        }
    }

    // --- FUNÇÃO PARA REMOVER FOTO ---
    fun removePhoto() {
        scope.launch {
            showBottomSheet = false
            try {
                auth.currentUser?.uid?.let { userId ->
                    firestore.collection("usuarios")
                        .document(userId)
                        .update("fotoUrl", "")
                        .await()
                }
                userProfile = userProfile?.copy(fotoUrl = "")
                snackbarHostState.showSnackbar("Foto removida")
            } catch (e: Exception) {
                snackbarHostState.showSnackbar("Erro ao remover foto: ${e.message}")
            }
        }
    }

    // --- LAUNCHERS ---
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            selectedImageUri = it
            showBottomSheet = false
            showCropDialog = true
        }
    }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap: Bitmap? ->
        if (bitmap != null) {
            uploadBitmap(bitmap)
        }
    }

    // Dialog de Crop (Estilo WhatsApp)
    if (showCropDialog && selectedImageUri != null) {
        ImageCropDialog(
            imageUri = selectedImageUri!!,
            context = context,
            onDismiss = {
                showCropDialog = false
                selectedImageUri = null
            },
            onCropComplete = { bitmap ->
                showCropDialog = false
                uploadBitmap(bitmap)
            }
        )
    }

    LaunchedEffect(Unit) {
        val userId = auth.currentUser?.uid
        if (userId == null) {
            navController.navigate("login") { launchSingleTop = true }
            isLoading = false
            return@LaunchedEffect
        }
        try {
            userProfile = fetchUserProfile(userId, firestore)
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            isLoading = false
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(GreenDarkPerfil)
            .border(2.dp, Color.Black)
    ) {
        if (isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center), color = Color.White)
        } else {
            Column(modifier = Modifier.fillMaxSize()) {
                TopBarPerfil(navController)

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Meu Perfil",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(20.dp))


                    Box(modifier = Modifier.size(170.dp), contentAlignment = Alignment.Center) {
                        Box(
                            modifier = Modifier
                                .size(170.dp)
                                .background(
                                    brush = Brush.linearGradient(
                                        colors = listOf(Color(0xFF6BCF8E), Color(0xFF4B640A))
                                    ),
                                    shape = CircleShape
                                )
                        )

                        Card(
                            modifier = Modifier
                                .size(160.dp)
                                .clickable { showBottomSheet = true },
                            shape = CircleShape,
                            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(GreenLightPerfil),
                                contentAlignment = Alignment.Center
                            ) {
                                if (isUploadingPhoto) {
                                    CircularProgressIndicator(
                                        color = Color.White,
                                        modifier = Modifier.size(40.dp),
                                        strokeWidth = 3.dp
                                    )
                                } else if (!userProfile?.fotoUrl.isNullOrEmpty()) {
                                    val fotoUrl = userProfile?.fotoUrl ?: ""

                                    if (fotoUrl.startsWith("data:image")) {
                                        val base64String = fotoUrl.substringAfter("base64,")
                                        val imageBytes = Base64.decode(base64String, Base64.DEFAULT)
                                        val bitmap = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.size)

                                        if (bitmap != null) {
                                            Image(
                                                bitmap = bitmap.asImageBitmap(),
                                                contentDescription = "Foto de perfil",
                                                modifier = Modifier.fillMaxSize().clip(CircleShape),
                                                contentScale = ContentScale.Crop
                                            )
                                        }
                                    } else {
                                        AsyncImage(
                                            model = fotoUrl,
                                            contentDescription = "Foto de perfil",
                                            modifier = Modifier.fillMaxSize().clip(CircleShape),
                                            contentScale = ContentScale.Crop
                                        )
                                    }
                                } else {
                                    Icon(
                                        imageVector = Icons.Default.Person,
                                        contentDescription = null,
                                        tint = Color.White.copy(alpha = 0.8f),
                                        modifier = Modifier.size(80.dp)
                                    )
                                }
                            }
                        }

                        // Botão Câmera
                        if (!isUploadingPhoto) {
                            Surface(
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .offset(x = (-4).dp, y = (-4).dp)
                                    .size(48.dp)
                                    .clickable { showBottomSheet = true },
                                shape = CircleShape,
                                color = Color(0xFF4B640A),
                                shadowElevation = 6.dp,
                                border = BorderStroke(3.dp, Color.White)
                            ) {
                                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                                    Icon(
                                        imageVector = Icons.Default.CameraAlt,
                                        contentDescription = "Alterar foto",
                                        tint = Color.White,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // CARD DE INFORMAÇÕES
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 6.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = GreenMediumPerfil.copy(alpha = 0.5f)
                        ),
                        elevation = CardDefaults.cardElevation(3.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = userProfile?.nome ?: "Usuário",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )

                            Spacer(Modifier.height(4.dp))

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.Email,
                                    contentDescription = null,
                                    tint = Color.White.copy(alpha = 0.7f),
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text(
                                    userProfile?.email ?: "",
                                    fontSize = 12.sp,
                                    color = Color.White.copy(alpha = 0.7f)
                                )
                            }

                            Spacer(Modifier.height(8.dp))
                            HorizontalDivider(color = Color.White.copy(alpha = 0.2f))
                            Spacer(Modifier.height(8.dp))

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.Grass,
                                    contentDescription = null,
                                    tint = Color(0xFF6BCF8E),
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(Modifier.width(8.dp))
                                Column {
                                    Text(
                                        "${userProfile?.totalPlantas ?: 0}",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                    Text(
                                        "Plantas cadastradas",
                                        fontSize = 10.sp,
                                        color = Color.White.copy(alpha = 0.7f)
                                    )
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(16.dp))

                    // MENUS DE NAVEGAÇÃO
                    Text(
                        text = "Navegação",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White,
                        modifier = Modifier.fillMaxWidth().padding(start = 4.dp)
                    )

                    Spacer(Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        MenuCard(
                            icon = Icons.Default.Grass,
                            text = "Minhas\nPlantas",
                            onClick = { navController.navigate(Destinations.TELA_ADICIONAR) },
                            modifier = Modifier.weight(1f)
                        )
                        MenuCard(
                            icon = Icons.Default.Notifications,
                            text = "Notificação",
                            onClick = { navController.navigate(Destinations.TELA_NOTIFICACOES) },
                            modifier = Modifier.weight(1f)
                        )
                        MenuCard(
                            icon = Icons.Default.Add,
                            text = "Adicionar\nPlanta",
                            onClick = { navController.navigate(Destinations.NOVA_PLANTA) },
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(Modifier.height(14.dp))

                    Text(
                        text = "Configurações e Suporte",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White,
                        modifier = Modifier.fillMaxWidth().padding(start = 4.dp)
                    )

                    Spacer(Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        MenuCard(
                            icon = Icons.Default.Settings,
                            text = "Configurações",
                            onClick = { navController.navigate(Destinations.TelaConfiguracao) },
                            modifier = Modifier.weight(1f)
                        )
                        MenuCard(
                            icon = Icons.Default.Lock,
                            text = "Mudar\nSenha",
                            onClick = { navController.navigate(Destinations.TELA_MUDAR_SENHA) },
                            modifier = Modifier.weight(1f)
                        )
                        MenuCard(
                            icon = Icons.Default.Help,
                            text = "Dúvidas",
                            onClick = { navController.navigate(Destinations.Duvidas) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                BottomBarPerfil(navController)
            }

            // Bottom Sheet
            if (showBottomSheet) {
                ModalBottomSheet(
                    onDismissRequest = { showBottomSheet = false },
                    sheetState = sheetState,
                    containerColor = Color.White
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 32.dp)
                    ) {
                        Text(
                            text = "Foto de perfil",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = GreenDarkPerfil,
                            modifier = Modifier.padding(16.dp)
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.SpaceAround
                        ) {
                            BottomSheetIcon(
                                icon = Icons.Default.CameraAlt,
                                text = "Câmera",
                                color = GreenMediumPerfil,
                                onClick = { cameraLauncher.launch() }
                            )
                            BottomSheetIcon(
                                icon = Icons.Default.PhotoLibrary,
                                text = "Galeria",
                                color = GreenMediumPerfil,
                                onClick = { galleryLauncher.launch("image/*") }
                            )
                            if (!userProfile?.fotoUrl.isNullOrEmpty()) {
                                BottomSheetIcon(
                                    icon = Icons.Default.Delete,
                                    text = "Remover",
                                    color = Color.Red,
                                    onClick = { removePhoto() }
                                )
                            }
                        }
                    }
                }
            }

            Box(Modifier.fillMaxSize()) {
                SnackbarHost(
                    hostState = snackbarHostState,
                    modifier = Modifier.align(Alignment.BottomCenter)
                )
            }
        }
    }
}

// --------------------------------------------------------------------
// 🎨 DIALOG DE CROP CORRIGIDO (Garante Proporcionalidade no Zoom Mínimo)
// --------------------------------------------------------------------

@Composable
fun ImageCropDialog(
    imageUri: Uri,
    context: Context,
    onDismiss: () -> Unit,
    onCropComplete: (Bitmap) -> Unit
) {
    var bitmap by remember { mutableStateOf<Bitmap?>(null) }
    var minScale by remember { mutableStateOf(1f) } // Escala mínima para COBRIR o quadrado de corte
    var scale by remember { mutableStateOf(1f) }
    var offsetX by remember { mutableStateOf(0f) }
    var offsetY by remember { mutableStateOf(0f) }

    var containerSize by remember { mutableStateOf(0f) }

    LaunchedEffect(imageUri) {
        try {
            val inputStream = context.contentResolver.openInputStream(imageUri)
            val originalBitmap = BitmapFactory.decodeStream(inputStream)
            inputStream?.close()

            if (originalBitmap != null) {
                bitmap = originalBitmap
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Mover e Zoom", fontWeight = FontWeight.Bold, color = GreenDarkPerfil) },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                bitmap?.let { bmp ->
                    // Área de Crop Quadrada
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1f) // Garante que é quadrado
                            .background(Color.Black)
                            .clip(RoundedCornerShape(0.dp))
                            .onGloballyPositioned { coordinates ->
                                val newSize = coordinates.size.width.toFloat()
                                if (containerSize == 0f || newSize != containerSize) {
                                    containerSize = newSize

                                    // CORREÇÃO: Calcula minScale (FILL) baseado no tamanho real do container
                                    val ratioWidth = containerSize / bmp.width
                                    val ratioHeight = containerSize / bmp.height
                                    val calculatedMinScale = max(ratioWidth, ratioHeight)

                                    if (scale == 1f) {
                                        scale = calculatedMinScale // Define a escala inicial para preencher
                                    }
                                    minScale = calculatedMinScale
                                }
                            }
                            .pointerInput(Unit) {
                                detectTransformGestures { _, pan, zoom, _ ->
                                    // CORREÇÃO: Limite inferior do zoom é a escala mínima calculada
                                    scale = (scale * zoom).coerceIn(minScale, minScale * 5f)

                                    // Limites de pan
                                    // O pan só pode ser aplicado se a imagem for maior que a tela (zoom > 1.0)
                                    val imageDisplayWidth = bmp.width * scale
                                    val imageDisplayHeight = bmp.height * scale

                                    val maxPanX = if (imageDisplayWidth > containerSize) (imageDisplayWidth - containerSize) / 2f else 0f
                                    val maxPanY = if (imageDisplayHeight > containerSize) (imageDisplayHeight - containerSize) / 2f else 0f

                                    offsetX = (offsetX + pan.x).coerceIn(-maxPanX, maxPanX)
                                    offsetY = (offsetY + pan.y).coerceIn(-maxPanY, maxPanY)
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        // Imagem
                        Image(
                            bitmap = bmp.asImageBitmap(),
                            contentDescription = "Crop",
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer(
                                    scaleX = scale,
                                    scaleY = scale,
                                    translationX = offsetX,
                                    translationY = offsetY
                                ),
                            // CORREÇÃO: Usar ContentScale.None para não interferir no graphicsLayer
                            contentScale = ContentScale.None
                        )

                        // Guia Visual: Círculo (Para mostrar como ficará no perfil)
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            drawCircle(
                                color = Color.White.copy(alpha = 0.5f),
                                radius = size.minDimension / 2,
                                style = Stroke(width = 3.dp.toPx())
                            )
                        }

                        // Grade estilo WhatsApp (Opcional, linhas finas)
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .border(1.dp, Color.White.copy(alpha = 0.3f))
                        )
                    }
                }
                Spacer(Modifier.height(8.dp))
                Text("Pince para zoom • Arraste para ajustar", fontSize = 12.sp, color = Color.Gray)
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    bitmap?.let { bmp ->
                        // Passa a minScale correta para a função de corte
                        val cropped = cropBitmapCentered(bmp, scale, offsetX, offsetY, containerSize, minScale)
                        onCropComplete(cropped)
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = GreenDarkPerfil)
            ) {
                Text("OK")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar", color = Color.Gray) }
        },
        containerColor = Color.White
    )
}

// Lógica simplificada de corte centralizado baseada no zoom/pan visual
fun cropBitmapCentered(
    bitmap: Bitmap,
    scale: Float,
    offsetX: Float,
    offsetY: Float,
    viewSize: Float,
    minScale: Float
): Bitmap {
    try {
        if (viewSize == 0f) return bitmap

        // O fator de escala que deve ser aplicado à imagem original é a 'scale' do usuário.
        val drawScale = scale

        // Queremos um quadrado de saída de 512x512
        val outputSize = 512

        // Cria um bitmap novo quadrado
        val result = Bitmap.createBitmap(outputSize, outputSize, Bitmap.Config.ARGB_8888)
        val canvas = android.graphics.Canvas(result)
        val paint = android.graphics.Paint(android.graphics.Paint.FILTER_BITMAP_FLAG)
        val m = android.graphics.Matrix()

        // Escala: O zoom do usuário (drawScale) precisa ser ajustado para o tamanho do OUTPUT (512)
        // O fator de ajuste é: (outputSize / viewSize)
        val viewToOutputScale = outputSize / viewSize
        val finalImageScale = drawScale * viewToOutputScale

        m.postScale(finalImageScale, finalImageScale)

        // Translação: O offsetX/Y do usuário é no contexto da View, precisamos mapear para o Canvas de 512px.
        val drawOffsetX = offsetX * viewToOutputScale
        val drawOffsetY = offsetY * viewToOutputScale

        // Centraliza a imagem (no Canvas de 512) antes de aplicar o offset do usuário
        val imageDrawWidth = bitmap.width * finalImageScale
        val imageDrawHeight = bitmap.height * finalImageScale
        m.postTranslate((outputSize - imageDrawWidth) / 2f, (outputSize - imageDrawHeight) / 2f)

        // Aplica o offset do usuário
        m.postTranslate(drawOffsetX, drawOffsetY)

        canvas.drawBitmap(bitmap, m, paint)

        return result
    } catch (e: Exception) {
        e.printStackTrace()
        return bitmap
    }
}

// --------------------------------------------------------------------
// FUNÇÕES AUXILIARES (Sem alterações)
// --------------------------------------------------------------------

fun bitmapToBase64(bitmap: Bitmap): String {
    return try {
        val outputStream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.JPEG, 85, outputStream)
        val byteArray = outputStream.toByteArray()
        Base64.encodeToString(byteArray, Base64.NO_WRAP)
    } catch (e: Exception) { "" }
}

suspend fun fetchUserProfile(userId: String, firestore: FirebaseFirestore): UserProfile? {
    if (userId.isEmpty()) return null
    return try {
        val snapshot = firestore.collection("usuarios").document(userId).get().await()
        if (!snapshot.exists()) return null
        val plantasSnapshot = firestore.collection("plantas").whereEqualTo("userId", userId).get().await()
        UserProfile(
            nome = snapshot.getString("nome") ?: "Usuário",
            email = snapshot.getString("email") ?: "",
            fotoUrl = snapshot.getString("fotoUrl") ?: "",
            totalPlantas = plantasSnapshot.size()
        )
    } catch (e: Exception) { null }
}

@Composable
fun TopBarPerfil(navController: NavController) {
    Box(
        modifier = Modifier.fillMaxWidth().height(56.dp).background(GreenMediumPerfil).border(2.dp, Color.Black)
    ) {
        IconButton(onClick = { navController.popBackStack() }, modifier = Modifier.align(Alignment.CenterStart)) {
            Icon(Icons.Default.ArrowBack, "Voltar", tint = Color.White)
        }
        Row(Modifier.align(Alignment.Center), verticalAlignment = Alignment.CenterVertically) {
            Image(painter = painterResource(R.drawable.hidra), contentDescription = "Logo", modifier = Modifier.size(50.dp))
            Spacer(Modifier.width(8.dp))
            Text("HIDRATECH", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
        }
    }
}

@Composable
fun BottomSheetIcon(icon: ImageVector, text: String, color: Color, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable { onClick() }.padding(12.dp)) {
        Box(
            modifier = Modifier.size(50.dp).border(1.dp, color.copy(alpha = 0.2f), CircleShape).background(Color.Transparent, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(imageVector = icon, contentDescription = text, tint = color, modifier = Modifier.size(24.dp))
        }
        Spacer(Modifier.height(8.dp))
        Text(text = text, fontSize = 14.sp, color = Color.Black)
    }
}

@Composable
fun MenuCard(icon: ImageVector, text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.height(100.dp).clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = GreenCardPerfil),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = GreenDarkPerfil, modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = text, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = GreenDarkPerfil, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
        }
    }
}

@Composable
fun BottomBarPerfil(navController: NavController) { }