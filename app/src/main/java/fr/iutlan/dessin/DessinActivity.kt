package fr.iutlan.dessin

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

import fr.iutlan.dessin.databinding.DessinActivityBinding
import fr.iutlan.dessin.figures.Figure


class DessinActivity : AppCompatActivity() {

    lateinit var ui : DessinActivityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // mettre en place le layout qui affiche un DessinView sur toute la surface de l'écran
        ui = DessinActivityBinding.inflate(layoutInflater)
        setContentView(ui.root)
        updateSelections()

        // écouteurs de la barre d'outils du haut à gauche
        ui.rectangle.setOnClickListener{ _ -> ui.dessin.typefigure = Figure.Type.RECTANGLE ; updateSelections() }
        // TODO ajouter les autres types de figures quand elles seront programmées
        ui.line.setOnClickListener { _ -> ui.dessin.typefigure=Figure.Type.LINE;updateSelections() }
        ui.circle.setOnClickListener { _ -> ui.dessin.typefigure=Figure.Type.CIRCLE;updateSelections() }
        ui.ellipse.setOnClickListener { _ -> ui.dessin.typefigure=Figure.Type.ELLIPSE;updateSelections() }
        // écouteurs de la barre d'outils du bas à gauche
        ui.undo.setOnClickListener{ _ -> ui.dessin.undo() }
        ui.undo.setOnLongClickListener{ _ -> ui.dessin.clear() ; true }
        ui.swap.setOnClickListener{ _ -> ui.dessin.swap() }

        // écouteurs de la barre d'outils du bas à droite
        ui.grid.setOnClickListener{ _ -> ui.dessin.grid = ! ui.dessin.grid ; updateSelections() }
        ui.palette.setOnClickListener(this::onColorSelect)
        ui.save.setOnClickListener(this::onSave)
    }

    /** affiche l'état des sélections : type de figure et grille */
    private fun updateSelections() {
        ui.rectangle.setSelected(ui.dessin.typefigure == Figure.Type.RECTANGLE)
        // TODO ajouter les autres types de figures quand elles seront programmées
        ui.line.setSelected (ui.dessin.typefigure == Figure.Type.LINE)
        ui.ellipse.setSelected (ui.dessin.typefigure == Figure.Type.ELLIPSE)
        ui.circle.setSelected (ui.dessin.typefigure == Figure.Type.CIRCLE)


        ui.grid.setSelected(ui.dessin.grid)
    }

    /** affiche un dialogue de sélection de couleur */
    private fun onColorSelect(view: View?) {
        // créer un dialogue de choix de couleur, avec un écouteur appelé quand la couleur est choisie
        val cpd = ColorPickerDialog(ui.dessin.color) { color ->
            
            val application=applicationContext as DessinApplication
            application.color=color
            ui.dessin.color = color
        }
        // afficher ce dialogue
        cpd.show(supportFragmentManager, "colorpickerdlg")
    }

    /** affiche un dialogue pour enregistrer l'image dans un fichier */
    private fun onSave(view: View?) {
        val intent = Intent()
            .setType("image/png")
            .setAction(Intent.ACTION_CREATE_DOCUMENT)
        chooseFileLauncher.launch(intent)
    }
    var chooseFileLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val uri = result.data?.data
            if (uri != null) {
                with (contentResolver.openOutputStream(uri)) {
                    ui.dessin.save(this)
                }
            }
        }
    }
}
