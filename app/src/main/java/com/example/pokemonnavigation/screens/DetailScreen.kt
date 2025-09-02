package com.example.pokemonnavigation.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.pokemonnavigation.model.Pokemon

@Composable
fun DetailScreen(pokemon: Pokemon?){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        if(pokemon == null){
            Text("Pokemon not found")
        }else{
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(pokemon.name, fontSize = 24.sp)
                Spacer(Modifier.height(8.dp)
                AsyncImage(
                    model = pokemon.url,
                    contentDescription = "Pokemon "
                ))
            }
        }
    }
}