package fr.iutlan.dessin

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import androidx.core.graphics.green
import androidx.core.graphics.red
import java.io.OutputStream
import java.util.LinkedList
import kotlin.math.min
import kotlin.math.round

import fr.iutlan.dessin.figures.Figure


/**
 * visualisation du dessin
 * @param context contexte (activité)
 * @param attrs attributs de la vue
 */
class DessinView(context: Context, attrs: AttributeSet) : View(context, attrs) {

    var isFilled: Boolean = false  // To track if the figures are filled

    // Current figure type (for the next one to be drawn)
    var typefigure: Figure.Type = Figure.Type.RECTANGLE

    // Current color (for the next one to be drawn)
    var color = Color.HSVToColor(floatArrayOf((Math.random() * 360.0f).toFloat(), 1.0f, 1.0f))

    // List representing all figures
    private val figures: LinkedList<Figure>

    // Grid display and handling
    var grid: Boolean = true
        set(value) {
            field = value
            invalidate()
        }

    private val GRID_STRIDE_DP = 24  // Grid stride in dp
    private var gridStride: Int = 0  // Grid stride in px
    private val gridPaint = Paint()

    init {
        // Initialization for preview mode in Android Studio
        if (isInEditMode) {
            this.figures = LinkedList<Figure>()
        } else {
            val application = context.applicationContext as DessinApplication
            this.figures = application.figures
            this.color = application.color
        }

        gridPaint.setColor(Color.argb(128, 0, 0, 0))
        gridPaint.setStyle(Paint.Style.STROKE)
        gridPaint.setStrokeWidth(2f)
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        // Set the grid stride in pixels
        gridStride = (GRID_STRIDE_DP * resources.displayMetrics.density).toInt()
    }

    override fun onDraw(canvas: Canvas) {
        // Draw all the figures from the list
        figures.forEach { it.draw(canvas) }

        // Draw the grid if active
        if (grid) {
            for (x in 0 until width step gridStride) {
                for (y in 0 until height step gridStride) {
                    canvas.drawCircle(x.toFloat(), y.toFloat(), 2f, gridPaint)
                }
            }
        }
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        var x = event.x
        var y = event.y

        // Adjust according to the grid if active
        if (grid) {
            x = (Math.round(x / gridStride.toFloat()) * gridStride).toFloat()
            y = (Math.round(y / gridStride.toFloat()) * gridStride).toFloat()
        }

        // Handle random color (can be replaced with color picker)
        color = Color.rgb((Math.random() * 256).toInt(), (Math.random() * 256).toInt(), (Math.random() * 256).toInt())

        val figure: Figure

        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                // Create a new figure with isFilled and typefigure, passing the parameters
                figure = Figure.create(typefigure, color, isFilled)
                figures.add(figure)
                figure.setP1(x, y)  // Set the first point (P1)
            }
            MotionEvent.ACTION_MOVE -> {
                // Update the second point (P2) of the last figure
                figures.lastOrNull()?.setP2(x, y)
            }
            MotionEvent.ACTION_UP -> performClick()
        }

        invalidate()  // Redraw the view after changes
        return true
    }

    override fun performClick(): Boolean {
        super.performClick()
        return true
    }

    // Clear all figures
    fun clear() {
        figures.clear()
        invalidate()
    }

    // Remove the last figure (undo)
    fun undo() {
        if (figures.isNotEmpty()) {
            figures.removeLast()
        }
        invalidate()
    }

    // Swap the first and last figures
    fun swap() {
        if (figures.size > 1) {
            val firstFigure = figures.removeFirst()
            figures.add(firstFigure)
        }
        invalidate()
    }

    // Save the drawing to the output stream (e.g., file)
    fun save(outputStream: OutputStream?) {
        if (outputStream == null) return
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        this.draw(canvas)
        outputStream.use { out ->
            bitmap.compress(Bitmap.CompressFormat.PNG, 90, out)
        }
    }
}
