package com.example.marcajeprecios

import android.content.ContentValues
import android.content.Context

class ProductoDAO(context: Context) {

    private val baseDatos = BaseDatos(context)

    fun insertar(producto: Producto): Boolean {
        val valores = ContentValues()
        valores.put("codigo", producto.codigoBarras)
        valores.put("nombre", producto.nombre)
        valores.put("precio", producto.precio)

        val db = baseDatos.writableDatabase
        val resultado = db.insert("productos", null, valores)
        return resultado != -1L
    }

    fun buscarPorCodigo(codigo: String): Producto? {
        val db = baseDatos.readableDatabase
        val cursor = db.rawQuery(
            "SELECT codigo, nombre, precio FROM productos WHERE codigo = ?",
            arrayOf(codigo)
        )

        var producto: Producto? = null
        if (cursor.moveToFirst()) {
            producto = Producto(
                cursor.getString(0),
                cursor.getString(1),
                cursor.getInt(2)
            )
        }
        cursor.close()
        return producto
    }
    fun actualizar(producto: Producto): Boolean {
        val valores = ContentValues()
        valores.put("nombre", producto.nombre)
        valores.put("precio", producto.precio)

        val db = baseDatos.writableDatabase
        val filas = db.update("productos", valores, "codigo = ?", arrayOf(producto.codigoBarras))
        return filas > 0
    }
    fun eliminar(codigo: String): Boolean {
        val db = baseDatos.writableDatabase
        val filas = db.delete("productos", "codigo = ?", arrayOf(codigo))
        return filas > 0
    }
    fun listarTodos(): List<Producto> {
        val db = baseDatos.readableDatabase
        val cursor = db.rawQuery("SELECT codigo, nombre, precio FROM productos ORDER BY nombre", null)

        val lista = mutableListOf<Producto>()
        while (cursor.moveToNext()) {
            lista.add(Producto(cursor.getString(0), cursor.getString(1), cursor.getInt(2)))
        }
        cursor.close()
        return lista
    }

}
