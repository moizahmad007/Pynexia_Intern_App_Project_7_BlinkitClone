package com.example.blinkitclone
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore
class CartActivity:AppCompatActivity(){
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setContentView(R.layout.activity_cart)
 val cartList=findViewById<RecyclerView>(R.id.cartList);cartList.layoutManager=LinearLayoutManager(this)
 val rows=CartStore.items.entries.map{"${it.key.emoji} ${it.key.name} × ${it.value}   Rs. ${it.key.price*it.value}"}
 cartList.adapter=ArrayAdapter<String>(this,android.R.layout.simple_list_item_1,rows)
 findViewById<TextView>(R.id.totalText).text="Total: Rs. ${CartStore.total()}"
 findViewById<Button>(R.id.placeOrderButton).setOnClickListener{
 val address=findViewById<EditText>(R.id.addressInput).text.toString().trim()
 if(CartStore.items.isEmpty()){Toast.makeText(this,"Your cart is empty",Toast.LENGTH_SHORT).show();return@setOnClickListener}
 if(address.isEmpty()){findViewById<EditText>(R.id.addressInput).error="Enter delivery address";return@setOnClickListener}
 val order=mapOf("items" to CartStore.items.entries.map{mapOf("name" to it.key.name,"price" to it.key.price,"quantity" to it.value)},"total" to CartStore.total(),"address" to address,"status" to "Order placed (demo)","createdAt" to System.currentTimeMillis())
 FirebaseFirestore.getInstance().collection("orders").add(order).addOnSuccessListener{Toast.makeText(this,"Order placed! Demo only.",Toast.LENGTH_LONG).show();CartStore.items.clear();finish()}.addOnFailureListener{Toast.makeText(this,"Firestore unavailable: ${it.localizedMessage}",Toast.LENGTH_LONG).show()}
 }
 }
}
