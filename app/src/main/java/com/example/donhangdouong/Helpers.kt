package com.example.donhangdouong
import java.util.Locale

const val GIA_MOT_LY =10000
fun String.chuanHoaTen_2230(): String = this.trim()
fun String.vietTatTen_2230(): String = this.trim()
                                            .split(Regex("\\s+"))
                                            .filter { it.isNotEmpty() }
                                            .joinToString(""){ it.first().uppercase() }
object QuyTacDon_2230{
    fun taoMaDon_2230(soThuTu: Int): String ="D$soThuTu"
    fun phanLoai_2230(soLuong: Int): String = when(soLuong){
        in 1..3 ->"Đơn nhỏ"
        in 4..6 ->"Đơn vừa"
        in 7..9 ->"Đơn lớn"
        else -> "không hợp lệ"
    }
}
fun tinhTienGoc(soLuong: Int): Int= soLuong*GIA_MOT_LY
fun dinhDangTien(tien: Int): String = String().format(Locale.US,"%,d", tien).replace(',','.')+ "đ"
