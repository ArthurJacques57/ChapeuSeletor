package br.com.chapeuseletor

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView

class ResultadoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        val textResultado = findViewById<TextView>(R.id.textResultado)
        val imageBrasao = findViewById<ImageView>(R.id.imageBrasao)
        val nomeCasa = intent.getStringExtra("EXTRA_CASA_NOME")

        textResultado.text = "Você pertence à... $nomeCasa!"

        val idImagem = when (nomeCasa) {
            "Grifinória" -> R.drawable.brasao_grifinoria
            "Corvinal" -> R.drawable.brasao_corvinal
            "Sonserina" -> R.drawable.brasao_sonserina
            "Lufa-Lufa" -> R.drawable.brasao_lufa_lufa
            else -> 0
        }
        
        if (idImagem != 0) {
            imageBrasao.setImageResource(idImagem)
        }
    }
}