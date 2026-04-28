package com.example.myapp2

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MyAdapter(val onclick : (Search)-> Unit) : RecyclerView.Adapter<MyAdapter.MyViewHolder>() {
     var list = mutableListOf<Search>()
    override fun onCreateViewHolder(
        p0: ViewGroup,
        p1: Int
    ): MyViewHolder {
        val view = LayoutInflater.from(p0.context).inflate(R.layout.item, p0, false)
        return MyViewHolder(view)
    }

    fun setData(list1: List<Search>){
       list.addAll(list1)
        notifyDataSetChanged()
    }
    override fun onBindViewHolder(p0: MyViewHolder, p1: Int) {
       val search = list[p1]
       p0.title.text = search.Title
       p0.type.text = search.Type
        p0.itemView.setOnClickListener {
            onclick(search)
        }

    }

    override fun getItemCount(): Int {
        return list.size
    }

    class MyViewHolder(view : View): RecyclerView.ViewHolder(view){
        val title = view.findViewById<TextView>(R.id.tv_title)
        val type = view.findViewById<TextView>(R.id.tv_type)
    }
}