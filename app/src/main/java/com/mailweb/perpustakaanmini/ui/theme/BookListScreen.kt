package com.mailweb.perpustakaanmini.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mailweb.perpustakaanmini.model.Book

@Composable
fun BookListScreen(
    books: List<Book>,
    onBookClick : (String) -> Unit
) {
    var keyword by rememberSaveable { mutableStateOf("") }
    val filteredBooks = books.filter {
        it.title.contains(keyword, ignoreCase = true) ||
                it.author.contains(keyword, ignoreCase = true)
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
        Text("${filteredBooks.size} buku ditemukan")
        if (filteredBooks.isEmpty()) {
            Text("Buku tidak ditemukan")
        } else {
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
            Text("${book.category} | Stock: ${book.stock}")
        }
    }
}
