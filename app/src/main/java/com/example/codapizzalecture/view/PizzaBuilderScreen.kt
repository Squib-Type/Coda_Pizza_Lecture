package com.example.codapizzalecture.view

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


@Composable
fun PizzaBuilderScreen(
    modifier: Modifier = Modifier,



    ){
        Column(
            modifier = modifier
        ){
            ToppingsList(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f,fill=true)
            )
            OrderButton(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )
        }



}
@Composable
private fun ToppingsList(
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
                placement = ToppingPlacement.LeftSide,
                onClickTopping = { }
            )
        }
    }
}
@Composable
private fun OrderButton(
    modifier: Modifier = Modifier

){
    Button(
        modifier = modifier,
        shape = RoundedCornerShape(1.dp),
        onClick = { }
    ){
        Text(text = stringResource(R.string.place_order_button))

    }


}