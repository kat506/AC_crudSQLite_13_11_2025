package com.example.crudsqlite;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
public class RolAdapter extends RecyclerView.Adapter<RolAdapter.RolViewHolder> {

    Context context;
    ArrayList<Rol> lista;
    DBHelper db;

    public RolAdapter(Context context, ArrayList<Rol> lista, DBHelper db) {
        this.context = context;
        this.lista = lista;
        this.db = db;
    }

    @NonNull
    @Override
    public RolViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(context).inflate(R.layout.item_rol, parent, false);
        return new RolViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull RolViewHolder holder, int position) {
        Rol rol = lista.get(position);
        holder.tvIdRol.setText("ID: " + rol.getId());
        holder.tvNombreRol.setText(rol.getNombre());
        holder.tvDescripcionRol.setText(rol.getDescripcion());

        holder.btnEditar.setOnClickListener(v -> {
            if (context instanceof MainActivity) {
                ((MainActivity) context).mostrarDialogoEditar(rol);
            }
        });

        holder.btnEliminar.setOnClickListener(v -> {
            db.eliminarRol(rol.getId());
            lista.remove(position);
            notifyItemRemoved(position);
            Toast.makeText(context, "Rol eliminado", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public static class RolViewHolder extends RecyclerView.ViewHolder {
        TextView tvIdRol, tvNombreRol, tvDescripcionRol;
        Button btnEditar, btnEliminar;

        public RolViewHolder(@NonNull View itemView) {
            super(itemView);
            tvIdRol = itemView.findViewById(R.id.tvIdRol);
            tvNombreRol = itemView.findViewById(R.id.tvNombreRol);
            tvDescripcionRol = itemView.findViewById(R.id.tvDescripcionRol);
            btnEditar = itemView.findViewById(R.id.btnEditar);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }
}
