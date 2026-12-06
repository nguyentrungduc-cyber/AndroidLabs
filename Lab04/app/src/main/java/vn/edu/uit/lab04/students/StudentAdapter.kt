package vn.edu.uit.lab04.students

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import vn.edu.uit.lab04.R

class StudentAdapter(
    private val onItemClick: (Student) -> Unit
) : RecyclerView.Adapter<StudentAdapter.ViewHolder>() {

    private var items: List<Student> = emptyList()

    fun submit(list: List<Student>) {
        items = list
        notifyDataSetChanged()
    }

    // ViewHolder giữ sẵn các view để không phải findViewById lại mỗi lần cuộn
    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tv_name)
        val tvMssv: TextView = view.findViewById(R.id.tv_mssv)
        val tvLop: TextView = view.findViewById(R.id.tv_lop)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_student, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val s = items[position]
        holder.tvName.text = s.name
        holder.tvMssv.text = "MSSV: ${s.mssv}"
        holder.tvLop.text = "Lớp: ${s.lop}"
        holder.itemView.setOnClickListener {
            val pos = holder.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) onItemClick(items[pos])
        }
    }

    override fun getItemCount() = items.size
}
