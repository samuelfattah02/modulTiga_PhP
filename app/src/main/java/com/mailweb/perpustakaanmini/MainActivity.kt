package com.mailweb.perpustakaanmini

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mailweb.perpustakaanmini.data.sampleBooks
import com.mailweb.perpustakaanmini.ui.ReviewComposeScreen
import com.mailweb.perpustakaanmini.ui.StateDemoScreen
import com.mailweb.perpustakaanmini.ui.theme.BookListScreen
import com.mailweb.perpustakaanmini.ui.theme.PerpustakaanminiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                //StateDemoScreen()
                BookListScreen(books = sampleBooks, onBookClick = {})
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewApp() {
    MaterialTheme {
        //StateDemoScreen()
        BookListScreen(books = sampleBooks, onBookClick = {})
    }
}



