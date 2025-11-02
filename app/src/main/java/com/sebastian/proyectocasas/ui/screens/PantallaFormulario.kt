package com.sebastian.proyectocasas.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import coil.compose.rememberAsyncImagePainter
import com.sebastian.proyectocasas.data.Casa
import com.sebastian.proyectocasas.data.RepositorioCasas


@Composable
fun PantallaFormulario(navController: NavController){
    var nombre by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var imagenUri by remember { mutableStateOf<Uri?>(null) }
    //Lanzador launcher del selector de imágenes

    val launcher = rememberLauncherForActivityResult(contract = ActivityResultContracts.GetContent()) {
        uri: Uri? -> imagenUri = uri

    }

    Column(Modifier.padding(16.dp)) {
        Text("Registro de la nueva casa", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre de la casa") },
            isError = nombre.isBlank()
          )
        Spacer(modifier = Modifier.height(8.dp))
        //Botón para seleccionar la imagen

        Button(onClick = {launcher.launch("image/*")}) {
            Text("Seleccionar imagen")
        }
        //Vista previa de la imagen seleccionada
        imagenUri?.let{
            Spacer(modifier = Modifier.height(8.dp))
            Image(
                painter = rememberAsyncImagePainter(it),
                contentDescription = "Imagen Seleccionada",
                modifier = Modifier.fillMaxWidth().height(200.dp)
            )
        }
        OutlinedTextField(
            value = descripcion,
            onValueChange = { descripcion = it },
            label = { Text("Descripción de la casa") },
            isError = descripcion.length<10
        )
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = {
                if(nombre.isNotBlank() && descripcion.length>=10 && imagenUri!=null){
                   // navController.popBackStack()
                    val nuevaCasa = Casa(
                        id = RepositorioCasas.listaCasas.size+1,
                        nombre = nombre,
                        imagenUri = imagenUri,
                        imagenId = null,
                        descripcion = descripcion
                    )
                    RepositorioCasas.agregarCasa(nuevaCasa)
                    navController.navigate("galeria")
                }
            }
        ) {Text("Guardar") }
         }
      }

