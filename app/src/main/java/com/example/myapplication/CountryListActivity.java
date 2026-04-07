package com.example.myapplication;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

/**
 * CountryListActivity - Màn hình chính quản lý danh sách Quốc Gia
 * Chức năng: THÊM, SỬA, XÓA quốc gia trong ListView
 */
public class CountryListActivity extends AppCompatActivity {

    // --- Views ---
    private ListView listViewCountries;
    private FloatingActionButton fabAdd;
    private TextView tvCountryCount;

    // --- Data ---
    private List<Country> countryList;
    private CountryAdapter adapter;

    // --- Danh sách tên icon để hiển thị trong Spinner ---
    private final String[] flagLabels = {
            "🇻🇳 Việt Nam",
            "🇺🇸 Hoa Kỳ",
            "🇯🇵 Nhật Bản",
            "🇨🇳 Trung Quốc",
            "🇰🇷 Hàn Quốc",
            "🇫🇷 Pháp",
            "🇩🇪 Đức",
            "🇬🇧 Anh"
    };

    // --- Resource ID tương ứng với từng icon (dùng icon hệ thống vì chưa có ảnh cờ) ---
    private final int[] flagResIds = {
            android.R.drawable.ic_menu_compass,   // Việt Nam
            android.R.drawable.ic_menu_agenda,    // Hoa Kỳ
            android.R.drawable.ic_menu_gallery,   // Nhật Bản
            android.R.drawable.ic_menu_mapmode,   // Trung Quốc
            android.R.drawable.ic_menu_search,    // Hàn Quốc
            android.R.drawable.ic_menu_myplaces,  // Pháp
            android.R.drawable.ic_menu_directions, // Đức
            android.R.drawable.ic_menu_info_details // Anh
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.listview);

        // 1. Ánh xạ View
        listViewCountries = findViewById(R.id.listViewCountries);
        fabAdd            = findViewById(R.id.fabAdd);
        tvCountryCount    = findViewById(R.id.tvCountryCount);

        // 2. Khởi tạo dữ liệu mẫu
        initSampleData();

        // 3. Gắn Adapter vào ListView
        adapter = new CountryAdapter(this, countryList);
        listViewCountries.setAdapter(adapter);
        updateCountLabel();

        // 4. Gắn callback SỬA / XÓA từ Adapter
        adapter.setOnItemActionListener(new CountryAdapter.OnItemActionListener() {
            @Override
            public void onEdit(int position) {
                showEditDialog(position);  // Mở dialog Sửa
            }

            @Override
            public void onDelete(int position) {
                showDeleteConfirmDialog(position);  // Hỏi xác nhận Xóa
            }
        });

        // 5. Nút FAB → Mở dialog Thêm mới
        fabAdd.setOnClickListener(v -> showAddDialog());

