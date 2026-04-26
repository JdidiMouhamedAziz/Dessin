package fr.iutlan.dessin.figures

import android.graphics.Canvas
import android.graphics.Paint


/**
 * initialise la figure
 * @param color couleur de la figure
 */
abstract class Figure(color: Int,isFilled:Boolean) {

    var isFilled: Boolean = isFilled
    /**
     * représente le type d'une figure (pour la méthode create)
     */
    enum class Type {
        // TODO ajouter les symboles LINE, CIRCLE et ELLIPSE (et une virgule entre les constantes)
        RECTANGLE,
        LINE,
        CIRCLE,
        ELLIPSE
    }

    companion object {
        /**
         * retourne une nouvelle figure, selon le type indiqué
         * @param type de la figure à créer
         * @param color couleur de la nouvelle figure
         * @return nouvelle figure des type et couleur demandés
         */
        fun create(type: Type, color: Int, isFilled: Boolean): Figure {
            return when (type) {
                Type.RECTANGLE -> Rectangle(color, isFilled)
                Type.LINE -> Line(color, isFilled)
                Type.CIRCLE -> Circle(color, isFilled)  // Passer isFilled ici
                Type.ELLIPSE -> Oval(color, isFilled)
            }
        }
    }

    // coordonnées des coins P1 et P2
    protected var x1: Float = 0f
    protected var y1: Float = 0f
    protected var x2: Float = 0f
    protected var y2: Float = 0f

    // indiquent si les coordonnées des deux coins ont été fournies ou pas
    private var init1 = false
    private var init2 = false

    /**
     * retourne true si la figure n'est pas entièrement définie : les deux coins positionnés
     * @return true si init1 est faux ou init2 est faux
     */
    protected fun incomplet(): Boolean {
        return !init1 || !init2
    }


    /**
     * positionne le centre ou le point de départ de la figure
     * @param x va dans x1
     * @param y va dans y1
     */
    fun setP1(x: Float, y: Float) {
        x1 = x
        y1 = y
        init1 = true
    }

    /**
     * positionne le coin ou le point d'arrivée de la figure
     * @param x va dans x2
     * @param y va dans y2
     */
    fun setP2(x: Float, y: Float) {
        x2 = x
        y2 = y
        init2 = true
    }


    // peinture (couleur et mode de dessin) de cette figure
    protected var paint: Paint


    /**
     * initialise la figure
     */
    init {
        // aucun des deux coins n'a été défini
        init1 = false
        init2 = false

        // création de la peinture
        paint = Paint()
        paint.color = color

        // configuration de la peinture (décommenter pour des effets différents)
        // qualité du dessin (tramage et/ou antialiasing)
        paint.isDither = true
        paint.isAntiAlias = true

        // pour définir la largeur des lignes
        paint.style = Paint.Style.FILL_AND_STROKE
        paint.strokeJoin = Paint.Join.ROUND
        paint.strokeCap = Paint.Cap.ROUND
        paint.strokeWidth = 8.0f
        if (isFilled) {
            paint.style = Paint.Style.FILL_AND_STROKE // Remplissage et contour
        } else {
            paint.style = Paint.Style.STROKE // Seulement le contour
        }
    }

    /**
     * Cette méthode dessine la figure sur le canvas
     * mais seulement si init1 et init2 sont vrais
     * Cette méthode est spécifique au type exact de la figure
     * @param canvas dans lequel la figure est dessinée
     */
    abstract fun draw(canvas: Canvas?)
}
