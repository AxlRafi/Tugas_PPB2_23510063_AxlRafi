package com.example.crud_api_axlrafi

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.crud_api_axlrafi.databinding.ActivityUpdateAddBinding
import com.example.crud_api_axlrafi.model.DataItem
import com.example.crud_api_axlrafi.presenter.CrudView
import com.example.crud_api_axlrafi.presenter.Presenter2

@Suppress("SENSELESS_COMPARISON")
class UpdateAddActivity : AppCompatActivity(), CrudView {
    private lateinit var presenter: Presenter2
    private lateinit var binding: ActivityUpdateAddBinding

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUpdateAddBinding.inflate(layoutInflater)
        setContentView(binding.root)

        presenter = Presenter2(this)

        // Cek apakah ini Mode Edit (bawa data) atau Mode Tambah (kosong)
        val itemDataItem = intent.getSerializableExtra("dataItem") as? DataItem

        if (itemDataItem == null) {
            // Mode Tambah
            binding.btnAction.text = "Tambah"
            binding.btnAction.setOnClickListener {
                presenter.addData(
                    binding.etName.text.toString(),
                    binding.etPhone.text.toString(),
                    binding.etAlamat.text.toString()
                )
            }
        } else {
            // Mode Edit (Update)
            binding.btnAction.text = "Update"
            binding.etName.setText(itemDataItem.staffName)
            binding.etPhone.setText(itemDataItem.staffHp)
            binding.etAlamat.setText(itemDataItem.staffAlamat)

            binding.btnAction.setOnClickListener {
                presenter.updateData(
                    itemDataItem.staffId ?: "",
                    binding.etName.text.toString(),
                    binding.etPhone.text.toString(),
                    binding.etAlamat.text.toString()
                )
            }
        }
    }

    override fun successAdd(msg: String) {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    override fun errorAdd(msg: String) {}

    override fun onSuccessUpdate(msg: String) {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    override fun onErrorUpdate(msg: String) {}

    override fun onSuccessGet(data: List<DataItem>?) {}
    override fun onFailedGet(msg: String) {}
    override fun onSuccessDelete(msg: String) {}
    override fun onErrorDelete(msg: String) {}
}