package com.example.travelapp

import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    var currentImage=0
    lateinit var image: ImageView
    var places= arrayOf("AksharDham","HimayunTomb","India Gate","Lotus Temple","Qutub Minar","Red Fort")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val next = findViewById<ImageButton>(R.id.btnNext)
        val prev=findViewById<ImageButton>(R.id.btnPrev)
        val placeName=findViewById<TextView>(R.id.tvName)

        next.setOnClickListener {
//            show next image
            var idCurrentImageString = "pic$currentImage"
//            get integer variable assoiciated with each view
            var idCurrentImageInt = this.resources.getIdentifier(idCurrentImageString,"id",packageName)
            image=findViewById(idCurrentImageInt)
            image.alpha=0f

            currentImage=(5+currentImage+1)%5 // to repeat the images
            var idImageToShowString="pic"+currentImage
            var idImageToShowInt = this.resources.getIdentifier(idImageToShowString,"id",packageName)
            image=findViewById(idImageToShowInt)
            image.alpha=1f

//            name
            placeName.text = places[currentImage]


        }

        prev.setOnClickListener {
//            show previous image

            var idCurrentImageString = "pic$currentImage"
//            get integer variable assoiciated with each view
            var idCurrentImageInt = this.resources.getIdentifier(idCurrentImageString,"id",packageName)
            image=findViewById(idCurrentImageInt)
            image.alpha=0f

            currentImage=(5+currentImage-1)%5 // to repeat the images
            var idImageToShowString="pic"+currentImage
            var idImageToShowInt = this.resources.getIdentifier(idImageToShowString,"id",packageName)
            image=findViewById(idImageToShowInt)
            image.alpha=1f
        }
    }
}