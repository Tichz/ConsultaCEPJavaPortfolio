package com.exemplo.consultacepjava.presentation.ui.saved;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.exemplo.consultacepjava.R;
import com.exemplo.consultacepjava.domain.model.Cep;

import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;

public class SavedCepsAdapter extends RecyclerView.Adapter<SavedCepsAdapter.CepViewHolder> {

    private List<Cep> ceps = new ArrayList<>();
    private final OnDeleteClickListener listener;

    public interface OnDeleteClickListener {
        void onDeleteClick(Cep cep);
    }

    public SavedCepsAdapter(OnDeleteClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public CepViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_cep, parent, false);
        return new CepViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CepViewHolder holder, int position) {
        Cep currentCep = ceps.get(position);
        holder.bind(currentCep, listener);
    }

    @Override
    public int getItemCount() {
        return ceps.size();
    }

    public void setCeps(List<Cep> ceps) {
        this.ceps = ceps;
        notifyDataSetChanged();
    }

    static class CepViewHolder extends RecyclerView.ViewHolder {
        private final TextView cepText;
        private final TextView addressText;
        private final ImageButton deleteButton;

        public CepViewHolder(@NonNull View itemView) {
            super(itemView);
            cepText = itemView.findViewById(R.id.cep_text);
            addressText = itemView.findViewById(R.id.address_text);
            deleteButton = itemView.findViewById(R.id.delete_button);
        }

        public void bind(final Cep cep, final OnDeleteClickListener listener) {
            cepText.setText("CEP: " + cep.getCep());
            addressText.setText(cep.getLogradouro() + ", " + cep.getLocalidade());
            deleteButton.setOnClickListener(v -> listener.onDeleteClick(cep));
        }
    }
}