package com.turingalan.examen.data.repository

import com.turingalan.examen.data.model.Book

interface BookRepository {

     fun searchBooks(search:String): List<Book>
     fun readOne(id:Long):Book?
     fun readAll():List<Book>
}