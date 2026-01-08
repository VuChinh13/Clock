package com.example.clock

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.clock.databinding.ActivityMainBinding
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.util.Calendar

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    @SuppressLint("ClickableViewAccessibility")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        with(binding) {
            hour.post {
                binding.hour.pivotX = binding.hour.width / 2f
                binding.hour.pivotY = binding.hour.height.toFloat()
            }

            minute.post {
                binding.minute.pivotX = binding.minute.width / 2f
                binding.minute.pivotY = binding.minute.height.toFloat()
            }

            second.post {
                binding.second.pivotX = binding.second.width / 2f
                binding.second.pivotY = binding.second.height.toFloat()

            }
        }

        binding.clock.setOnTouchListener(object : View.OnTouchListener {
            private var dX = 0f
            private var dY = 0f

            override fun onTouch(view: View, event: MotionEvent): Boolean {
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        dX = view.x - event.rawX
                        dY = view.y - event.rawY

                    }

                    MotionEvent.ACTION_MOVE -> {
                        view.animate()
                            .x(event.rawX + dX)
                            .y(event.rawY + dY)
                            .setDuration(0)
                            .start()
                    }

                    MotionEvent.ACTION_UP -> {
                    }
                }
                return true
            }
        })

        startClock()
    }

    fun startClock() {
        lifecycleScope.launch {
            while (isActive) {
                val calendar = Calendar.getInstance()
                val hour = calendar.get(Calendar.HOUR)
                val minute = calendar.get(Calendar.MINUTE)
                val second = calendar.get(Calendar.SECOND)

                val hourAngle = hour * 30f + minute * 0.5f
                val minuteAngle = minute * 6f + second * 0.1f
                val secondAngle = second * 6f

                binding.hour.rotation = hourAngle
                binding.minute.rotation = minuteAngle
                binding.second.rotation = secondAngle

                delay(1000L)
            }
        }
    }
}