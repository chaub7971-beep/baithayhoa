package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CheckRadioActivity extends AppCompatActivity {

    private CheckBox checkBoxInt, checkBoxDouble, checkBoxString, checkBoxAll;
    private Button btnResult, btnHint;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_check_radio);

        // Ánh xạ view
        checkBoxInt = findViewById(R.id.checkBoxInt);
        checkBoxDouble = findViewById(R.id.checkBoxDouble);
        checkBoxString = findViewById(R.id.checkBoxString);
        checkBoxAll = findViewById(R.id.checkBoxAll);
        btnResult = findViewById(R.id.btnResult);
        btnHint = findViewById(R.id.btnHint);
        tvResult = findViewById(R.id.tvResult);

        // Xử lý nút KẾT QUẢ
        btnResult.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Đáp án đúng: chỉ String được chọn
                boolean isStringChecked = checkBoxString.isChecked();
                boolean isIntChecked = checkBoxInt.isChecked();
                boolean isDoubleChecked = checkBoxDouble.isChecked();
                boolean isAllChecked = checkBoxAll.isChecked();

                if (isStringChecked && !isIntChecked && !isDoubleChecked && !isAllChecked) {
                    tvResult.setText("Đúng rồi!");
                    tvResult.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
                } else {
                    tvResult.setText("Sai rồi!");
                    tvResult.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
                }
                tvResult.setVisibility(View.VISIBLE);
            }
        });

        // Xử lý nút GỢI Ý
        btnHint.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Hiển thị gợi ý (Toast)
                android.widget.Toast.makeText(CheckRadioActivity.this, "Tên thành phố là chuỗi, hãy chọn String!", android.widget.Toast.LENGTH_LONG).show();
            }
        });

        // Xử lý insets (giữ nguyên nếu cần)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}