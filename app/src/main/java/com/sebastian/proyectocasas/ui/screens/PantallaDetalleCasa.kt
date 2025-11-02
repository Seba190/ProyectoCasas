package com.sebastian.proyectocasas.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.sebastian.proyectocasas.data.RepositorioCasas
import kotlin.random.Random
import com.sebastian.proyectocasas.R

@Composable
fun PantallaDetalleCasa(navController: NavController, id: Int){
    val casa = RepositorioCasas.getCasaPorId(id) ?: return
    var offset by remember { mutableStateOf(Offset.Zero) }
    var colorFondo by remember { mutableStateOf(Color.White) }


    Column(modifier = Modifier
        .fillMaxSize().background(colorFondo).padding(16.dp)) {
        //Botón de volver atrás
        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier.align(Alignment.Start)
        ) {
            Text("Volver")
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(casa.nombre, fontSize = 24.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
        Spacer(modifier = Modifier.height(12.dp))
        Box(modifier = Modifier.fillMaxWidth().height(300.dp).pointerInput(Unit) {
            detectTransformGestures { _, pan, zoom, rotacionDelta -> offset += pan }
        }, contentAlignment = Alignment.Center) {
            if(casa.imagenUri!=null){
            Image(
                painter = rememberAsyncImagePainter(casa.imagenUri),
               // painter = painterResource(id = casa.imagenId),
                contentDescription = casa.nombre,
                modifier = Modifier.graphicsLayer(translationY = offset.y, translationX = offset.x)
            )}else{
                Image(
                    //painter = rememberAsyncImagePainter(casa.imagenUri),
                    painter = painterResource(id = casa.imagenId ?: R.drawable.casa1),
                    contentDescription = casa.nombre,
                    modifier = Modifier.graphicsLayer(translationY = offset.y, translationX = offset.x)
                )
            }
         }
        Spacer(modifier = Modifier.height(16.dp))
        Text(casa.descripcion)
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = {
            colorFondo = Color(Random.nextFloat(),Random.nextFloat(),Random.nextFloat(),1f)
        }){
            Text("Cambia fondo")
        }


       }
    }
