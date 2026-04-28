package com.example.myapp2

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapp2.ViewModel.ViewModel
import kotlin.getValue

class DetailActivity : AppCompatActivity() {
    private val viewModel : ViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //val id = intent.ge
    }
    fun setUpObserver(){
        viewModel.detailMovieList.observe(this){it->
            when(it){
                is UiState.Loading -> {
                    //pb.visibility = View.VISIBLE
                    //rv.visibility = View.GONE
                }
                is UiState.Success -> {
                    //pb.visibility = View.GONE
                   // rv.visibility = View.VISIBLE
                   // adapter.setData(it.success)
                }
                is UiState.Error -> {}
            }
        }
    }
}