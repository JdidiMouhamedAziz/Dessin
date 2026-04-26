package fr.iutlan.dessin.figures

import android.graphics.Canvas

/**
 * Cette classe gère le type de figure rectangle
 * @param color couleur du rectangle
 */
class Circle(color: Int, isFilled: Boolean) : Figure(color,isFilled) {

    /**
     * Cette méthode dessine ce rectangle sur le canvas
     * @param canvas zone de dessin
     */
    override fun draw(canvas: Canvas?) {
        // ne rien dessiner si l'un des coins n'est pas défini
        if (incomplet()) return

        // méthode drawRect en tenant compte des cas possibles pour les coordonnées
        canvas?.drawCircle(Math.min(x1,x2), Math.min(y1,y2), Math.max(Math.min(x1,x2), Math.min(y1,y2)), paint)
    }
}
