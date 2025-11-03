package com.example.intentproject

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Person(

    val name : String?,
    val age : Int?,
    val email : String?,
    val city : String?
) : Parcelable
// Nama  : Aditiyamk
// NIM   : 10119075
// Kelas : AKBUL-1
