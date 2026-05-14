package com.hallisanthe.digital.ui

import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.MaterialAutoCompleteTextView
import com.google.android.material.textfield.TextInputEditText
import com.hallisanthe.digital.HalliSantheApp
import com.hallisanthe.digital.R
import com.hallisanthe.digital.model.Product
import com.hallisanthe.digital.util.ImageUtils
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AddProductActivity : AppCompatActivity() {

    private lateinit var viewModel: ProductViewModel
    private var selectedImageUri: Uri? = null
    private var compressedImagePath: String? = null

    private lateinit var ivProductImage: ImageView
    private lateinit var etProductName: TextInputEditText
    private lateinit var etProductPrice: TextInputEditText
    private lateinit var etProductDescription: TextInputEditText
    private lateinit var etArtisanName: TextInputEditText
    private lateinit var spinnerCategory: MaterialAutoCompleteTextView
    private lateinit var btnSave: MaterialButton
    private lateinit var btnPickImage: MaterialButton

    private val categories = arrayOf(
        "Pottery", "Textiles", "Handicrafts", "Jewelry",
        "Woodwork", "Paintings", "Food Items", "Spices",
        "Baskets & Weaving", "Toys", "Metalwork", "Other"
    )

    private val pickImageLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            selectedImageUri = it
            Glide.with(this)
                .load(it)
                .centerCrop()
                .into(ivProductImage)
            ivProductImage.setPadding(0, 0, 0, 0)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_product)

        // Toolbar
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Add Product"
        toolbar.setNavigationOnClickListener { finish() }

        // Init views
        ivProductImage = findViewById(R.id.ivProductImage)
        etProductName = findViewById(R.id.etProductName)
        etProductPrice = findViewById(R.id.etProductPrice)
        etProductDescription = findViewById(R.id.etProductDescription)
        etArtisanName = findViewById(R.id.etArtisanName)
        spinnerCategory = findViewById(R.id.spinnerCategory)
        btnSave = findViewById(R.id.btnSaveProduct)
        btnPickImage = findViewById(R.id.btnPickImage)

        // Category dropdown
        val categoryAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, categories)
        spinnerCategory.setAdapter(categoryAdapter)

        // ViewModel
        val app = application as HalliSantheApp
        viewModel = ViewModelProvider(this, ProductViewModelFactory(app.repository))
            .get(ProductViewModel::class.java)

        // Image picker
        btnPickImage.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        ivProductImage.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        // Save
        btnSave.setOnClickListener {
            saveProduct()
        }
    }

    private fun saveProduct() {
        val name = etProductName.text.toString().trim()
        val priceStr = etProductPrice.text.toString().trim()
        val category = spinnerCategory.text.toString().trim()
        val description = etProductDescription.text.toString().trim()
        val artisanName = etArtisanName.text.toString().trim().ifEmpty { "Local Artisan" }

        // Validate
        if (name.isEmpty()) {
            etProductName.error = "Please enter product name"
            return
        }
        if (priceStr.isEmpty()) {
            etProductPrice.error = "Please enter price"
            return
        }
        if (category.isEmpty()) {
            spinnerCategory.error = "Please select category"
            return
        }
        if (selectedImageUri == null) {
            Toast.makeText(this, "Please select a product image", Toast.LENGTH_SHORT).show()
            return
        }

        val price = priceStr.toDoubleOrNull()
        if (price == null || price <= 0) {
            etProductPrice.error = "Please enter a valid price"
            return
        }

        btnSave.isEnabled = false
        btnSave.text = "Saving..."

        lifecycleScope.launch {
            // Compress image in background
            compressedImagePath = withContext(Dispatchers.IO) {
                ImageUtils.compressAndSaveImage(this@AddProductActivity, selectedImageUri!!)
            }

            if (compressedImagePath == null) {
                Toast.makeText(this@AddProductActivity, "Failed to process image", Toast.LENGTH_SHORT).show()
                btnSave.isEnabled = true
                btnSave.text = "Save Product"
                return@launch
            }

            val product = Product(
                name = name,
                price = price,
                category = category,
                imagePath = compressedImagePath!!,
                description = description,
                artisanName = artisanName
            )

            viewModel.insertProduct(product)

            Toast.makeText(this@AddProductActivity, "Product added successfully!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
