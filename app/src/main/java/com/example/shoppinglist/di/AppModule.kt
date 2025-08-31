package com.example.shoppinglist.di

import androidx.room.Room
import com.example.shoppinglist.data.local.AppDatabase
import com.example.shoppinglist.data.remote.ShoppingApi
import com.example.shoppinglist.data.repository.ShoppingRepositoryImpl
import com.example.shoppinglist.domain.repository.ShoppingRepository
import com.example.shoppinglist.domain.usecase.*
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val databaseModule = module {
    single {
        Room.databaseBuilder(
            androidContext(),
            AppDatabase::class.java,
            "shopping_db"
        ).build()
    }
    single { get<AppDatabase>().shoppingDao() }
}

val networkModule = module {
    single {
        OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY))
            .build()
    }
    single {
        Retrofit.Builder()
            .baseUrl("https://api.example.com/") // Placeholder URL
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ShoppingApi::class.java)
    }
}

val repositoryModule = module {
    single<ShoppingRepository> { ShoppingRepositoryImpl(get(), get()) }
}

val useCaseModule = module {
    factory { GetShoppingListsUseCase(get()) }
    factory { AddShoppingListUseCase(get()) }
    factory { GetItemsForListUseCase(get()) }
    factory { AddItemUseCase(get()) }
    factory { UpdateItemUseCase(get()) }
    factory { DeleteItemUseCase(get()) }
    factory { DeleteShoppingListUseCase(get()) }
}

import com.example.shoppinglist.ui.detail.ShoppingListDetailViewModel
import com.example.shoppinglist.ui.lists.ShoppingListsViewModel
import org.koin.androidx.viewmodel.dsl.viewModel

val viewModelModule = module {
    viewModel { ShoppingListsViewModel(get(), get(), get()) }
    viewModel { params -> ShoppingListDetailViewModel(get(), get(), get(), get(), params.get()) }
}

val appModule = listOf(databaseModule, networkModule, repositoryModule, useCaseModule, viewModelModule)
