package com.example.weatherjava;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.example.weatherjava.logic.model.DailyResponse;
import com.example.weatherjava.logic.model.RealtimeResponse;
import com.example.weatherjava.logic.model.Result;
import com.example.weatherjava.logic.model.Sky;
import com.example.weatherjava.logic.model.SkyManager;
import com.example.weatherjava.logic.model.Weather;
import com.example.weatherjava.ui.weather.WeatherViewModel;

import java.text.SimpleDateFormat;
import java.util.Locale;

public class WeatherActivity extends AppCompatActivity {

private static WeatherViewModel viewModel;
    private TextView placeName;
    private TextView currentTemp;
    private TextView currentSky;
    private TextView currentAQI;
    private View nowLayout;          // 现在天气的根布局（用于设置背景）
    private LinearLayout forecastLayout; // 预报列表的容器
    private View weatherLayout;      // 整个天气布局（用于控制可见性）
    private TextView coldRiskText;
    private TextView dressingText;
    private TextView ultravioletText;
    private TextView carWashingText;
    private static SwipeRefreshLayout swipeRefresh;
    private Button navBtn;
    private  DrawerLayout  drawerLayout;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_weather);

        placeName = findViewById(R.id.placeName);
        currentTemp = findViewById(R.id.currentTemp);
        currentSky = findViewById(R.id.currentSky);
        currentAQI = findViewById(R.id.currentAQI);
        nowLayout = findViewById(R.id.nowLayout);
        forecastLayout = findViewById(R.id.forecastLayout);
        weatherLayout = findViewById(R.id.weatherLayout);
        coldRiskText = findViewById(R.id.coldRiskText);
        dressingText = findViewById(R.id.dressingText);
        ultravioletText = findViewById(R.id.ultravioletText);
        carWashingText = findViewById(R.id.carWashingText);
        swipeRefresh = findViewById(R.id.swipeRefresh);

        viewModel=new ViewModelProvider(this).get(WeatherViewModel.class);

        if (viewModel.getLocationLng().isEmpty()) {
            String lng = getIntent().getStringExtra("location_lng");
            viewModel.setLocationLng(lng != null ? lng : "");
        }
        if (viewModel.getLocationLat().isEmpty()) {
            String lat = getIntent().getStringExtra("location_lat");
            viewModel.setLocationLat(lat != null ? lat : "");
        }
        if (viewModel.getPlaceName().isEmpty()) {
            String name = getIntent().getStringExtra("place_name");
            viewModel.setPlaceName(name != null ? name : "");
        }

        Log.d("Weather", "LiveData = " + viewModel.getWeatherLiveData());
        viewModel.getWeatherLiveData().observe(this, new Observer<Result<Weather>>() {
            @Override
            public void onChanged(Result<Weather> result) {
                Weather weather = result.getOrNull();
                if (weather != null) {
                    showWeatherInfo(weather);
                } else {
                    Toast.makeText(WeatherActivity.this, "无法成功获取天气信息", Toast.LENGTH_SHORT).show();
                    Throwable e = result.exceptionOrNull();
                    if (e != null) {
                        e.printStackTrace();
                    }

                }
                swipeRefresh.setRefreshing(false);
            }
        });

        // 设置下拉刷新颜色
        swipeRefresh.setColorSchemeResources(R.color.colorPrimary);

        // 首次刷新
        refreshWeather();

        // 设置下拉刷新监听器
        swipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                refreshWeather();
            }
        });



        // 初始化控件
        navBtn = findViewById(R.id.navBtn);
        drawerLayout = findViewById(R.id.drawerLayout);
        // ... 其他初始化

        // 设置导航按钮点击事件
        navBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                drawerLayout.openDrawer(GravityCompat.START);
            }
        });

        // 添加抽屉监听器（隐藏键盘）
        drawerLayout.addDrawerListener(new DrawerLayout.DrawerListener() {
            @Override
            public void onDrawerStateChanged(int newState) {
                // 空实现
            }

            @Override
            public void onDrawerSlide(@NonNull View drawerView, float slideOffset) {
                // 空实现
            }

            @Override
            public void onDrawerOpened(@NonNull View drawerView) {
                // 空实现
            }

            @Override
            public void onDrawerClosed(@NonNull View drawerView) {
                // 获取 InputMethodManager 并隐藏键盘
                InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                if (imm != null) {
                    imm.hideSoftInputFromWindow(drawerView.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
                }
            }
        });
    }
    // 刷新天气方法
    public static void refreshWeather() {
        viewModel.refreshWeather(viewModel.getLocationLng(), viewModel.getLocationLat());
        swipeRefresh.setRefreshing(true);
    }

    private void showWeatherInfo(Weather weather){
        placeName.setText(viewModel.getPlaceName());
        RealtimeResponse.Realtime realtime=weather.getRealtime();
        DailyResponse.Daily daily=weather.getDaily();


        String currentTempText=(int) realtime.getTemperature() + " ℃";
        currentTemp.setText(currentTempText);

        currentSky.setText(SkyManager.getSky(realtime.getSkycon()).getInfo());

        String currentPM25Text="空气指数"+(int)realtime.getAirQuality().getAqi().getChn();
        currentAQI.setText(currentPM25Text);

        nowLayout.setBackgroundResource(SkyManager.getSky(realtime.getSkycon()).getBg());

        forecastLayout.removeAllViews();

        int days=daily.getSkycon().size();
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

        for (int i =0;i<days;i++){
            DailyResponse.Skycon skycon=daily.getSkycon().get(i);
            DailyResponse.Temperature temperature=daily.getTemperature().get(i);

            View itemView = LayoutInflater.from(this).inflate(R.layout.forecast_item, forecastLayout, false);
            TextView dateInfo = itemView.findViewById(R.id.dateInfo);
            ImageView skyIcon = itemView.findViewById(R.id.skyIcon);
            TextView skyInfo = itemView.findViewById(R.id.skyInfo);
            TextView temperatureInfo = itemView.findViewById(R.id.temperatureInfo);

            dateInfo.setText(sdf.format(skycon.getDate()));
            Sky sky = SkyManager.getSky(skycon.getValue());
            skyIcon.setImageResource(sky.getIcon());
            skyInfo.setText(sky.getInfo());
            String tempText = (int) temperature.getMin() + " ~ " + (int) temperature.getMax() + " ℃";
            temperatureInfo.setText(tempText);

            forecastLayout.addView(itemView);
        }


        DailyResponse.LifeIndex lifeIndex = daily.getLifeIndex();
        coldRiskText.setText(lifeIndex.getColdRisk().get(0).getDesc());
        dressingText.setText(lifeIndex.getDressing().get(0).getDesc());
        ultravioletText.setText(lifeIndex.getUltraviolet().get(0).getDesc());
        carWashingText.setText(lifeIndex.getCarWashing().get(0).getDesc());

        // 显示整个天气布局（之前可能隐藏）
        weatherLayout.setVisibility(View.VISIBLE);
    }

    // 提供公共 getter 方法
    public DrawerLayout getDrawerLayout() {
        return drawerLayout;
    }

    public WeatherViewModel getViewModel() {
        return viewModel;
    }
}