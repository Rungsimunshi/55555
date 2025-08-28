package com.rungsimun.recyclerveiw24

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.rungsimun.recyclerveiw24.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var recyclerViewAdapter: RecyclerViewAdapter
    private lateinit var productList: List<ProductModel>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        loadProduct()
        setupRecyclerView()
    }

    private fun loadProduct() {
        // แก้ไขชื่อรูปภาพให้ถูกต้อง
        productList = listOf(
            ProductModel("iPhone 16 Pro Max", "ชิป A18 Bionic, กล้อง Telephoto 5 เท่า, ปุ่ม Action, Wi-Fi 7", "฿ 41,900", R.drawable.phone11),
            ProductModel("Samsung Galaxy S24 Ultra", "ระบบ Galaxy AI, S Pen ในตัว, กล้อง 200MP, กรอบไทเทเนียม", "฿ 46,900", R.drawable.phone12),
            ProductModel("Google Pixel 8 Pro", "ชิป Tensor G3, กล้อง Pro-Level, ฟีเจอร์ AI ที่ปรับแต่งได้", "฿ 39,900", R.drawable.phone3),
            ProductModel("iPhone SE (4th Gen)", "ดีไซน์คล้าย iPhone 14, ชิป A16 Bionic, USB-C, กล้อง 48MP", "฿ 18,900", R.drawable.phone4),
            ProductModel("Oppo Find X7", "หน้าจอ LTPO AMOLED, ชิป Dimensity 9200, กล้อง Hasselblad", "฿ 28,900", R.drawable.phone5),
            ProductModel("Xiaomi 14 Ultra", "กล้อง Leica Summilux, ชิป Snapdragon 8 Gen 3, แบตเตอรี่ 5300mAh", "฿ 35,900", R.drawable.phone6),
            ProductModel("OnePlus 12", "ชิป Snapdragon 8 Gen 3, หน้าจอ Fluid AMOLED, ชาร์จเร็ว 100W", "฿ 27,900", R.drawable.phone7),
            ProductModel("Vivo X100 Pro", "ชิป Dimensity 9300, เลนส์ Zeiss APO Telephoto, ชาร์จเร็ว 120W", "฿ 33,900", R.drawable.phone8),
            ProductModel("Nothing Phone (2a)", "ดีไซน์โปร่งใส, Glyph Interface, ชิป Dimensity 7200 Pro", "฿ 12,900", R.drawable.phone9),
            ProductModel("iPhone 16", "ชิป A17 Bionic, กล้องหลังคู่แนวตั้ง, ปุ่ม Capture", "฿ 39,900", R.drawable.phone10)
        )
    }

    private fun setupRecyclerView() {
        binding.recyclerview.layoutManager = LinearLayoutManager(this)
        recyclerViewAdapter = RecyclerViewAdapter(productList)
        binding.recyclerview.adapter = recyclerViewAdapter
    }
}