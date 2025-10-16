package com.example.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF9DBA7F
                    )
                ) {
                    FullPoster(
                        name = "Full Name",
                        title = "Title",
                        phone = "+48 ___ ___ ___",
                        social = "@_________",
                        email = "email@...."
                    )
                }
            }
        }
    }
}

@Composable
fun FullPoster(name: String, title: String, phone: String, social: String, email: String, modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxSize()
    ) {
        Profile(name = name, title = title)
        Spacer(modifier = Modifier.height(24.dp))
        ContactDetails(phone = phone, social = social, email = email)
    }
}

@Composable
fun Profile(name: String, title: String, modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.profile_icon_design_free_vector)
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.padding(30.dp)
    ) {
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(80.dp)
        )
        Text(
            text = name,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Text(
            text = title,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun ContactDetails(phone: String, social: String, email: String, modifier: Modifier = Modifier){
    Column (){
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = modifier.padding(start = 16.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.Phone,
                contentDescription = "Phone",
                modifier = Modifier.size(20.dp),
                tint = Color.Gray
            )
            Text(
                text = phone,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = modifier.padding(start = 16.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.Share,
                contentDescription = "Share",
                modifier = Modifier.size(20.dp),
                tint = Color.Gray
            )
            Text(
                text = social,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = modifier.padding(start = 16.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.Email,
                contentDescription = "Email",
                modifier = Modifier.size(20.dp),
                tint = Color.Gray
            )
            Text(
                text = email,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BusinessCardTheme {
        FullPoster(
            name = "Michal Wisnia",
            title = "Tytul",
            phone = "+48 000 000 000",
            social = "@socialmedia",
            email = "email@gmail.com"
        )
    }
}
