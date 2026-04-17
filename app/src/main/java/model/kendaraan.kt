package com.kendaraan.model
import androidx.annotation.DrawableRes

data class kendaraan(
    val nama:String,
    val deskripsi: String,
    val harga: Int,
    val lokasi: String,
    @DrawableRes val imageRes: Int
)
