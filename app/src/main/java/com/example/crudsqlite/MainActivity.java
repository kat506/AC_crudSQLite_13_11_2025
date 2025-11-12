package com.example.crudsqlite;

import android.os.Bundle;

import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;


public class MainActivity extends AppCompatActivity {

    EditText edtNombreRol, edtDescripcionRol;
    Button btnGuardarRol;
    RecyclerView recyclerRoles;

    DBHelper db;
    ArrayList<Rol> lista;
    RolAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNombreRol = findViewById(R.id.edtNombreRol);
        edtDescripcionRol = findViewById(R.id.edtDescripcionRol);
        btnGuardarRol = findViewById(R.id.btnGuardarRol);
        recyclerRoles = findViewById(R.id.recyclerRoles);

        db = new DBHelper(this);

        btnGuardarRol.setOnClickListener(v -> {
            String nombre = edtNombreRol.getText().toString().trim();
            String descripcion = edtDescripcionRol.getText().toString().trim();

            if (nombre.isEmpty()) {
                Toast.makeText(this, "El nombre es obligatorio", Toast.LENGTH_SHORT).show();
                return;
            }

            Rol rol = new Rol(nombre, descripcion);
            boolean exito = db.insertRol(rol);
            if (exito) {
                Toast.makeText(this, "Rol guardado", Toast.LENGTH_SHORT).show();
                edtNombreRol.setText("");
                edtDescripcionRol.setText("");
                cargarRoles();
            } else {
                Toast.makeText(this, "Error: rol duplicado o fallo al guardar", Toast.LENGTH_SHORT).show();
            }
        });

        cargarRoles();
    }

    private void cargarRoles() {
        lista = db.obtenerRoles();
        adapter = new RolAdapter(this, lista, db);
        recyclerRoles.setLayoutManager(new LinearLayoutManager(this));
        recyclerRoles.setAdapter(adapter);
    }

    public void mostrarDialogoEditar(Rol rol) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Editar Rol");

        final EditText inputNombre = new EditText(this);
        inputNombre.setText(rol.getNombre());
        final EditText inputDesc = new EditText(this);
        inputDesc.setText(rol.getDescripcion());

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.addView(inputNombre);
        layout.addView(inputDesc);
        builder.setView(layout);

        builder.setPositiveButton("Actualizar", (dialog, which) -> {
            rol.setNombre(inputNombre.getText().toString());
            rol.setDescripcion(inputDesc.getText().toString());
            db.actualizarRol(rol);
            cargarRoles();
        });
        builder.setNegativeButton("Cancelar", null);
        builder.show();
    }
}