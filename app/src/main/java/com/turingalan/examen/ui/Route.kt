package com.turingalan.examen.ui

import kotlinx.serialization.Serializable

@Serializable
sealed class Route(val route: String) {
    @Serializable
    object List: Route(route = "resultlist")

    @Serializable
    object Search: Route(route = "searchbook")


    @Serializable
    data class Detail(val id: Int): Route(route = "bookdetails/{$id}")
}