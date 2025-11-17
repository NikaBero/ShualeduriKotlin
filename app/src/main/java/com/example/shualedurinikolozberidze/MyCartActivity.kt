package com.example.shualedurinikolozberidze

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MyCartActivity : AppCompatActivity() {

    private var productPrice: Int = 0
    private var currentQuantity: Int = 1
    private var totalPrice: Int = 0

    private lateinit var quantityTextView: TextView
    private lateinit var totalAmountTextView: TextView
    private lateinit var productPriceTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.my_cart)

        quantityTextView = findViewById(R.id.quantity)
        totalAmountTextView = findViewById(R.id.totalAmount)
        productPriceTextView = findViewById(R.id.productPrice)

        val addButton: ImageButton = findViewById(R.id.addButton)
        val removeButton: ImageButton = findViewById(R.id.removeButton)
        val backButton: ImageButton = findViewById(R.id.backButton)
        val placeOrderButton: Button = findViewById(R.id.placeOrderButton)

        productPrice = intent.getIntExtra(EXTRA_PRODUCT_PRICE, 0)

        totalPrice = productPrice

        updateCartUI()

        backButton.setOnClickListener {
            finish()
        }

        placeOrderButton.setOnClickListener {
            val intent = Intent(this, SuccessfullyPopActivity::class.java)
            startActivity(intent)
        }

        addButton.setOnClickListener {
            currentQuantity++
            recalculateTotal()
        }

        removeButton.setOnClickListener {
            if (currentQuantity > 1) {
                currentQuantity--
                recalculateTotal()
            } else {
                Toast.makeText(this, "Quantity cannot be less than 1.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun recalculateTotal() {
        totalPrice = productPrice * currentQuantity
        updateCartUI()
    }

    private fun updateCartUI() {
        productPriceTextView.text = "${productPrice}$"
        quantityTextView.text = currentQuantity.toString()
        totalAmountTextView.text = "${totalPrice} $"
    }
}