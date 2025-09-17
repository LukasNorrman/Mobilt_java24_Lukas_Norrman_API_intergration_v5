package com.example.apiintegrationv5

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope // För lifecycleScope
import com.example.apiintegrationv5.databinding.ActivityApiBinding // Genererad från activity_api.xml
import com.example.apiintegrationv5.models.WeatherResponse
import com.example.apiintegrationv5.network.OpenWeatherMapApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.HttpException
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlin.math.roundToInt

class ApiActivity : AppCompatActivity() {

    private lateinit var binding: ActivityApiBinding
    private lateinit var weatherApiService: OpenWeatherMapApiService

    // Hämtar API-nyckeln från BuildConfig
    private val apiKey = BuildConfig.OPENWEATHERMAP_API_KEY

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityApiBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        val httpClient = OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()

        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.openweathermap.org/")
            .addConverterFactory(GsonConverterFactory.create())
            .client(httpClient)
            .build()

        weatherApiService = retrofit.create(OpenWeatherMapApiService::class.java)

        binding.weatherInfoContainer.visibility = View.GONE

        binding.searchButton.setOnClickListener {
            val searchTerm = binding.searchEditText.text.toString().trim()
            if (searchTerm.isNotEmpty()) {
                fetchWeatherData(searchTerm)
            } else {
                Toast.makeText(this, "Please enter a city name", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun fetchWeatherData(cityName: String) {
        binding.searchButton.isEnabled = false
        binding.weatherInfoContainer.visibility = View.GONE

        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val response = weatherApiService.getCurrentWeather(cityName, apiKey)

                withContext(Dispatchers.Main) {
                    binding.searchButton.isEnabled = true
                    if (response.isSuccessful) {
                        response.body()?.let { weatherResponse ->
                            if (weatherResponse.cod == 200) {
                                updateUI(weatherResponse)
                            } else {
                                val errorMessage = "API Error: ${weatherResponse.cod}"
                                Log.e("ApiActivity", errorMessage)
                                Toast.makeText(
                                    this@ApiActivity,
                                    "Could not find weather for '$cityName'.",
                                    Toast.LENGTH_LONG
                                ).show()
                                binding.weatherInfoContainer.visibility = View.GONE
                            }
                        } ?: run {
                            Toast.makeText(
                                this@ApiActivity,
                                "Received empty response.",
                                Toast.LENGTH_LONG
                            ).show()
                            binding.weatherInfoContainer.visibility = View.GONE
                        }
                    } else {
                        val errorMsg = "HTTP Error: ${response.code()} - ${response.message()}"
                        Log.e("ApiActivity", errorMsg)
                        Toast.makeText(
                            this@ApiActivity,
                            "Error fetching data. Try again.",
                            Toast.LENGTH_LONG
                        ).show()
                        binding.weatherInfoContainer.visibility = View.GONE
                    }
                }
            } catch (e: HttpException) {
                withContext(Dispatchers.Main) {
                    binding.searchButton.isEnabled = true
                    val errorMsg = "Network Error: ${e.code()} - ${e.message()}"
                    Log.e("ApiActivity", errorMsg, e)
                    Toast.makeText(this@ApiActivity, "A network error occurred.", Toast.LENGTH_LONG)
                        .show()
                    binding.weatherInfoContainer.visibility = View.GONE
                }
            } catch (e: Exception) {
                e.printStackTrace()
                withContext(Dispatchers.Main) {
                    binding.searchButton.isEnabled = true
                    Toast.makeText(
                        this@ApiActivity,
                        "Could not connect. Check internet.",
                        Toast.LENGTH_LONG
                    ).show()
                    binding.weatherInfoContainer.visibility = View.GONE
                }
            }
        }
    }

    private fun updateUI(weatherResponse: WeatherResponse) {
        binding.weatherInfoContainer.visibility = View.VISIBLE
        binding.city.text = weatherResponse.cityName
        binding.temp.text = "${weatherResponse.main.temperature.roundToInt()}°C"

        val description = weatherResponse.weather.firstOrNull()?.description?.replaceFirstChar {
            if (it.isLowerCase()) it.titlecase() else it.toString()
        } ?: "N/A"
        binding.status.text = description
    }
}
