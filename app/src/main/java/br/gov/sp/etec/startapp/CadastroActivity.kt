package br.gov.sp.etec.startapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CadastroActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_cadastro)

        val email = findViewById<EditText>(R.id.editEmailCadastro)
        val senha = findViewById<EditText>(R.id.editSenhaCadastro)
        val btnCadastrar = findViewById<Button>(R.id.btnCadastrar)

        btnCadastrar.setOnClickListener {

            if (email.text.toString().isEmpty() ||
                senha.text.toString().isEmpty()) {

                Toast.makeText(this,
                    "Preencha todos os campos",
                    Toast.LENGTH_SHORT).show()

            } else {

                val intent = Intent(this, MainActivity::class.java)

                intent.putExtra("email", email.text.toString())
                intent.putExtra("senha", senha.text.toString())

                startActivity(intent)
            }
        }
    }
}