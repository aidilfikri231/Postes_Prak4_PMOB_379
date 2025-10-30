package com.example.post4_pmob_379

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.prak4.postes_379.R

class MainActivity : AppCompatActivity() {

    private lateinit var etNama: EditText
    private lateinit var etNIK: EditText
    private lateinit var etKabupaten: EditText
    private lateinit var etKecamatan: EditText
    private lateinit var etDesa: EditText
    private lateinit var etRT: EditText
    private lateinit var etRW: EditText
    private lateinit var rbLaki: RadioButton
    private lateinit var rbPerempuan: RadioButton
    private lateinit var spStatus: Spinner
    private lateinit var tvOutput: TextView
    private lateinit var btnSimpan: Button
    private lateinit var btnReset: Button
    private lateinit var btnResetForm: Button

    private val daftarWarga = mutableListOf<DataWarga>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNama = findViewById(R.id.etNama)
        etNIK = findViewById(R.id.etNIK)
        etKabupaten = findViewById(R.id.etKabupaten)
        etKecamatan = findViewById(R.id.etKecamatan)
        etDesa = findViewById(R.id.etDesa)
        etRT = findViewById(R.id.etRT)
        etRW = findViewById(R.id.etRW)
        rbLaki = findViewById(R.id.rbLaki)
        rbPerempuan = findViewById(R.id.rbPerempuan)
        spStatus = findViewById(R.id.spStatus)
        tvOutput = findViewById(R.id.tvOutput)
        btnSimpan = findViewById(R.id.btnSimpan)
        btnReset = findViewById(R.id.btnReset)
        btnResetForm = findViewById(R.id.btnResetForm)


        btnSimpan.setOnClickListener {
            val nama = etNama.text.toString()
            val nik = etNIK.text.toString()
            val kabupaten = etKabupaten.text.toString()
            val kecamatan = etKecamatan.text.toString()
            val desa = etDesa.text.toString()
            val rt = etRT.text.toString()
            val rw = etRW.text.toString()
            val jenisKelamin = if (rbLaki.isChecked) "Laki-Laki" else "Perempuan"
            val status = spStatus.selectedItem.toString()

            if (nama.isEmpty() || nik.isEmpty() || kabupaten.isEmpty() ||
                kecamatan.isEmpty() || desa.isEmpty() || rt.isEmpty() || rw.isEmpty()
            ) {
                Toast.makeText(this, "Mohon isi semua data!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val dataBaru = DataWarga(nama, nik, kabupaten, kecamatan, desa, rt, rw, jenisKelamin, status)
            daftarWarga.add(dataBaru)

            tampilkanSemuaData()
            Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show()
        }

        btnReset.setOnClickListener {
            daftarWarga.clear()

            tvOutput.text = "Daftar Warga Negara:\nBelum ada data warga yang tersimpan."

            Toast.makeText(this, "Semua data warga telah dihapus.", Toast.LENGTH_SHORT).show()
        }

        btnResetForm.setOnClickListener {
            etNama.text.clear()
            etNIK.text.clear()
            etKabupaten.text.clear()
            etKecamatan.text.clear()
            etDesa.text.clear()
            etRT.text.clear()
            etRW.text.clear()
            rbLaki.isChecked = false
            rbPerempuan.isChecked = false
            spStatus.setSelection(0)
        }


    }

    private fun tampilkanSemuaData() {
        val sb = StringBuilder()
        sb.append("Daftar Warga Negara:\n")
        for ((index, warga) in daftarWarga.withIndex()) {
            sb.append("\n${index + 1}. Nama: ${warga.nama}\n")
            sb.append("   NIK: ${warga.nik}\n")
            sb.append("   Kabupaten: ${warga.kabupaten}\n")
            sb.append("   Kecamatan: ${warga.kecamatan}\n")
            sb.append("   Desa: ${warga.desa}\n")
            sb.append("   RT/RW: ${warga.rt}/${warga.rw}\n")
            sb.append("   Jenis Kelamin: ${warga.jenisKelamin}\n")
            sb.append("   Status: ${warga.status}\n")
        }
        tvOutput.text = sb.toString()
    }
}
