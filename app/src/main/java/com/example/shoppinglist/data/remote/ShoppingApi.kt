package com.example.shoppinglist.data.remote

import com.example.shoppinglist.data.remote.dto.ShoppingItemDto
import com.example.shoppinglist.data.remote.dto.ShoppingListDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ShoppingApi {

    @GET("lists")
    suspend fun getShoppingLists(): Response<List<ShoppingListDto>>

    @GET("lists/{id}/items")
    suspend fun getShoppingItems(@Path("id") listId: Long): Response<List<ShoppingItemDto>>

    @POST("items")
    suspend fun postItem(@Body item: ShoppingItemDto): Response<Unit>

    // Add other endpoints as needed (e.g., for creating lists, updating items)
}
