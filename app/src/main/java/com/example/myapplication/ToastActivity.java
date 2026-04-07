package com.example.myapplication;

import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ToastActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_toast);

        Button btnDefault = findViewById(R.id.btnDefaultToast);
        Button btnPosition = findViewById(R.id.btnPositionToast);
        Button btnCustom = findViewById(R.id.btnCustomToast);

        // 1. Toast mặc định
        btnDefault.setOnClickListener(v -> 
            Toast.makeText(ToastActivity.this, "Xin chào! Đây là Toast cơ bản.", Toast.LENGTH_SHORT).show()
        );

        // 2. Toast đổi vị trí (ở giữa màn hình)
        btnPosition.setOnClickListener(v -> {
            Toast toast = Toast.makeText(ToastActivity.this, "Toast nằm chễm chệ ở giữa màn hình!", Toast.LENGTH_LONG);
            // Căn giữa màn hình
            toast.setGravity(Gravity.CENTER, 0, 0); 
            toast.show();
        });

        // 3. Toast Custom: tự thiết kế layout XML
        btnCustom.setOnClickListener(v -> {
            // Chuyển file XML custom_toast thành View
            LayoutInflater inflater = getLayoutInflater();
            View customView = inflater.inflate(R.layout.custom_toast, null);

            // Cập nhật lại text tùy ý
            TextView txtMessage = customView.findViewById(R.id.txtCustomToast);
            txtMessage.setText("Dữ liệu được xử lý thành công với Toast Custom!");

            // Tạo Toast mới
            Toast customToast = new Toast(ToastActivity.this);
            customToast.setDuration(Toast.LENGTH_LONG);
            customToast.setView(customView); // Đặt Layout mới vào Toast
            customToast.setGravity(Gravity.TOP | Gravity.FILL_HORIZONTAL, 0, 150); // Cho hiển thị ở phía trên
            customToast.show();
        });
    }
}
