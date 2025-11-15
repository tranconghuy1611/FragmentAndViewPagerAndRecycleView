package com.example.fragmentandviewpager;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import java.util.List;

public class StaggeredFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_staggered, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.HORIZONTAL));
        recyclerView.setAdapter(new MyAdapter(getFamousPirates()));

        return view;
    }

    private List<OnePieceItem> getFamousPirates() {
        List<OnePieceItem> list = new ArrayList<>();
        int color = ContextCompat.getColor(requireContext(), R.color.onepiece_purple);
        list.add(new OnePieceItem("Shanks", "Yonko - 4B", "S", color));
        list.add(new OnePieceItem("Gol D. Roger", "Pirate King", "R", color));
        list.add(new OnePieceItem("Dracule Mihawk", "Strongest Swordsman", "M", color));
        list.add(new OnePieceItem("Buggy", "Shichibukai - 3B", "B", color));
        list.add(new OnePieceItem("Kaido", "Yonko - 4.6B", "K", color));
        return list;
    }
}