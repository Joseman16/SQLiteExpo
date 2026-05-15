package com.proyecto.appnotas;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class NotaAdapter extends RecyclerView.Adapter<NotaAdapter.NotaViewHolder> {

    // Lista de notas que se van a mostrar
    private List<Nota> listanotas;

    // Interfaz para manejar el botón eliminar
    public interface OnEliminarClickListener {
        void onEliminarClick(Nota nota);
    }

    private OnEliminarClickListener listener;

    // Constructor del adapter
    public NotaAdapter(List<Nota> listanotas, OnEliminarClickListener listener) {
        this.listanotas = listanotas;
        this.listener = listener;
    }

    // función del item_nota.xml para cada nota
    @NonNull
    @Override
    public NotaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_nota, parent, false);
        return new NotaViewHolder(view);
    }

    // Pone los datos de cada nota en su tarjeta
    @Override
    public void onBindViewHolder(@NonNull NotaViewHolder holder, int position) {
        Nota nota = listanotas.get(position);
        holder.tvTitulo.setText(nota.getTitulo());
        holder.tvContenido.setText(nota.getContenido());

        // Cuando se presiona Eliminar
        holder.btnEliminar.setOnClickListener(v -> listener.onEliminarClick(nota));
    }

    // Cantidad de notas en la lista
    @Override
    public int getItemCount() {
        return listanotas.size();
    }

    // Conecta las vistas del item_nota.xml
    public static class NotaViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitulo, tvContenido;
        Button btnEliminar;

        public NotaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitulo = itemView.findViewById(R.id.tvTitulo);
            tvContenido = itemView.findViewById(R.id.tvContenido);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }
}