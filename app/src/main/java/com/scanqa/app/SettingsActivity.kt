package com.scanqa.app

import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val etBase = findViewById<EditText>(R.id.etBase)
        val etKey = findViewById<EditText>(R.id.etKey)
        val etModel = findViewById<EditText>(R.id.etModel)

        etBase.setText(Prefs.baseUrl(this))
        etKey.setText(Prefs.apiKey(this))
        etModel.setText(Prefs.model(this))

        findViewById<MaterialButton>(R.id.btnSave).setOnClickListener {
            Prefs.save(
                this,
                etBase.text.toString(),
                etKey.text.toString(),
                etModel.text.toString()
            )
            Toast.makeText(this, "已保存", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
