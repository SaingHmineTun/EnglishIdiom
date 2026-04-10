package it.saimao.englishidiom.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import it.saimao.englishidiom.R;

public class ExampleAdapter extends RecyclerView.Adapter<ExampleAdapter.ExampleViewHolder> {

    private List<String> exampleList;

    public ExampleAdapter(List<String> exampleList) {
        this.exampleList = exampleList;
    }

    @NonNull
    @Override
    public ExampleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_example, parent, false);
        return new ExampleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExampleViewHolder holder, int position) {
        String example = exampleList.get(position);
        holder.bind(example, position + 1);
    }

    @Override
    public int getItemCount() {
        return exampleList.size();
    }

    static class ExampleViewHolder extends RecyclerView.ViewHolder {
        private TextView textViewExampleNumber;
        private TextView textViewExample;

        public ExampleViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewExampleNumber = itemView.findViewById(R.id.text_view_example_number);
            textViewExample = itemView.findViewById(R.id.text_view_example);
        }

        public void bind(String example, int number) {
            textViewExampleNumber.setText(String.valueOf(number));
            textViewExample.setText(example);
        }
    }
}