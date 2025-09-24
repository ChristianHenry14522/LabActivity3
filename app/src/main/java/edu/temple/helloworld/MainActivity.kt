class MainActivity : AppCompatActivity() {
    lateinit var displayTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        displayTextView = findViewById(R.id.displayTextView)
        val nameField = findViewById<EditText>(R.id.nameEditText)

        findViewById<Button>(R.id.clickMeButton).setOnClickListener {
            val name = nameField.text?.toString()?.trim().orEmpty()

            if (name.isBlank()) {
                // inline error; do not show greeting
                (nameField.parent.parent as? com.google.android.material.textfield.TextInputLayout)
                    ?.error = getString(R.string.error_enter_name)
                nameField.error = getString(R.string.error_enter_name)
                displayTextView.text = ""
                return@setOnClickListener
            } else {
                (nameField.parent.parent as? com.google.android.material.textfield.TextInputLayout)?.error = null
                nameField.error = null
            }

            displayTextView.text = getString(R.string.greeting_format, name)
        }
    }
}
