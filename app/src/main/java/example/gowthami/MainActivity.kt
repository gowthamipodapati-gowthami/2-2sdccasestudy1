package example.gowthami

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textView = findViewById<TextView>(R.id.textHello)
        val styledButton = findViewById<StyledButton>(R.id.styledButton)

        styledButton.setOnClickListener {
            textView.text = "Hello Gowthami 👋"
        }
    }
}
