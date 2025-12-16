package com.example.examformatif

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.examformatif.ui.theme.ExamformatifTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExamformatifTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    LayoutScreen()
                }
            }
        }
    }
}

@Composable
fun LayoutScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "MISE EN PAGE",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            textAlign = TextAlign.Center
        )

        // Ligne horizontale séparant le titre et le bouton
        Box(modifier = Modifier
            .fillMaxWidth()
            .background(Color.Gray)
            .padding(vertical = 0.dp)
            .height(1.dp))

        Button(
            onClick = {},
            modifier = Modifier
                .padding(top = 12.dp)
                .fillMaxWidth()
        ) {
            Text(text = "EXAMEN")
        }

        // La grille prend tout l'espace restant
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(top = 12.dp)) {
            
            Row(modifier = Modifier
                .weight(1f)
                .fillMaxWidth()) {
                // Haut-gauche : pas de couleur (même que le background)
                Box(modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight())

                // Haut-droite : noir
                Box(modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color.Black))
            }

            // Deuxième ligne : case gauche bleue | case droite (sans couleur) avec bouton centré verticalement
            Row(modifier = Modifier
                .weight(1f)
                .fillMaxWidth()) {
                // Bas-gauche : bleu
                Box(modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color.Blue))


                // Bas-droite : pas de couleur, contient le bouton centré verticalement
                Box(modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()) {

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 8.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Button(
                            onClick = { /* TODO */ },
                            modifier = Modifier
                                .fillMaxWidth()
                        ) {
                            Text(text = "BOUTON")
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LayoutPreview() {
    ExamformatifTheme {
        LayoutScreen()
    }
}