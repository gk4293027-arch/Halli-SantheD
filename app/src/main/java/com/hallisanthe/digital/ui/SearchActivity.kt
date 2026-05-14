package com.hallisanthe.digital.ui

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.LiveData
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.hallisanthe.digital.HalliSantheApp
import com.hallisanthe.digital.R
import com.hallisanthe.digital.adapter.ProductAdapter
import com.hallisanthe.digital.model.Product

class SearchActivity : AppCompatActivity() {

    private lateinit var viewModel: ProductViewModel
    private lateinit var adapter: ProductAdapter
    private lateinit var rvSearchResults: RecyclerView
    private lateinit var etSearch: EditText
    private lateinit var emptySearchLayout: LinearLayout
    private lateinit var tvEmptySearch: TextView

    private var currentLiveData: LiveData<List<Product>>? = null
    private val observer = Observer<List<Product>> { products ->
        if (products.isEmpty() && etSearch.text.isNotEmpty()) {
            rvSearchResults.visibility = View.GONE
            emptySearchLayout.visibility = View.VISIBLE
            tvEmptySearch.text = "No products found for \"${etSearch.text}\""
        } else {
            rvSearchResults.visibility = View.VISIBLE
            emptySearchLayout.visibility = View.GONE
            adapter.submitList(products)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Search Products"
        toolbar.setNavigationOnClickListener { finish() }

        rvSearchResults = findViewById(R.id.rvSearchResults)
        etSearch = findViewById(R.id.etSearch)
        emptySearchLayout = findViewById(R.id.emptySearchLayout)
        tvEmptySearch = findViewById(R.id.tvEmptySearch)
        val ivClear = findViewById<ImageView>(R.id.ivClearSearch)

        adapter = ProductAdapter { product ->
            val intent = Intent(this, ProductDetailActivity::class.java).apply {
                putExtra("PRODUCT_ID", product.id)
            }
            startActivity(intent)
        }
        rvSearchResults.layoutManager = GridLayoutManager(this, 2)
        rvSearchResults.adapter = adapter

        val app = application as HalliSantheApp
        viewModel = ViewModelProvider(this, ProductViewModelFactory(app.repository))
            .get(ProductViewModel::class.java)

        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val query = s.toString().trim()
                if (query.isNotEmpty()) {
                    ivClear.visibility = View.VISIBLE
                    performSearch(query)
                } else {
                    ivClear.visibility = View.GONE
                    adapter.submitList(emptyList())
                    emptySearchLayout.visibility = View.GONE
                    rvSearchResults.visibility = View.GONE
                }
            }
        })

        ivClear.setOnClickListener {
            etSearch.text.clear()
        }

        // Auto-focus search field
        etSearch.requestFocus()
    }

    private fun performSearch(query: String) {
        // Remove observer from previous LiveData
        currentLiveData?.removeObserver(observer)

        // Observe new search results
        currentLiveData = viewModel.searchProducts(query)
        currentLiveData?.observe(this, observer)
    }
}
