# 🏷️ MarcajePrecios

App Android para revisar y actualizar precios de productos en supermercados, escaneando su código de barras con la cámara del celular.

## 📸 Capturas

<img width="1189" height="2576" alt="54349" src="https://github.com/user-attachments/assets/c70c2be5-e0ee-4f09-8b09-a377c481abee" />


<img width="724" height="1568" alt="image" src="https://github.com/user-attachments/assets/de6192fb-11a2-425d-a4e0-da794b725350" />

<img width="1189" height="2576" alt="54349" src="https://github.com/user-attachments/assets/8973e360-d421-44ea-a2ca-1d74c830d7a7" />

<img width="1189" height="2576" alt="54349" src="https://github.com/user-attachments/assets/8d5947b1-7002-489d-a5bf-59733bddbddc" />


## ✨ Funcionalidades

- 📷 Escaneo de códigos de barras con la cámara
- 🔎 Búsqueda instantánea del producto y su precio
- ➕ Agregar productos nuevos desde la app
- ✏️ Editar nombre y precio
- 🗑️ Eliminar productos con confirmación
- 📋 Lista de todos los productos guardados
- 🌙 Modo claro y modo oscuro
- 💾 Los datos se guardan en el celular (SQLite) y funciona sin internet

## 🛠️ Tecnologías

- **Kotlin**
- **Jetpack Compose** (Material 3)
- **SQLite** con patrón **DAO**
- **Google Code Scanner** (ML Kit) para leer códigos de barras
- **Android Studio**

## 🗂️ Estructura del proyecto

```
app/src/main/java/com/example/marcajeprecios/
├── MainActivity.kt      → Punto de entrada de la app
├── AppMarcaje.kt        → Encabezado y navegación entre pantallas
├── PantallaEscaneo.kt   → Escáner, etiqueta de precio y formulario
├── PantallaLista.kt     → Lista de productos guardados
├── Producto.kt          → Modelo de datos
├── BaseDatos.kt         → Creación de la base de datos SQLite
└── ProductoDAO.kt       → Operaciones CRUD (insertar, buscar, actualizar, eliminar y listar)
```

## 🚀 Cómo probarla

1. Clonar el repositorio
2. Abrirlo en Android Studio
3. Conectar un celular Android con la depuración USB activada
4. Presionar ▶ Run

> Requiere Android 7.0 o superior y Google Play Services.

## 🔜 Próximas mejoras

- Marcar productos con precio incorrecto en góndola
- Ofertas con fecha de término
- Exportar etiquetas de precio en PDF
- Sincronizar los precios con un servidor (Spring Boot + MySQL)

## 👤 Autor

**Juan Espejo**, estudiante de Ingeniería en Informática en Duoc UC.
GitHub: [Juan-Espejo-Tapia](https://github.com/Juan-Espejo-Tapia)
