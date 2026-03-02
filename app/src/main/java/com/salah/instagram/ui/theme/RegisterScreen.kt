package com.salah.instagram.ui.theme

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.salah.instagram.R


@Composable
fun RegisterScreen(navController: NavHostController) {
    val email= remember{mutableStateOf("")}
    val password= remember{mutableStateOf("")}
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    val launcher= rememberLauncherForActivityResult(contract= ActivityResultContracts.GetContent(),
        onResult={uri ->
            imageUri=uri

        })


    Column(
        modifier = Modifier.fillMaxSize()
            .background(Color.Black)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,

        ){
        Spacer(modifier=Modifier.weight(1f))


        Image (painterResource(id=R.drawable.logoinstalogin), contentDescription = "login logo",
            modifier = Modifier.width(400.dp),
            contentScale = ContentScale.Crop


        )
        Spacer(modifier=Modifier.height(40.dp))
        Box(modifier = Modifier.size(150.dp),
            contentAlignment = Alignment.BottomEnd)
        {
            if(imageUri==null){
                Image(
                    painterResource(R.drawable.sansspdpinsta),
                    modifier=Modifier.size(150.dp).clip(CircleShape),
                    contentDescription = "no user image"
                )
            }
            else{
                AsyncImage(
                    model=imageUri,
                    modifier=Modifier.size(150.dp).clip(CircleShape),
                    contentScale = ContentScale.Crop,
                    contentDescription = "no user image"
                )

            }

            IconButton(
                onClick = {

                }

            ) {
                Icon(painterResource(R.drawable.cameraaddd),
                    modifier = Modifier.size(30.dp).clickable{
                        launcher.launch("image/*")

                    },
                contentDescription = "null",
                    tint = Color.White
                )
            }
        }



        OutlinedTextField(
            modifier= Modifier.fillMaxWidth(),
            value = "",
            colors= OutlinedTextFieldDefaults.colors( unfocusedContainerColor = Color.Gray.copy(alpha=0.2f),
                unfocusedBorderColor = Color.Black,
                unfocusedPlaceholderColor = Color.White.copy(alpha=0.6f),
                unfocusedTextColor = Color.White),

            placeholder = {
                Text(text = "Enter your username")
            },

            onValueChange={
                email.value=it
            }




        )
        Spacer(modifier=Modifier.height(20.dp))
        OutlinedTextField(
            modifier= Modifier.fillMaxWidth(),
            value = "",
            colors= OutlinedTextFieldDefaults.colors( unfocusedContainerColor = Color.Gray.copy(alpha=0.2f),
                unfocusedBorderColor = Color.Black,
                unfocusedPlaceholderColor = Color.White.copy(alpha=0.6f),
                unfocusedTextColor = Color.White),

            placeholder = {
                Text(text = "Enter your Email")
            },

            onValueChange={
                email.value=it
            }




        )
        Spacer(modifier=Modifier.height(20.dp))
        OutlinedTextField(
            modifier= Modifier.fillMaxWidth(),
            value = "",
            visualTransformation = PasswordVisualTransformation(),
            colors= OutlinedTextFieldDefaults.colors( unfocusedContainerColor = Color.Gray.copy(alpha=0.2f),
                unfocusedBorderColor = Color.Black,
                unfocusedPlaceholderColor = Color.White.copy(alpha=0.6f),
                unfocusedTextColor = Color.White),
            placeholder = {
                Text(text = "Enter your password")
            },

            onValueChange={password.value=it}




        )

        Spacer(modifier=Modifier.height(20.dp))
        OutlinedTextField(
            modifier= Modifier.fillMaxWidth(),
            value = "",

            colors= OutlinedTextFieldDefaults.colors( unfocusedContainerColor = Color.Gray.copy(alpha=0.2f),
                unfocusedBorderColor = Color.Black,
                unfocusedPlaceholderColor = Color.White.copy(alpha=0.6f),
                unfocusedTextColor = Color.White),
            placeholder = {
                Text(text = "Enter your bio")
            },

            onValueChange={}




        )
        Spacer(modifier=Modifier.height(20.dp))


        Button(
            modifier = Modifier.fillMaxWidth(),
            colors= ButtonDefaults.buttonColors(containerColor=Color.Blue),
            shape = RoundedCornerShape(4.dp),

            onClick = {}

        ){
            Text(text="Sign up")



        }
        Spacer(modifier=Modifier.weight(1f))
        Row( modifier=Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally)
        ) {
            Text(text = "Already have an account?", color = Color.White,fontSize = 16.sp)
            Text(text = "Sign in", color = Color.White, style = TextStyle(fontWeight = FontWeight.Bold, fontSize = 16.sp),
                modifier = Modifier.clickable{
                    navController.navigate("login")
                })
        }
        Spacer(modifier=Modifier.weight(1f))
    }

}


