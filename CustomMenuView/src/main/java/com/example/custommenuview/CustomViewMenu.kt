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

    // Variables que el usuario podrá "llenar" desde su clase Activity
    var tituloMenu: String = "Mi Menú"
    private var colorFondo = "#4A90E2".toColorInt()

    // Configuración de los pinceles
    private val paintFondo = Paint().apply {
        isAntiAlias = true
        style = Paint.Style.FILL
    }

    private val paintTexto = Paint().apply {
        color = Color.WHITE
        textSize = 50f
        textAlign = Paint.Align.CENTER
        isAntiAlias = true
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // 1. Dibujamos el fondo redondeado
        paintFondo.color = colorFondo
        canvas.drawRoundRect(
            0f, 0f, width.toFloat(), height.toFloat(),
            25f, 25f, paintFondo
        )

        // 2. Dibujamos el texto en el centro del menú
        canvas.drawText(
            tituloMenu,
            (width / 2).toFloat(),
            (height / 2).toFloat() + 15f,
            paintTexto
        )
    }

    // Método para detectar el toque del usuario
    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (event.action == MotionEvent.ACTION_DOWN) {
            performClick()
            iniciarTareaDelChef() // Aquí lanzamos el hilo
            return true
        }
        return super.onTouchEvent(event)
    }

    override fun performClick(): Boolean {
        super.performClick()
        return true
    }

    // EXPLICACIÓN PARA LA CLASE: La lógica de los hilos
    private fun iniciarTareaDelChef() {
        // El Chef (Hilo Secundario) comienza su trabajo pesado en la cocina
        Thread {
            // Simulamos una tarea que tarda (descarga, proceso, etc.)
            Thread.sleep(3000)

            // El Chef termina y le avisa al Mesero (Hilo Principal) para actualizar la mesa
            post {
                colorFondo = "#50E3C2".toColorInt() // Cambiamos a un color de "Terminado"
                tituloMenu = "¡Tarea Lista!"
                invalidate() // Le decimos al Canvas: "¡Vuelve a dibujarte con los cambios!"
            }
        }.start()
    }

    fun configurarMenu(nuevoTitulo: String, colorHex: String) {
        this.tituloMenu = nuevoTitulo
        this.colorFondo = colorHex.toColorInt()
        invalidate()
    }
}