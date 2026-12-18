# Kata6

### 👥 Autor
[Enrique Sosa Ojeda](https://github.com/Enric1005)

## 1. Objetivo de la entrega

Proyecto Java para practicar el uso de bases de datos de MySQL y SQLite. El programa lee las personas almacenadas en una base de datos SQLite y las copia a una base de datos MySQL, y después las vuelve a leer desde MySQL y las muestra por consola.

La clase de dominio es `Person`, que contiene los atributos `id`, `name` y `birthday`. Las diferencias de SQL entre motores se aíslan en dialectos, de modo que el almacén de datos es el mismo para ambos.

## 2. Cómo compilar y ejecutar

1. Con Docker en marcha, arrancar MySQL y Adminer desde la raíz del proyecto:

```bash
docker compose up -d
```

2. Definir las variables de entorno `MYSQL_USER` y `MYSQL_PASSWORD` con las credenciales del usuario de MySQL definidas en `docker-compose.yaml`.
3. **Desde IntelliJ IDEA:** abrir la carpeta del proyecto y ejecutar `Main` con el botón ▶ junto al método `main`.

La base de datos de origen es `db/sqlite/people.db`. Adminer, para consultar MySQL desde el navegador, queda disponible en `http://localhost:8080`.

## 3. Dependencias y versión de JDK

- JDK: Oracle OpenJDK 27
- Gestor de dependencias: Maven
- MySQL Connector/J 26.10.0
- SQLite JDBC 3.54.1.0
- Docker con Docker Compose
- Imágenes: `mysql:8.4` y `adminer`

## 4. Estructura de la entrega y clases principales

```
kata6/
├── src/main/java/software/ulpgc/katas/
│   ├── architecture/
│   │   ├── Person.java
│   │   └── PersonStore.java
│   └── infrastructure/
│       ├── dialects/
│       │   ├── MySqlDialect.java
│       │   └── SqliteDialect.java
│       ├── Main.java
│       ├── SqlDialect.java
│       └── SqlPersonStore.java
├── db/
│   └── sqlite/people.db
├── docker-compose.yaml
├── pom.xml
├── .gitignore
└── README.md
```

- **`Person`** (`architecture`): `record` con `id`, `name` y `birthday`.
- **`PersonStore`** (`architecture`): interfaz con las operaciones de lectura, escritura y borrado de personas.
- **`SqlDialect`** (`infrastructure`): interfaz con las sentencias SQL que cambian de un motor a otro (crear tabla, insertar o actualizar, borrar).
- **`SqliteDialect`** y **`MySqlDialect`** (`dialects`): implementan las sentencias de cada motor.
- **`SqlPersonStore`** (`infrastructure`): implementa `PersonStore` con JDBC. Trabaja con transacciones y guarda con inserción o actualización, según el dialecto.
- **`Main`**: abre los dos almacenes, copia las personas de SQLite a MySQL y las muestra.

Paquete base: `software.ulpgc.katas`.

## 5. Flujo Git usado

- **Ramas:** `master`.
- **Proceso:** el trabajo y los commits se realizaron en `master` y se subieron a GitHub.

## 6. Vídeo explicativo

▶️ [Ver vídeo](https://www.youtube.com/watch?v=nIIV6UcRRuc)
