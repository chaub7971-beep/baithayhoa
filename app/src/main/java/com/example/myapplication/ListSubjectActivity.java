package com.example.myapplication;

import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class ListSubjectActivity extends AppCompatActivity {

    private ListView listViewCountries;
    private List<Country> countryList;
    private CountryAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.listview);

        // 1. Ánh xạ View
        listViewCountries = findViewById(R.id.listViewCountries);

        // 2. Khai báo danh sách và nhập dữ liệu
        countryList = new ArrayList<>();
        // Tạm thời dùng icon mặc định của Android (ic_launcher) vì chưa có hình thật
        countryList.add(new Country("Việt Nam", 99000000, R.mipmap.ic_launcher));
        countryList.add(new Country("Nhật Bản", 125000000, R.mipmap.ic_launcher));
        countryList.add(new Country("Hàn Quốc", 51000000, R.mipmap.ic_launcher));
        countryList.add(new Country("Hoa Kỳ", 331000000, R.mipmap.ic_launcher));
        countryList.add(new Country("Trung Quốc", 1400000000, R.mipmap.ic_launcher));

        // 3. Khởi tạo Custom Adapter
        adapter = new CountryAdapter(this, countryList);

        // 4. Gán adapter đã tạo vào ListView
        listViewCountries.setAdapter(adapter);
    }
}
