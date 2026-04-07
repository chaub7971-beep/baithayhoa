package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerStudents;
    
    // Khai báo 5 TextView riêng biệt
    private TextView tvName, tvId, tvBirth, tvCity, tvCourse;
    
    private List<Student> studentList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.hocsinh); // Sử dụng file layout của bạn

        // 1. Ánh xạ View
        spinnerStudents = findViewById(R.id.spinnerStudents);
        tvName = findViewById(R.id.tvName);
        tvId = findViewById(R.id.tvId);
        tvBirth = findViewById(R.id.tvBirth);
        tvCity = findViewById(R.id.tvCity);
        tvCourse = findViewById(R.id.tvCourse);

        // 2. Tạo dữ liệu mẫu
        createMockData();

        // 3. Set Adapter
        StudentAdapter adapter = new StudentAdapter(this, studentList);
        spinnerStudents.setAdapter(adapter);

        // 4. Bắt sự kiện chọn Spinner
        spinnerStudents.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                // Lấy sinh viên đang được chọn
                Student selectedStudent = studentList.get(position);
                
                // Hiển thị thông tin lên 5 TextView riêng biệt
                tvName.setText("Họ tên: " + selectedStudent.getName());
                tvId.setText("MSSV: " + selectedStudent.getId());
                tvBirth.setText("Ngày sinh: " + selectedStudent.getBirth());
                tvCity.setText("Thành phố: " + selectedStudent.getCity());
                tvCourse.setText("Khóa học: " + selectedStudent.getCourse());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    private void createMockData() {
        studentList = new ArrayList<>();
        studentList.add(new Student("Nguyễn Văn A", "SV001", "12/03/2004", "Hà Nội", "Công nghệ Thông tin"));
        studentList.add(new Student("Trần Thị B", "SV002", "25/07/2004", "TP. Hồ Chí Minh", "Quản trị Kinh doanh"));
        studentList.add(new Student("Lê Hữu C", "SV003", "05/11/2004", "Đà Nẵng", "Thiết kế Đồ họa"));
        studentList.add(new Student("Phạm Quang D", "SV004", "19/01/2004", "Cần Thơ", "Kỹ thuật Phần mềm"));
    }
}