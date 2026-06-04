package com.ght.keepalive

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.ght.keepalive.adapt.KeepAliveAdapter
import io.github.ityulong.legitkeepalive.KeepAliveRecommendation
import io.github.ityulong.legitkeepalive.LegitKeepAlive
import io.github.ityulong.legitkeepalive.OpenSettingsResult

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private val keepAlive by lazy { LegitKeepAlive.create(applicationContext) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

    }

    override fun onResume() {
        super.onResume()
        val recommendations = keepAlive.recommendations()
        recyclerView.adapter = KeepAliveAdapter(
            recommendations,
            keepAlive::isEnabled,
            this::openSettings
        )
    }

    private fun openSettings(recommendation: KeepAliveRecommendation) {
        when (keepAlive.openSettings(this, recommendation)) {
            OpenSettingsResult.OPENED -> Unit
            OpenSettingsResult.UNSUPPORTED -> showMessage(R.string.settings_unsupported)
            OpenSettingsResult.FAILED -> showMessage(R.string.settings_open_failed)
        }
    }

    private fun showMessage(messageRes: Int) {
        Toast.makeText(this, messageRes, Toast.LENGTH_SHORT).show()
    }
}
