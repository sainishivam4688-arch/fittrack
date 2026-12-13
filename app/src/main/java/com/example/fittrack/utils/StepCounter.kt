package com.example.fittrack.utils

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Build
import android.os.IBinder

import androidx.core.app.NotificationCompat
import androidx.core.app.ServiceCompat

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


class StepCounter(context: Context) {

    private val preferences = context.applicationContext.getSharedPreferences(
        "fittrack_steps", Context.MODE_PRIVATE
    )

    val steps: StateFlow<Long> = Store.steps

    val calories: StateFlow<Double> = Store.calories


    init {
        refresh()
    }


    fun refresh() {

        Store.steps.value = preferences.getLong(
            "today_steps", 0L
        )

        Store.calories.value = preferences.getFloat(
            "today_calories", 0f
        ).toDouble()
    }
}


class StepCounterService : Service(), SensorEventListener {


    private lateinit var sensorManager: SensorManager

    private var stepSensor: Sensor? = null


    private val preferences by lazy {

        getSharedPreferences(
            "fittrack_steps", Context.MODE_PRIVATE
        )
    }


    private val history by lazy {

        StepHistory(this)
    }


    override fun onCreate() {

        super.onCreate()


        createNotificationChannel()

        startAsForegroundService()


        sensorManager = getSystemService(
            Context.SENSOR_SERVICE
        ) as SensorManager


        stepSensor = sensorManager.getDefaultSensor(
            Sensor.TYPE_STEP_COUNTER
        )



        if (stepSensor == null) {

            updateNotification(0)

            return
        }



        sensorManager.registerListener(
            this, stepSensor, SensorManager.SENSOR_DELAY_NORMAL
        )
    }


    override fun onSensorChanged(
        event: SensorEvent?
    ) {

        if (event?.sensor?.type != Sensor.TYPE_STEP_COUNTER) {

            return
        }


        val totalSteps = event.values[0].toLong()


        val today = SimpleDateFormat(
            "yyyy-MM-dd", Locale.US
        ).format(Date())


        val savedDate = preferences.getString(
            DATE_KEY, null
        )


        var baseline = preferences.getLong(
            BASELINE_KEY, -1L
        )




        if (savedDate != null && savedDate != today) {


            val yesterdaySteps = preferences.getLong(
                STEPS_KEY, 0L
            )


            val yesterdayCalories = preferences.getFloat(
                CALORIES_KEY, 0f
            ).toInt()




            history.saveDay(
                date = savedDate, steps = yesterdaySteps.toInt(), calories = yesterdayCalories
            )



            baseline = totalSteps


            preferences.edit().putString(
                    DATE_KEY, today
                ).putLong(
                    BASELINE_KEY, baseline
                ).putLong(
                    STEPS_KEY, 0L
                ).putFloat(
                    CALORIES_KEY, 0f
                ).apply()



            Store.steps.value = 0L

            Store.calories.value = 0.0


            updateNotification(0)

            return
        }



        if (savedDate == null || baseline < 0L) {


            baseline = totalSteps


            preferences.edit().putString(
                    DATE_KEY, today
                ).putLong(
                    BASELINE_KEY, baseline
                ).putLong(
                    STEPS_KEY, 0L
                ).putFloat(
                    CALORIES_KEY, 0f
                ).apply()


            Store.steps.value = 0L

            Store.calories.value = 0.0


            updateNotification(0)

            return
        }


        val todaySteps = (totalSteps - baseline).coerceAtLeast(0L)


        val calories = todaySteps * 0.04




        preferences.edit().putLong(
                STEPS_KEY, todaySteps
            ).putFloat(
                CALORIES_KEY, calories.toFloat()
            ).apply()



        Store.steps.value = todaySteps


        Store.calories.value = calories


        updateNotification(
            todaySteps
        )
    }


    private fun startAsForegroundService() {

        val notification = createNotification(0)


        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {

            ServiceCompat.startForeground(
                this, NOTIFICATION_ID, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_HEALTH
            )

        } else {

            ServiceCompat.startForeground(
                this, NOTIFICATION_ID, notification, 0
            )
        }
    }


    private fun updateNotification(
        steps: Long
    ) {

        val manager = getSystemService(
            NotificationManager::class.java
        )


        manager.notify(
            NOTIFICATION_ID, createNotification(steps)
        )
    }


    private fun createNotification(
        steps: Long
    ): Notification {

        return NotificationCompat.Builder(
            this, CHANNEL_ID
        ).setContentTitle(
                "FitTrack Step Counter"
            ).setContentText(
                "Today's tracked steps: $steps"
            ).setSmallIcon(
                android.R.drawable.ic_menu_directions
            ).setOngoing(true).setCategory(
                NotificationCompat.CATEGORY_SERVICE
            ).build()
    }


    private fun createNotificationChannel() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            val channel = NotificationChannel(
                CHANNEL_ID, "FitTrack Step Tracking", NotificationManager.IMPORTANCE_LOW
            ).apply {

                description = "Tracks your steps in the background."
            }


            getSystemService(
                NotificationManager::class.java
            ).createNotificationChannel(
                channel
            )
        }
    }


    override fun onAccuracyChanged(
        sensor: Sensor?, accuracy: Int
    ) = Unit


    override fun onDestroy() {

        if (::sensorManager.isInitialized) {

            sensorManager.unregisterListener(
                this
            )
        }


        super.onDestroy()
    }


    override fun onBind(
        intent: Intent?
    ): IBinder? = null


    companion object {

        private const val CHANNEL_ID = "fittrack_step_channel"

        private const val NOTIFICATION_ID = 1001

        private const val DATE_KEY = "date"

        private const val BASELINE_KEY = "baseline"

        private const val STEPS_KEY = "today_steps"

        private const val CALORIES_KEY = "today_calories"
    }
}


private object Store {

    val steps = MutableStateFlow(0L)

    val calories = MutableStateFlow(0.0)
}