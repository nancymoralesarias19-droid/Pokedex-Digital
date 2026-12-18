# Pokédex Digital

**Proyecto final de Programación II**  
Aplicación web desarrollada con **Java, Spring Boot, Maven, Thymeleaf, MongoDB Atlas y PokéAPI**.

## Descripción

Permite consultar Pokémon por nombre o número, visualizar imágenes, tipos y estadísticas, guardar favoritos, revisar consultas anteriores y descubrir una selección aleatoria de Pokémon por tipo. Los datos de Pokémon proceden de PokéAPI y los datos personales de favoritos e historial se almacenan en MongoDB Atlas.

## Tecnologías

- Java 25 (versión de compilación configurada en el proyecto).
- Spring Boot 4.1.3 y Spring MVC.
- Maven y Maven Wrapper (`mvnw.cmd`).
- Thymeleaf, HTML y CSS.
- Spring Data MongoDB y MongoDB Atlas.
- PokéAPI para las consultas externas.

## Requisitos para ejecutar

- JDK compatible con la configuración de compilación (Java 25 o superior compatible).
- Conexión a Internet para PokéAPI y MongoDB Atlas.
- Un clúster de MongoDB Atlas al que el usuario tenga acceso.
- Windows con PowerShell para los comandos mostrados a continuación.

## Configuración de MongoDB Atlas

La conexión se obtiene de la variable de entorno `MONGODB_URI`. **Nunca introduzcas la contraseña dentro del código, del README ni del repositorio público.**

En `src/main/resources/application.properties` se utiliza:

```properties
spring.mongodb.uri=${MONGODB_URI}
```

El documento de la asignatura pide que la base de datos se llame **`ProyectoPrograII`**. **Comprueba** el valor de `spring.mongodb.database` en `application.properties` y ajústalo a ese nombre si todavía figura `pokedex`:

```properties
spring.mongodb.database=ProyectoPrograII
```

Este cambio requiere verificar en MongoDB Atlas que las colecciones y registros se encuentren en la base de datos correcta; cambiar el nombre no migra automáticamente los datos antiguos.

En PowerShell, la persona que ejecuta el proyecto debe configurar `MONGODB_URI` localmente con su propia cadena de conexión de Atlas, sin compartirla. Si la variable ya está guardada en el perfil de Windows, cargarla en la terminal actual:

```powershell
$env:MONGODB_URI = [Environment]::GetEnvironmentVariable("MONGODB_URI", "User")
```

Si no está configurada, consultar el panel de Atlas para obtener la cadena y establecerla de forma privada antes de ejecutar Maven.

## Cómo ejecutar

Abrir la terminal en la carpeta raíz del proyecto (donde está `pom.xml`).

**Iniciar la aplicación:**

```powershell
.\mvnw.cmd spring-boot:run
```

Cuando el registro indique `Started PokedexApplication`, abrir en el navegador:

- Inicio: `http://localhost:8080/`
- Favoritos: `http://localhost:8080/mis-favoritos`
- Historial: `http://localhost:8080/historial`
- Aleatorios por tipo: `http://localhost:8080/aleatorios`

Si el puerto 8080 está ocupado, detener la ejecución anterior antes de iniciar otra instancia.

**Compilar y ejecutar pruebas:**

```powershell
.\mvnw.cmd clean verify
```

La prueba de contexto necesita una configuración válida de MongoDB Atlas; no incluir credenciales en los archivos versionados.

## Funcionalidades y pruebas manuales

1. En Inicio, buscar `pikachu` o `25`; comprobar nombre, número, imagen, tipos y estadísticas.
2. Buscar un nombre inexistente y comprobar el mensaje de error.
3. Añadir un Pokémon a favoritos y abrir **Mis favoritos**. Intentar añadirlo nuevamente y comprobar que se rechace el duplicado.
4. Eliminar un favorito desde su tarjeta y comprobar que desaparezca.
5. Buscar `squirtle`, abrir **Historial** y comprobar la fecha y el registro. Pulsar **Ver Pokémon** para consultarlo de nuevo.
6. En **Aleatorios por tipo**, elegir `water`; comprobar que aparecen hasta diez Pokémon sin repeticiones en la misma selección. Volver a generar y abrir la ficha de uno de ellos.
7. Probar la ordenación de favoritos por nombre y por número.

## Arquitectura y patrones de diseño

- **Controladores:** rutas web, parámetros, navegación y selección de plantillas Thymeleaf.
- **Servicios:** coordinan reglas de negocio, favoritos, historial y consulta aleatoria.
- **Repositorios:** `PokemonFavoritoRepository` y `HistorialConsultaRepository` implementan el patrón **Repository** para separar la persistencia MongoDB.
- **Adapter:** `PokeApiAdapter` centraliza las solicitudes HTTP a PokéAPI. La transformación a DTO propios aún es una mejora pendiente.
- **Strategy:** `OrdenFavoritosStrategy`, `OrdenPorNombreStrategy` y `OrdenPorNumeroStrategy`, utilizadas a través de `OrdenFavoritosService`, permiten cambiar el criterio de ordenación de favoritos.
- **Modelos:** `PokemonFavorito` e `HistorialConsulta` representan los documentos de MongoDB.

## Estado y mejoras pendientes

La aplicación incluye las funcionalidades principales descritas arriba, pero **no se debe interpretar esta documentación como afirmación de cumplimiento completo de la rúbrica**. Antes de la evaluación quedan por revisar o ampliar:

- Ficha individual: datos de especie, generación, región asociada, habilidades, peso, altura, movimientos y otras características exigidas.
- Historial: tipos, generación, datos principales completos, filtros por nombre/tipo y paginación.
- Favoritos: mostrar todos los tipos y fecha de incorporación en las tarjetas, confirmación al eliminar y garantía de unicidad en la base de datos.
- Exploración: filtros por tipo y generación, además de la consulta aleatoria ya añadida.
- Nombre requerido de MongoDB Atlas `ProyectoPrograII`, verificando datos y colecciones.
- Validaciones, gestión uniforme de errores y pruebas adicionales.

## Evidencias para la entrega

Se recomienda adjuntar capturas de: búsqueda y ficha, diez Pokémon aleatorios por tipo, favoritos y eliminación, historial con fecha, resultado de `BUILD SUCCESS` y repositorio GitHub. **No mostrar contraseñas, cadenas de conexión ni datos privados en capturas.**

## Autoría

Proyecto académico de Programación II. Repositorio mantenido por `nancymoralesarias19-droid`.

## Fuentes

- [PokéAPI](https://pokeapi.co/)
- [Spring Boot](https://spring.io/projects/spring-boot)
- [Spring Data MongoDB](https://spring.io/projects/spring-data-mongodb)
- [MongoDB Atlas](https://www.mongodb.com/atlas)
- [Thymeleaf](https://www.thymeleaf.org/)
