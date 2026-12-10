package com.mailweb.perpustakaanmini.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mailweb.perpustakaanmini.model.Book
import androidx.compose.foundation.layout.statusBarsPadding
@Composable
fun BookDetailScreen(book: Book?, onBack: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().statusBarsPadding().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onBack) { Text("Kembali ke daftar") }
        if (book == null) {
            Text("Buku tidak ditemukan")
        } else {
            Text("Detail Buku", style = MaterialTheme.typography.headlineMedium)
            Text("ID: ${book.id}")
            Text("Judul: ${book.title}")
            Text("Penulis: ${book.author}")
            Text("Kategori: ${book.category}")
            Text("Stock: ${book.stock}")
            val statusStok = if (book.stock > 0) "Tersedia" else "Belum tersedia"
            Text("Status: $statusStok")
        }
    }
}