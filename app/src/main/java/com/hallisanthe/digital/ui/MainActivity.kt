package com.hallisanthe.digital.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
import com.hallisanthe.digital.HalliSantheApp
import com.hallisanthe.digital.R
import com.hallisanthe.digital.adapter.ProductAdapter
import com.hallisanthe.digital.model.Product

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: ProductViewModel
    private lateinit var adapter: ProductAdapter
    private lateinit var rvProducts: RecyclerView
    private lateinit var chipGroup: ChipGroup
    private lateinit var emptyStateLayout: LinearLayout
    private lateinit var tvEmptyTitle: TextView
    private lateinit var ivEmptyIcon: ImageView

    private var currentCategory: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        rvProducts = findViewById(R.id.rvProducts)
        chipGroup = findViewById(R.id.chipGroupCategories)
        emptyStateLayout = findViewById(R.id.emptyStateLayout)
        tvEmptyTitle = findViewById(R.id.tvEmptyTitle)
        ivEmptyIcon = findViewById(R.id.ivEmptyIcon)

        val fabAdd = findViewById<ExtendedFloatingActionButton>(R.id.fabAddProduct)
        val ivSearch = findViewById<ImageView>(R.id.ivSearch)

        // Setup RecyclerView
        adapter = ProductAdapter { product ->
            openProductDetail(product)
        }
        rvProducts.layoutManager = GridLayoutManager(this, 2)
        rvProducts.adapter = adapter

        // ViewModel
        val app = application as HalliSantheApp
        viewModel = ViewModelProvider(this, ProductViewModelFactory(app.repository))
            .get(ProductViewModel::class.java)

        // Observe all products
        viewModel.allProducts.observe(this) { products ->
            updateUI(products)
        }

        // Observe categories for chips
        viewModel.allCategories.observe(this) { categories ->
            setupCategoryChips(categories)
        }

        // FAB click
        fabAdd.setOnClickListener {
            startActivity(Intent(this, AddProductActivity::class.java))
        }

        // Search icon click
        ivSearch.setOnClickListener {
            startActivity(Intent(this, SearchActivity::class.java))
        }

        // Add "All" chip first
        addAllChip()
    }

    private fun addAllChip() {
        val allChip = Chip(this).apply {
            text = "All"
            isCheckable = true
            isChecked = true
            setChipBackgroundColorResource(R.color.chip_bg_selector)
            setTextColor(resources.getColorStateList(R.color.chip_text_selector, theme))
            chipStrokeWidth = 0f
        }
        allChip.setOnClickListener {
            currentCategory = null
            viewModel.allProducts.observe(this) { products ->
                updateUI(products)
            }
        }
        chipGroup.addView(allChip, 0)
    }

    private fun setupCategoryChips(categories: List<String>) {
        // Remove all except "All" chip
        while (chipGroup.childCount > 1) {
            chipGroup.removeViewAt(1)
        }

        categories.forEach { category ->
            val chip = Chip(this).apply {
                text = category
                isCheckable = true
                setChipBackgroundColorResource(R.color.chip_bg_selector)
                setTextColor(resources.getColorStateList(R.color.chip_text_selector, theme))
                chipStrokeWidth = 0f
            }
            chip.setOnClickListener {
                currentCategory = category
                viewModel.getProductsByCategory(category).observe(this) { products ->
                    updateUI(products)
                }
            }
            chipGroup.addView(chip)
        }
    }

    private fun updateUI(products: List<Product>) {
        if (products.isEmpty()) {
            rvProducts.visibility = View.GONE
            emptyStateLayout.visibility = View.VISIBLE
        } else {
            rvProducts.visibility = View.VISIBLE
            emptyStateLayout.visibility = View.GONE
            adapter.submitList(products)
        }
    }

    private fun openProductDetail(product: Product) {
        val intent = Intent(this, ProductDetailActivity::class.java).apply {
            putExtra("PRODUCT_ID", product.id)
        }
        startActivity(intent)
    }
}
