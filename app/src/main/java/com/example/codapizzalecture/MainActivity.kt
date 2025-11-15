package com.example.codapizzalecture

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.codapizzalecture.model.Topping
import com.example.codapizzalecture.model.ToppingPlacement
import com.example.codapizzalecture.ui.theme.CodaPizzaLectureTheme
import com.example.codapizzalecture.view.PizzaBuilderScreen
import com.example.codapizzalecture.view.SmallTopAppBar
import com.example.codapizzalecture.view.ToppingCell

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CodaPizzaLectureTheme {
                Scaffold(modifier = Modifier.fillMaxSize(),
                topBar = { SmallTopAppBar() }
                ) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .padding(10.dp)
                            .padding(horizontal = 16.dp)
                    ){
//                        ToppingCell(
//                            topping = Topping.Pepperoni,
//                            placement = ToppingPlacement.All,
//                            onClickTopping = { }
//
//                        )
                        PizzaBuilderScreen()
                    }


                }
            }
        }
    }
}





