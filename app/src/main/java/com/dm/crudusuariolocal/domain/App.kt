package com.dm.crudusuariolocal.domain

import android.app.Application
import com.dm.crudusuariolocal.data.local.database.AppDataBase

class App: Application() {
    val database by lazy {
        AppDataBase.getInstance(this)
    }
}