package com.eightrp.launcher

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.preference.PreferenceManager
import java.util.*

class StartActivity : AppCompatActivity() {
    private val prefs by lazy { PreferenceManager.getDefaultSharedPreferences(this) }
    private val langs = listOf("es", "en", "hi", "ru")
    private lateinit var spinnerLang: Spinner
    private lateinit var spinnerServer: Spinner
    private lateinit var txtServer: TextView
    private lateinit var edtName: EditText
    private lateinit var btnConnect: Button

    private val servers = listOf(
        Pair("Server 01", "207.58.174.104:2271")
    )

    private var selectedServerIp: String = "207.58.174.104"
    private var selectedServerPort: Int = 2271

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_start)

        spinnerLang = findViewById(R.id.spinner_lang)
        spinnerServer = findViewById(R.id.spinner_server)
        txtServer = findViewById(R.id.txt_server_display)
        edtName = findViewById(R.id.edt_player_name)
        btnConnect = findViewById(R.id.btn_start)

        val labels = listOf(getString(R.string.lang_es), getString(R.string.lang_en), getString(R.string.lang_hi), getString(R.string.lang_ru))
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, labels)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerLang.adapter = adapter
        val cur = prefs.getString("lang", Locale.getDefault().language) ?: "es"
        spinnerLang.setSelection(langs.indexOf(cur).coerceAtLeast(0))
        spinnerLang.onItemSelectedListener = object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
            override fun onItemSelected(parent: android.widget.AdapterView<*>?, view: android.view.View?, position: Int, id: Long) {
                val code = langs[position]; prefs.edit().putString("lang", code).apply(); applyLocale(code)
            }
        }

        val serverNames = servers.map { it.first }
        val srvAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, serverNames)
        srvAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerServer.adapter = srvAdapter
        spinnerServer.setSelection(0)
        updateSelectedServer(0)
        spinnerServer.onItemSelectedListener = object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
            override fun onItemSelected(parent: android.widget.AdapterView<*>?, view: android.view.View?, position: Int, id: Long) {
                updateSelectedServer(position)
            }
        }

        btnConnect.setOnClickListener {
            val name = edtName.text.toString().trim()
            if (!name.matches(Regex("^[A-Za-zÀ-ÿ]+_[A-Za-zÀ-ÿ]+$"))) {
                Toast.makeText(this, "Invalid name. Use format First_Last", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            prefs.edit().putString("player_name", name).apply()
            val uri = Uri.parse("samp://$selectedServerIp:$selectedServerPort")
            val i = Intent(Intent.ACTION_VIEW, uri)
            if (i.resolveActivity(packageManager) != null) {
                startActivity(i)
            } else {
                Toast.makeText(this, "SA-MP client not found to handle samp://", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun updateSelectedServer(index: Int) {
        val pair = servers.getOrNull(index) ?: return
        val addr = pair.second.split(":")
        selectedServerIp = addr.getOrNull(0) ?: "127.0.0.1"
        selectedServerPort = addr.getOrNull(1)?.toIntOrNull() ?: 7777
        txtServer.text = getString(R.string.server_label, selectedServerIp, selectedServerPort)
    }

    private fun applyLocale(code: String) {
        val locale = Locale(code)
        Locale.setDefault(locale)
        val conf = resources.configuration
        conf.setLocale(locale)
        resources.updateConfiguration(conf, resources.displayMetrics)
    }
}

