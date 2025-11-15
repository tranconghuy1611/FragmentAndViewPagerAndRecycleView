package com.example.fragmentandviewpager;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class GridFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_grid, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        recyclerView.setAdapter(new MyAdapter(getDevilFruits()));

        return view;
    }

    private List<OnePieceItem> getDevilFruits() {
        List<OnePieceItem> list = new ArrayList<>();
        int color = ContextCompat.getColor(requireContext(), R.color.onepiece_red);
        list.add(new OnePieceItem("Gomu Gomu no Mi", "Paramecia", "G", color));
        list.add(new OnePieceItem("Mera Mera no Mi", "Logia", "M", color));
        list.add(new OnePieceItem("Ope Ope no Mi", "Paramecia", "O", color));
        list.add(new OnePieceItem("Goro Goro no Mi", "Logia", "G", color));
        list.add(new OnePieceItem("Yami Yami no Mi", "Logia", "Y", color));
        list.add(new OnePieceItem("Pika Pika no Mi", "Logia", "P", color));
        return list;
    }
}