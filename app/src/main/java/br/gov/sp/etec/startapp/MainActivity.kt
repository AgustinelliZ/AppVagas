package br.gov.sp.etec.startapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_login)

        val emailSalvo = intent.getStringExtra("email")
        val senhaSalva = intent.getStringExtra("senha")

        val emailLogin = findViewById<EditText>(R.id.editEmailLogin)
        val senhaLogin = findViewById<EditText>(R.id.editSenhaLogin)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {

            val emailDigitado = emailLogin.text.toString()
            val senhaDigitada = senhaLogin.text.toString()

            if (emailDigitado.isEmpty() ||
                senhaDigitada.isEmpty()) {

                Toast.makeText(this,
                    "Insira os dados",
                    Toast.LENGTH_SHORT).show()

            } else if (emailDigitado == emailSalvo &&
                senhaDigitada == senhaSalva) {

                startActivity(
                    Intent(this, HomeActivity::class.java)
                )

            } else {

                Toast.makeText(this,
                    "Senha ou email incorretos",
                    Toast.LENGTH_SHORT).show()
            }
        }
    }
}