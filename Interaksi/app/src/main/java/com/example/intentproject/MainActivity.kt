package com.example.intentproject

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity(), View.OnClickListener {
    // Nama  : Aditiya Musthafa Kamil
    // NIM   : 10119075
    // Kelas : AKBUL-1

    private lateinit var txtResultValue : TextView

    private val resultLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) {result->
        if(result.resultCode == TambahActivity.RESULT_CODE && result.data != null){
            val selectedValue =
                result.data?.getStringExtra(TambahActivity.EXTRA_SELECTED_VALUE)
            txtResultValue.text = "Jenis Kelamin yang Anda Pilih Adalah : $selectedValue"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val btnSubmit : Button = findViewById(R.id.btn_pindah)
        btnSubmit.setOnClickListener ( this )

        val btnData : Button = findViewById(R.id.btn_pindah_dengandata)
        btnData.setOnClickListener ( this )

        val btnObjek : Button = findViewById(R.id.btn_pindah_denganobjek)
        btnObjek.setOnClickListener (this)

        val btnDial : Button = findViewById(R.id.btn_dial)
        btnDial.setOnClickListener  (this)

        val btnOpenAnotherApps : Button = findViewById(R.id.btn_open_anotherapps)
        btnOpenAnotherApps.setOnClickListener (this)

        val btnForResult: Button = findViewById(R.id.btn_forresult)
        btnForResult.setOnClickListener(this)

        txtResultValue = findViewById(R.id.txt_result)
    }

    override fun onClick(v: View){
        when (v.id){
            R.id.btn_pindah ->run {

                val pindahintent = Intent(this@MainActivity, SecondActivity::class.java)
                startActivity(pindahintent)
            }
            R.id.btn_pindah_dengandata -> {
                val pindahDataIntent = Intent(this@MainActivity, PindahDenganData::class.java)
                pindahDataIntent.putExtra(PindahDenganData.EXTRA_NAME, "Aditiyamk")
                pindahDataIntent.putExtra(PindahDenganData.EXTRA_AGE, "26")
                startActivity(pindahDataIntent)
            }

            R.id.btn_pindah_denganobjek ->{
                val person = Person(
                    "Aditiyamk",
                    26,
                    "Aditiyamk@gmail.com",
                    "Garut"
                )

                val pindahDenganObjek = Intent(this@MainActivity, PindahDenganObjek::class.java)
                pindahDenganObjek.putExtra(PindahDenganObjek.EXTRA_PERSON,person)
                startActivity(pindahDenganObjek)
            }
            R.id.btn_dial -> {
                val phoneNumber = "082116062601"
                val dialPhoneIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel :$phoneNumber"))
                startActivity(dialPhoneIntent)
            }
            R.id.btn_open_anotherapps ->{

                val openAnotherApps = Intent(Intent.ACTION_MAIN)
                openAnotherApps.setPackage("com.google.android.youtube")
                startActivity(openAnotherApps)
            }

            R.id.btn_forresult->{
                val forResultIntent = Intent(this@MainActivity, TambahActivity::class.java)
                //startActivity(forResultIntent)
                resultLauncher.launch(forResultIntent)
            }
        }
    }
}