package com.hallisanthe.digital.ui

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.hallisanthe.digital.HalliSantheApp
import com.hallisanthe.digital.R
import com.hallisanthe.digital.model.Product
import kotlinx.coroutines.launch
import java.io.File
import java.text.NumberFormat
import java.util.Locale

class ProductDetailActivity : AppCompatActivity() {

    private lateinit var viewModel: ProductViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_detail)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        val app = application as HalliSantheApp
        viewModel = ViewModelProvider(this, ProductViewModelFactory(app.repository))
            .get(ProductViewModel::class.java)

        val productId = intent.getLongExtra("PRODUCT_ID", -1)
        if (productId == -1L) {
            Toast.makeText(this, "Product not found", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        loadProduct(productId)
    }

    private fun loadProduct(productId: Long) {
        lifecycleScope.launch {
            val product = viewModel.getProductById(productId)
            if (product == null) {
                Toast.makeText(this@ProductDetailActivity, "Product not found", Toast.LENGTH_SHORT).show()
                finish()
                return@launch
            }

            bindProduct(product)
        }
    }

    private fun bindProduct(product: Product) {
        val ivImage = findViewById<ImageView>(R.id.ivDetailImage)
        val tvName = findViewById<TextView>(R.id.tvDetailName)
        val tvPrice = findViewById<TextView>(R.id.tvDetailPrice)
        val tvCategory = findViewById<TextView>(R.id.tvDetailCategory)
        val tvDescription = findViewById<TextView>(R.id.tvDetailDescription)
        val tvArtisan = findViewById<TextView>(R.id.tvDetailArtisan)
        val btnCheckStock = findViewById<MaterialButton>(R.id.btnCheckStock)

        supportActionBar?.title = product.name

        tvName.text = product.name

        val format = NumberFormat.getCurrencyInstance(Locale("en", "IN"))
        tvPrice.text = format.format(product.price)

        tvCategory.text = product.category
        tvDescription.text = product.description.ifEmpty { "No description provided." }
        tvArtisan.text = "By ${product.artisanName}"

        val imageFile = File(product.imagePath)
        if (imageFile.exists()) {
            Glide.with(this)
                .load(imageFile)
                .centerCrop()
                .placeholder(R.drawable.ic_placeholder)
                .into(ivImage)
        }

        btnCheckStock.setOnClickListener {
            showCheckStockDialog(product)
        }
    }

    private fun showCheckStockDialog(product: Product) {
        MaterialAlertDialogBuilder(this)
            .setTitle("Check Stock")
            .setMessage("Your stock inquiry for \"${product.name}\" has been sent to ${product.artisanName}.\n\nThey will get back to you shortly!")
            .setIcon(R.drawable.ic_check_stock)
            .setPositiveButton("OK") { dialog, _ ->
                dialog.dismiss()
            }
            .show()

        Toast.makeText(this, "Stock inquiry sent!", Toast.LENGTH_SHORT).show()
    }
}
