package com.gncrtv.player

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import com.gncrtv.player.databinding.ActivityPlayerBinding
import kotlinx.coroutines.launch

class PlayerActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPlayerBinding
    private var player: ExoPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPlayerBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val url = intent.getStringExtra("url")!!
        val user = intent.getStringExtra("user")!!
        val pass = intent.getStringExtra("pass")!!
        player = ExoPlayer.Builder(this).build()
        binding.playerView.player = player
        lifecycleScope.launch {
            try {
                val api = XtreamApi.create(url)
                val channels = api.getLiveStreams(user, pass)
                if (channels.isNotEmpty()) playChannel(url, user, pass, channels[0].stream_id)
            } catch (e: Exception) { e.printStackTrace() }
        }
    }

    fun playChannel(baseUrl: String, user: String, pass: String, streamId: Int) {
        val streamUrl = "${baseUrl}live/$user/$pass/$streamId.ts"
        player?.setMediaItem(MediaItem.fromUri(streamUrl))
        player?.prepare()
        player?.play()
    }

    override fun onDestroy() {
        super.onDestroy()
        player?.release()
    }
}
