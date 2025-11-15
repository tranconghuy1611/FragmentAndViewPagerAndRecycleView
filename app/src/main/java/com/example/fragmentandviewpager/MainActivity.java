package com.example.fragmentandviewpager;

import android.graphics.Color;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ViewPager2 viewPager = findViewById(R.id.viewPager);
        TabLayout tabLayout = findViewById(R.id.tabLayout);

        ViewPagerAdapter adapter = new ViewPagerAdapter(this);
        viewPager.setAdapter(adapter);

        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            switch (position) {
                case 0: tab.setText("Mũ Rơm"); break;
                case 1: tab.setText("Tàu"); break;
                case 2: tab.setText("Trái Ác"); break;
                case 3: tab.setText("Hải Tặc"); break;
            }
        }).attach();

        // Tùy chỉnh tab
        tabLayout.setTabTextColors(Color.parseColor("#CCCCCC"), Color.WHITE);
        tabLayout.setSelectedTabIndicatorColor(Color.WHITE);
    }
}