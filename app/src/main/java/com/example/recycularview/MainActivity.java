package com.example.recycularview;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ArrayList<AppModel> appList;
    private AppAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        appList = new ArrayList<>();

        appList.add(new AppModel("Block Blast!", "Puzzle • Block", "4.5", "161 MB", R.drawable.p1));
        appList.add(new AppModel("Vita Mahjong", "Board • Puzzle", "4.6", "142 MB", R.drawable.p3));
        appList.add(new AppModel("Jigsolitaire", "Puzzle", "4.3", "71 MB", R.drawable.p2));
        appList.add(new AppModel("Tile Explorer", "Puzzle • Match 3", "4.5", "Ends in 6 days", R.drawable.p5));
        appList.add(new AppModel("Water Match", "Casual", "4.7", "174 MB", R.drawable.p6));
        appList.add(new AppModel("Roblox", "Adventure", "4.4", "Ends on 29/12", R.drawable.p8));
        appList.add(new AppModel("Happy Color", "Simulation", "4.4", "Ends on 29/12", R.drawable.p7));
        appList.add(new AppModel("YouTube", "Video • Social", "4.8", "161 MB", R.drawable.p10));
        appList.add(new AppModel("Facebook", "Social Media", "4.2", "142 MB", R.drawable.p9));

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new AppAdapter(appList);
        recyclerView.setAdapter(adapter);
    }
}