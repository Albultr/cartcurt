package com.cartcurt.child

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private fun label(value: String, size: Float, color: Int, bold: Boolean = false) = TextView(this).apply {
        text = value; textSize = size; setTextColor(color); if (bold) setTypeface(null, Typeface.BOLD); setPadding(18, 14, 18, 14)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; gravity = android.view.Gravity.CENTER
            setPadding(24, 24, 24, 24); setBackgroundColor(Color.rgb(15, 12, 14))
        }
        val panel = GradientDrawable().apply { setColor(Color.rgb(35, 23, 28)); cornerRadius = 32f; setStroke(1, Color.rgb(100, 40, 55)) }
        root.background = panel
        root.addView(label("CARTCURT", 14f, Color.rgb(230, 90, 115), true))
        root.addView(label("Çocuk cihazı", 28f, Color.WHITE, true))
        root.addView(label("Bu cihaz henüz bir ebeveyn hesabıyla eşleştirilmedi.", 16f, Color.LTGRAY))
        root.addView(label("Bağlantı ve paylaşım durumları bu ekranda açıkça gösterilecektir.", 14f, Color.LTGRAY))
        root.addView(label("Kamera veya mikrofon paylaşımı gizli çalışmaz. Etkin oturum görünür olur ve buradan durdurulabilir.", 13f, Color.WHITE))
        setContentView(root)
    }
}
