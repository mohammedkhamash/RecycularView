package com.example.recycularview;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class AppAdapter extends RecyclerView.Adapter<AppAdapter.ViewHolder> {

    private ArrayList<AppModel> list;

    public AppAdapter(ArrayList<AppModel> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_app, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AppModel model = list.get(position);

        holder.appTitle.setText(model.getTitle());
        holder.appCategory.setText(model.getCategory());
        holder.appSize.setText(model.getSize());
        holder.appImage.setImageResource(model.getImage());
        holder.appIndex.setText(String.valueOf(position + 1));
        holder.appRatingValue.setText(model.getRating());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView appImage;
        TextView appTitle, appCategory, appRatingValue, appSize, appIndex;
        RatingBar appRatingStar;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            appImage = itemView.findViewById(R.id.appImage);
            appTitle = itemView.findViewById(R.id.appTitle);
            appCategory = itemView.findViewById(R.id.appCategory);
            appRatingValue = itemView.findViewById(R.id.appRatingValue);
            appRatingStar = itemView.findViewById(R.id.appRatingStar);
            appSize = itemView.findViewById(R.id.appSize);
            appIndex = itemView.findViewById(R.id.appIndex);
        }
    }
}