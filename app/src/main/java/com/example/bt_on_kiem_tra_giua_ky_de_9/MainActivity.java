package com.example.bt_on_kiem_tra_giua_ky_de_9;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etName, etPhone, etEmail, etExperience;
    private RadioGroup rgPrograms;
    private DatePicker datePicker;
    private Button btnConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etEmail = findViewById(R.id.etEmail);
        etExperience = findViewById(R.id.etExperience);
        rgPrograms = findViewById(R.id.rgPrograms);
        datePicker = findViewById(R.id.datePicker);
        btnConfirm = findViewById(R.id.btnConfirm);

        btnConfirm.setOnClickListener(v -> validateForm());
    }

    private void validateForm() {
        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String experience = etExperience.getText().toString().trim();

        // 1. Họ tên
        if (name.isEmpty() || name.length() < 6) {
            etName.setError("Họ tên phải ít nhất 6 ký tự");
            return;
        }

        // 2. Số điện thoại
        if (!phone.matches("\\d{10}")) {
            etPhone.setError("SĐT phải đúng 10 chữ số");
            return;
        }

        // 3. Email
        if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Email không hợp lệ");
            return;
        }

        // 4. Chọn chương trình
        int selectedProgramId = rgPrograms.getCheckedRadioButtonId();
        if (selectedProgramId == -1) {
            Toast.makeText(this, "Hãy chọn 1 chương trình tình nguyện", Toast.LENGTH_SHORT).show();
            return;
        }
        RadioButton rbSelected = findViewById(selectedProgramId);
        String program = rbSelected.getText().toString();

        // 5. Ngày đăng ký từ DatePicker
        int day = datePicker.getDayOfMonth();
        int month = datePicker.getMonth() + 1; // tháng bắt đầu từ 0
        int year = datePicker.getYear();
        String date = day + "/" + month + "/" + year;

        // 6. Kinh nghiệm
        if (experience.isEmpty()) {
            experience = "Không có";
        }

        // Hiển thị thông tin bằng AlertDialog
        String info = "Thông tin đăng ký khóa học\n\n" +
                "Tên học viên: " + name + "\n" +
                "Số điện thoại: " + phone + "\n" +
                "Email: " + email + "\n" +
                "Khóa học: " + program + "\n" +
                "Thời gian tham gia: " + date + "\n" +
                "Yêu cầu đặc biệt: " + experience;

        new AlertDialog.Builder(this)
                .setTitle("Kết quả đăng ký")
                .setMessage(info)
                .setPositiveButton("OK", null)
                .show();
    }
}
