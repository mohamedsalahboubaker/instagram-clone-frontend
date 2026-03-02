package com.salah.instagram.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.salah.instagram.R

@Composable
fun HomeScreen(navController: NavHostController) {
    Scaffold (
        modifier = Modifier.fillMaxWidth(),
        containerColor = Color.Black,
        contentColor = Color.White,
        topBar = {
            InstagramTopBar()
        },


        bottomBar = {
            InstagramBottomBar()

            }

    ) {padding->
        Column(
            modifier=Modifier.padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            Column (modifier= Modifier.fillMaxWidth()
                )
            {
                Row(modifier = Modifier.fillMaxWidth().
                    height(50.dp)
                   .padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically)
                {
                    Image(painter = painterResource(R.drawable.zanpdp),
                        contentDescription = "pdp",
                        modifier = Modifier.clip(shape = CircleShape).
                        border(width = 1.dp, color = Color.Gray, shape = CircleShape),
                        )
                    Spacer(modifier=Modifier.width(15.dp))

                    Text(text="sayadimohamedaziz")
                    Spacer(modifier=Modifier.weight(1f))

                    Icon(

                        Icons.Default.MoreVert,
                        contentDescription = "likes",
                        tint = Color.White,
                        modifier = Modifier.height(100.dp),
                    )



                }



                Image(painter = painterResource(R.drawable.aziz1), contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth().height(300.dp),
                    contentScale = ContentScale.Crop)





                Row(modifier = Modifier.fillMaxWidth().
                height(50.dp).padding(10.dp))
                {



                    Icon(

                        painterResource(id = R.drawable.coeur),
                        contentDescription = "likes",
                        tint = Color.Red,
                        modifier = Modifier.height(100.dp),
                    )
                    Spacer(modifier=Modifier.weight(0.3f))

                    Icon(

                        painterResource(id = R.drawable.commentss),
                        contentDescription = "logo chat",
                        tint = Color.Gray,
                        modifier = Modifier.height(40.dp),
                    )
                    Spacer(modifier = Modifier.weight(0.3f))

                    Icon(

                        painterResource(id = R.drawable.partagerr),
                        contentDescription = "logo chat",
                        tint = Color.Gray,
                        modifier = Modifier.height(120.dp),
                    )
                    Spacer(modifier = Modifier.weight(1f))

                    Icon(

                        painterResource(id = R.drawable.savedd),
                        contentDescription = "save",
                        tint = Color.Gray,
                        modifier = Modifier.size(60.dp),
                    )

                }







                Column (modifier = Modifier.padding(10.dp)) {
                    Text(text="156 likes")
                    Text(text="ZANNENNN")
                    Text(text="view all 11 comments", color = Color.Gray)
                    Text(text="September 26,2025", color = Color.Gray)
                }







                Row(modifier = Modifier.fillMaxWidth().
                height(50.dp)
                    .padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically)
                {
                    Image(painter = painterResource(R.drawable.zanpdp),
                        contentDescription = "pdp",
                        modifier = Modifier.clip(shape = CircleShape).
                        border(width = 1.dp, color = Color.Gray, shape = CircleShape),
                    )
                    Spacer(modifier=Modifier.width(15.dp))

                    Text(text="sayadimohamedaziz")
                    Spacer(modifier=Modifier.weight(1f))

                    Icon(

                        Icons.Default.MoreVert,
                        contentDescription = "likes",
                        tint = Color.White,
                        modifier = Modifier.height(100.dp),
                    )



                }



                Image(painter = painterResource(R.drawable.aziz2),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth().height(300.dp),
                    contentScale = ContentScale.Crop)





                Row(modifier = Modifier.fillMaxWidth().
                height(50.dp).padding(10.dp))
                {



                    Icon(

                        painterResource(id = R.drawable.coeur),
                        contentDescription = "likes",
                        tint = Color.White,
                        modifier = Modifier.height(100.dp),
                    )
                    Spacer(modifier=Modifier.weight(0.3f))

                    Icon(

                        painterResource(id = R.drawable.commentss),
                        contentDescription = "logo chat",
                        tint = Color.Gray,
                        modifier = Modifier.height(40.dp),
                    )
                    Spacer(modifier = Modifier.weight(0.3f))

                    Icon(

                        painterResource(id = R.drawable.partagerr),
                        contentDescription = "logo chat",
                        tint = Color.Gray,
                        modifier = Modifier.height(120.dp),
                    )
                    Spacer(modifier = Modifier.weight(1f))

                    Icon(

                        painterResource(id = R.drawable.savedd),
                        contentDescription = "save",
                        tint = Color.Gray,
                        modifier = Modifier.size(60.dp),
                    )

                }






                Column (modifier = Modifier.padding(10.dp)) {
                    Text(text="156 likes")
                    Text(text="ZANNENNN")
                    Text(text="view all 11 comments", color = Color.Gray)
                    Text(text="September 26,2025", color = Color.Gray)
                }






            }

        }
    }
}



@Composable
fun InstagramBottomBar() {
    BottomAppBar(
        containerColor = Color.Black,
        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Spacer(modifier = Modifier.weight(1f))

        Icon(

            painterResource(id = R.drawable.home),
            contentDescription = "logo chat",
            tint = Color.White,
            modifier = Modifier.height(40.dp),
        )
        Spacer(modifier = Modifier.weight(1f))
        Icon(

            painterResource(id = R.drawable.search),
            contentDescription = "logo chat",
            tint = Color.Gray,
            modifier = Modifier.height(40.dp),
        )
        Spacer(modifier = Modifier.weight(1f))

        Icon(

            painterResource(id = R.drawable.plus),
            contentDescription = "logo chat",
            tint = Color.Gray,
            modifier = Modifier.height(40.dp),
        )
        Spacer(modifier = Modifier.weight(1f))

        Icon(

            painterResource(id = R.drawable.coeur),
            contentDescription = "logo chat",
            tint = Color.Gray,
            modifier = Modifier.height(40.dp),
        )
        Spacer(modifier = Modifier.weight(1f))

        Icon(

            painterResource(id = R.drawable.profil),
            contentDescription = "logo chat",
            tint = Color.Gray,
            modifier = Modifier.height(40.dp),
        )
        Spacer(modifier = Modifier.weight(1f))
    }
}

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun InstagramTopBar() {
        TopAppBar(
            title = {
                Image(
                    modifier = Modifier.height(100.dp),
                    painter = painterResource(id = R.drawable.logoinstalogin),
                    contentDescription = "logo instagram"
                )
            },
            actions = {
                Icon(

                    painterResource(id = R.drawable.directt),
                    contentDescription = "logo chat",
                    tint = Color.White,
                    modifier = Modifier.height(60.dp),
                )


            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Black
            )
        )


    }

    @Preview
    @Composable
    fun HomeScreenPreview() {
        InstagramTheme {
            HomeScreen(navController= rememberNavController())

        }
    }
