package mx.itson.examenu1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val inputCelsius =  findViewById<EditText>(R.id.etC)
        val inputFarenheit =  findViewById<EditText>(R.id.etF)
        val inputKelvin =  findViewById<EditText>(R.id.etK)
        val textError = findViewById<TextView>(R.id.tvError)


        val btnGC = findViewById<Button>(R.id.btnGC)
        val btnGF = findViewById<Button>(R.id.btnGF)
        val btnGK = findViewById<Button>(R.id.btnGK)

        btnGC.setOnClickListener {
            val temperaturaCelsius = inputCelsius.text.toString().toDoubleOrNull()
            println(temperaturaCelsius)
            if(temperaturaCelsius == null){
                textError.text = "Ingresa una temperatura en el campo seleccionado"
            } else {
                textError.text = ""
                inputFarenheit.setText("%.2f".format(celsiusAFarenheit(temperaturaCelsius)))
                inputKelvin.setText("%.2f".format(celsiusAKelvin(temperaturaCelsius)))
            }
        }

        btnGF.setOnClickListener {
            val temperaturaFarenheit = inputFarenheit.text.toString().toDoubleOrNull()
            if(temperaturaFarenheit == null){
                textError.text = "Ingresa una temperatura en el campo seleccionado"
            } else {
                textError.text = ""
                inputCelsius.setText("%.2f".format(farenheitACelsius(temperaturaFarenheit)))
                inputKelvin.setText("%.2f".format(farenheitAKelvin(temperaturaFarenheit)))
            }
        }

        btnGK.setOnClickListener {
            val temperaturaKelvin = inputKelvin.text.toString().toDoubleOrNull()
            if(temperaturaKelvin == null){
                textError.text = "Ingresa una temperatura en el campo seleccionado"
            } else {
                textError.text = ""
                inputCelsius.setText("%.2f".format(kelvinACelsius(temperaturaKelvin)))
                inputFarenheit.setText("%.2f".format(kelvinAFarenheit(temperaturaKelvin)))
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}

fun celsiusAFarenheit(temperaturaCelsius: Double): Double {
    return temperaturaCelsius * 1.8 + 32
}

fun celsiusAKelvin(temperaturaCelsius: Double): Double {
    return temperaturaCelsius + 273.15
}

fun farenheitACelsius(temperaturaFarenheit: Double): Double {
    return (temperaturaFarenheit - 32)/1.8
}

fun farenheitAKelvin(temperaturaFarenheit: Double): Double {
    return ((5*(temperaturaFarenheit-32))/9 ) + 273.15
}

fun kelvinACelsius(temperaturaKelvin: Double): Double {
    return temperaturaKelvin - 273.15
}

fun kelvinAFarenheit(temperaturaKelvin: Double): Double {
    return ((9*(temperaturaKelvin-273.15))/5 ) + 32
}





