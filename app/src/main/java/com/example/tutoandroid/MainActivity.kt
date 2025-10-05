package com.example.tutoandroid

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tutoandroid.ui.theme.TutoAndroidTheme
import com.example.tutoandroid.ui.views.CounterApp


class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
//            TutoAndroidTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Driss",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
//            }
            CounterApp()

        }
    }
}

@Preview(showBackground = true)
@Composable
fun Counter(modifier: Modifier = Modifier ,countValue: Int = 0){


//        Row (){
//
//            Button(
//                onClick = { count++},
//                colors = ButtonDefaults.buttonColors(
//                    containerColor = Color(0xFF1F3CCB)
//                )
//            ) {
//                Text("Increment")
//            }
//            Spacer(modifier = Modifier.width(5.dp))
//            Button(
//                onClick = { count--},
//                colors = ButtonDefaults.buttonColors(
//                    containerColor = Color(0xFFD81616)
//                )
//            ) {
//                Text(
//                    "Decrement",
//                )
//            }
//        }

}