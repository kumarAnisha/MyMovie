package com.example.myapp2

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapp2.ViewModel.ViewModel
import dagger.hilt.android.AndroidEntryPoint
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var rv : RecyclerView
    private lateinit var pb : ProgressBar
    private lateinit var adapter: MyAdapter
    private val viewModel : ViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initView()
        setAdapter()
        setUpObserver()
        viewModel.getAllMoview()
    }
    fun initView(){
        rv = findViewById(R.id.rv)
        pb = findViewById(R.id.pb)
    }
    fun setAdapter(){
        rv.layoutManager = LinearLayoutManager(this)
         adapter = MyAdapter(){it->{
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("id", it.imdbID)
            startActivity(intent)
        }}
        rv.adapter = adapter
    }
    fun setUpObserver(){
        viewModel.movieState.observe(this){it->
            when(it){
                is UiState.Loading -> {
                    pb.visibility = View.VISIBLE
                    rv.visibility = View.GONE
                }
                is UiState.Success -> {
                    pb.visibility = View.GONE
                    rv.visibility = View.VISIBLE
                    adapter.setData(it.success)
                }
                is UiState.Error -> {}
            }
        }
    }
}