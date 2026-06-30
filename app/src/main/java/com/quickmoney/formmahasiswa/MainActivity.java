package com.quickmoney.formmahasiswa;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etNim, etNama, etSearch;
    private Button btnTambah, btnUpdate, btnHapus, btnSort, btnKembali;
    private LinearLayout llStudentList;
    private TextView tvFormTitle;
    
    private int studentIdCounter = 1;
    private View selectedStudentView = null; // Melacak item mana yang diklik untuk diedit

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Initialize Views
        etNim = findViewById(R.id.et_nim);
        etNama = findViewById(R.id.et_nama);
        etSearch = findViewById(R.id.et_search);
        btnTambah = findViewById(R.id.btn_tambah);
        btnUpdate = findViewById(R.id.btn_update);
        btnHapus = findViewById(R.id.btn_hapus);
        btnSort = findViewById(R.id.btn_sort);
        btnKembali = findViewById(R.id.btn_kembali);
        llStudentList = findViewById(R.id.ll_student_list);
        tvFormTitle = findViewById(R.id.tv_form_title);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Contoh data awal
        addStudentToList("Andi Wijaya", "012345");
        addStudentToList("Budi Saja", "112233");
        addStudentToList("Cindy", "1234564");

        // Tombol TAMBAH
        btnTambah.setOnClickListener(v -> {
            String nim = etNim.getText().toString();
            String nama = etNama.getText().toString();
            if (!nim.isEmpty() && !nama.isEmpty()) {
                addStudentToList(nama, nim);
                resetForm();
                Toast.makeText(this, "Berhasil menambah data", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Isi dulu NIM dan Nama!", Toast.LENGTH_SHORT).show();
            }
        });

        // Tombol UPDATE
        btnUpdate.setOnClickListener(v -> {
            if (selectedStudentView != null) {
                String nimBaru = etNim.getText().toString();
                String namaBaru = etNama.getText().toString();

                if (!nimBaru.isEmpty() && !namaBaru.isEmpty()) {
                    // Update data di tampilan kartu yang dipilih
                    TextView tvNama = selectedStudentView.findViewById(R.id.tv_item_nama);
                    TextView tvNim = selectedStudentView.findViewById(R.id.tv_item_nim);
                    
                    // Ambil ID lama dari text NIM (untuk mempertahankan ID)
                    String oldText = tvNim.getText().toString();
                    String idPart = oldText.substring(oldText.indexOf("ID:"));

                    tvNama.setText(namaBaru);
                    tvNim.setText("NIM: " + nimBaru + "   " + idPart);

                    resetForm();
                    Toast.makeText(this, "Data berhasil diperbarui", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Data tidak boleh kosong!", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Pilih data di daftar bawah dulu untuk di-update!", Toast.LENGTH_SHORT).show();
            }
        });

        // Tombol HAPUS
        btnHapus.setOnClickListener(v -> {
            if (selectedStudentView != null) {
                llStudentList.removeView(selectedStudentView);
                resetForm();
                Toast.makeText(this, "Data berhasil dihapus", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Pilih data yang ingin dihapus!", Toast.LENGTH_SHORT).show();
            }
        });

        btnSort.setOnClickListener(v -> Toast.makeText(this, "Fitur Sort sedang dikembangkan", Toast.LENGTH_SHORT).show());
        btnKembali.setOnClickListener(v -> finish());
    }

    private void addStudentToList(String nama, String nim) {
        View studentView = getLayoutInflater().inflate(R.layout.item_student, null);

        TextView tvNama = studentView.findViewById(R.id.tv_item_nama);
        TextView tvNim = studentView.findViewById(R.id.tv_item_nim);

        tvNama.setText(nama);
        tvNim.setText("NIM: " + nim + "   ID: " + studentIdCounter++);

        // Saat item diklik, datanya naik ke form input
        studentView.setOnClickListener(v -> {
            selectedStudentView = studentView;
            etNama.setText(tvNama.getText().toString());
            
            // Ambil NIM murni dari string "NIM: 12345   ID: 1"
            String fullText = tvNim.getText().toString();
            String nimOnly = fullText.substring(5, fullText.indexOf("   ID:"));
            etNim.setText(nimOnly);

            // Ubah judul form agar user tahu sedang mode edit
            String idPart = fullText.substring(fullText.indexOf("ID:"));
            tvFormTitle.setText("Edit Mahasiswa (" + idPart + ")");
            
            Toast.makeText(this, "Data dipilih, silakan ubah lalu tekan UPDATE", Toast.LENGTH_SHORT).show();
        });

        llStudentList.addView(studentView);
    }

    private void resetForm() {
        etNim.setText("");
        etNama.setText("");
        tvFormTitle.setText("Form Input Mahasiswa (Tambah Baru)");
        selectedStudentView = null;
    }
}
