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

    // 1. EL ESTADO: ¿El menú está abierto o cerrado?
    private var estaExpandido = false

    // Opciones y configuración
    private var tituloPrincipal = "Opciones ▼"
    private var opciones: List<String> = listOf("Opción 1", "Opción 2")
    var alSeleccionarOpcion: ((String) -> Unit)? = null

    // Tamaños fijos para hacer la matemática más fácil
    private val altoCabecera = 150f
    private val altoOpcion = 120f

    // Pinceles
    private val paintFondo = Paint().apply { color = "#4A90E2".toColorInt(); style = Paint.Style.FILL; isAntiAlias = true }
    private val paintFondoOpcion = Paint().apply { color = "#FFFFFF".toColorInt(); style = Paint.Style.FILL }
    private val paintTextoCabecera = Paint().apply { color = Color.WHITE; textSize = 50f; isAntiAlias = true; textAlign = Paint.Align.CENTER }
    private val paintTextoOpcion = Paint().apply { color = Color.DKGRAY; textSize = 40f; isAntiAlias = true }
    private val paintLinea = Paint().apply { color = Color.LTGRAY; strokeWidth = 2f }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // 2. DIBUJAMOS EL BOTÓN PRINCIPAL (Siempre se dibuja)
        canvas.drawRoundRect(0f, 0f, width.toFloat(), altoCabecera, 20f, 20f, paintFondo)

        // El texto cambia la flechita si está abierto o cerrado
        val textoMostrar = if (estaExpandido) "Opciones ▲" else "Opciones ▼"
        canvas.drawText(textoMostrar, (width / 2).toFloat(), (altoCabecera / 2) + 15f, paintTextoCabecera)

        // 3. SI ESTÁ EXPANDIDO, DIBUJAMOS LA LISTA DEBAJO
        if (estaExpandido) {
            opciones.forEachIndexed { index, texto ->
                val yInicio = altoCabecera + (index * altoOpcion)
                val yFin = yInicio + altoOpcion

                // Fondo blanco de la opción
                canvas.drawRect(0f, yInicio, width.toFloat(), yFin, paintFondoOpcion)

                // Texto de la opción
                canvas.drawText(texto, 40f, yInicio + (altoOpcion / 2) + 15f, paintTextoOpcion)

                // Línea divisoria
                canvas.drawLine(0f, yFin, width.toFloat(), yFin, paintLinea)
            }
        }
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (event.action == MotionEvent.ACTION_DOWN) {
            performClick()

            // ¿Tocó el botón principal de arriba?
            if (event.y <= altoCabecera) {
                estaExpandido = !estaExpandido // Si estaba cerrado, se abre. Si estaba abierto, se cierra.
                invalidate() // Redibujar
            }
            // ¿Tocó en la zona de abajo Y el menú está abierto?
            else if (estaExpandido && event.y > altoCabecera) {
                // Matemática para saber a qué opción le atinó
                val posicionEnLista = ((event.y - altoCabecera) / altoOpcion).toInt()

                if (posicionEnLista in opciones.indices) {
                    val opcionTocada = opciones[posicionEnLista]

                    // Usamos nuestro hilo (Chef) para la pausa dramática
                    Thread {
                        Thread.sleep(300)
                        post {
                            alSeleccionarOpcion?.invoke(opcionTocada)
                            estaExpandido = false // Cerramos el menú después de elegir
                            invalidate()
                        }
                    }.start()
                }
            }
            return true
        }
        return super.onTouchEvent(event)
    }

    override fun performClick(): Boolean {
        super.performClick()
        return true
    }

    fun configurarMenu(nuevasOpciones: List<String>) {
        this.opciones = nuevasOpciones
        invalidate()
    }
}