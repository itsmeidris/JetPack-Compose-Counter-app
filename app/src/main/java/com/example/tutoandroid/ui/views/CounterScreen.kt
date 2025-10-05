package com.example.tutoandroid.ui.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tutoandroid.ui.shared.SharedAppBar


@Composable
fun CounterApp(){

    //Reactive and stateful numeric value
    var count by remember { mutableIntStateOf(0) }

    Scaffold (
        containerColor = Color(0xFFFFFFFF),
        topBar =  {
            SharedAppBar(Color(0xFF2961C9) ,"Jetpack Compose App")
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { count++ },
                containerColor = Color(0xFF2961C9)
            ) {
                Icon(Icons.Default.Add ,"" , tint = Color(0xFFFFFFFF))
            }
        }
    )
    {
        innerPadding -> Column (
            modifier = Modifier.fillMaxSize().padding(innerPadding),

            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Text(
                "Current value :",
                fontSize = 30.sp
            )
            Text(
                "$count",
                fontSize = 30.sp

            )
        Spacer(Modifier.height(5.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly

        ){
            Button(onClick = { count-- }) {
                Text("Decrement")
            }
            FilledTonalButton(onClick = { count = 0}) {
                Text("Reset count" , color = MaterialTheme.colorScheme.primary
                )
            }
            Button(onClick = { count++ }) {
                Text("Increment" , )
            }
        }

    }
    }


}

