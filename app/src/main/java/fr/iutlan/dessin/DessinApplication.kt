package fr.iutlan.dessin

import android.app.Application
import android.graphics.Color
import java.util.LinkedList

import fr.iutlan.dessin.figures.Figure
import fr.iutlan.dessin.figures.Rectangle


/**
 * stocke la liste des figures du logiciel
 */
class DessinApplication : Application() {

    /**
     * contient la liste des figures, voir DessinView.kt
     */
    val figures = LinkedList<Figure>()
    var color = Color.HSVToColor(floatArrayOf((Math.random() * 360.0f).toFloat(), 1.0f, 1.0f))

    // TODO supprimer ce constructeur qui initialise le dessin
//    init {
//        for (i in 0..9) {
//            val color = Color.rgb(
//                (Math.random() * 256).toInt(),
//                (Math.random() * 256).toInt(),
//                (Math.random() * 256).toInt()
//            )
//            val rect: Figure = Rectangle(color,isFilled)
//            figures.add(rect)
//            rect.setP1(Math.random().toFloat() * 600 + 50, Math.random().toFloat() * 600 + 50)
//            rect.setP2(Math.random().toFloat() * 600 + 50, Math.random().toFloat() * 600 + 50)
//        }
//    }
}
