# Implementación de Operaciones CRUD en Sistemas de Gestión de Bases de Datos

El sistema de gestión de usuarios de una aplicación financiera requiere la implementación de operaciones CRUD (Crear, Leer, Actualizar, Eliminar) en bases de datos SQL y NoSQL. El objetivo es asegurar que los datos de los usuarios se almacenen, recuperen, actualicen y eliminen de manera eficiente y segura.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Construir operaciones CRUD en Bases de Datos |
| **Nivel** | junior-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 4-6 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: JDK 17+, Maven 3.9+, IDE con soporte Java.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Ejecuta `mvn compile` en la raíz. Si no hay errores, estás listo.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Definición del Modelo de Datos

**Objetivo:** Definir la estructura de datos necesaria para almacenar la información de los usuarios en bases de datos SQL y NoSQL.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Identifica los atributos necesarios para representar un usuario en el sistema.
- Diseña el esquema de la base de datos SQL que incluya las tablas y relaciones necesarias.
- Diseña la estructura de la base de datos NoSQL que incluya las colecciones y documentos necesarios.

**Entregable:** Documento que describe el esquema de la base de datos SQL y la estructura de la base de datos NoSQL.

<details>
<summary>Pistas de conocimiento</summary>

- Considera la normalización de datos en la base de datos SQL.
- Piensa en cómo representar las relaciones en la base de datos NoSQL.

</details>

### Fase 2: Implementación de Operaciones CRUD en Base de Datos SQL

**Objetivo:** Implementar las operaciones CRUD para la base de datos SQL.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Crea las consultas SQL necesarias para realizar las operaciones CRUD.
- Asegúrate de manejar los errores y validaciones necesarias para cada operación.

**Entregable:** Código que implementa las operaciones CRUD en la base de datos SQL.

<details>
<summary>Pistas de conocimiento</summary>

- Utiliza transacciones para asegurar la consistencia de los datos.
- Considera la validación de datos antes de realizar las operaciones.

</details>

### Fase 3: Implementación de Operaciones CRUD en Base de Datos NoSQL

**Objetivo:** Implementar las operaciones CRUD para la base de datos NoSQL.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Crea las consultas necesarias para realizar las operaciones CRUD en la base de datos NoSQL.
- Asegúrate de manejar los errores y validaciones necesarias para cada operación.

**Entregable:** Código que implementa las operaciones CRUD en la base de datos NoSQL.

<details>
<summary>Pistas de conocimiento</summary>

- Utiliza índices para mejorar el rendimiento de las consultas.
- Considera la consistencia de los datos al realizar las operaciones.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es un esquema de base de datos y por qué es importante?
- **paraQueSirve**: ¿Para qué sirven las operaciones CRUD en un sistema de gestión de bases de datos?
- **comoSeUsa**: ¿Cómo se implementan las operaciones CRUD en bases de datos SQL y NoSQL?
- **erroresComunes**: ¿Cuáles son los errores comunes al implementar operaciones CRUD y cómo se pueden evitar?

## Criterios de Evaluacion

- Definir correctamente el esquema de la base de datos SQL y la estructura de la base de datos NoSQL.
- Implementar las operaciones CRUD en la base de datos SQL.
- Implementar las operaciones CRUD en la base de datos NoSQL.
- Manejar los errores y validaciones necesarias para cada operación CRUD.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
