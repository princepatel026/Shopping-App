package com.example.mayinternship26;

import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.MyHolder> {

    Context context;
    ArrayList<ProductList> arrayList;

    public ProductAdapter(Context context, ArrayList<ProductList> arrayList) {
        this.context = context;
        this.arrayList = arrayList;
    }

    @NonNull
    @Override
    public MyHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_product, parent, false);
        return new MyHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyHolder holder, int position) {
        ProductList product = arrayList.get(position);
        holder.name.setText(product.getName());
        holder.image.setImageResource(product.getImage());
        holder.discountedPrice.setText(context.getResources().getString(R.string.currency_symbol) + product.getDiscountedPrice());
        holder.originalPrice.setText(context.getResources().getString(R.string.currency_symbol) + product.getOriginalPrice());
        holder.originalPrice.setPaintFlags(holder.originalPrice.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        holder.description.setText(product.getDescription());
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class MyHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView name, discountedPrice, originalPrice, description;

        public MyHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.item_product_image);
            name = itemView.findViewById(R.id.item_product_name);
            discountedPrice = itemView.findViewById(R.id.item_product_discounted_price);
            originalPrice = itemView.findViewById(R.id.item_product_original_price);
            description = itemView.findViewById(R.id.item_product_description);
        }
    }
}
