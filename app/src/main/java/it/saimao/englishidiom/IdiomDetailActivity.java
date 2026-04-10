package it.saimao.englishidiom;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import it.saimao.englishidiom.adapters.ExampleAdapter;

public class IdiomDetailActivity extends AppCompatActivity {

    private TextView textViewIdiom;
    private TextView textViewMeaning;
    private RecyclerView recyclerViewExamples;
    private ExampleAdapter exampleAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_idiom_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        getIdiomDetails();
    }

    private void initViews() {
        textViewIdiom = findViewById(R.id.text_view_idiom);
        textViewMeaning = findViewById(R.id.text_view_meaning);
        recyclerViewExamples = findViewById(R.id.recycler_view_examples);
    }

    private void getIdiomDetails() {
        int idiomId = getIntent().getIntExtra("IDIOM_ID", -1);
        if (idiomId != -1) {
            List<Data.Idiom> idioms = Data.getIdiomList();
            for (Data.Idiom idiom : idioms) {
                if (idiom.getId() == idiomId) {
                    displayIdiomDetails(idiom);
                    break;
                }
            }
        }
    }

    private void displayIdiomDetails(Data.Idiom idiom) {
        textViewIdiom.setText(idiom.getIdiom());
        textViewMeaning.setText(idiom.getMeaning());

        exampleAdapter = new ExampleAdapter(idiom.getExamples());
        recyclerViewExamples.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewExamples.setAdapter(exampleAdapter);
    }
}