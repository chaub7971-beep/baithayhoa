# baithayhoa

## 📱 Android ListView CRUD - Danh Sách Quốc Gia

Ứng dụng Android minh họa cách sử dụng **ListView** với **Custom Adapter** để hiển thị danh sách quốc gia gồm hình ảnh + chữ, đồng thời thực hiện đầy đủ các chức năng **THÊM, SỬA, XÓA**.

---

## ✨ Tính năng

| Chức năng | Mô tả |
|-----------|-------|
| 📋 **ListView** | Hiển thị danh sách quốc gia với hình biểu tượng + tên + dân số |
| ➕ **Thêm** | Nhấn nút FAB (góc dưới phải) → điền form → nhấn THÊM |
| ✏️ **Sửa** | Nhấn nút ✏️ trên mỗi item → form hiện sẵn dữ liệu → nhấn LƯU |
| 🗑️ **Xóa** | Nhấn nút 🗑️ trên mỗi item → xác nhận → xóa khỏi danh sách |

---

## 🏗️ Cấu trúc code

```
app/src/main/
├── java/com/example/myapplication/
│   ├── Country.java              # Model: tên, dân số, icon
│   ├── CountryAdapter.java       # Custom BaseAdapter (ViewHolder pattern)
│   └── CountryListActivity.java  # Activity chính xử lý CRUD
│
└── res/
    ├── layout/
    │   ├── listview.xml          # Layout màn hình chính
    │   ├── item_country.xml      # Layout từng dòng trong ListView
    │   └── dialog_country.xml    # Layout dialog Thêm/Sửa
    └── drawable/
        ├── bg_edittext.xml       # Background bo góc cho EditText
        ├── bg_btn_edit.xml       # Background nút Sửa (xanh)
        └── bg_btn_delete.xml     # Background nút Xóa (đỏ)
```

---

## 🛠️ Công nghệ sử dụng

- **Java** + **Android SDK**
- **ListView** + **Custom BaseAdapter**
- **ViewHolder pattern** (tối ưu hiệu năng)
- **AlertDialog** (form Thêm/Sửa, xác nhận Xóa)
- **FloatingActionButton** (Material Design)
- **CardView** (giao diện item đẹp)

---

## 📚 Môn học

> Bài thực hành Android - ListView với chức năng THÊM, SỬA, XÓA
