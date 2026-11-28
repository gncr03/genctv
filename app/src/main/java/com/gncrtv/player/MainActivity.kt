package com.gncrtv.player

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.gncrtv.player.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.btnLogin.setOnClickListener {
            val url = binding.etUrl.text.toString().trim()
            val user = binding.etUser.text.toString().trim()
            val pass = binding.etPass.text.toString().trim()
            if (url.isEmpty() || user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Lütfen tüm alanları doldur", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val baseUrl = if (url.startsWith("http")) url else "http://$url"
            val finalUrl = if (baseUrl.endsWith("/")) baseUrl else "$baseUrl/"
            lifecycleScope.launch {
                try {
                    val api = XtreamApi.create(finalUrl)
                    val auth = api.login(user, pass)
                    if (auth.user_info.status == "Active") {
                        val intent = Intent(this@MainActivity, PlayerActivity::class.java)
                        intent.putExtra("url", finalUrl)
                        intent.putExtra("user", user)
                        intent.putExtra("pass", pass)
                        startActivity(intent)
                    } else {
                        Toast.makeText(this@MainActivity, "Hesap aktif değil", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(this@MainActivity, "Giriş başarısız: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}
