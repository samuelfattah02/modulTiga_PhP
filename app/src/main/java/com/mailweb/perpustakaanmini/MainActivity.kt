package com.mailweb.perpustakaanmini

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.mailweb.perpustakaanmini.data.sampleBooks
import com.mailweb.perpustakaanmini.navigation.LibraryNavGraph
import com.mailweb.perpustakaanmini.ui.BookListScreen
import com.mailweb.perpustakaanmini.ui.StateDemoScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                StateDemoScreen()
                //LibraryNavGraph()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewApp() {
    MaterialTheme {
        StateDemoScreen()
       //LibraryNavGraph()
    }
}



