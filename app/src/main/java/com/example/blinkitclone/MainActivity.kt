package com.example.blinkitclone
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore
class MainActivity:AppCompatActivity(){
 private val db by lazy{FirebaseFirestore.getInstance()}
 private val all= listOf(
 Product("1","Bananas","6 pieces","Fruits",120,"🍌"),Product("2","Apples","1 kg","Fruits",250,"🍎"),
 Product("3","Milk","1 litre","Dairy",180,"🥛"),Product("4","Bread","1 loaf","Bakery",140,"🍞"),
 Product("5","Eggs","12 pieces","Dairy",360,"🥚"),Product("6","Potatoes","1 kg","Vegetables",100,"🥔"),
 Product("7","Tomatoes","1 kg","Vegetables",120,"🍅"),Product("8","Orange juice","1 litre","Beverages",240,"🧃"),
 Product("9","Chips","1 pack","Snacks",100,"🍟"),Product("10","Rice","1 kg","Staples",320,"🍚"))
 private lateinit var adapter:ProductAdapter
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setContentView(R.layout.activity_main)
 val list=findViewById<RecyclerView>(R.id.productList);list.layoutManager=GridLayoutManager(this,2)
 adapter=ProductAdapter(all){p->CartStore.add(p);Toast.makeText(this,"${p.name} added",Toast.LENGTH_SHORT).show();syncCart(p)}
 list.adapter=adapter
 val cats=listOf("All","Fruits","Vegetables","Dairy","Bakery","Beverages","Snacks","Staples")
 val box=findViewById<LinearLayout>(R.id.categoryContainer)
 cats.forEach{cat->val b=Button(this);b.text=cat;b.setOnClickListener{adapter.update(if(cat=="All")all else all.filter{it.category==cat})};box.addView(b)}
 findViewById<EditText>(R.id.searchInput).addTextChangedListener(object:android.text.TextWatcher{
 override fun beforeTextChanged(s:CharSequence?,start:Int,count:Int,after:Int){}
 override fun onTextChanged(s:CharSequence?,start:Int,before:Int,count:Int){adapter.update(all.filter{it.name.contains(s.toString(),true)||it.category.contains(s.toString(),true)})}
 override fun afterTextChanged(s:android.text.Editable?){}
 })
 findViewById<Button>(R.id.cartButton).setOnClickListener{startActivity(Intent(this,CartActivity::class.java))}
 seedProducts()
 }
 private fun seedProducts(){all.forEach{p->db.collection("products").document(p.id).set(mapOf("name" to p.name,"description" to p.description,"category" to p.category,"price" to p.price,"emoji" to p.emoji))}}
 private fun syncCart(p:Product){/* demo cart is local; extend Firestore sync when authenticated */}
}
