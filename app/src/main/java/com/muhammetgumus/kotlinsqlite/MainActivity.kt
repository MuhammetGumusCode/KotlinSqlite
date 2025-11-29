package com.muhammetgumus.kotlinsqlite

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    @SuppressLint("Range")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        try {

            val mydatabase = this.openOrCreateDatabase("Soccers", Context.MODE_PRIVATE, null)
            mydatabase.execSQL("Create Table  IF NOT EXISTS players(id INTEGER PRIMARY KEY AUTOINCREMENT,name varchar(20),age int )")
          // mydatabase.execSQL("Insert into players(name,age) Values ('Asensio',29)")
           // mydatabase.execSQL("Insert into players(name,age) values ('Dorgeles Nene',22)")

           // val cursor = mydatabase.rawQuery("SELECT  * FROM players Where  name ='Asensio'", null)
           // val cursor = mydatabase.rawQuery("SELECT  * FROM players Where   name Like 'A%'", null)
           // mydatabase.execSQL("update players set id =3  Where id ='4'")

            // mydatabase.execSQL("update players set age =25  Where name Like 'A%'")
             //  mydatabase.execSQL("Delete from players Where id =2")
             // mydatabase.execSQL("Delete from players Where id =3")


            
            val cursor = mydatabase.rawQuery("SELECT  * FROM players ", null)

            val nameIx = cursor.getColumnIndex("name")
            val ageIx = cursor.getColumnIndex("age")

            while (cursor.moveToNext()) {
                println("id :"+ cursor.getInt(cursor.getColumnIndex("id")))
                println("Name :" + cursor.getString(nameIx))
                println("Age :" + cursor.getInt(ageIx))
                println("-----------------------------------")
            }

            cursor.close()

        } catch (e: Exception) {

            e.printStackTrace()

        }


    }
}