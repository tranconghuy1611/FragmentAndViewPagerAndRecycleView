package com.example.fragmentandviewpager;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class VerticalFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_vertical, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
        recyclerView.setAdapter(new MyAdapter(getStrawHatCrew()));

        return view;
    }

    private List<OnePieceItem> getStrawHatCrew() {
        List<OnePieceItem> list = new ArrayList<>();
        int color = ContextCompat.getColor(requireContext(), R.color.onepiece_orange);
        list.add(new OnePieceItem("Monkey D. Luffy", "Captain - 3B", "L", color));
        list.add(new OnePieceItem("Roronoa Zoro", "Swordsman - 1.1B", "Z", color));
        list.add(new OnePieceItem("Nami", "Navigator - 366M", "N", color));
        list.add(new OnePieceItem("Usopp", "Sniper - 500M", "U", color));
        list.add(new OnePieceItem("Sanji", "Cook - 1B", "S", color));
        list.add(new OnePieceItem("Tony Tony Chopper", "Doctor - 1,000", "C", color));
        list.add(new OnePieceItem("Nico Robin", "Archaeologist - 930M", "R", color));
        list.add(new OnePieceItem("Franky", "Shipwright - 394M", "F", color));
        list.add(new OnePieceItem("Brook", "Musician - 383M", "B", color));
        list.add(new OnePieceItem("Jinbe", "Helmsman - 1.1B", "J", color));
        return list;
    }
}