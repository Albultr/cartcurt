package com.cartcurt.parent

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private val bg = Color.rgb(15, 12, 14)
    private val panel = Color.rgb(35, 23, 28)
    private val accent = Color.rgb(150, 15, 42)
    private val white = Color.WHITE
    private fun card(): GradientDrawable = GradientDrawable().apply { setColor(panel); cornerRadius = 28f; setStroke(1, Color.rgb(75, 43, 52)) }
    private fun text(value: String, size: Float, color: Int = white, bold: Boolean = false) = TextView(this).apply {
        text = value; textSize = size; setTextColor(color); if (bold) setTypeface(null, Typeface.BOLD); setPadding(18, 12, 18, 12)
    }
    private fun action(label: String, detail: String): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; background = card(); setPadding(8, 8, 8, 8)
            addView(text(label, 18f, white, true))
            addView(text(detail, 13f, Color.LTGRAY))
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setBackgroundColor(bg); setPadding(18, 24, 18, 18) }
        root.addView(text("CARTCURT", 14f, Color.rgb(230, 90, 115), true))
        root.addView(text("Aile güvenliği", 30f, white, true))
        root.addView(text("Ebeveyn paneli", 15f, Color.LTGRAY))
        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        content.addView(action("Çocuğumun cihazı", "Henüz eşleştirilmiş cihaz yok"))
        content.addView(text("CİHAZ BAĞLANTISI", 12f, Color.rgb(230, 90, 115), true))
        content.addView(action("＋  Cihaz eşleştir", "İlk prototipte eşleştirme ekranı sonraki aşamada eklenecek."))
        content.addView(text("GÜVENLİK ARAÇLARI", 12f, Color.rgb(230, 90, 115), true))
        content.addView(action("⌖  Konum paylaşımı", "Güvenli ve izinli konum özelliği planlandı."))
        content.addView(action("▣  Ekran süresi", "Günlük kullanım raporları planlandı."))
        content.addView(action("◉  Canlı paylaşım", "Kamera ve mikrofon yalnızca çocuk cihazında görünür, kullanıcı tarafından başlatılmış paylaşım oturumlarıyla kullanılacaktır."))
        content.addView(text("Bu sürüm arayüz prototipidir; henüz cihazlara bağlanmaz.", 12f, Color.LTGRAY))
        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        setContentView(root)
    }
}
