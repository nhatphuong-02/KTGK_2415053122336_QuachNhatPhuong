package com.example.ktgk_2415053122336_quachnhatphuong

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.ktgk_2415053122336_quachnhatphuong.QuyTacDon_2336.phanLoai_2336
import com.example.ktgk_2415053122336_quachnhatphuong.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding_2336 : ActivityMainBinding
    private  val danhSach_2336 = mutableListOf<DonHang>()
    private lateinit var adapter_2336: DonHangAdapter
    private var soThuTu_2336 = 1
    private  var maDangChon_2336 = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding_2336 = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding_2336.root)

        adapter_2336 = DonHangAdapter(danhSach_2336){
            ma_2336 -> maDangChon_2336 = ma_2336
        }

        binding_2336.rvDon.layoutManager = LinearLayoutManager(this)
        binding_2336.rvDon.adapter = adapter_2336

        binding_2336.btnThem.setOnClickListener {
            themDon_2336()
        }
    }

    private fun  themDon_2336(){
        binding_2336.edtTenKhach.error = null
        binding_2336.edtSoLuong.error = null

        val ten_2336 = binding_2336.edtTenKhach.text.toString().chuanHoaTen_2336()

        val soLuong_2336 = binding_2336.edtSoLuong.text.toString().toIntOrNull()


        if(ten_2336.length !in 2..40) {
            binding_2336.edtTenKhach.error = "Tên khách không được để trống"
            return
        }
        if(soLuong_2336 == null || soLuong_2336 !in 1..9){
            binding_2336.edtSoLuong.error = "Số lượng không hợp lệ"
            return
        }

        val don_2336 = DonHang(
            QuyTacDon_2336.taoMaDon_2336(soLuong_2336),
            ten_2336,
            soLuong_2336,
            ten_2336.vietTatTen_2336(),
            phanLoai_2336((soLuong_2336)
            )
            da

    }
}