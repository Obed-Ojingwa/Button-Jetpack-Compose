package com.obedcodes.myjetpackcompose

import android.content.Context
import android.graphics.drawable.Icon
import android.media.Image
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.currentCompositionLocalContext
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.modifier.ModifierLocalReadScope
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.obedcodes.myjetpackcompose.ui.theme.MyJetpackComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Column(
                verticalArrangement = Arrangement.SpaceEvenly,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxSize(),



            ) {
                ButtonDemo()
            }
        }
    }
}


@Composable
fun ButtonDemo(){
    val context = LocalContext.current
    Button(onClick = {
        Toast.makeText(context, "Clicked on Button!", Toast.LENGTH_SHORT).show()
    }){
        Text("Add To Cart")
    }


    Button(onClick = {
        Toast.makeText(context, "Clicked on Button", Toast.LENGTH_LONG).show()
    },
        enabled = false
    ){
        Text(text = "Add to Cart")
    }

    TextButton(onClick = {
        Toast.makeText(context, "Clicked on Text Button!", Toast.LENGTH_SHORT).show()
    }){
        Text("Add To Cart")
    }

    OutlinedButton(onClick = {
        Toast.makeText(context, "Clicked on Outlined Button!", Toast.LENGTH_SHORT).show()
    }){
        Text("Add To Cart")
    }

    IconButton(onClick ={
        Toast.makeText(context, "Clicked on Icon Button",Toast.LENGTH_LONG).show()
    }) {
        Icon(
            Icons.Filled.Refresh
            , contentDescription = "Refresh Button",
            tint = Color.DarkGray,
            modifier = Modifier
                .size(80.dp)
        )
    }

    Button(onClick = {
        Toast.makeText(context, "Clicked on Button!", Toast.LENGTH_SHORT).show()
    },
        contentPadding = PaddingValues(16.dp),
        border = BorderStroke(10.dp, Color.Black),
        colors = ButtonDefaults.textButtonColors(
            containerColor = Color.DarkGray,
            contentColor = Color.White
        )
    ){
        Text("Add To Cart",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier
                .padding(5.dp))

    }


    Button(onClick = {
        Toast.makeText(context, "Clicked on Button!", Toast.LENGTH_SHORT).show()
    },
        shape = CutCornerShape(10.dp),
        contentPadding = PaddingValues(16.dp),
        border = BorderStroke(10.dp, Color.Black),
        colors = ButtonDefaults.textButtonColors(
            containerColor = Color.DarkGray,
            contentColor = Color.White
        )
    ){
        Text("Add To Cart",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier
                .padding(5.dp))

    }

    Button(onClick = {
        Toast.makeText(context, "Clicked on Button!", Toast.LENGTH_SHORT).show()
    },
        shape = CircleShape,
        contentPadding = PaddingValues(16.dp),
        border = BorderStroke(10.dp, Color.Black),
        colors = ButtonDefaults.textButtonColors(
            containerColor = Color.DarkGray,
            contentColor = Color.White
        )
    ){
        Text("Add To Cart",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier
                .padding(5.dp))

    }
}





/*

@Composable
fun BoxExample(){
    Box(modifier = Modifier
        .background(color = Color.Green)
        .size(180.dp, 300.dp)
    ) {
        Box(
            modifier = Modifier
                .background(color = Color.Yellow)
                .size(125.dp, 100.dp)
                .align(Alignment.TopEnd)
        ) {
            Text(
                text = "Hi",
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier
                    .background(color = Color.White)
                    .size(90.dp, 50.dp)
                    .align(Alignment.BottomCenter)
            )
        }

    }
}

@Composable
fun BoxExample2() {

    Box (
        modifier = Modifier
            .background(color = Color.LightGray)
            .fillMaxSize()

    ){
        Text(
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier
                .background(color = Color.Yellow)
                .padding(10.dp)
                .align(Alignment.TopStart),
            text = "TopStart"
        )

        Text(
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier
                .background(color = Color.Yellow)
                .padding(10.dp)
                .align(Alignment.TopCenter),
            text = "TopCenter"
        )
        Text(
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier
                .background(color = Color.Yellow)
                .padding(10.dp)
                .align(Alignment.TopEnd),
            text = "TopEnd"
        )
        Text(
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier
                .background(color = Color.Yellow)
                .padding(10.dp)
                .align(Alignment.CenterStart),
            text = "CenterStart"
        )
        Text(
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier
                .background(color = Color.Yellow)
                .padding(10.dp)
                .align(Alignment.Center),
            text = "Center"
        )
        Text(
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier
                .background(color = Color.Yellow)
                .padding(10.dp)
                .align(Alignment.CenterEnd),
            text = "CenterEnd"
        )
        Text(
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier
                .background(color = Color.Yellow)
                .padding(10.dp)
                .align(Alignment.BottomStart),
            text = "BottomStart"
        )
        Text(
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier
                .background(color = Color.Yellow)
                .padding(10.dp)
                .align(Alignment.BottomCenter),
            text = "BottomCenter"
        )
        Text(
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier
                .background(color = Color.Yellow)
                .padding(10.dp)
                .align(Alignment.BottomEnd),
            text = "BottomEnd"
        )
    }
}

@Composable
fun BoxExample3() {
    Box {
        Image(
            painter = painterResource(id = R.drawable.goodies),
            contentDescription = "goodies"
        )

        Text(
            text = "Goodies Resort",
            style = MaterialTheme.typography.headlineSmall,
            color = Color.Black,
            modifier = Modifier
                .align(Alignment.BottomStart)
        )

        Button(
            onClick = {},
            colors = ButtonDefaults.textButtonColors(
                contentColor = Color.White,
                containerColor = Color.Black
            ), modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(10.dp)
                .border(5.dp, Color.DarkGray, RectangleShape)
        ) {

            Text(text = "Add To Cart")
        }
    }
}
*/

