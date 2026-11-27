package com.example.blinkitclone
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
class LoginActivity:AppCompatActivity(){
 private val auth by lazy{FirebaseAuth.getInstance()}
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setContentView(R.layout.activity_login)
 val email=findViewById<EditText>(R.id.emailInput);val pass=findViewById<EditText>(R.id.passwordInput)
 findViewById<Button>(R.id.loginButton).setOnClickListener{auth.signInWithEmailAndPassword(email.text.toString(),pass.text.toString()).addOnSuccessListener{Toast.makeText(this,"Login successful",Toast.LENGTH_SHORT).show();finish()}.addOnFailureListener{Toast.makeText(this,it.localizedMessage,Toast.LENGTH_LONG).show()}}
 findViewById<Button>(R.id.registerButton).setOnClickListener{auth.createUserWithEmailAndPassword(email.text.toString(),pass.text.toString()).addOnSuccessListener{Toast.makeText(this,"Account created",Toast.LENGTH_SHORT).show();finish()}.addOnFailureListener{Toast.makeText(this,it.localizedMessage,Toast.LENGTH_LONG).show()}}
 findViewById<Button>(R.id.skipButton).setOnClickListener{finish()}
 }
}
