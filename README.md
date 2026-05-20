# Implementación de Operaciones CRUD en Sistemas de Gestión de Bases de Datos

Una empresa fintech necesita un sistema robusto para manejar datos de clientes y transacciones. El sistema debe soportar operaciones CRUD (Crear, Leer, Actualizar, Eliminar) en bases de datos SQL y NoSQL. Es crucial que el sistema maneje eficientemente la definición y manipulación de datos para asegurar la integridad y disponibilidad de la información.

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

### Fase 1: Definición del Esquema de Datos

**Objetivo:** Definir el esquema de datos necesario para almacenar información de clientes y transacciones.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Identifica las entidades necesarias para el sistema (ej. Cliente, Transacción).
- Define los atributos de cada entidad.
- Establece las relaciones entre entidades.

**Entregable:** Documento que describe el esquema de datos con entidades, atributos y relaciones.

<details>
<summary>Pistas de conocimiento</summary>

- Piensa en los datos que necesitas para representar un cliente y una transacción.
- Considera cómo se relacionan las entidades entre sí.

</details>

### Fase 2: Implementación de Operaciones CRUD en Base de Datos SQL

**Objetivo:** Implementar las operaciones CRUD para la base de datos SQL.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Crea las tablas necesarias en la base de datos SQL.
- Implementa las operaciones CRUD para la entidad Cliente.
- Implementa las operaciones CRUD para la entidad Transacción.

**Entregable:** Código que implementa las operaciones CRUD en la base de datos SQL.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda manejar correctamente las relaciones entre tablas.
- Asegúrate de que las operaciones CRUD sean eficientes y seguras.

</details>

### Fase 3: Implementación de Operaciones CRUD en Base de Datos NoSQL

**Objetivo:** Implementar las operaciones CRUD para la base de datos NoSQL.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Crea las colecciones necesarias en la base de datos NoSQL.
- Implementa las operaciones CRUD para la entidad Cliente.
- Implementa las operaciones CRUD para la entidad Transacción.

**Entregable:** Código que implementa las operaciones CRUD en la base de datos NoSQL.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda que en NoSQL las relaciones son más flexibles.
- Asegúrate de que las operaciones CRUD sean eficientes y seguras.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué son las operaciones CRUD y por qué son importantes en un sistema de gestión de bases de datos?
- **paraQueSirve**: ¿Para qué sirve definir un esquema de datos antes de implementar las operaciones CRUD?
- **comoSeUsa**: ¿Cómo se usan las operaciones CRUD en la fase de implementación de la base de datos SQL?
- **erroresComunes**: ¿Qué errores comunes se deben evitar al implementar las operaciones CRUD en bases de datos SQL y NoSQL?

## Criterios de Evaluacion

- Definición clara del esquema de datos con entidades, atributos y relaciones.
- Implementación correcta de operaciones CRUD en base de datos SQL.
- Implementación correcta de operaciones CRUD en base de datos NoSQL.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
