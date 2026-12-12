package app.olauncher.helper

import android.content.Context
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import app.olauncher.R
import app.olauncher.data.Prefs

/**
 * Olauncher+ : grille de choix du pictogramme d'une icone rapide (« Auto » puis le pack).
 * Partagee par l'editeur de l'accueil (appui long sur une icone) et par les Reglages,
 * pour que les deux chemins menent exactement au meme ecran.
 * [onDone] est appele a la fermeture, avec true si un pictogramme a ete choisi.
 */
fun Context.createQuickIconPicker(prefs: Prefs, slot: Int, onDone: (chosen: Boolean) -> Unit): OlDialog {
    val current = prefs.getQuickAppIcon(slot)
    val density = resources.displayMetrics.density
    var chosen = false
    lateinit var picker: OlDialog
    picker = createDialog(R.string.choose_icon, R.string.okay) { container ->
        val context = container.context
        val color = context.getColorFromAttr(R.attr.primaryColor)
        val perRow = 6
        val cell = (44 * density).toInt()
        val grid = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = ViewGroup.MarginLayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { topMargin = (12 * density).toInt() }
        }
        fun choose(key: String) {
            prefs.setQuickAppIcon(slot, key)
            chosen = true
            picker.dismiss()
        }
        val cells = mutableListOf<View>()
        cells += TextView(context, null, 0, R.style.TextSmallBold).apply {
            text = context.getString(R.string.icon_auto)
            gravity = Gravity.CENTER
            setTextColor(color)
            alpha = if (current.isEmpty()) 1f else 0.45f
            contentDescription = context.getString(R.string.icon_auto)
            setOnClickListener { choose("") }
        }
        for ((key, _) in QuickIcons.pack) {
            cells += ImageView(context).apply {
                setImageDrawable(QuickIcons.packIcon(context, key, color))
                val pad = (10 * density).toInt()
                setPadding(pad, pad, pad, pad)
                alpha = if (key == current) 1f else 0.45f
                background = if (key == current)
                    GradientDrawable().apply {
                        shape = GradientDrawable.OVAL
                        setStroke((1.5f * density).toInt(), color)
                    } else null
                contentDescription = key
                setOnClickListener { choose(key) }
            }
        }
        cells.chunked(perRow).forEach { rowCells ->
            val row = LinearLayout(context).apply { orientation = LinearLayout.HORIZONTAL }
            rowCells.forEach { row.addView(it, LinearLayout.LayoutParams(cell, cell)) }
            grid.addView(row)
        }
        grid
    }
    picker.setOnDismissListener { onDone(chosen) }
    return picker
}
