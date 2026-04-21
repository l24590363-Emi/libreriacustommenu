package com.example.custommenu

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import androidx.core.graphics.toColorInt

class CustomMenuView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    // Lista de opciones que el usuario podrá personalizar
    private var opciones: List<String> = listOf("Opción 1", "Opción 2", "Opción 3")
    private var colorFondo = "#FFFFFF".toColorInt()
    private var colorTexto = "#000000".toColorInt()

    // Interface para avisarle a la Activity qué opción se seleccionó
    var alSeleccionarOpcion: ((String) -> Unit)? = null

    private val paintFondo = Paint().apply { isAntiAlias = true; style = Paint.Style.FILL }
    private val paintTexto = Paint().apply { textSize = 45f; isAntiAlias = true }
    private val paintLinea = Paint().apply { color = Color.LTGRAY; strokeWidth = 2f }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val altoItem = height / opciones.size.toFloat()

        // 1. Dibujamos el fondo blanco del menú
        paintFondo.color = colorFondo
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), paintFondo)

        // 2. Dibujamos cada opción
        opciones.forEachIndexed { index, texto ->
            val yBase = (index + 1) * altoItem

            // Dibujamos el texto centrado en su espacio
            paintTexto.color = colorTexto
            canvas.drawText(texto, 40f, yBase - (altoItem / 3), paintTexto)

            // Dibujamos una línea separadora (excepto en la última)
            if (index < opciones.size - 1) {
                canvas.drawLine(0f, yBase, width.toFloat(), yBase, paintLinea)
            }
        }
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (event.action == MotionEvent.ACTION_DOWN) {
            performClick()

            // Lógica matemática para saber qué opción se tocó según la altura
            val altoItem = height / opciones.size
            val indiceSeleccionado = (event.y / altoItem).toInt()

            if (indiceSeleccionado in opciones.indices) {
                val opcionTocada = opciones[indiceSeleccionado]

                // Usamos un hilo para simular que la opción está "cargando"
                Thread {
                    Thread.sleep(500) // Pequeña pausa dramática
                    post {
                        alSeleccionarOpcion?.invoke(opcionTocada)
                    }
                }.start()
            }
            return true
        }
        return super.onTouchEvent(event)
    }

    override fun performClick(): Boolean {
        super.performClick()
        return true
    }

    // El método estrella para que sea customizable
    fun configurarMenu(nuevasOpciones: List<String>, fondoHex: String, textoHex: String) {
        this.opciones = nuevasOpciones
        this.colorFondo = fondoHex.toColorInt()
        this.colorTexto = textoHex.toColorInt()
        invalidate() // Redibujar todo con los nuevos datos
    }
}