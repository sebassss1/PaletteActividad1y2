package com.example.palette

import android.graphics.BitmapFactory
import android.os.Bundle
import android.transition.ChangeImageTransform
import android.transition.Fade
import android.view.Window
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.content.ContextCompat
import androidx.palette.graphics.Palette

class ImagePaletteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.requestFeature(Window.FEATURE_CONTENT_TRANSITIONS)
        setContentView(R.layout.image_palete_activity)

        val fade = Fade()
        fade.duration = 1000
        window.enterTransition = fade
        window.sharedElementEnterTransition = ChangeImageTransform()

        val imageResId = intent.getIntExtra("image", 0)
        val imageView = findViewById<ImageView>(R.id.image_view_palette)
        val toolbar = findViewById<Toolbar>(R.id.appbar_palette)
        setSupportActionBar(toolbar)

        imageView.setImageResource(imageResId)

        createPalette(imageResId)
    }

    private fun createPalette(imageResId: Int) {
        val bitmap = BitmapFactory.decodeResource(resources, imageResId)

        Palette.from(bitmap).generate { palette ->
            palette?.let {
                val defaultColor = ContextCompat.getColor(this, R.color.black)

                it.vibrantSwatch?.let { swatch ->
                    findViewById<Toolbar>(R.id.appbar_palette).setBackgroundColor(swatch.rgb)
                }

                it.darkVibrantSwatch?.let { swatch ->
                    val window: Window = window
                    window.statusBarColor = swatch.rgb
                }

                it.lightVibrantSwatch?.let { swatch ->
                    val textView = findViewById<TextView>(R.id.tv_light_vibrant)
                    textView.setBackgroundColor(swatch.rgb)
                    textView.setTextColor(swatch.bodyTextColor)
                }

                it.mutedSwatch?.let { swatch ->
                    val textView = findViewById<TextView>(R.id.tv_muted)
                    textView.setBackgroundColor(swatch.rgb)
                    textView.setTextColor(swatch.bodyTextColor)
                }

                it.darkMutedSwatch?.let { swatch ->
                    val textView = findViewById<TextView>(R.id.tv_dark_muted)
                    textView.setBackgroundColor(swatch.rgb)
                    textView.setTextColor(swatch.bodyTextColor)
                }

                it.lightMutedSwatch?.let { swatch ->
                    val textView = findViewById<TextView>(R.id.tv_light_muted)
                    textView.setBackgroundColor(swatch.rgb)
                    textView.setTextColor(swatch.bodyTextColor)
                }
            }
        }
    }
}