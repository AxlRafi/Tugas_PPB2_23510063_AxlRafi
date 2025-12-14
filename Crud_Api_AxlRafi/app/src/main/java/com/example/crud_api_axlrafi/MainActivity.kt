package com.example.crud_api_axlrafi

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.crud_api_axlrafi.adapter.DataAdapter
import com.example.crud_api_axlrafi.databinding.ActivityMainBinding
import com.example.crud_api_axlrafi.model.DataItem
import com.example.crud_api_axlrafi.presenter.CrudView
import com.example.crud_api_axlrafi.presenter.Presenter

class MainActivity : AppCompatActivity(), CrudView {
    private lateinit var presenter: Presenter
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        presenter = Presenter(this)
        presenter.getData() // Ambil data dari server

        binding.btnTambah.setOnClickListener {
            startActivity(Intent(applicationContext, UpdateAddActivity::class.java))
            finish()
        }
    }

    override fun onSuccessGet(data: List<DataItem>?) {
        // Tampilkan data ke RecyclerView
        binding.rvCategory.adapter = DataAdapter(data, object : DataAdapter.onClickItem {
            override fun clicked(item: DataItem?) {
                // Klik item untuk Edit
                val intent = Intent(applicationContext, UpdateAddActivity::class.java)
                intent.putExtra("dataItem", item)
                startActivity(intent)
            }

            override fun delete(item: DataItem?) {
                // Klik tombol Hapus
                presenter.hapusData(item?.staffId)
                startActivity(Intent(applicationContext, MainActivity::class.java))
                finish()
            }
        })
    }

    override fun onFailedGet(msg: String) {
        Toast.makeText(this, "Gagal ambil data: $msg", Toast.LENGTH_SHORT).show()
    }

    override fun onSuccessDelete(msg: String) {
        presenter.getData() // Refresh data setelah hapus
    }

    override fun onErrorDelete(msg: String) {
        Toast.makeText(this, "Delete Tidak Berhasil", Toast.LENGTH_SHORT).show()
    }

    override fun successAdd(msg: String) {}
    override fun errorAdd(msg: String) {}
    override fun onSuccessUpdate(msg: String) {}
    override fun onErrorUpdate(msg: String) {}
}