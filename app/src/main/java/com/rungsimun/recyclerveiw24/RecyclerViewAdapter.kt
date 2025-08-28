package com.rungsimun.recyclerveiw24

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.rungsimun.recyclerveiw24.databinding.RecyclerviewRowBinding

class RecyclerViewAdapter(var productData: List<ProductModel>): RecyclerView.Adapter<RecyclerViewAdapter.ViewHolder>() {

    //  ViewHolder โดยใช้ ViewBinding
    inner class ViewHolder(val binding: RecyclerviewRowBinding): RecyclerView.ViewHolder(binding.root) {
        //  View ต่างๆ จาก binding
        val tvProductName = binding.tvProductName
        val tvProductDetail = binding.tvProductDetail
        val tvProductPrice = binding.tvProductPrice
        val imgProduct = binding.imgProduct
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        //  ViewBinding จากไฟล์
        val binding = RecyclerviewRowBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        // เชื่อมข้อมูลจาก productData กับ View ต่างๆ
        val product = productData[position]
        holder.tvProductName.text = product.name
        holder.tvProductDetail.text = product.detail
        holder.tvProductPrice.text = product.price
        holder.imgProduct.setImageResource(product.imageResId) // แก้ไข: เพิ่มโค้ดนี้เพื่อแสดงรูปภาพ
    }

    override fun getItemCount(): Int {
        return productData.size
    }
}