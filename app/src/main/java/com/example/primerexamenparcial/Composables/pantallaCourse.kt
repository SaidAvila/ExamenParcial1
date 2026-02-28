package com.example.primerexamenparcial.Composables

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.primerexamenparcial.R

@Composable
fun pantallaCourse()
{
    Column(modifier = Modifier.fillMaxSize().background(Color(0xFFF0FAF0)), horizontalAlignment = Alignment.CenterHorizontally)
    {
        Box(modifier = Modifier.weight(1f).fillMaxSize(), contentAlignment = Alignment.Center)
        {
            Text("Onion Math", fontSize = 25.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, color = Color(0xFF0A0A0A))
        }

        Box(modifier = Modifier.weight(2f).fillMaxSize(), contentAlignment = Alignment.Center)
        {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically)
            {
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center)
                {
                    Image(painter = painterResource(id = R.drawable.roblo), contentDescription = "Foto de perfil", contentScale = ContentScale.Crop, modifier = Modifier.size(80.dp).clip(CircleShape))
                }

                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center)
                {
                    Column(modifier = Modifier.fillMaxSize())
                    {
                        Spacer(modifier = Modifier.height(25.dp))

                        Text("Robloxiano", fontSize = 19.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0A0A0A))

                        Spacer(modifier = Modifier.height(10.dp))

                        Text("Grade 4", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color(0xFF404040))
                    }
                }

                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center)
                {

                }

                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center)
                {
                    Button(onClick = {}, colors = ButtonDefaults.buttonColors(Color(0xFFE6F0E6)))
                    {
                        Text("Grade", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color(0xFF404040))
                    }
                }
            }
        }

        Box(modifier = Modifier.weight(1f).fillMaxSize(), contentAlignment = Alignment.Center)
        {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically)
            {
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center)
                {

                }

                Box(modifier = Modifier.weight(3f))
                {
                    Text("Start", fontSize = 25.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, color = Color(0xFF404040))
                }

                Box(modifier = Modifier.weight(10f), contentAlignment = Alignment.Center)
                {

                }
            }
        }

        Box(modifier = Modifier.weight(6f).fillMaxWidth(), contentAlignment = Alignment.Center)
        {
            Card(modifier = Modifier.fillMaxWidth(0.95f).fillMaxHeight(0.95f), shape = RoundedCornerShape(25.dp), elevation = CardDefaults.cardElevation(defaultElevation = 5.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFF90EE40)))
            {
                Box(modifier = Modifier.fillMaxSize())
                {
                    Column(modifier = Modifier.align(Alignment.CenterStart).padding(start = 20.dp))
                    {
                        Text("Numbers", fontSize = 28.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, color = Color(0xFFF0FAF0))

                        Spacer(modifier = Modifier.height(5.dp))

                        Text("Hello cuddly numbers!", fontSize = 14.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, color = Color(0xFFF0FAF0))

                        Spacer(modifier = Modifier.height(25.dp))

                        Button(onClick = {}, shape = RoundedCornerShape(50), colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Color(0xFF90FF40)))
                        {
                            Text("Start")
                        }
                    }

                    Image(painter = painterResource(id = R.drawable.rana), contentDescription = "Foto rana", modifier = Modifier.size(200.dp).align(Alignment.BottomEnd).padding(1.dp))
                }
            }
        }

        Box(modifier = Modifier.weight(1f).fillMaxSize(), contentAlignment = Alignment.Center)
        {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically)
            {
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center)
                {

                }

                Box(modifier = Modifier.weight(4f))
                {
                    Text("Courses", fontSize = 25.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, color = Color(0xFF404040))
                }

                Box(modifier = Modifier.weight(9f), contentAlignment = Alignment.Center)
                {

                }
            }
        }

        Box(modifier = Modifier.weight(3f).fillMaxSize(), contentAlignment = Alignment.Center)
        {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically)
            {
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center)
                {
                    Card(modifier = Modifier.fillMaxWidth(0.9f).fillMaxHeight(0.8f), shape = RoundedCornerShape(25.dp), elevation = CardDefaults.cardElevation(defaultElevation = 5.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFF50F0EE)))
                    {
                        Box(modifier = Modifier.fillMaxSize())
                        {
                            Image(painter = painterResource(id = R.drawable.pinguino), contentDescription = null, modifier = Modifier.size(200.dp).align(Alignment.BottomEnd).padding(1.dp))
                        }
                    }
                }

                Box(modifier = Modifier.weight(1.5f), contentAlignment = Alignment.Center)
                {
                    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center)
                    {
                        Text("Try for 7 Days", fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Color(0xFF404040))

                        Spacer(modifier = Modifier.height(10.dp))

                        Text("Start on Aug. 1st", fontSize = 17.sp, fontWeight = FontWeight.Bold, color = Color(0xFF606060))
                    }
                }

                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center)
                {
                    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally)
                    {
                        Text("$9.9", fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Color(0xFFFF2500))

                        Spacer(modifier = Modifier.height(10.dp))

                        Text("$98", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color(0xFFA0A0A0))
                    }
                }
            }
        }

        Box(modifier = Modifier.weight(3f).fillMaxSize(), contentAlignment = Alignment.Center)
        {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically)
            {
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center)
                {
                    Card(modifier = Modifier.fillMaxWidth(0.9f).fillMaxHeight(0.8f), shape = RoundedCornerShape(25.dp), elevation = CardDefaults.cardElevation(defaultElevation = 5.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFF9070FF)))
                    {
                        Box(modifier = Modifier.fillMaxSize())
                        {
                            Image(painter = painterResource(id = R.drawable.jirafa), contentDescription = null, modifier = Modifier.size(200.dp).align(Alignment.BottomEnd).padding(1.dp))
                        }
                    }
                }

                Box(modifier = Modifier.weight(1.5f), contentAlignment = Alignment.Center)
                {
                    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center)
                    {
                        Text("Autumn Term", fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Color(0xFF404040))

                        Spacer(modifier = Modifier.height(10.dp))

                        Text("Start on Sep. 1st", fontSize = 17.sp, fontWeight = FontWeight.Bold, color = Color(0xFF606060))
                    }
                }

                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center)
                {
                    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally)
                    {
                        Text("$398", fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Color(0xFFFF2500))

                        Spacer(modifier = Modifier.height(10.dp))

                        Text("$1280", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color(0xFFA0A0A0))
                    }
                }
            }
        }

        Box(modifier = Modifier.weight(2f).fillMaxSize().background(Color(0xFFE6F0E6)), contentAlignment = Alignment.Center)
        {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically)
            {
                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center)
                {
                    Image(painter = painterResource(id = R.drawable.courseazul), contentDescription = "Seccion courses", contentScale = ContentScale.Crop, modifier = Modifier.size(70.dp))
                }

                Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center)
                {
                    Image(painter = painterResource(id = R.drawable.megris), contentDescription = "Seccion me", modifier = Modifier.size(60.dp))
                }
            }
        }
    }
}

@Preview
@Composable
fun previewPantallaCourse()
{
    pantallaCourse()
}