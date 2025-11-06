package com.example.cuartitosapp.Details.view

import android.graphics.drawable.Drawable
import android.media.MediaSync
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import coil.transform.CircleCropTransformation
import com.example.cuartitosapp.Data.Students


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Homeview (navControler: NavController){
    val  student = ListaEstudiantes()
    Scaffold (
        topBar ={
            CenterAlignedTopAppBar(
                title ={
                    Text("Dashboard")
                }
            )
        }
    ){
        Content(it, student, navControler)
    }
}

@Composable
fun Content(paddingValues: PaddingValues, students: List<Students>, navController: NavController ){
    LazyColumn (
        modifier = Modifier
            .padding(paddingValues)
            .padding(horizontal = 10.dp)

    ){
        items(students){
                student ->
            Box(
                modifier = Modifier
                    .clickable {
                        navController.navigate("Detalis/${student.id}")

                    }

                    .clip(RoundedCornerShape(10))

                    .fillMaxWidth()
                    .size(
                        height = 200.dp,
                        width = 100.dp
                    )
                    .background(color = Color(0xFF11307D))
                    .wrapContentSize(Alignment.Center)
            ) {
                Column {
                    Text(student.name, color = Color.White)
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data(student.image)
                            .transformations(CircleCropTransformation())
                            .build(),
                        contentDescription = "Imagen de ${student.description}"
                    )


                }

            }
            Spacer(modifier = Modifier.height((10.dp)))
        }
    }
}
@Composable
fun ListaEstudiantes(): List<Students> {
    var student = listOf<Students>(
        Students(1, "Alejandro", "Siempre pregunta: ¿Eso viene en el examen?", "https://picsum.photos/250"),
        Students(2, "Valeria", "Es la que se sienta hasta adelante y entrega todo a tiempo", "https://picsum.photos/250"),
        Students(3, "Santiago", "El que tiene dudas existenciales sobre la materia", "https://picsum.photos/250"),
        Students(4, "Camila", "La que siempre pide permiso para ir al baño", "https://picsum.photos/250"),
        Students(5, "Mateo", "El que llega tarde, pero es muy inteligente", "https://picsum.photos/250"),
        Students(6, "Sofía", "La que dibuja en los márgenes de su cuaderno", "https://picsum.photos/250"),
        Students(7, "Sebastián", "El que se distrae fácilmente con una mosca", "https://picsum.photos/250"),
        Students(8, "Isabella", "Siempre está dispuesta a ayudar a sus compañeros", "https://picsum.photos/250"),
        Students(9, "Nicolás", "El que se duerme en la última hora de clase", "https://picsum.photos/250"),
        Students(10, "María", "La que lleva el mejor desayuno de todos", "https://picsum.photos/250"),
        Students(11, "Javier", "El que siempre pregunta si ya se pueden ir a casa", "https://picsum.photos/250"),
        Students(12, "Regina", "La que tiene una letra perfecta y apunta todo", "https://picsum.photos/250"),
        Students(13, "Gabriel", "El que se ríe de todos los chistes del profesor", "https://picsum.photos/250"),
        Students(14, "Paula", "La que siempre quiere debatir sobre cualquier tema", "https://picsum.photos/250"),
        Students(15, "Diego", "El que se sabe todos los datos curiosos del mundo", "https://picsum.photos/250"),
        Students(16,"Armando", "Una descripcion", "https://picsum.photos/250")
    )
    return student
}
