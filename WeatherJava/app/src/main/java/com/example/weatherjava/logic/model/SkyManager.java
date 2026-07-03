package com.example.weatherjava.logic.model;

import com.example.weatherjava.R;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class SkyManager {
    private static final Map<String, Sky> SKY_MAP;

    static {
        Map<String, Sky> map = new HashMap<>();
        map.put("CLEAR_DAY", new Sky("晴", R.drawable.ic_clear_day, R.drawable.bg_clear_day));
        map.put("CLEAR_NIGHT", new Sky("晴", R.drawable.ic_clear_night, R.drawable.bg_clear_night));
        map.put("PARTLY_CLOUDY_DAY", new Sky("多云", R.drawable.ic_partly_cloud_day, R.drawable.bg_partly_cloudy_day));
        map.put("PARTLY_CLOUDY_NIGHT", new Sky("多云", R.drawable.ic_partly_cloud_night, R.drawable.bg_partly_cloudy_night));
        map.put("CLOUDY", new Sky("阴", R.drawable.ic_cloudy, R.drawable.bg_cloudy));
        map.put("WIND", new Sky("大风", R.drawable.ic_cloudy, R.drawable.bg_windy));
        map.put("LIGHT_RAIN", new Sky("小雨", R.drawable.ic_light_rain, R.drawable.rainy));
        map.put("MODERATE_RAIN", new Sky("中雨", R.drawable.ic_moderate_rain, R.drawable.rainy));
        map.put("HEAVY_RAIN", new Sky("大雨", R.drawable.ic_heavy_rain, R.drawable.rainy));
        map.put("STORM_RAIN", new Sky("暴雨", R.drawable.ic_storm_rain, R.drawable.rainy));
        map.put("THUNDER_SHOWER", new Sky("雷阵雨", R.drawable.ic_thunder_shower, R.drawable.rainy));
        map.put("SLEET", new Sky("雨夹雪", R.drawable.ic_ultraviolet, R.drawable.rainy));
        map.put("LIGHT_SNOW", new Sky("小雪", R.drawable.ic_light_snow, R.drawable.bg_snow));
        map.put("MODERATE_SNOW", new Sky("中雪", R.drawable.ic_moderate_snow, R.drawable.bg_snow));
        map.put("HEAVY_SNOW", new Sky("大雪", R.drawable.ic_heavy_snow, R.drawable.bg_snow));
        map.put("STORM_SNOW", new Sky("暴雪", R.drawable.ic_heavy_snow, R.drawable.bg_snow));
        map.put("HAIL", new Sky("冰雹", R.drawable.ic_hail, R.drawable.bg_snow));
        map.put("LIGHT_HAZE", new Sky("轻度雾霾", R.drawable.ic_light_haze, R.drawable.bg_fog));
        map.put("MODERATE_HAZE", new Sky("中度雾霾", R.drawable.ic_moderate_haze, R.drawable.bg_fog));
        map.put("HEAVY_HAZE", new Sky("重度雾霾", R.drawable.ic_heavy_haze, R.drawable.bg_fog));
        map.put("FOG", new Sky("雾", R.drawable.ic_fog, R.drawable.bg_fog));
        map.put("DUST", new Sky("浮尘", R.drawable.ic_fog, R.drawable.bg_fog));

        SKY_MAP = Collections.unmodifiableMap(map);
    }

    // 根据天气代码获取 Sky 对象，如果找不到则返回 CLEAR_DAY 作为默认值

    // 私有构造方法，防止外部实例化（工具类）
    private SkyManager() {
    }

    public static Sky getSky(String skycon) {
        Sky sky = SKY_MAP.get(skycon);
        if (sky != null) {
            return sky;
        } else {
            return SKY_MAP.get("CLEAR_DAY");
        }
    }
}
