package com.example.tutoandroid.ui.shared

import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SharedAppBar(appBarClr: Color ,title: String = ""){
    CenterAlignedTopAppBar(
        title = {
            Text(
                title,
                style = TextStyle(
                    fontSize = 21.sp,
                    color = Color(0xFFFFFFFF)
                )
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = appBarClr
        )
    )
}
