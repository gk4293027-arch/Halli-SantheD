package com.hallisanthe.digital

import android.app.Application
import com.hallisanthe.digital.database.AppDatabase
import com.hallisanthe.digital.database.ProductRepository

class HalliSantheApp : Application() {

    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { ProductRepository(database.productDao()) }
}
