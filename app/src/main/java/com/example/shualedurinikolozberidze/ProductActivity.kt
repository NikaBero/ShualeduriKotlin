package com.example.shualedurinikolozberidze

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ProductActivity : AppCompatActivity() {

    private val productPrice = 120

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.product)

        val btnAddToCart: Button = findViewById(R.id.btnStartShopping)

        btnAddToCart.setOnClickListener {
            val intent = Intent(this, MyCartActivity::class.java)
            intent.putExtra(EXTRA_PRODUCT_PRICE, productPrice)
            startActivity(intent)
        }
    }
}