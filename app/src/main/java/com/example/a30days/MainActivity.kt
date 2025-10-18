package com.example.a30days

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a30days.ui.theme._30DaysTheme
import com.example.a30days.data.dias

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _30DaysTheme {

                    App30Days()
                }
            }
        }
    }

@Composable
fun DayElement(dia: Int, titulo: String, imagen: Int, descripcion: String) {
    Card (modifier = Modifier.padding(horizontal = 30.dp).padding(bottom = 5.dp)){
        val mod: Modifier = Modifier.padding(horizontal = 15.dp, vertical = 5.dp)
        Text(text = "Dia $dia", modifier = mod)
        Text(text = titulo,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = mod
        )
        Image(
            painter = painterResource(imagen),
            contentDescription = null,
            modifier = mod
        )
        Text(text = descripcion, modifier = mod)
    }
}

@Composable
fun ListDays() {
    LazyColumn {
        items(dias) { dia ->
            DayElement(
                dia.dia,
                dia.titulo,
                dia.imagen,
                dia.descripcion
            )
        }
    }
}

@Composable
fun App30Days() {
    Column (modifier = Modifier.padding(horizontal = 30.dp).fillMaxSize()){
        Text("30 days",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 30.dp)
        )
        ListDays()
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    _30DaysTheme {
        App30Days()
    }
}