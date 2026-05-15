package com.proyecto.appnotas;

// Importamos las clases necesarias de Android para trabajar con SQLite
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

// ConexionSQLiteHelper extiende SQLiteOpenHelper, que es la clase de Android
// encargada de crear y actualizar la base de datos SQLite
public class ConexionSQLiteHelper extends SQLiteOpenHelper {

    // Nombre del archivo de base de datos que se va a crear en el dispositivo
    private static final String NOMBRE_BD = "notas.db";

    // Versión de la base de datos (se incrementa cuando se modifica la estructura)
    private static final int VERSION_BD = 1;

    // Nombre de la tabla donde se guardarán las notas
    public static final String TABLA_NOTAS = "notas";

    // Nombre de la columna que actúa como identificador único (clave primaria)
    public static final String COLUMNA_ID = "id";

    // Nombre de la columna que almacena el título de la nota
    public static final String COLUMNA_TITULO = "titulo";

    // Nombre de la columna que almacena el contenido de la nota
    public static final String COLUMNA_CONTENIDO = "contenido";

    // Sentencia SQL que crea la tabla "notas" con sus tres columnas
    // INTEGER PRIMARY KEY AUTOINCREMENT: el id se genera automáticamente
    // TEXT NOT NULL: el título y contenido no pueden estar vacíos
    private static final String CREAR_TABLA =
            "CREATE TABLE " + TABLA_NOTAS + " (" +
            COLUMNA_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMNA_TITULO + " TEXT NOT NULL, " +
            COLUMNA_CONTENIDO + " TEXT NOT NULL" +
            ");";

    // Constructor: recibe el contexto de la aplicación y llama al constructor padre
    // con el nombre y versión de la base de datos
    public ConexionSQLiteHelper(Context context) {
        super(context, NOMBRE_BD, null, VERSION_BD);
    }

    // onCreate se ejecuta UNA SOLA VEZ cuando la base de datos se crea por primera vez
    // en el dispositivo (es decir, la primera vez que se instala la app)
    @Override
    public void onCreate(SQLiteDatabase db) {
        // Ejecutamos la sentencia SQL para crear la tabla de notas
        db.execSQL(CREAR_TABLA);
    }

    // onUpgrade se ejecuta cuando la versión de la base de datos aumenta
    // Es el lugar donde se migra la estructura si cambia en versiones futuras de la app
    @Override
    public void onUpgrade(SQLiteDatabase db, int versionAnterior, int versionNueva) {
        // Eliminamos la tabla existente si ya existe (borra todos los datos)
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_NOTAS);

        // Volvemos a crear la tabla con la nueva estructura
        onCreate(db);
    }
}
