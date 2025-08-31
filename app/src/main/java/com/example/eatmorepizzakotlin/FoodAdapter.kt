package com.example.eatmorepizzakotlin

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class FoodAdapter(private val foodList: ArrayList<FoodModel>) :
    RecyclerView.Adapter<FoodAdapter.ViewHolder>() {

    private var selectedPosition = RecyclerView.NO_POSITION

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.activity_food_adapter, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val model = foodList[position]
        holder.foodName.text = model.name
        holder.foodPrice.text = model.price
        holder.foodImage.setImageResource(model.image)

        holder.itemView.isSelected = position == selectedPosition

        holder.itemView.setOnClickListener {
            highlightAndMove(holder.adapterPosition)
        }
    }

    override fun getItemCount(): Int = foodList.size

    fun highlightAndMove(position: Int) {
        if (position < 0 || position >= foodList.size) return

        val oldSelected = selectedPosition
        if (position == 0) {
            if (oldSelected != 0) {
                selectedPosition = 0
                if (oldSelected != RecyclerView.NO_POSITION) notifyItemChanged(oldSelected)
                notifyItemChanged(0)
            }
            return
        }

        val item = foodList.removeAt(position)
        foodList.add(0, item)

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
        val foodName: TextView = itemView.findViewById(R.id.foodName)
        val foodPrice: TextView = itemView.findViewById(R.id.foodPrice)
        val foodImage: ImageView = itemView.findViewById(R.id.foodImage)
    }
}