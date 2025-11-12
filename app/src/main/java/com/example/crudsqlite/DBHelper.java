package com.example.crudsqlite;

import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.Nullable;
import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(@Nullable Context context) {
        super(context, "Helper.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE roles(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT UNIQUE NOT NULL, " +
                "descripcion TEXT)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS roles");
        onCreate(db);
    }

    // INSERT
    public boolean insertRol(Rol rol) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre", rol.getNombre());
        values.put("descripcion", rol.getDescripcion());
        long resultado = db.insert("roles", null, values);
        return resultado != -1;
    }

    // SELECT
    public ArrayList<Rol> obtenerRoles() {
        ArrayList<Rol> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM roles", null);
        if (cursor.moveToFirst()) {
            do {
                Rol rol = new Rol();
                rol.setId(cursor.getInt(0));
                rol.setNombre(cursor.getString(1));
                rol.setDescripcion(cursor.getString(2));
                lista.add(rol);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    // UPDATE
    public boolean actualizarRol(Rol rol) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("nombre", rol.getNombre());
        values.put("descripcion", rol.getDescripcion());
        int resultado = db.update("roles", values, "id=?", new String[]{String.valueOf(rol.getId())});
        return resultado > 0;
    }

    // DELETE
    public boolean eliminarRol(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int resultado = db.delete("roles", "id=?", new String[]{String.valueOf(id)});
        return resultado > 0;
    }
}
