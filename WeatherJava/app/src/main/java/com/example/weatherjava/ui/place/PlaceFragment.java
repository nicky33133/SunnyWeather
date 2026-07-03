package com.example.weatherjava.ui.place;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.weatherjava.MainActivity;
import com.example.weatherjava.R;
import com.example.weatherjava.WeatherActivity;
import com.example.weatherjava.logic.model.Place;
import com.example.weatherjava.logic.model.Result;

import java.util.List;

public class PlaceFragment extends Fragment {
    private PlaceViewModel viewModel;
    private PlaceAdapter adapter;
    private RecyclerView recyclerView;
    private EditText searchPlaceEdit;
    private ImageView bgImageView;
    private Handler handler;
    private Runnable searchRunnable;
    private static final long SEARCH_DELAY_MS = 300;



    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_place, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(PlaceViewModel.class);
        recyclerView = view.findViewById(R.id.recyclerView);
        searchPlaceEdit = view.findViewById(R.id.searchPlaceEdit);
        bgImageView = view.findViewById(R.id.bgImageView);
        handler = new Handler(Looper.getMainLooper());

        LinearLayoutManager layoutManager = new LinearLayoutManager(getActivity());
        recyclerView.setLayoutManager(layoutManager);

        adapter = new PlaceAdapter(this, viewModel.getPlaceList());

        recyclerView.setAdapter(adapter);
        searchPlaceEdit.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable) {
                String content = editable.toString();
                if (!content.isEmpty()) {
                    if (searchRunnable != null) {
                        handler.removeCallbacks(searchRunnable);
                    }
                    searchRunnable = () -> viewModel.searchPlaces(content);
                    handler.postDelayed(searchRunnable, SEARCH_DELAY_MS);
                } else {
                    if (searchRunnable != null) {
                        handler.removeCallbacks(searchRunnable);
                    }
                    recyclerView.setVisibility(View.GONE);
                    bgImageView.setVisibility(View.VISIBLE);
                    viewModel.getPlaceList().clear();
                    adapter.notifyDataSetChanged();
                }
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }
        });

        viewModel.getPlaceLiveData().observe(getViewLifecycleOwner(), new Observer<Result<List<Place>>>() {
            @Override
            public void onChanged(Result<List<Place>> result) {
                List<Place> places = result.getOrNull();
                if (places != null) {
                    recyclerView.setVisibility(View.VISIBLE);
                    bgImageView.setVisibility(View.GONE);
                    viewModel.getPlaceList().clear();
                    viewModel.getPlaceList().addAll(places);
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(getActivity(), "can not query any location", Toast.LENGTH_LONG).show();
                    Throwable exception = result.exceptionOrNull();
                    if (exception != null) {
                        exception.printStackTrace();
                    }
                }
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (searchRunnable != null) {
            handler.removeCallbacks(searchRunnable);
        }
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);

        // 获取 ViewModel
        viewModel = new ViewModelProvider(this).get(PlaceViewModel.class);


        // ---------- 新增逻辑：检查是否已保存地点 ----------
        if (getActivity() instanceof MainActivity && viewModel.isPlaceSaved()) {
            Place place = viewModel.getSavedPlace();
            if (place != null) {
                // 构建 Intent
                Intent intent = new Intent(getContext(), WeatherActivity.class);
                intent.putExtra("location_lng", place.getLocation().getLng());
                intent.putExtra("location_lat", place.getLocation().getLat());
                intent.putExtra("place_name", place.getName());
                // 启动 Activity
                startActivity(intent);
                // 关闭当前 Activity
                if (getActivity() != null) {
                    getActivity().finish();
                }
            }
            // 无论 place 是否为空，都已处理，直接返回
            return;
        }
    }
    // 提供公共 getter 方法
    public PlaceViewModel getViewModel() {
        return viewModel;
    }


}