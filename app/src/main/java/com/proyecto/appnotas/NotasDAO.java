package com.proyecto.appnotas;

// Importamos ContentValues para armar los datos que vamos a insertar o actualizar
import android.content.ContentValues;
// Importamos Context para poder inicializar la conexión a la base de datos
import android.content.Context;
// Importamos Cursor para recorrer los resultados de las consultas SELECT
import android.database.Cursor;
// Importamos SQLiteDatabase para ejecutar operaciones sobre la base de datos
import android.database.sqlite.SQLiteDatabase;
// Importamos ArrayList para construir la lista de notas que devuelve leerNotas()
import java.util.ArrayList;
// Importamos List como tipo de retorno genérico de leerNotas()
import java.util.List;

// NotasDAO (Data Access Object) es la clase que contiene todas las operaciones
// de la base de datos: Crear, Leer y Eliminar notas
public class NotasDAO {

    // Referencia al helper que gestiona la conexión con la base de datos SQLite
    private ConexionSQLiteHelper helper;

    // Constructor: recibe el contexto de la Activity para crear el helper
    public NotasDAO(Context context) {
        // Inicializamos el helper pasándole el contexto de la aplicación
        helper = new ConexionSQLiteHelper(context);
    }

    // ─────────────────────────────────────────────
    // CREAR NOTA
    // ─────────────────────────────────────────────

    // Método para insertar una nueva nota en la base de datos
    public void crearNota(String titulo, String contenido) {
        // Abrimos la base de datos en modo escritura para poder insertar datos
        SQLiteDatabase db = helper.getWritableDatabase();

        // ContentValues es un mapa clave-valor donde ponemos los datos a insertar
        ContentValues valores = new ContentValues();

        // Asignamos el título al campo correspondiente de la tabla
        valores.put(ConexionSQLiteHelper.COLUMNA_TITULO, titulo);

        // Asignamos el contenido al campo correspondiente de la tabla
        valores.put(ConexionSQLiteHelper.COLUMNA_CONTENIDO, contenido);

        // Insertamos la fila en la tabla "notas" con los valores preparados
        // El segundo parámetro (null) es nullColumnHack, no lo necesitamos
        db.insert(ConexionSQLiteHelper.TABLA_NOTAS, null, valores);

        // Cerramos la base de datos para liberar recursos
        db.close();
    }

    // ─────────────────────────────────────────────
    // LEER NOTAS
    // ─────────────────────────────────────────────

    // Método para obtener todas las notas guardadas en la base de datos
    // Devuelve una lista de objetos Nota
    public List<Nota> leerNotas() {
        // Creamos la lista vacía que vamos a llenar con las notas de la base de datos
        List<Nota> lista = new ArrayList<>();

        // Abrimos la base de datos en modo solo lectura (más eficiente para consultas)
        SQLiteDatabase db = helper.getReadableDatabase();

        // Ejecutamos una consulta SELECT * para traer todas las filas de la tabla notas
        // rawQuery recibe la sentencia SQL y los argumentos (null = sin filtros)
        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + ConexionSQLiteHelper.TABLA_NOTAS, null
        );

        // Verificamos si el cursor tiene al menos una fila y nos movemos a la primera
        if (cursor.moveToFirst()) {
            // Recorremos todas las filas del resultado una por una
            do {
                // Obtenemos el valor de la columna "id" de la fila actual
                int id = cursor.getInt(
                        cursor.getColumnIndexOrThrow(ConexionSQLiteHelper.COLUMNA_ID)
                );

                // Obtenemos el valor de la columna "titulo" de la fila actual
                String titulo = cursor.getString(
                        cursor.getColumnIndexOrThrow(ConexionSQLiteHelper.COLUMNA_TITULO)
                );

                // Obtenemos el valor de la columna "contenido" de la fila actual
                String contenido = cursor.getString(
                        cursor.getColumnIndexOrThrow(ConexionSQLiteHelper.COLUMNA_CONTENIDO)
                );

                // Creamos un objeto Nota con los datos obtenidos y lo agregamos a la lista
                lista.add(new Nota(id, titulo, contenido));

            // Continuamos al siguiente registro mientras existan filas
            } while (cursor.moveToNext());
        }

        // Cerramos el cursor para liberar la memoria que ocupaba
        cursor.close();

        // Cerramos la base de datos para liberar recursos
        db.close();

        // Devolvemos la lista completa de notas
        return lista;
    }

    // ─────────────────────────────────────────────
    // ELIMINAR NOTA
    // ─────────────────────────────────────────────

    // Método para eliminar una nota específica según su identificador único
    public void eliminarNota(int id) {
        // Abrimos la base de datos en modo escritura para poder eliminar registros
        SQLiteDatabase db = helper.getWritableDatabase();

        // Ejecutamos DELETE en la tabla notas donde el id coincida con el recibido
        // El "?" es un marcador de posición que se reemplaza con el valor del array
        // Usar "?" en lugar de concatenar el id evita inyección SQL
        db.delete(
                ConexionSQLiteHelper.TABLA_NOTAS,   // tabla donde se elimina
                ConexionSQLiteHelper.COLUMNA_ID + " = ?",  // condición WHERE
                new String[]{String.valueOf(id)}    // valor que reemplaza el "?"
        );

        // Cerramos la base de datos para liberar recursos
        db.close();
    }
}
