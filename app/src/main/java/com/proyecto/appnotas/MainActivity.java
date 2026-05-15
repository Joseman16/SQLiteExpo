package com.proyecto.appnotas;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    // Declarar los elementos de la pantalla
    private EditText etTitulo, etContenido;
    private Button btnGuardar;
    private RecyclerView recyclerView;

    // Lista de notas y el adapter
    private List<Nota> listanotas;
    private NotaAdapter adapter;

    // Base de datos (Revisar el archivo NotasDAO.java Persona 5 y 6)
    private NotasDAO notasDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Conectar los elementos del XML con el código
        etTitulo = findViewById(R.id.etTitulo);
        etContenido = findViewById(R.id.etContenido);
        btnGuardar = findViewById(R.id.btnGuardar);
        recyclerView = findViewById(R.id.recyclerView);

        // Inicializar la base de datos
        notasDAO = new NotasDAO(this);

        // Cargar las notas guardadas
        listanotas = notasDAO.leerNotas();

        // Configurar el RecyclerView
        adapter = new NotaAdapter(listanotas, nota -> {
            // Cuando se presiona Eliminar en una nota
            notasDAO.eliminarNota(nota.getId());
            listanotas.remove(nota);
            adapter.notifyDataSetChanged();
            Toast.makeText(this, "Nota eliminada", Toast.LENGTH_SHORT).show();
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Cuando se presiona el botón Guardar
        btnGuardar.setOnClickListener(v -> {
            String titulo = etTitulo.getText().toString().trim();
            String contenido = etContenido.getText().toString().trim();

            // Verificar que los campos no estén vacíos
            if (titulo.isEmpty() || contenido.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            // Guardar la nota en la base de datos
            notasDAO.crearNota(titulo, contenido);

            // Actualizar la lista en pantalla
            listanotas.clear();
            listanotas.addAll(notasDAO.leerNotas());
            adapter.notifyDataSetChanged();

            // Limpiar los campos
            etTitulo.setText("");
            etContenido.setText("");
            Toast.makeText(this, "Nota guardada", Toast.LENGTH_SHORT).show();
        });
    }
}