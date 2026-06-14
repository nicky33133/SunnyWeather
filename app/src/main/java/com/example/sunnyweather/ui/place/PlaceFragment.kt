package com.example.sunnyweather.ui.place

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.core.widget.addTextChangedListener //导入
//import androidx.core.R
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.sunnyweather.MainActivity
import com.example.sunnyweather.R //R的正确导入 ，重要
import com.example.sunnyweather.WeatherActivity

//加载碎片
class PlaceFragment : Fragment() {

    val viewModel by lazy { ViewModelProvider(this).get(PlaceViewModel::class.java) }

    private lateinit var adapter: PlaceAdapter

    override fun onCreateView( //加载碎片布局
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_place, container, false)
    }

    //Activity加载时运行
    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)

        //对存储的状态进行判断和读取
        if (activity is MainActivity && viewModel.isPlaceSaved()){
            val place=viewModel.getSavedPlace()
            val intent= Intent(context, WeatherActivity::class.java).apply {
                putExtra("location_lng",place.location.lng)
                putExtra("location_lat",place.location.lat)
                putExtra("place_name",place.name)
            }
            startActivity(intent)
            activity?.finish()
            return
        }


        // 获取 RecyclerView，searchPlaceEdit 实例
        //碎片的布局文件里有下面这些
        val recyclerView = requireView().findViewById<RecyclerView>(R.id.recyclerView)
        val searchPlaceEdit = requireView().findViewById<EditText>(R.id.searchPlaceEdit)
        val bgImageView=requireView().findViewById<ImageView>(R.id.bgImageView)

        val layoutManager = LinearLayoutManager(activity)
        recyclerView.layoutManager = layoutManager
        adapter = PlaceAdapter(this, viewModel.placeList)
        recyclerView.adapter = adapter

        //监听变化
        searchPlaceEdit.addTextChangedListener {
            editable ->
            val content = editable.toString()
            if (content.isNotEmpty()){
                viewModel.searchPlaces(content)
            }else{
                recyclerView.visibility=View.GONE
//                    bgImageView？
                bgImageView.visibility = View.VISIBLE//图片的
                viewModel.placeList.clear()
                adapter.notifyDataSetChanged()

            }
        }

        //搜索结果的 UI 响应：成功时展示列表并更新数据，失败时提示错误
        viewModel.placeLiveData.observe(this, Observer{
            result ->
            val places = result.getOrNull()
            if (places != null){
                recyclerView.visibility = View.VISIBLE
                bgImageView.visibility = View.GONE
                viewModel.placeList.clear()
                viewModel.placeList.addAll(places)
                adapter.notifyDataSetChanged()
            }else{
                Toast.makeText(activity,"未查到任何地点", Toast.LENGTH_SHORT).show()
                result.exceptionOrNull()?.printStackTrace()
            }
        })
    }
}