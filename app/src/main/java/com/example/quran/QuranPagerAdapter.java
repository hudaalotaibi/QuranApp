package com.huda.quran;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class QuranPagerAdapter extends RecyclerView.Adapter<QuranPagerAdapter.PageViewHolder> {

    private Context context;
    private List<String> pages;

    public QuranPagerAdapter(Context context, List<String> pages) {
        this.context = context;
        this.pages = pages;
    }

    @NonNull
    @Override
    public PageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.page_item, parent, false);
        return new PageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PageViewHolder holder, int position) {
        String text = pages.get(position);
        holder.textView.setText(text);
    }

    @Override
    public int getItemCount() {
        return pages.size();
    }

    static class PageViewHolder extends RecyclerView.ViewHolder {
        TextView textView;

        public PageViewHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(R.id.pageTextView);
        }
    }
}
