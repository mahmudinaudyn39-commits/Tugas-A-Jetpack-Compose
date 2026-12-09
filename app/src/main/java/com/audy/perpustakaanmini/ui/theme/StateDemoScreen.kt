
package com.audy.perpustakaanmini.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StateDemoScreen(modifier: Modifier = Modifier) {

    var keyword by rememberSaveable {
        mutableStateOf("")
    }

    var nama by rememberSaveable {
        mutableStateOf("")
    }

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text("Demo State Pencarian Buku")

        OutlinedTextField(
            value = nama,
            onValueChange = { nama = it },
            label = { Text("Nama peminjam") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = keyword,
            onValueChange = { keyword = it },
            label = { Text("Ketik judul buku") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Text("Halo $nama, Anda mencari $keyword")

        Text("Kata kunci: $keyword")

        Text("Jumlah karakter: ${keyword.length}")

        Button(
            onClick = {
                keyword = ""
            }
        ) {
            Text("Kosongkan")
        }

        Button(
            onClick = {
                nama = ""
                keyword = ""
            }
        ) {
            Text("Reset Semua")
        }
    }
}
