package com.example.eatmorepizzakotlin

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.EditText

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerCategory: RecyclerView
    private lateinit var recyclerFood: RecyclerView
    private lateinit var searchBar: EditText

    private lateinit var categoryAdapter: CategoryAdapter
    private lateinit var foodAdapter: FoodAdapter

    private val categoryList = ArrayList<CategoryModel>()
    private val foodList = ArrayList<FoodModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        searchBar = findViewById(R.id.searchBar)
        recyclerCategory = findViewById(R.id.recyclerCategory)
        recyclerFood = findViewById(R.id.recyclerFood)

        recyclerCategory.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        recyclerFood.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        // Категории
        categoryList.add(CategoryModel("Burgers", R.drawable.ic_burger))
        categoryList.add(CategoryModel("Pizza", R.drawable.ic_pizza))
        categoryList.add(CategoryModel("Chicken", R.drawable.ic_chicken))
        categoryList.add(CategoryModel("Drinks", R.drawable.drinks1))

        categoryAdapter = CategoryAdapter(categoryList)
        recyclerCategory.adapter = categoryAdapter

        // Еда
        foodList.add(FoodModel("Chicken", "$7", R.drawable.chiken1))
        foodList.add(FoodModel("Drinks", "$3", R.drawable.drinks3))
        foodList.add(FoodModel("Pizza", "$20", R.drawable.pizza1))
        foodList.add(FoodModel("Burger", "$12", R.drawable.food1))
        foodList.add(FoodModel("French fries", "$5", R.drawable.food2))
        foodList.add(FoodModel("Salad", "$15", R.drawable.food3))

        foodAdapter = FoodAdapter(foodList)
        recyclerFood.adapter = foodAdapter

        // Поиск
        searchBar.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString().trim().lowercase()

                if (query.isNotEmpty()) {
                    foodList.forEachIndexed { i, food ->
                        if (food.name.lowercase().contains(query)) {
                            foodAdapter.highlightAndMove(i)
                            recyclerFood.scrollToPosition(0)
                            return
                        }
                    }

                    categoryList.forEachIndexed { i, category ->
                        if (category.name.lowercase().contains(query)) {
                            val cat = categoryList.removeAt(i)
                            categoryList.add(0, cat)
                            categoryAdapter.notifyDataSetChanged()
                            recyclerCategory.scrollToPosition(0)
                            return
                        }
                    }
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }
}