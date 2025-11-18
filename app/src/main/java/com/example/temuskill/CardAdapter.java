package com.example.temuskill;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import java.util.List;

public class CardAdapter extends RecyclerView.Adapter<CardAdapter.CardViewHolder> {

    private List<CardItem> cardList;
    private ViewPager2 viewPager;
    private Context context;

    // ✅ Proper constructor: receive viewPager and context
    public CardAdapter(List<CardItem> cardList, ViewPager2 viewPager, Context context) {
        this.cardList = cardList;
        this.viewPager = viewPager;
        this.context = context;
    }

    @NonNull
    @Override
    public CardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_card, parent, false);
        return new CardViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CardViewHolder holder, int position) {
        CardItem item = cardList.get(position);

        // Set title, description, and image
        holder.title.setText(item.title);
        holder.desc.setText(item.desc);
        holder.image.setImageResource(item.imageRes);

        // Set text and icon for buttons if needed
        if (item.buttonText != null && !item.buttonText.isEmpty()) {
            holder.buttonText.setText(item.buttonText);
        }
        if (item.buttonImageRes != 0) {
            holder.buttonImageRes.setImageResource(item.buttonImageRes);
        }

        // 🪄 NEXT BUTTON
        holder.buttonImageRes.setOnClickListener(v -> {
            if (position < cardList.size() - 1) {
                // move to next card
                viewPager.setCurrentItem(position + 1);
            } else {
                // last card → open main activity
                Intent intent = new Intent(context, RoleActivity.class);
                context.startActivity(intent);
                if (context instanceof Activity) {
                    ((Activity) context).finish();
                }
            }
        });

        // 🪄 BACK BUTTON
        holder.buttonText.setOnClickListener(v -> {
            if (position == 0) {
                // 🪄 First card → skip to the last one
                viewPager.setCurrentItem(cardList.size() - 1);
            } else if (position > 0) {
                // 🪄 Other cards → move to previous one
                viewPager.setCurrentItem(position - 1);
            }
        });
    }

    @Override
    public int getItemCount() {
        return cardList.size();
    }

    static class CardViewHolder extends RecyclerView.ViewHolder {
        TextView title, desc;
        ImageView image;
        Button buttonText;          // ← Back / Prev button
        ImageButton buttonImageRes; // ← Next button

        CardViewHolder(View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.titleIntro);
            desc = itemView.findViewById(R.id.descIntro);
            image = itemView.findViewById(R.id.imgIntro);
            buttonText = itemView.findViewById(R.id.btnPrev);
            buttonImageRes = itemView.findViewById(R.id.btnNext);
        }
    }
}