package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import java.text.DecimalFormat;
import java.util.List;

/**
 * CountryAdapter - Custom BaseAdapter hiển thị danh sách quốc gia
 * Mỗi item gồm: hình cờ + tên quốc gia + dân số + nút Sửa + nút Xóa
 */
public class CountryAdapter extends BaseAdapter {

    // --- Interface callback để Activity xử lý Sửa / Xóa ---
    public interface OnItemActionListener {
        void onEdit(int position);    // Gọi khi nhấn nút Sửa
        void onDelete(int position);  // Gọi khi nhấn nút Xóa
    }

    private final Context context;
    private final List<Country> countryList;
    private OnItemActionListener listener;  // Listener từ Activity

    public CountryAdapter(Context context, List<Country> countryList) {
        this.context = context;
        this.countryList = countryList;
    }

    /** Gắn listener để nhận callback Sửa / Xóa */
    public void setOnItemActionListener(OnItemActionListener listener) {
        this.listener = listener;
    }

    @Override
    public int getCount() {
        return countryList != null ? countryList.size() : 0;
    }

    @Override
    public Object getItem(int position) {
        return countryList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    // --- ViewHolder pattern: tái sử dụng view, tối ưu hiệu năng ---
    private static class ViewHolder {
        ImageView imgFlag;
        TextView tvCountryName;
        TextView tvPopulation;
        ImageButton btnEdit;
        ImageButton btnDelete;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            // Inflate layout item_country.xml lần đầu
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_country, parent, false);

            holder = new ViewHolder();
            holder.imgFlag       = convertView.findViewById(R.id.imgFlag);
            holder.tvCountryName = convertView.findViewById(R.id.tvCountryName);
            holder.tvPopulation  = convertView.findViewById(R.id.tvPopulation);
            holder.btnEdit       = convertView.findViewById(R.id.btnEdit);
            holder.btnDelete     = convertView.findViewById(R.id.btnDelete);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        // --- Bind dữ liệu vào view ---
        Country country = countryList.get(position);

        holder.imgFlag.setImageResource(country.getFlagResId());
        holder.tvCountryName.setText(country.getName());

        // Format dân số: 98,000,000
        DecimalFormat formatter = new DecimalFormat("#,###");
        holder.tvPopulation.setText("Dân số: " + formatter.format(country.getPopulation()) + " người");

        // --- Nút SỬA: callback về Activity ---
        holder.btnEdit.setOnClickListener(v -> {
            if (listener != null) listener.onEdit(position);
        });

        // --- Nút XÓA: callback về Activity ---
        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) listener.onDelete(position);
        });

        return convertView;
    }
}
