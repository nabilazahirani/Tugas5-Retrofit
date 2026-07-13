package com.example.patientapp.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.patientapp.adapter.PatientAdapter
import com.example.patientapp.databinding.ActivityMainBinding
import com.example.patientapp.model.PatientResponse
import com.example.patientapp.network.RetrofitClient
import com.example.patientapp.utils.SessionManager
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sessionManager = SessionManager(this)

        // Proteksi: Jika belum login, pindah ke LoginActivity
        if (!sessionManager.isLoggedIn()) {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        binding.rvPatients.layoutManager = LinearLayoutManager(this)

        // Fitur Logout
        binding.btnLogout.setOnClickListener {
            sessionManager.logout()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        fetchPatients()
    }

    private fun fetchPatients() {
        binding.progressBar.visibility = View.VISIBLE
        
        RetrofitClient.instance.getPatients().enqueue(object : Callback<PatientResponse> {
            override fun onResponse(call: Call<PatientResponse>, response: Response<PatientResponse>) {
                binding.progressBar.visibility = View.GONE
                if (response.isSuccessful && response.body()?.status == true) {
                    val patients = response.body()?.data ?: emptyList()
                    binding.rvPatients.adapter = PatientAdapter(patients)
                } else {
                    Toast.makeText(this@MainActivity, "Gagal mengambil data: ${response.body()?.message}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<PatientResponse>, t: Throwable) {
                binding.progressBar.visibility = View.GONE
                Toast.makeText(this@MainActivity, "Koneksi Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
