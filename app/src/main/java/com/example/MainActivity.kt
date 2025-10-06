package com.example.lab_week_06

import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lab_week_06.adapter.CatAdapter
import com.example.lab_week_06.imageloader.GlideImageLoader
import com.example.lab_week_06.model.CatBreed
import com.example_lab_week_06.model.CatModel
import com.example_lab_week_06.model.Gender

class MainActivity : AppCompatActivity() {

    private val recyclerView: RecyclerView by lazy { findViewById(R.id.recycler_view) }
    private val catAdapter by lazy {
        CatAdapter(layoutInflater, GlideImageLoader(this), object : CatAdapter.OnClickListener {
            override fun onItemClick(cat: com.example_lab_week_06.model.CatModel) = showSelectionDialog(cat)
        })
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView.adapter = catAdapter
        recyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        // Attach swipe to delete
        val itemTouchHelper = ItemTouchHelper(catAdapter.swipeToDeleteCallback)
        itemTouchHelper.attachToRecyclerView(recyclerView)

        catAdapter.setData(
            listOf(
                com.example_lab_week_06.model.CatModel(Gender.Male, CatBreed.BalineseJavanese, "Fred", "Silent and deadly", "https://cdn2.thecatapi.com/images/7dj.jpg"),
                com.example_lab_week_06.model.CatModel(Gender.Female, CatBreed.ExoticShorthair, "Wilma", "Cuddly assassin", "https://cdn2.thecatapi.com/images/egv.jpg"),
                com.example_lab_week_06.model.CatModel(Gender.Unknown, CatBreed.AmericanCurl, "Curious George", "Award winning investigator", "https://cdn2.thecatapi.com/images/bar.jpg"),
                com.example_lab_week_06.model.CatModel(Gender.Male, CatBreed.AmericanCurl, "Tom", "Loves chasing laser pointers", "https://cdn2.thecatapi.com/images/MTY3ODIyMQ.jpg"),
                com.example_lab_week_06.model.CatModel(Gender.Female, CatBreed.BalineseJavanese, "Luna", "Sleeps a lot", "https://cdn2.thecatapi.com/images/6qi.jpg"),
                com.example_lab_week_06.model.CatModel(Gender.Male, CatBreed.ExoticShorthair, "Simba", "King of the living room", "https://cdn2.thecatapi.com/images/MTY3ODIyMQ.jpg"),
                com.example_lab_week_06.model.CatModel(Gender.Unknown, CatBreed.ExoticShorthair, "Nala", "Curious and brave", "https://cdn2.thecatapi.com/images/7dj.jpg"),
                com.example_lab_week_06.model.CatModel(Gender.Female, CatBreed.AmericanCurl, "Bella", "Hungry 24/7", "https://cdn2.thecatapi.com/images/egv.jpg"),
                com.example_lab_week_06.model.CatModel(Gender.Male, CatBreed.BalineseJavanese, "Oliver", "Steals socks", "https://cdn2.thecatapi.com/images/bar.jpg"),
                com.example_lab_week_06.model.CatModel(Gender.Female, CatBreed.ExoticShorthair, "Molly", "Expert napper", "https://cdn2.thecatapi.com/images/6qi.jpg")
            )
        )
    }

    private fun showSelectionDialog(cat: com.example_lab_week_06.model.CatModel) {
        AlertDialog.Builder(this)
            .setTitle(getString(R.string.cat_selected_title))
            .setMessage(getString(R.string.cat_selected_message, cat.name))
            .setPositiveButton(getString(R.string.ok)) { _, _ -> }
            .show()
    }
}
