package com.example.palette

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.appcompat.widget.Toolbar
import android.view.View
import android.widget.ImageView
import androidx.core.app.ActivityOptionsCompat
import android.transition.Slide
import android.transition.ChangeImageTransform
import android.view.Gravity
import android.view.Window

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.requestFeature(Window.FEATURE_CONTENT_TRANSITIONS)
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<Toolbar>(R.id.appbar)
        setSupportActionBar(toolbar)

        val slide = Slide(Gravity.LEFT)
        slide.duration = 500
        window.exitTransition = slide
        window.sharedElementExitTransition = ChangeImageTransform()

        val items = ArrayList<Tarjeta>()
        items.add(Tarjeta(R.drawable.image1))
        items.add(Tarjeta(R.drawable.image2))
        items.add(Tarjeta(R.drawable.image3))
        items.add(Tarjeta(R.drawable.image4))
        items.add(Tarjeta(R.drawable.image5))
        items.add(Tarjeta(R.drawable.image6))
        items.add(Tarjeta(R.drawable.image7))
        items.add(Tarjeta(R.drawable.image8))

        val recView = findViewById<RecyclerView>(R.id.recview)

        recView.setHasFixedSize(true)

        val adaptador = CardsAdapter(items)
        recView.adapter = adaptador
        recView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        adaptador.onClick = {
            val position: Int = recView.getChildAdapterPosition(it)
            val intent = Intent(this, ImagePaletteActivity::class.java)
            intent.putExtra("image", items[position].imagen)

            val options = ActivityOptionsCompat.makeSceneTransitionAnimation(
                this,
                it.findViewById<ImageView>(R.id.image1), "tranphoto"
            )

            startActivity(intent, options.toBundle())
        }
    }
}