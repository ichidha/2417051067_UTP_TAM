package com.lah.a2417051067_utp_tam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.kendaraan.model.kendaraansource
import com.kendaraan.model.kendaraan
import com.lah.a2417051067_utp_tam.ui.theme._2417051067_UTP_TAMTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _2417051067_UTP_TAMTheme {
                DaftarKendaraanScreen()
                }
            }
        }
    }


@Composable
fun Greeting() {
    val kendaraan = kendaraansource.dummykendaraan[0]

    Column(modifier = Modifier. fillMaxSize().padding(24.dp)) {
        Text(text = "Nama: ${kendaraan.nama}")
        Text(text = "Deskripsi: ${kendaraan.deskripsi}")
        Text(text = "Harga: ${kendaraan.harga}")
        Text(text = "Lokasi: ${kendaraan.lokasi}")
    }

}

@Composable
fun DaftarKendaraanScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        kendaraansource.dummykendaraan.forEach { kendaraan ->
            DetailScreen(kendaraan = kendaraan)
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun DetailScreen(kendaraan: kendaraan){
    Column(modifier = Modifier) {
        Image(
            painter = painterResource(id = kendaraan.imageRes),
            contentDescription = kendaraan.nama,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = kendaraan.nama,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = kendaraan.deskripsi,
            style = MaterialTheme.typography.bodyLarge
        )
        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Harga: Rp ${kendaraan.harga}",
            style = MaterialTheme.typography.headlineMedium,

        )
        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {},
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Pesan Sekarang")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DaftarKendaraanPreview() {
    _2417051067_UTP_TAMTheme {
        DaftarKendaraanScreen()
    }
}