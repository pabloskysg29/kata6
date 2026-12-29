# Kata 6 - Persistencia con SQLite

## Ingeniería de Software II - ULPGC


## Objetivo

Incorporar persistencia mediante SQLite a una aplicación Java,
manteniendo la lógica de negocio independiente del origen de los datos
mediante una arquitectura de puertos y adaptadores.

## Tecnologías

- Java 27
- Maven
- SQLite
- SQLite JDBC 3.54.1.0
- IntelliJ IDEA

## Arquitectura

- `UserReader`: puerto de salida común para la lectura de usuarios.
- `MemoryUserReader`: adaptador de lectura desde memoria.
- `SqliteUserReader`: adaptador de persistencia mediante SQLite.
- `UserService`: servicio encargado de generar el informe.
- `UserTransformer`: transformación y filtrado de usuarios.
- `Main`: selección del adaptador y ejecución de la aplicación.
- `users.sql`: script de creación e inicialización de la base de datos.

## Compilación

```bash
mvn clean compile
```

## Ejecución con SQLite

Crear la base de datos desde la raíz del proyecto:

```bash
sqlite3 users.db < users.sql
```

Ejecutar la clase `Main` desde IntelliJ IDEA sin argumentos,
o mediante Maven:

```bash
mvn compile exec:java -Dexec.mainClass=software.ulpgc.katas.Main
```

## Ejecución en memoria

Ejecutar `Main` con el argumento `--memory`,
o mediante Maven:

```bash
mvn compile exec:java -Dexec.mainClass=software.ulpgc.katas.Main -Dexec.args=--memory
```

## Resultado esperado

```text
Usuarios: 4
Mayores de edad: 3
Nombres: [Alba, Carla, Diego]
```

## Verificación

Se ha comprobado:

- La creación y consulta de la base de datos SQLite.
- La obtención del mismo resultado mediante ambos adaptadores.
- La gestión de errores cuando la base de datos no está disponible.
- El funcionamiento correcto tras restaurar la base de datos.
- La independencia del dominio respecto a la infraestructura.

## Vídeo explicativo

https://youtu.be/mKD0gCwDO-I

## Autor

Pablo Santana González

Universidad de Las Palmas de Gran Canaria