package com.example.eatmorepizzakotlin

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CategoryAdapter(private val categoryList: ArrayList<CategoryModel>) :
    RecyclerView.Adapter<CategoryAdapter.ViewHolder>() {

    private var selectedPosition = RecyclerView.NO_POSITION

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.activity_category_adapter, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val model = categoryList[position]
        holder.textView.text = model.name
        holder.imageView.setImageResource(model.image)

        holder.itemView.isSelected = position == selectedPosition

        holder.itemView.setOnClickListener {
            highlightAndMove(holder.adapterPosition)
        }
    }

    override fun getItemCount(): Int = categoryList.size

    fun highlightAndMove(position: Int) {
        if (position < 0 || position >= categoryList.size) return

        val oldSelected = selectedPosition
        if (position == 0) {
            if (oldSelected != 0) {
                selectedPosition = 0
                if (oldSelected != RecyclerView.NO_POSITION) notifyItemChanged(oldSelected)
                notifyItemChanged(0)
            }
            return
        }

        val item = categoryList.removeAt(position)
        categoryList.add(0, item)

        var newOldIndex = RecyclerView.NO_POSITION
        if (oldSelected != RecyclerView.NO_POSITION && oldSelected != position) {
            newOldIndex = if (oldSelected < position) oldSelected + 1 else oldSelected
        }

        selectedPosition = 0
        notifyItemMoved(position, 0)
        if (newOldIndex != RecyclerView.NO_POSITION) notifyItemChanged(newOldIndex)
        notifyItemChanged(0)
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textView: TextView = itemView.findViewById(R.id.categoryName)
        val imageView: ImageView = itemView.findViewById(R.id.categoryImage)
    }
}