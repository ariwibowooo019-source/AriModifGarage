package com.example.arimodifgarage;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etNama, etEmail;
    private Spinner spnKendaraan, spnJam;
    private RadioGroup rgLayanan, rgTampilan;
    private CheckBox cbCuci, cbCekRem;
    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Inisialisasi View
        etNama = findViewById(R.id.etNama);
        etEmail = findViewById(R.id.etEmail);
        spnKendaraan = findViewById(R.id.spnKendaraan);
        spnJam = findViewById(R.id.spnJam);
        rgLayanan = findViewById(R.id.rgLayanan);
        rgTampilan = findViewById(R.id.rgTampilan);
        cbCuci = findViewById(R.id.cbCuci);
        cbCekRem = findViewById(R.id.cbCekRem);
        btnSubmit = findViewById(R.id.btnSubmit);

        // 2. Set Up Spinner Kendaraan
        String[] listKendaraan = {"Mobil", "Motor", "Lainnya"};
        ArrayAdapter<String> adapterKendaraan = new ArrayAdapter<>(this, R.layout.spinner_item, listKendaraan);
        adapterKendaraan.setDropDownViewResource(R.layout.spinner_dropdown_item);
        spnKendaraan.setAdapter(adapterKendaraan);

        // 3. Set Up Spinner Jam
        ArrayAdapter<CharSequence> adapterJam = ArrayAdapter.createFromResource(this,
                R.array.jam_layanan, R.layout.spinner_item);
        adapterJam.setDropDownViewResource(R.layout.spinner_dropdown_item);
        spnJam.setAdapter(adapterJam);

        // 4. Button Click Listener
        btnSubmit.setOnClickListener(v -> prosesBooking());
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Reset Form saat kembali ke halaman ini
        if (etNama != null) etNama.setText("");
        if (etEmail != null) etEmail.setText("");
        if (rgLayanan != null) rgLayanan.clearCheck();
        if (rgTampilan != null) rgTampilan.clearCheck();
        if (cbCuci != null) cbCuci.setChecked(false);
        if (cbCekRem != null) cbCekRem.setChecked(false);
        if (spnKendaraan != null) spnKendaraan.setSelection(0);
        if (spnJam != null) spnJam.setSelection(0);
    }

    private void prosesBooking() {
        String nama = etNama.getText().toString().trim();
        String email = etEmail.getText().toString().trim();

        // 1. Validasi Nama
        if (nama.isEmpty()) {
            etNama.setError("Nama Lengkap harus diisi!");
            etNama.requestFocus();
            return;
        }

        // 2. Validasi Email
        if (email.isEmpty()) {
            etEmail.setError("Alamat Email harus diisi!");
            etEmail.requestFocus();
            return;
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Format email tidak valid!");
            etEmail.requestFocus();
            return;
        }

        // 3. Validasi Layanan Utama
        int idLayanan = rgLayanan.getCheckedRadioButtonId();
        if (idLayanan == -1) {
            Toast.makeText(this, "Silakan pilih Layanan Utama!", Toast.LENGTH_SHORT).show();
            return;
        }
        RadioButton rbLayanan = findViewById(idLayanan);
        String layanan = (rbLayanan != null) ? rbLayanan.getText().toString() : "-";

        // 4. Validasi Opsi Tampilan
        int idTampilan = rgTampilan.getCheckedRadioButtonId();
        if (idTampilan == -1) {
            Toast.makeText(this, "Silakan pilih Opsi Tampilan (Body)!", Toast.LENGTH_SHORT).show();
            return;
        }
        RadioButton rbTampilan = findViewById(idTampilan);
        String tampilan = (rbTampilan != null) ? rbTampilan.getText().toString() : "-";

        String kendaraan = (spnKendaraan.getSelectedItem() != null) ? spnKendaraan.getSelectedItem().toString() : "-";
        String jam = (spnJam.getSelectedItem() != null) ? spnJam.getSelectedItem().toString() : "-";

        StringBuilder tambahan = new StringBuilder();
        if (cbCuci.isChecked()) tambahan.append("- Cuci Salju\n");
        if (cbCekRem.isChecked()) tambahan.append("- Cek Sistem Rem\n");
        if (tambahan.length() == 0) tambahan.append("- Tidak ada");

        showCustomToast("Booking Berhasil Terkirim!");

        btnSubmit.postDelayed(() -> {
            Intent intent = new Intent(MainActivity.this, ResultActivity.class);
            intent.putExtra("NAMA", nama);
            intent.putExtra("EMAIL", email);
            intent.putExtra("KENDARAAN", kendaraan);
            intent.putExtra("JAM", jam);
            intent.putExtra("LAYANAN", layanan);
            intent.putExtra("TAMPILAN", tampilan);
            intent.putExtra("TAMBAHAN", tambahan.toString());
            startActivity(intent);
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        }, 1000);
    }

    private void showCustomToast(String message) {
        LayoutInflater inflater = getLayoutInflater();
        View layout = inflater.inflate(R.layout.custom_toast, null);

        TextView text = layout.findViewById(R.id.toast_text);
        if (text != null) {
            text.setText(message);
        }

        Toast toast = new Toast(getApplicationContext());
        toast.setDuration(Toast.LENGTH_LONG);
        toast.setView(layout);
        toast.show();
    }
}
