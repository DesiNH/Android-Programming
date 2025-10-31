package com.learn.jetpackcompose1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.learn.jetpackcompose1.ui.theme.JetpackCompose1Theme

class Tugas2 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackCompose1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        Tugas()
                    }
                }
            }
        }
    }
}

@Composable
fun Tugas() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFFCE4EC))
            .padding(10.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.desi),
                contentDescription = "Foto",
                modifier = Modifier
                    .size(150.dp)
            )
            Text(
                text = "Kartu Mahasiswa",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(top = 8.dp)
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp)
            ) {
                Row (
                    modifier = Modifier
                        .fillMaxWidth().padding(5.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Text(
                        text = "Nama: ",
                        fontWeight = FontWeight.Bold
                    )
                    Text("Desi Nurhasanah")
                }
                Row (
                    modifier = Modifier
                        .fillMaxWidth().padding(5.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Text(
                        text = "NIM: ",
                        fontWeight = FontWeight.Bold
                    )
                    Text("23020013")
                }
                Row (
                    modifier = Modifier
                        .fillMaxWidth().padding(5.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Text(
                        text = "Jurusan: ",
                        fontWeight = FontWeight.Bold
                    )
                    Text("Manajemen Informatika")
                }
                Row (
                    modifier = Modifier
                        .fillMaxWidth().padding(5.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Text(
                        text = "Universitas: ",
                        fontWeight = FontWeight.Bold
                    )
                    Text("STMIK Mardira Indonesia")
                }
            }
        }
    }
}


@Preview
@Composable
private fun TugasPreview() {
    JetpackCompose1Theme {
        Tugas()
    }
}