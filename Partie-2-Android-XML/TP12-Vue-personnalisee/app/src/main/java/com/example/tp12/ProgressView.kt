package com.example.tp12

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.util.AttributeSet
import android.util.TypedValue
import android.view.View

class ProgressView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : View(context, attrs, defStyleAttr) {

    private val density = resources.displayMetrics.density
    private val track = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.LTGRAY
        style = Paint.Style.STROKE
        strokeWidth = 12f * density
        strokeCap = Paint.Cap.ROUND
    }
    private val arc = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 12f * density
        strokeCap = Paint.Cap.ROUND
    }
    private val label = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(20, 44, 72)
        textAlign = Paint.Align.CENTER
        textSize = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, 24f, resources.displayMetrics)
        typeface = Typeface.DEFAULT_BOLD
    }

    private val bounds = RectF()

    var progression: Int = 0
        set(value) {
            field = value.coerceIn(0, 100)
            contentDescription = "Progression : $field %"
            invalidate()
        }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val activeColor = couleurSelonSeuil()
        arc.color = activeColor
        label.color = activeColor

        val cx = width / 2f
        val cy = height / 2f
        val stroke = 12f * density
        val radius = (minOf(width, height) / 2f - stroke).coerceAtLeast(0f)
        bounds.set(cx - radius, cy - radius, cx + radius, cy + radius)

        canvas.drawArc(bounds, 0f, 360f, false, track)
        canvas.drawArc(bounds, -90f, 360f * progression / 100f, false, arc)
        canvas.drawText("$progression %", cx, cy - (label.ascent() + label.descent()) / 2f, label)
    }

    private fun couleurSelonSeuil(): Int = when {
        progression < 50 -> Color.rgb(6, 73, 140)
        progression < 80 -> Color.rgb(230, 126, 0)
        else -> Color.rgb(20, 134, 83)
    }
}
