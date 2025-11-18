package com.example.temuskill;

import android.content.Context;
import android.content.Intent;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import java.util.List;

public class RoleAdapter extends RecyclerView.Adapter<RoleAdapter.RoleViewHolder> {
    private final List<RoleItem> roleList;
    private final ViewPager2 rolePager;
    private final Context context;

    public RoleAdapter(List<RoleItem> roleList, ViewPager2 rolePager, Context context) {
        this.roleList = roleList;
        this.rolePager = rolePager;
        this.context = context;
    }

    @NonNull
    @Override
    public RoleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.role_card, parent, false);
        return new RoleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RoleViewHolder holder, int position) {
        RoleItem item = roleList.get(position);

        // Set title, description, and image
        holder.title.setText(item.title);
        holder.desc.setText(item.desc);
        holder.image.setImageResource(item.imageRes);
        holder.buttonImageRes.setImageResource(item.buttonImageRes);
        holder.btnSlide.setImageResource(item.btnSlide);

        // Adjust slide button position
        FrameLayout.LayoutParams layoutParams =
                (FrameLayout.LayoutParams) holder.btnSlide.getLayoutParams();

        if (position == 1) { // Example: move to left for second card
            layoutParams.gravity = Gravity.START | Gravity.CENTER_VERTICAL;
        } else {
            layoutParams.gravity = Gravity.END | Gravity.CENTER_VERTICAL;
        }
        holder.btnSlide.setLayoutParams(layoutParams);

        // 🔹 Slide button logic
        holder.btnSlide.setOnClickListener(v -> {
            if (position < roleList.size() - 1) {
                rolePager.setCurrentItem(position + 1);
            } else if (position > 0) {
                rolePager.setCurrentItem(position - 1);
            }
        });

        // 🔹 "Mulai" button logic — use context to open new activity
        holder.buttonImageRes.setOnClickListener(v -> {
            Intent intent = new Intent(context, MasukActivity.class);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return roleList.size();
    }

    static class RoleViewHolder extends RecyclerView.ViewHolder {
        TextView title, desc;
        ImageView image;
        ImageButton buttonImageRes, btnSlide;

        RoleViewHolder(View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.titleRole);
            desc = itemView.findViewById(R.id.descRole);
            image = itemView.findViewById(R.id.imgRole);
            buttonImageRes = itemView.findViewById(R.id.btnMulai);
            btnSlide = itemView.findViewById(R.id.btnNext);
        }
    }
}