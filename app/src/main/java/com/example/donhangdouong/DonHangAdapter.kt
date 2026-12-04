package com.example.donhangdouong

import android.renderscript.Type
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.ViewParent
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import org.w3c.dom.Text

class DonHangAdapter(
    private val danhsach: List<DonHang>,
    private val onItemClick:(String) -> Unit
): RecyclerView.Adapter<DonHangAdapter.DonViewHolder>(){
    class DonViewHolder(view: View): RecyclerView.ViewHolder(view){
        val txtMa: TextView = view.findViewById(R.id.txtMa)
        val txtTen: TextView = view.findViewById(R.id.txtTen)
        val txtSoLy: TextView = view.findViewById(R.id.txtSoLy)
        val txtTienGoc: TextView = view.findViewById(R.id.txtTiengoc)
        val txtVietTat: TextView = view.findViewById(R.id.txtVietTat)
        val txtNhom: TextView = view.findViewById(R.id.txtNhom)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DonViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_don,parent,false)
        return DonViewHolder(view)
    }

    override fun onBindViewHolder(holder: DonViewHolder, position: Int) {
        val don = danhsach[position]
        holder.txtMa.text = "Ma:${ don.madon_2230}"
        holder.txtTen.text = "Khách${don.tenKhach_2230}"
        holder.txtSoLy.text ="Số Ly: ${don.soLuong_2230}"
        holder.txtTienGoc.text ="Tiền gốc: ${dinhDangTien(tinhTienGoc(don.soLuong_2230))}"
        holder.txtVietTat.text = "Viết tắt: ${don.tenVietTat_2230}"
        val ma = don.madon_2230
        holder.itemView.setOnClickListener { onItemClick(ma) }
    }

    override fun getItemCount(): Int = danhsach.size
}