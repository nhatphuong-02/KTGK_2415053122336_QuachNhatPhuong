package com.example.ktgk_2415053122336_quachnhatphuong

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.viewbinding.ViewBinding
import com.example.ktgk_2415053122336_quachnhatphuong.databinding.ItemDonHangBinding

class DonHangAdapter (
    private val danhSach_2336: List<DonHang>,
    private val khiChon_2336: (String) -> Unit
): RecyclerView.Adapter<DonHangAdapter.DonViewHolder>(){
    class DonViewHolder(val binding_2336: ItemDonHangBinding): RecyclerView.ViewHolder(binding_2336.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DonViewHolder {
        val binding_2336 = ItemDonHangBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return DonViewHolder(binding_2336)
    }

    override fun getItemCount(): Int{
        return danhSach_2336.size
    }

    override fun onBindViewHolder(holder: DonViewHolder, position: Int){
        val don_2336 = danhSach_2336[position]
        val tienGoc_2336 = don_2336.soLuong_2336 * 10000

        holder.binding_2336.txtThongTin.text = "${don_2336.maDon_2336} ${don_2336.tenKhach_2336}  ${don_2336.soLuong_2336} ly  ${tienGoc_2336}đ"
        holder.binding_2336.txtPhanLoai.text = "${don_2336.tenVietTat_2336} - ${don_2336.nhomDon_2336}"
        holder.binding_2336.root.setOnClickListener {
            khiChon_2336(don_2336.maDon_2336)
        }
    }
}