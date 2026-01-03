package com.example.profiledesign

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.profiledesign.ui.theme.ProfileDesignTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApp()
        }
    }
}

@Composable
fun MyApp(modifier: Modifier = Modifier) {
    ProfileDesignTheme {
        Surface(modifier = modifier.fillMaxSize()){
            ProfilePartUi()
        }
    }
}

@Composable
fun ProfilePartUi(modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        BgImage()
        ProfileBody()
    }
}

@Composable
fun BgImage(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.good_afternoon_bg_310),
        contentDescription = null,
        modifier = modifier
            .fillMaxWidth()
            .height(250.dp),
        contentScale = ContentScale.FillWidth
    )
}

@Composable
fun ProfileBody(modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier.padding(top = 170.dp)
    ) {
        ProfileImagePart()
        TitlePart()
        InfoPart()
        ButtonPart()
    }
}

@Composable
fun ProfileImagePart(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.doctor_help_icon),
        contentDescription = null,
        modifier = modifier
            .size(150.dp)
            .clip(shape = CircleShape)
            .background(color = Color.White)
            .border(width = 2.dp, color = Color.Blue, shape = CircleShape)
    )
}

@Composable
fun TitlePart(modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(modifier = modifier.height(16.dp))
        Text("Motiur-Mostakim", style = TextStyle(fontSize = 22.sp, fontWeight = FontWeight.Bold))
        Spacer(modifier = modifier.height(8.dp))
        Text(text = "Software developer, Mobile")
        Spacer(modifier = modifier.height(16.dp))
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
    }
}

@Composable
fun InfoPart(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(vertical = 30.dp)
    ) {
        InfoPartComponent(
            titleText = "+08801957585557",
            images = Icons.Default.Call
        )
        Spacer(modifier = modifier.height(height = 8.dp))
        InfoPartComponent(
            titleText = "motiurmostakim@gmail.com",
            images = Icons.Default.Email
        )
        Spacer(modifier = modifier.height(height = 8.dp))
        InfoPartComponent(
            titleText = "Mirpur-12, Dhaka, Bangladesh",
            images = Icons.Default.LocationOn
        )

        Spacer(modifier = modifier.height(height = 30.dp))
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
    }
}

@Composable
fun InfoPartComponent(modifier: Modifier = Modifier, titleText: String, images: ImageVector) {
    Row(
        horizontalArrangement = Arrangement.Start,
        modifier = modifier
            .fillMaxWidth(),
    ) {
        Spacer(modifier = modifier.width(width = 16.dp))
        Icon(imageVector = images, contentDescription = null)
        Spacer(modifier = modifier.width(width = 16.dp))
        Text(
            text = titleText,
            style = TextStyle(fontSize = 18.sp, color = Color.Black, fontWeight = FontWeight.Medium)
        )
    }
}

@Composable
fun ButtonPart(modifier: Modifier = Modifier) {
    ButtonComponent(btnText = "All Courses", btnFunc = {})
    Spacer(modifier = modifier.height(height = 16.dp))
    ButtonComponent(btnText = "Read Bio", btnFunc = {})
}

@Composable
fun ButtonComponent(modifier: Modifier = Modifier, btnText: String, btnFunc: () -> Unit) {
    Column {
        Button(
            onClick = {},
            modifier = modifier.size(height = 40.dp, width = 200.dp),
            shape = RoundedCornerShape(4.dp),
        ) {
            Text(text = btnText, style = TextStyle(fontWeight = FontWeight.SemiBold))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApp()
}