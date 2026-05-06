package com.kubradas.tariflerim.data

import androidx.annotation.DrawableRes
import com.kubradas.tariflerim.R

enum class Category(
    val title: String,
    @DrawableRes val imageRes: Int
) {
    CORBA("ÇORBA", R.drawable.corba),
    YEMEK("YEMEK", R.drawable.yemek),
    HAMUR("HAMUR", R.drawable.hamur),
    MEZE("MEZE", R.drawable.meze),
    KAHVALTI("KAHVALTI", R.drawable.kahvalti),
    SALATA("SALATA", R.drawable.salata),
    TATLI("TATLI", R.drawable.tatli),
    ICECEK("İÇECEK", R.drawable.icecek);

    companion object {
        fun fromName(name: String): Category =
            entries.first { it.name == name }
    }
}