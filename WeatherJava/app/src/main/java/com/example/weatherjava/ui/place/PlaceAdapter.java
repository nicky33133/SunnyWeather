package com.example.weatherjava.ui.place;

import android.app.Activity;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.example.weatherjava.R;
import com.example.weatherjava.WeatherActivity;
import com.example.weatherjava.logic.model.Place;

import java.util.List;

public class PlaceAdapter extends RecyclerView.Adapter<PlaceAdapter.ViewHolder>{

    private final List<Place>placeList;
    private final PlaceFragment fragment;

    public PlaceAdapter(PlaceFragment fragment,List<Place>placeList){

        this.placeList=placeList;
        this.fragment=fragment;
    }

    public class ViewHolder extends RecyclerView.ViewHolder{
        public final TextView placeName;
        public final TextView placeAddress;

        public ViewHolder(@NonNull View itemView){
            super(itemView);
            placeName=itemView.findViewById(R.id.placeName);
            placeAddress=itemView.findViewById(R.id.placeAddress);

        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent,int viewType){
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.place_item,parent,false);

        final ViewHolder holder = new ViewHolder(view);
        // 3. 设置点击事件
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 3.1 获取点击位置（需判空）
                int position = holder.getAdapterPosition();
                if (position == RecyclerView.NO_POSITION) {
                    return; // 位置无效，不处理
                }
                // 3.2 获取对应 Place 对象
                Place place = placeList.get(position);
                // 3. 获取 Fragment 的 Activity
                Fragment fragment = PlaceAdapter.this.fragment;
                Activity activity = fragment.getActivity();

                // 4. 判断 Activity 类型
                if (activity instanceof WeatherActivity) {
                    // 4.1 如果是 WeatherActivity，直接更新数据并刷新
                    WeatherActivity weatherActivity = (WeatherActivity) activity;

                    // 关闭抽屉（假设 WeatherActivity 有 drawerLayout 成员）
                    weatherActivity.getDrawerLayout().closeDrawers();

                    // 更新 ViewModel 中的数据（使用 setter）
                    weatherActivity.getViewModel().setLocationLng(place.getLocation().getLng());
                    weatherActivity.getViewModel().setLocationLat(place.getLocation().getLat());
                    weatherActivity.getViewModel().setPlaceName(place.getName());

                    // 刷新天气
                    weatherActivity.refreshWeather();
                } else {
                    // 3.3 构建 Intent
                    Intent intent = new Intent(parent.getContext(), WeatherActivity.class);
                    intent.putExtra("location_lng", place.getLocation().getLng());
                    intent.putExtra("location_lat", place.getLocation().getLat());
                    intent.putExtra("place_name", place.getName());

                    // 3.4 启动 Activity
                    fragment.startActivity(intent);

                    // 3.5 关闭当前 Activity（如果存在）
                    if (fragment.getActivity() != null) {
                        fragment.getActivity().finish();
                    }
                }

//                fragment.viewModel.savePlace(place);

                // 5. 保存地点（通过 Fragment 的 ViewModel）
                // 假设 Fragment 有 getViewModel() 方法返回 PlaceViewModel
                PlaceViewModel viewModel = ((PlaceFragment) fragment).getViewModel();
                if (viewModel != null) {
                    viewModel.savePlace(place);
                }
            }
        });
        return holder;
    }


    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder,int position){
        Place place=placeList.get(position);
        holder.placeName.setText(place.getName());
        holder.placeAddress.setText(place.getAddress());

    }

    @Override
    public int getItemCount(){
        return placeList.size();
    }

}
