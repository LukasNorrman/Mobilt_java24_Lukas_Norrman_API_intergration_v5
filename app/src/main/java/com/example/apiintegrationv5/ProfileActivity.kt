package com.example.apiintegrationv5


import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.apiintegrationv5.ui.login.LoginActivity

class ProfileActivity : AppCompatActivity() {

    private lateinit var editTextAge: EditText
    private lateinit var checkBoxHasDrivingLicense: CheckBox
    private lateinit var radioGroupGender: RadioGroup
    private lateinit var editTextEmail: EditText
    private lateinit var spinnerFavoriteColor: Spinner
    private lateinit var buttonSubmit: Button

    private val PREFS_NAME = "MyProfilePrefs"
    private val KEY_AGE = "age"
    private val KEY_HAS_LICENSE = "hasLicense"
    private val KEY_GENDER_ID = "genderId"
    private val KEY_EMAIL = "email"
    private val KEY_FAVORITE_COLOR_POSITION = "favoriteColorPosition"


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profile)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.profile_container)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        editTextAge = findViewById(R.id.editTextAge)
        checkBoxHasDrivingLicense = findViewById(R.id.checkBoxHasDrivingLicense)
        radioGroupGender = findViewById(R.id.radioGroupGender)
        editTextEmail = findViewById(R.id.editTextEmail)
        spinnerFavoriteColor = findViewById(R.id.spinnerFavoriteColor)
        buttonSubmit = findViewById(R.id.buttonSubmit)


        // Konfigurerar Spinnern
        val colors = arrayOf("Red", "Blue", "Green", "Yellow", "Purple", "Other")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, colors)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerFavoriteColor.adapter = adapter

        // Laddar den sparade datan när Activityn skapas
        loadProfileData()


        buttonSubmit.setOnClickListener {
            // Hämtar datan från formuläret
            val ageString = editTextAge.text.toString()
            val hasLicense = checkBoxHasDrivingLicense.isChecked
            val selectedGenderId = radioGroupGender.checkedRadioButtonId
            val email = editTextEmail.text.toString()
            val favoriteColorPosition = spinnerFavoriteColor.selectedItemPosition


            if (ageString.isEmpty()) {
                editTextAge.error = "Enter your age!"
                return@setOnClickListener
            }
            val age = ageString.toInt()


            // Sparar datan
            saveProfileData(age, hasLicense, selectedGenderId, email, favoriteColorPosition)

            Toast.makeText(this, "Profile saved!", Toast.LENGTH_SHORT).show()

            val selectedGenderRadioButton: RadioButton? =
                if (selectedGenderId != -1) findViewById(selectedGenderId) else null
            val genderText = selectedGenderRadioButton?.text?.toString() ?: "Inget valt"
            val favoriteColor = spinnerFavoriteColor.selectedItem.toString()

            Log.d("MainActivityForm", "Ålder: $age")
            Log.d("MainActivityForm", "Har körkort: $hasLicense")
            Log.d("MainActivityForm", "Kön ID: $selectedGenderId, Text: $genderText")
            Log.d("MainActivityForm", "E-post: $email")
            Log.d(
                "MainActivityForm",
                "Favoritfärg: $favoriteColor, Position: $favoriteColorPosition"
            )
        }
        Log.i("Lukas", "onCreate")
    }

    private fun saveProfileData(
        age: Int,
        hasLicense: Boolean,
        genderId: Int,
        email: String,
        colorPosition: Int
    ) {
        val sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val editor = sharedPreferences.edit()

        editor.putInt(KEY_AGE, age)
        editor.putBoolean(KEY_HAS_LICENSE, hasLicense)
        editor.putInt(KEY_GENDER_ID, genderId)
        editor.putString(KEY_EMAIL, email)
        editor.putInt(KEY_FAVORITE_COLOR_POSITION, colorPosition)

        editor.apply()

        Log.i("Lukas", "saveProfileData")
    }

    private fun loadProfileData() {
        val sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

        val age = sharedPreferences.getInt(KEY_AGE, -1)
        val hasLicense = sharedPreferences.getBoolean(KEY_HAS_LICENSE, false)
        val genderId = sharedPreferences.getInt(KEY_GENDER_ID, -1)
        val email = sharedPreferences.getString(KEY_EMAIL, null)
        val colorPosition = sharedPreferences.getInt(KEY_FAVORITE_COLOR_POSITION, 0)

        if (age != -1) {
            editTextAge.setText(age.toString())
        }
        checkBoxHasDrivingLicense.isChecked = hasLicense
        if (genderId != -1) {
            radioGroupGender.check(genderId)
        }
        if (email != null) {
            editTextEmail.setText(email)
        }

        if (spinnerFavoriteColor.adapter != null && colorPosition < spinnerFavoriteColor.adapter.count) {
            spinnerFavoriteColor.setSelection(colorPosition)
        }

        if (age != -1) {
            Toast.makeText(this, "Profile loaded!", Toast.LENGTH_SHORT).show()
        }
        Log.i("Lukas", "loadProfileData")
    }

    override fun onPause() {
        super.onPause()

        val ageString = editTextAge.text.toString()
        if (ageString.isNotEmpty()) {
            saveProfileData(
                ageString.toInt(),
                checkBoxHasDrivingLicense.isChecked,
                radioGroupGender.checkedRadioButtonId,
                editTextEmail.text.toString(),
                spinnerFavoriteColor.selectedItemPosition
            )
            Log.d("MainActivity", "Profildata sparad i onPause")
        }
        Log.i("Lukas", "onPause")

    }

    override fun onStart() {
        Log.i("Lukas", "onStart")
        super.onStart()
    }

    override fun onResume() {
        Log.i("Lukas", "onResume")
        super.onResume()
    }

    override fun onStop() {
        Log.i("Lukas", "onStop")
        super.onStop()
    }

    override fun onDestroy() {
        Log.i("Lukas", "onDestroy")
        super.onDestroy()
    }
}
