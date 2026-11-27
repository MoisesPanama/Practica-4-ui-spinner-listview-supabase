# Práctica 4 · UI, Spinner y ListView con Supabase

**Universidad Técnica Estatal de Quevedo (UTEQ)** · Carrera de Telemática
**Asignatura:** Sistemas Móviles y Ubicuos · **Unidad 2:** Interfaz de usuario de las aplicaciones nativas Android
**Tema 6:** UI, Spinner y ListView con Supabase

Aplicación Android en **Kotlin** con **Material Design 3** que usa selectores con datos locales y remotos, consulta materias por nivel en **Supabase (PostgreSQL)** y muestra a los alumnos en un `ListView` mediante un `SimpleAdapter`.

<p align="center">
  <img src="capturas/tema6_inicio.png" alt="Pantalla de inicio" width="240">
  <img src="capturas/tema6_lista_alumnos.png" alt="Lista de alumnos" width="240">
  <img src="capturas/tema6_materias_nivel6.png" alt="Materias del sexto nivel" width="240">
</p>

---

## Funcionalidades

| Pantalla | Qué hace |
|---|---|
| **Inicio** (`InicioActivity`) | Única actividad `LAUNCHER`. Muestra el logo UTEQ y un menú para abrir cada práctica. |
| **Tema 6** (`MainActivity`) | Selector de **semestre** con datos fijos, selector de **materias** con datos de Supabase y **lista de alumnos** con foto, nombre, correo y teléfono. |
| **Práctica 03** (`MainActivity2`) | Selector de semestre y materias de la práctica anterior. |

### Flujo de datos

```
strings.xml (niveles) → app:simpleItems → MaterialAutoCompleteTextView (Semestre)
Supabase → List<Materia> → map() → setSimpleItems() → MaterialAutoCompleteTextView (Materia)
Supabase → List<Alumno>  → map() → SimpleAdapter → ListView (Alumnos)
```

## Puntos clave de la guía

1. **Datos locales:** arreglo `niveles` en `res/values/strings.xml`, cargado con `app:simpleItems="@array/niveles"`.
2. **Evento de selección:** `listaNiveles.setOnItemClickListener { ... cargarMaterias(position + 1) }`. La posición empieza en 0, por eso el nivel es `position + 1`.
3. **Consulta filtrada:** `from("materias").select { filter { eq("nivel", nivel) }; order("nombre", Order.ASCENDING) }`.
4. **Modelos serializables:** `Materia` y `Alumno` con `@Serializable` (`kotlinx.serialization`).
5. **Fila de tres líneas:** `res/layout/item_alumno.xml` (`txtNombre`, `txtCorreo`, `txtTelefono`), más la foto del alumno.
6. **SimpleAdapter:** vincula las claves del mapa (`nombres`, `correo`, `telefono`, `foto`) con los IDs del XML. No se crea un adaptador personalizado: un `ViewBinder` carga la foto con Glide.
7. **ListView:** encabezado `ly_header.xml` con `addHeaderView()` y `Toast` al tocar un alumno.
8. **Manejo de errores:** `RestException` mostrado con `SupabaseErrorHandler` (`MaterialAlertDialog`).

> La lista de alumnos es independiente del selector: la tabla `alumnos` no tiene relación con `materias`, como indica la guía.

## Tecnologías

- Android Studio · Kotlin · Material Design 3 (`MaterialAutoCompleteTextView`, `MaterialCardView`)
- [supabase-kt](https://github.com/supabase-community/supabase-kt) (`postgrest-kt`) + Ktor
- Kotlinx Serialization · Coroutines (`lifecycleScope`)
- Glide (fotos de los alumnos)

## Estructura

```
app/src/main/
├── java/com/uteq/software/practicasupabase/
│   ├── InicioActivity.kt          # Pantalla de inicio (LAUNCHER)
│   ├── MainActivity.kt            # Tema 6: selectores + ListView
│   ├── MainActivity2.kt           # Práctica 03
│   ├── data/SupabaseManager.kt    # Cliente de Supabase
│   ├── models/Materia.kt          # Modelo de la tabla materias
│   ├── models/Alumno.kt           # Modelo de la tabla alumnos
│   └── utils/SupabaseErrorHandler.kt
└── res/
    ├── layout/activity_main.xml, item_alumno.xml, ly_header.xml, activity_inicio.xml
    └── values/strings.xml (niveles), colors.xml, themes.xml
```

## Configuración

1. Clona el repositorio y ábrelo en Android Studio.
2. En `local.properties` (no se sube al repositorio) agrega las credenciales de tu proyecto de Supabase:
   ```properties
   SUPABASE_URL=https://<tu-proyecto>.supabase.co
   SUPABASE_KEY=<tu-clave-publicable>
   ```
   Usa la clave **publicable / anon**, nunca la `service_role`.
3. En Supabase, ejecuta `supabase_verificacion_y_carga.sql` en el **SQL Editor**. Este script crea o verifica las tablas `alumnos` y `materias`, carga los datos y activa la lectura con RLS.
4. Ejecuta la app con **Run ▶**.

## Base de datos

| Tabla | Columnas |
|---|---|
| `materias` | `id`, `created_at`, `nombre`, `nivel` |
| `alumnos` | `id`, `created_at`, `nombres`, `correo`, `telefono`, `paralelo`, `foto` |

Ambas tablas tienen **RLS activado** con una política de solo lectura (`SELECT`) para el rol `anon`.

---

Docente: Cristian Zambrano Vega, PhD · UTEQ
