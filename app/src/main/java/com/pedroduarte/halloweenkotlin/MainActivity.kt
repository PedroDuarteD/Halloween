package com.pedroduarte.halloweenkotlin

import android.annotation.SuppressLint
import android.graphics.Color
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlinx.coroutines.delay
import kotlin.random.Random
import kotlin.time.Duration.Companion.seconds

class MainActivity : AppCompatActivity() {

    private lateinit var btn_start: Button
    private lateinit var btn_Stop: Button
    var listOfMusic = arrayListOf<Int>( R.raw.scream,  R.raw.dark, R.raw.micael, R.raw.cuteho, R.raw.wolf1,R.raw.bruxa)
    var numero = 0

    var runUntil = true

    @SuppressLint("MissingInflatedId", "ResourceAsColor")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

      var myThread =   Thread(Runnable {

          while (runUntil){
            Thread.sleep(10000)

              numero = Random.nextInt(listOfMusic.size)
          var player = MediaPlayer.create(applicationContext, Uri.parse("android.resource://${applicationContext.packageName}/" + listOfMusic.elementAt(numero).toString()))
          player.start()
              Thread.sleep(player.duration.seconds.inWholeSeconds)
              player.release()
              Thread.sleep(20000)

          }
        })

        btn_start = findViewById(R.id.btn_start_hallo)
        btn_Stop = findViewById(R.id.btn_stop)

        btn_Stop.setOnClickListener {
            runUntil = false;
            myThread.interrupt()
            btn_start.visibility = View.VISIBLE
            btn_Stop.visibility = View.GONE
        }

        btn_Stop.visibility = View.GONE

        btn_start.setOnClickListener {
            runUntil = true;
              myThread.start()

            btn_start.visibility = View.GONE
            btn_Stop.visibility = View.VISIBLE

        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}