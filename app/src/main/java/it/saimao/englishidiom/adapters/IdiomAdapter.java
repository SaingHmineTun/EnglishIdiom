package it.saimao.englishidiom.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import it.saimao.englishidiom.Data;
import it.saimao.englishidiom.R;

public class IdiomAdapter extends RecyclerView.Adapter<IdiomAdapter.IdiomViewHolder> {

    private List<Data.Idiom> idiomList;
    private OnIdiomClickListener listener;

    public IdiomAdapter(List<Data.Idiom> idiomList, OnIdiomClickListener listener) {
        this.idiomList = idiomList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public IdiomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_idiom, parent, false);
        return new IdiomViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull IdiomViewHolder holder, int position) {
        Data.Idiom idiom = idiomList.get(position);
        holder.bind(idiom);
    }

    @Override
    public int getItemCount() {
        return idiomList.size();
    }

    public void updateList(List<Data.Idiom> newList) {
        this.idiomList = newList;
        notifyDataSetChanged();
    }

    class IdiomViewHolder extends RecyclerView.ViewHolder {
        private TextView textViewIdiom;
        private TextView textViewMeaning;

        public IdiomViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewIdiom = itemView.findViewById(R.id.text_view_idiom);
            textViewMeaning = itemView.findViewById(R.id.text_view_meaning);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onIdiomClick(idiomList.get(position));
                }
            });
        }

        public void bind(Data.Idiom idiom) {
            textViewIdiom.setText(idiom.getIdiom());
            textViewMeaning.setText(idiom.getMeaning());
        }
    }

    public interface OnIdiomClickListener {
        void onIdiomClick(Data.Idiom idiom);
    }
}