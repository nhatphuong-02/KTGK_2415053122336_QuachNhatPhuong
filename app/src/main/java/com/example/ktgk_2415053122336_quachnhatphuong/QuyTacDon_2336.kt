package com.example.ktgk_2415053122336_quachnhatphuong

fun String.chuanHoaTen_2336() : String{
    return trim()
}

fun String.vietTatTen_2336() : String {
    if (isBlank()) return ""

    return trim().split(Regex("\\s+")).joinToString(""){it.first().uppercase()}
}

object QuyTacDon_2336{
    fun taoMaDon_2336(soThuTu : Int): String{
        return "D$soThuTu"
    }

    fun phanLoai_2336(soLuong : Int) : String{
        return when(soLuong){
            in 1..3 -> "Đơn nhỏ"
            in 4..6 -> "Đơn vừa"
            in 7..9 -> "Đơn lớn"
            else -> "Không hợp lệ"
        }
    }
}