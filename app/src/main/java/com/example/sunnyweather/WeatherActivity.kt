package com.example.sunnyweather

import android.content.Context
import android.graphics.Color
import android.icu.text.SimpleDateFormat
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.example.sunnyweather.databinding.ActivityWeatherBinding
import com.example.sunnyweather.logic.model.Weather
import com.example.sunnyweather.logic.model.getSky
import com.example.sunnyweather.ui.weather.WeatherViewModel//手动导入
import java.util.Locale

class WeatherActivity : AppCompatActivity() {

    val viewModel by lazy { ViewModelProvider(this).get(WeatherViewModel::class.java) }
    lateinit var placeName: TextView
    lateinit var currentSky: TextView
    lateinit var currentPM25AQI: TextView
    lateinit var currentTemp: TextView
    lateinit var nowLayout: RelativeLayout
    lateinit var forecastLayout: LinearLayout
    lateinit var navBtn: Button
    lateinit var drawerLayout: DrawerLayout

    private lateinit var binding: ActivityWeatherBinding// 注意类名修改

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //背景图和状态栏融合
        val decorView=window.decorView
        decorView.systemUiVisibility=View.SYSTEM_UI_FLAG_FULLSCREEN or View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        window.statusBarColor= Color.TRANSPARENT

        // 调用生成的绑定类的 inflate 方法
        binding = ActivityWeatherBinding.inflate(layoutInflater)
        // 设置内容视图
        setContentView(binding.root) // 只调用一次 // 现在可以通过 binding 直接访问所有带 ID 的控件
//        setContentView(R.layout.activity_weather)

        //获取now.xml文件的控件
        placeName = findViewById<TextView>(R.id.placeName)
        currentSky = findViewById<TextView>(R.id.currentSky)
        currentTemp = findViewById<TextView>(R.id.currentTemp)
        currentPM25AQI = findViewById<TextView>(R.id.currentAQI)
        nowLayout = findViewById<RelativeLayout>(R.id.nowLayout)
        forecastLayout = findViewById<LinearLayout>(R.id.forecastLayout)

        navBtn=findViewById<Button>(R.id.navBtn)
        drawerLayout=findViewById<DrawerLayout>(R.id.drawerLayout)

        //请求天气数据，并将数据展示到界面上
        //右边赋值给左边
        if (viewModel.locationLng.isEmpty()) {
            viewModel.locationLng = intent.getStringExtra("location_lng") ?: ""
        }

        if (viewModel.locationLat.isEmpty()) {
            viewModel.locationLat = intent.getStringExtra("location_lat") ?: ""
        }

        if (viewModel.placeName.isEmpty()) {
            viewModel.placeName = intent.getStringExtra("place_name") ?: ""
        }



        viewModel.weatherLiveData.observe(this, Observer { result ->
            val weather = result.getOrNull()
            if (weather != null) {
                showWeatherInfo(weather)
            } else {
                Toast.makeText(this, "无法成功获取天气", Toast.LENGTH_SHORT).show()
                result.exceptionOrNull()?.printStackTrace()
            }


            binding.swipeRefresh.isRefreshing=false
        })
        binding.swipeRefresh.setColorSchemeResources(R.color.colorPrimary)
        refreshWeather()
        binding.swipeRefresh.setOnRefreshListener {
            refreshWeather()
        }

        navBtn.setOnClickListener {
            drawerLayout.openDrawer(GravityCompat.START)
        }
        drawerLayout.addDrawerListener(object: DrawerLayout.DrawerListener{
            override fun onDrawerStateChanged(newState: Int) {

            }

            override fun onDrawerSlide(drawerView: View, slideOffset: Float) {

            }

            override fun onDrawerOpened(drawerView: View) {

            }

            override fun onDrawerClosed(drawerView: View) {
                val manager=getSystemService(Context.INPUT_METHOD_SERVICE)
                as InputMethodManager
                manager.hideSoftInputFromWindow(drawerView.windowToken, InputMethodManager.HIDE_NOT_ALWAYS)
            }
        })
    }

    fun refreshWeather(){
        viewModel.refreshWeather(viewModel.locationLng, viewModel.locationLat)
        binding.swipeRefresh.isRefreshing=true
    }

    //触发天气数据刷新（网络请求）
    private fun showWeatherInfo(weather: Weather) {
        placeName.text = viewModel.placeName
        val realtime = weather.realtime
        val daily = weather.daily
        // 填充now.xml布局中的数据
        val currentTempText = "${realtime.temperature.toInt()}°"
        currentTemp.text = currentTempText
        currentSky.text = getSky(realtime.skycon).info
        val currentPM25Text = "空气指数${realtime.airQuality.aqi.chn.toInt()}"
        currentPM25AQI.text = currentPM25Text
        nowLayout.setBackgroundResource(getSky(realtime.skycon).bg)


        // 填充forecast.xml布局中的数据
        forecastLayout.removeAllViews()
        val days = daily.skycon.size
        for (i in 0 until days) {
            val skycon = daily.skycon[i]
            val temperature = daily.temperature[i]
            val view =
                LayoutInflater.from(this).inflate(R.layout.forecast_item, forecastLayout, false)
            val dateInfo = view.findViewById(R.id.dateInfo) as TextView
            val skyIcon = view.findViewById(R.id.skyIcon) as ImageView
            val skyInfo = view.findViewById(R.id.skyInfo) as TextView
            val temperatureInfo = view.findViewById(R.id.temperatureInfo) as TextView

            val simpleDateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            //android.icu 在 Android 7.0+ 才可用
            dateInfo.text = simpleDateFormat.format(skycon.date)

            val sky = getSky(skycon.value)
            skyIcon.setImageResource(sky.icon)
            skyInfo.text = sky.info
            val tempText = "${temperature.min.toInt()}~${temperature.max.toInt()}°"
            temperatureInfo.text = tempText
            forecastLayout.addView(view)
        }

        //填充life_index.xml布局中的数据
        val lifeIndex = daily.lifeIndex
        binding.MaterialCardView.coldRiskText.text=lifeIndex.coldRisk[0].desc
        binding.MaterialCardView.dressingText.text=lifeIndex.dressing[0].desc
        binding.MaterialCardView.ultravioletText.text=lifeIndex.ultraviolet[0].desc
        binding.MaterialCardView.carWashingText.text=lifeIndex.carWashing[0].desc
        binding.weatherLayout.visibility=View.VISIBLE

    }
}