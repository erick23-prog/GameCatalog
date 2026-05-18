package com.example.gamecatalog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gamecatalog.ui.theme.GameCatalogTheme

data class Game(
    val title: String,
    val platform: String,
    val imageRes: Int
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GameCatalogTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GameListScreen()
                }
            }
        }
    }
}

@Composable
fun GameListScreen() {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // 📌 TÍTULO CON MARGEN SUPERIOR PARA EVITAR LA CÁMARA
        Spacer(modifier = Modifier.height(40.dp))  // ← ESPACIO EXTRA ARRIBA

        Text(
            text = "🎮 CATÁLOGO DE VIDEOJUEGOS",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )

        // Espacio entre el título y la lista
        Spacer(modifier = Modifier.height(16.dp))

        val games = listOf(
            Game("The Legend of Zelda", "Nintendo Switch", R.drawable.zelda),
            Game("God of War Ragnarök", "PlayStation 5", R.drawable.godofwar),
            Game("Halo Infinite", "Xbox Series X", R.drawable.halo),
            Game("Elden Ring", "PC / Multiplataforma", R.drawable.eldenring),
            Game("Super Mario Odyssey", "Nintendo Switch", R.drawable.mario),
            Game("The Last of Us Part II", "PlayStation 5", R.drawable.lastofus),
            Game("Forza Horizon 5", "Xbox Series X", R.drawable.forza),
            Game("Cyberpunk 2077", "PC / Multiplataforma", R.drawable.cyberpunk),
            Game("Animal Crossing", "Nintendo Switch", R.drawable.animalcrossing),
            Game("Final Fantasy XVI", "PlayStation 5", R.drawable.finalfantasy)
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(games) { game ->
                GameCard(game = game)
            }
        }
    }
}

@Composable
fun GameCard(game: Game) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Image(
                painter = painterResource(id = game.imageRes),
                contentDescription = "Imagen de ${game.title}",
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = game.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = game.platform,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}