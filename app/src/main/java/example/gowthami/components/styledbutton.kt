package example.gowthami

import android.content.Context
import android.graphics.Typeface
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatButton
import androidx.core.content.ContextCompat

class StyledButton @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = android.R.attr.buttonStyle
) : AppCompatButton(context, attrs, defStyleAttr) {

    init {
        applyStyle()
    }

    private fun applyStyle() {
        // Background drawable
        background = ContextCompat.getDrawable(context, R.drawable.gowthami_button_bg)

        // Text color
        setTextColor(ContextCompat.getColor(context, android.R.color.white))

        // Text size
        textSize = 16f

        // Text style
        setTypeface(typeface, Typeface.BOLD)

        // Padding
        setPadding(40, 20, 40, 20)

        // All caps disabled
        isAllCaps = false
    }
}
