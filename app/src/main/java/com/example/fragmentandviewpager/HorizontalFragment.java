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

public class HorizontalFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_horizontal, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        recyclerView.setAdapter(new MyAdapter(getShips()));

        return view;
    }

    private List<OnePieceItem> getShips() {
        List<OnePieceItem> list = new ArrayList<>();
        int color = ContextCompat.getColor(requireContext(), R.color.onepiece_blue);
        list.add(new OnePieceItem("Going Merry", "1999 - 2005", "M", color));
        list.add(new OnePieceItem("Thousand Sunny", "2006 - Present", "S", color));
        return list;
    }
}