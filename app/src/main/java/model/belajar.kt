package model
import androidx.annotation.DrawableRes

data class belajar(
    val nama: String,
    val deskripsi: String,
    @DrawableRes val imageRes: Int
)
