package it.saimao.englishidiom.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.stream.Collectors;

import it.saimao.englishidiom.IdiomDetailActivity;
import it.saimao.englishidiom.R;
import it.saimao.englishidiom.Data;
import it.saimao.englishidiom.adapters.IdiomAdapter;

public class SearchFragment extends Fragment {

    private RecyclerView recyclerView;
    private EditText editTextSearch;
    private IdiomAdapter idiomAdapter;
    private List<Data.Idiom> allIdioms;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_search, container, false);

        initViews(view);
        setupIdiomList();
        setupRecyclerView();
        setupSearch();

        return view;
    }

    private void initViews(View view) {
        recyclerView = view.findViewById(R.id.recycler_view_idioms);
        editTextSearch = view.findViewById(R.id.edit_text_search);
    }

    private void setupIdiomList() {
        allIdioms = Data.getIdiomList();
    }

    private void setupRecyclerView() {
        idiomAdapter = new IdiomAdapter(allIdioms, idiom -> {
            // Navigate to IdiomDetailActivity
            Intent intent = new Intent(getActivity(), IdiomDetailActivity.class);
            intent.putExtra("IDIOM_ID", idiom.getId());
            startActivity(intent);
        });
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(idiomAdapter);
    }

    private void setupSearch() {
        editTextSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterIdioms(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    private void filterIdioms(String query) {
        if (query.isEmpty()) {
            idiomAdapter.updateList(allIdioms);
        } else {
            new Thread(() -> {
                List<Data.Idiom> filteredList = allIdioms.stream()
                        .filter(idiom -> idiom.getIdiom().toLowerCase().contains(query.toLowerCase()) ||
                                idiom.getMeaning().toLowerCase().contains(query.toLowerCase()))
                        .collect(Collectors.toList());

                requireActivity().runOnUiThread(() -> idiomAdapter.updateList(filteredList));
            }).start();
        }
    }
}