        // 6. Nhấn vào item → xem chi tiết (Toast)
        listViewCountries.setOnItemClickListener((parent, view, position, id) -> {
            Country c = countryList.get(position);
            Toast.makeText(this, "Quốc gia: " + c.getName(), Toast.LENGTH_SHORT).show();
        });
    }

    // =====================================================================
    // DỮ LIỆU MẪU
    // =====================================================================
    private void initSampleData() {
        countryList = new ArrayList<>();
        countryList.add(new Country("Việt Nam",    98_000_000, android.R.drawable.ic_menu_compass));
        countryList.add(new Country("Hoa Kỳ",     331_000_000, android.R.drawable.ic_menu_agenda));
        countryList.add(new Country("Nhật Bản",   125_000_000, android.R.drawable.ic_menu_gallery));
        countryList.add(new Country("Trung Quốc", 1_400_000_000, android.R.drawable.ic_menu_mapmode));
        countryList.add(new Country("Hàn Quốc",   51_000_000, android.R.drawable.ic_menu_search));
        countryList.add(new Country("Pháp",        67_000_000, android.R.drawable.ic_menu_myplaces));
    }

    // =====================================================================
    // DIALOG THÊM MỚI
    // =====================================================================
    private void showAddDialog() {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_country, null);

        EditText etName       = dialogView.findViewById(R.id.etCountryName);
        EditText etPop        = dialogView.findViewById(R.id.etPopulation);
        Spinner  spinnerFlag  = dialogView.findViewById(R.id.spinnerFlag);
        ImageView imgPreview  = dialogView.findViewById(R.id.imgPreview);

        // Gắn spinner chọn icon
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, flagLabels);
        spinnerFlag.setAdapter(spinnerAdapter);

        // Cập nhật preview khi chọn icon
        spinnerFlag.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int pos, long id) {
                imgPreview.setImageResource(flagResIds[pos]);
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });
        imgPreview.setImageResource(flagResIds[0]); // mặc định

        new AlertDialog.Builder(this)
                .setTitle("➕ Thêm Quốc Gia Mới")
                .setView(dialogView)
                .setPositiveButton("THÊM", (dialog, which) -> {
                    String name   = etName.getText().toString().trim();
                    String popStr = etPop.getText().toString().trim();

                    // Kiểm tra dữ liệu nhập
                    if (name.isEmpty() || popStr.isEmpty()) {
                        Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    int pop      = Integer.parseInt(popStr);
                    int flagRes  = flagResIds[spinnerFlag.getSelectedItemPosition()];

                    // THÊM vào danh sách
                    countryList.add(new Country(name, pop, flagRes));
                    adapter.notifyDataSetChanged();
                    updateCountLabel();
                    Toast.makeText(this, "✅ Đã thêm: " + name, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("HỦY", null)
                .show();
    }

    // =====================================================================
    // DIALOG SỬA
    // =====================================================================
    private void showEditDialog(int position) {
        Country country = countryList.get(position);

        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_country, null);
        EditText etName       = dialogView.findViewById(R.id.etCountryName);
        EditText etPop        = dialogView.findViewById(R.id.etPopulation);
        Spinner  spinnerFlag  = dialogView.findViewById(R.id.spinnerFlag);
        ImageView imgPreview  = dialogView.findViewById(R.id.imgPreview);

        // Điền sẵn dữ liệu hiện tại vào form
        etName.setText(country.getName());
        etPop.setText(String.valueOf(country.getPopulation()));

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, flagLabels);
        spinnerFlag.setAdapter(spinnerAdapter);

        // Tìm và chọn sẵn icon đang dùng
        int currentFlagIndex = findFlagIndex(country.getFlagResId());
        spinnerFlag.setSelection(currentFlagIndex);
        imgPreview.setImageResource(country.getFlagResId());

        spinnerFlag.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int pos, long id) {
                imgPreview.setImageResource(flagResIds[pos]);
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        new AlertDialog.Builder(this)
                .setTitle("✏️ Sửa Quốc Gia")
                .setView(dialogView)
                .setPositiveButton("LƯU", (dialog, which) -> {
                    String name   = etName.getText().toString().trim();
                    String popStr = etPop.getText().toString().trim();

                    if (name.isEmpty() || popStr.isEmpty()) {
                        Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    // CẬP NHẬT dữ liệu
                    country.setName(name);
                    country.setPopulation(Integer.parseInt(popStr));
                    country.setFlagResId(flagResIds[spinnerFlag.getSelectedItemPosition()]);

                    adapter.notifyDataSetChanged();
                    Toast.makeText(this, "✅ Đã cập nhật: " + name, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("HỦY", null)
                .show();
    }

    // =====================================================================
    // DIALOG XÁC NHẬN XÓA
    // =====================================================================
    private void showDeleteConfirmDialog(int position) {
        Country country = countryList.get(position);

        new AlertDialog.Builder(this)
                .setTitle("🗑️ Xóa Quốc Gia")
                .setMessage("Bạn có chắc muốn xóa \"" + country.getName() + "\" không?")
                .setPositiveButton("XÓA", (dialog, which) -> {
                    String name = country.getName();
                    countryList.remove(position);   // XÓA khỏi danh sách
                    adapter.notifyDataSetChanged();
                    updateCountLabel();
                    Toast.makeText(this, "🗑️ Đã xóa: " + name, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("HỦY", null)
                .show();
    }

    // =====================================================================
    // TIỆN ÍCH
    // =====================================================================

    /** Cập nhật label số lượng quốc gia trên header */
    private void updateCountLabel() {
        tvCountryCount.setText(countryList.size() + " quốc gia");
    }

    /** Tìm index của flagResId trong mảng flagResIds */
    private int findFlagIndex(int flagResId) {
        for (int i = 0; i < flagResIds.length; i++) {
            if (flagResIds[i] == flagResId) return i;
        }
        return 0; // Mặc định chọn cái đầu tiên
    }
}
