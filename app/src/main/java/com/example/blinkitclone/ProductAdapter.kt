package com.example.blinkitclone
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
class ProductAdapter(private var data:List<Product>,private val onAdd:(Product)->Unit):RecyclerView.Adapter<ProductAdapter.H>() {
    class H(v:View):RecyclerView.ViewHolder(v){val emoji=v.findViewById<TextView>(R.id.productEmoji);val name=v.findViewById<TextView>(R.id.productName);val desc=v.findViewById<TextView>(R.id.productDesc);val price=v.findViewById<TextView>(R.id.productPrice);val add=v.findViewById<Button>(R.id.addButton)}
    override fun onCreateViewHolder(p:ViewGroup,v:Int)=H(LayoutInflater.from(p.context).inflate(R.layout.item_product,p,false))
    override fun getItemCount()=data.size
    override fun onBindViewHolder(h:H,i:Int){val x=data[i];h.emoji.text=x.emoji;h.name.text=x.name;h.desc.text=x.description;h.price.text="Rs. ${x.price}";h.add.setOnClickListener{onAdd(x)}}
    fun update(list:List<Product>){data=list;notifyDataSetChanged()}
}
