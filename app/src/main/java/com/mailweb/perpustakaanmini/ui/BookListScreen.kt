package com.mailweb.perpustakaanmini.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.mailweb.perpustakaanmini.model.Book

@Composable
fun BookListScreen(
    books: List<Book>,
    onBookClick : (String) -> Unit
) {
    var keyword by rememberSaveable { mutableStateOf("") }

    var pilihKategori by rememberSaveable { mutableStateOf("Semua") }
    val kategori = listOf("Semua") + books.map { it.category }.distinct()

    val filteredBooks = books.filter {book ->
        val kataKunci = book.title.contains(keyword, ignoreCase = true) ||
                book.author.contains(keyword, ignoreCase = true)
        val kategoriBuku = pilihKategori == "Semua" || book.category == pilihKategori
        kataKunci && kategoriBuku
    }
    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Katalog Perpustakaan")
        OutlinedTextField(
            value = keyword,
            onValueChange = { keyword = it },
            label = { Text("Cari Judul atau Penulis") },
            modifier = Modifier.fillMaxWidth()
        )
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(kategori) { kat ->
                Button(
                    onClick = { pilihKategori = kat }
                ) {
                    Text(kat)
                }
            }
        }

        if (filteredBooks.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                    Text(
                        text = "Buku Tidak Ditemukan",
                        style = MaterialTheme.typography.titleMedium
                    )
            }
        } else {
            Text("${filteredBooks.size} buku ditemukan")
            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(items = filteredBooks, key = { it.id }) { book ->
                    BookRow(book = book, onClick = { onBookClick(book.id) })
                }
            }
        }
    }
}

@Composable
private fun BookRow(book: Book, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp)){
            Text(book.title)
            Text(book.author)

            val statusStok = if (book.stock > 0) "Stock: ${book.stock}" else "Belum tersedia"
            Text("${book.category} | $statusStok")
        }
    }
}
