package com.example.codapizzalecture.view

import android.util.Log
import androidx.compose.material3.Button
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.codapizzalecture.R
import com.example.codapizzalecture.model.Topping
import com.example.codapizzalecture.model.ToppingPlacement
import java.util.Locale
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.example.codapizzalecture.model.Pizza
import java.text.NumberFormat


@Composable
fun PizzaBuilderScreen(
    modifier: Modifier = Modifier,



    ){var pizza by rememberSaveable{mutableStateOf(Pizza())}
        Column(
            modifier = modifier
        ){
            ToppingsList(
                pizza = pizza,
                onEditPizza = {pizza = it},
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f,fill=true)
            )
            OrderButton(
                pizza = pizza,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )
        }



}

//private var pizza =
//    Pizza(
//        toppings = mapOf(
//            Topping.Pineapple to ToppingPlacement.All,
//            Topping.Pepperoni to ToppingPlacement.All,
//        )
//
//    )
//
//    set(value) {
//        Log.d("PizzaBuilderScreen", "Reassigned pizza value to: $value")
//        field =value
//    }

//private var pizza by mutableStateOf(Pizza())

@Composable
private fun ToppingsList(
    pizza :Pizza,
    onEditPizza: (Pizza) -> Unit,
    modifier: Modifier = Modifier


){

//    ToppingCell(
//        topping = Topping.Pepperoni,
//        placement = ToppingPlacement.LeftSide,
//        onClickTopping = { },
//        modifier = modifier
//
//    )

    LazyColumn(
        modifier = modifier
    ) {
        items(Topping.values()) { topping ->
            ToppingCell(
                topping = topping,
                //placement = ToppingPlacement.LeftSide,
                placement = pizza.toppings[topping],
                onClickTopping = {
                    val isOnPizza = pizza.toppings[topping] != null
                    //pizza = pizza.withTopping(
                    onEditPizza(pizza.withTopping(
                        topping = topping,
                        placement = if (isOnPizza) {
                            null
                        }else{
                            ToppingPlacement.All
                        }
                    ))
                }
            )
        }
    }
}
@Composable
private fun OrderButton(
    pizza: Pizza,
    modifier: Modifier = Modifier

){
    Button(
        modifier = modifier,
        shape = RoundedCornerShape(1.dp),
        onClick = { }
    ){
        val currencyFormatter = remember {NumberFormat.getCurrencyInstance()}
        val price = currencyFormatter.format(pizza.price)
        Text(
            text = stringResource(R.string.place_order_button,price).uppercase()
        )

    }


}