package com.example.codapizzalecture.view

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.codapizzalecture.model.Topping
import com.example.codapizzalecture.model.ToppingPlacement
import com.example.codapizzalecture.ui.theme.CodaPizzaLectureTheme

@Composable
fun ToppingCell(
    topping: Topping,
    placement: ToppingPlacement? = null,
    modifier: Modifier = Modifier,
    onClickTopping: () -> Unit

) {
    Log.d("ToppingCell", "Called ToppingCell for $topping")

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .clickable{onClickTopping()}
            //.background(Color.Cyan)
            .padding(vertical = 4.dp, horizontal = 16.dp)


    ) {
        Checkbox(
            //checked = true,
            checked = (placement != null),
            onCheckedChange = {onClickTopping()}
        )
        Column(
            modifier = modifier
                .weight(1f, fill = true)
                .padding(start = 4.dp)

        ) {
            //Text(text = "PineApple")
            Text(text = stringResource(topping.toppingName),
                style = MaterialTheme.typography.bodyMedium
                )

            if (placement != null) {

                //Text(text = "Whole Pizza")
                Text(text = stringResource(placement.label),
                    style = MaterialTheme.typography.bodyLarge
                    )

            }
        }
    }
}

@Preview
@Composable
private fun ToppingCellPreview(){
    ToppingCell(
        topping = Topping.Pepperoni,
        placement = ToppingPlacement.LeftSide,
        onClickTopping = { }
    )

}

@Preview
@Composable
private fun ToppingCellPreviewNotOnPizza(){
    ToppingCell(
        topping = Topping.Pepperoni,
        placement = null,
        onClickTopping = {}
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SmallTopAppBar() {
    TopAppBar(
        // modifier = Modifier.height(50.dp),
        title = {
            Text(
                text = "Coda Pizza",
                // Optionally, add a little padding if it's too close to the edge
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.LightGray,
            titleContentColor = Color.White,
        )
        // Ensure no Modifier.height() here is overly constraining it,
        // or if it is, that the Box approach has enough space.
    )
}


@Preview(showBackground = true, name = "SmallTopAppBar Preview")
@Composable
fun SmallTopAppBarPreview() {
    CodaPizzaLectureTheme {
        SmallTopAppBar()
    }
}