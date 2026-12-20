package com.example.week1_iuriemuhamadfarrel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.week1_iuriemuhamadfarrel.ui.theme.Week1IurieMuhamadFarrelTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Week1IurieMuhamadFarrelTheme {
                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
                    Greeting(
                        name = "Iurie Muhamad Farrel",
                        nim = "103022500026",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String,nim: String, modifier: Modifier = Modifier) {
    Text(
        text = "Halo nama saya $name!, NIM saya $nim halo kaka semua mohon bantuan selanjutnya yaa",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Week1IurieMuhamadFarrelTheme {
        Greeting("Iurie Muhamad Farrel", "103022500026")
    }
}