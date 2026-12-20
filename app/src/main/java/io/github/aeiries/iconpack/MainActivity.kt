package io.github.aeiries.iconpack

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

/** Info screen for the Jarvis icon pack: explains how to apply it. */
class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val navy = Color.rgb(6, 10, 20)
        val panel = Color.rgb(13, 19, 33)
        val gold = Color.rgb(232, 180, 74)
        val cream = Color.rgb(245, 239, 224)
        val muted = Color.rgb(154, 167, 189)
        val dp = resources.displayMetrics.density
        fun px(v: Int) = (v * dp).toInt()

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(navy)
            setPadding(px(24), px(32), px(24), px(24))
        }

        root.addView(TextView(this).apply {
            text = "JARVIS ICONS"
            textSize = 26f
            setTextColor(gold)
            gravity = Gravity.CENTER
        })
        root.addView(TextView(this).apply {
            text = "Gold on dark — 36 icons, plus a matching plate that themes every other app."
            textSize = 15f
            setTextColor(cream)
            gravity = Gravity.CENTER
            setPadding(0, px(12), 0, px(8))
        })
        root.addView(TextView(this).apply {
            text = "To apply: open your launcher's look / icon settings, choose Icon pack, " +
                "and pick Jarvis Icons. Works with Nova, Lawnchair and most launchers.\n\n" +
                "Samsung's own launcher can't use icon packs — that's a Samsung limit."
            textSize = 14f
            setTextColor(muted)
            setPadding(0, px(8), 0, px(20))
        })

        fun launcherButton(label: String, pkg: String) {
            root.addView(Button(this).apply {
                text = label
                setTextColor(Color.rgb(6, 10, 20))
                setBackgroundColor(gold)
                setOnClickListener {
                    val intent = packageManager.getLaunchIntentForPackage(pkg)
                    if (intent != null) {
                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                        startActivity(intent)
                    } else {
                        Toast.makeText(this@MainActivity, "$label isn't installed", Toast.LENGTH_LONG).show()
                    }
                }
            }, LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { topMargin = px(10) })
        }

        launcherButton("Open Nova Launcher", "com.teslacoilsw.launcher")
        launcherButton("Open Lawnchair", "app.lawnchair")

        root.addView(TextView(this).apply {
            text = "© 2026 @Aeiries — All rights reserved."
            textSize = 12f
            setTextColor(muted)
            gravity = Gravity.CENTER
            setPadding(0, px(24), 0, 0)
        })

        setContentView(root)
    }
}
