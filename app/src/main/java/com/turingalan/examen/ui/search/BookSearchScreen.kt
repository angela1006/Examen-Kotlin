package com.turingalan.examen.ui.search

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.turingalan.examen.data.model.Book
import com.turingalan.examen.data.repository.BookRepository
import kotlin.properties.ReadOnlyProperty


@Composable
fun BookSearchScreen(
    book: String,
    viewModel: BookSearchViewModel = hiltViewModel()
    ) {
    val book: Book? by viewModel.searchBooks(book).collectAsState()
        Scaffold {paddingValues ->
            if (book!=null){
                Card(
                    modifier = Modifier
                        .padding(top = 50.dp, start = 8.dp, end = 8.dp)
                        .padding(paddingValues)
                        .fillMaxSize()
                ){
                    Column (
                        modifier = Modifier
                            .padding(10.dp)
                    ){
                        Text(text = book!!.title)
                        Text(text = book!!.author)
                        Text(text = book!!.editorial)
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }else {
                Text(
                    modifier = Modifier.padding(32.dp),
                    text = "Libro no encontrado",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
}




