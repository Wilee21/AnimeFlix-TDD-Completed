# AnimeFlix TDD Completed

##  Descripción del proyecto

AnimeFlix es una aplicación desarrollada como ejercicio de **Desarrollo Guiado por Pruebas (TDD - Test Driven Development)**. El proyecto implementa un sistema de registro de usuarios para una plataforma de streaming de anime, aplicando principios de calidad de software, pruebas unitarias y medición de cobertura de código.

El objetivo principal es demostrar la correcta implementación de reglas de negocio mediante pruebas automatizadas utilizando JUnit y JaCoCo.

---

##  Funcionalidades implementadas

El sistema permite registrar usuarios validando las siguientes reglas:

* ✅ Registro exitoso de usuarios válidos.
* ❌ Rechazo de usuarios nulos.
* ❌ Restricción para menores de edad.
* ❌ Validación de edades inválidas (>120 años).
* ❌ Bloqueo de usuarios marcados como restringidos.
* ❌ Prevención de correos electrónicos duplicados.

---

##  Arquitectura del proyecto

El proyecto sigue una arquitectura simple basada en capas:

```text
src
├── main
│   └── java
│       └── edu.unisabana.tyvs
│           ├── domain.model
│           │   ├── User.java
│           │   └── RegistrationResult.java
│           └── domain.service
│               └── AnimeFlixRegistry.java
│
└── test
    └── java
        └── edu.unisabana.tyvs
            └── domain.service
                └── AnimeFlixRegistryTest.java
```

---

##  Pruebas unitarias

Las pruebas fueron desarrolladas siguiendo la metodología **TDD (Red → Green → Refactor)**.

### Casos de prueba implementados

| Prueba                      | Descripción                  |
| --------------------------- | ---------------------------- |
| shouldRegisterValidUser     | Verifica el registro exitoso |
| shouldRejectNullUser        | Rechaza usuarios nulos       |
| shouldRejectUnderageUser    | Rechaza menores de edad      |
| shouldRejectAgeOver120      | Rechaza edades inválidas     |
| shouldRejectBlockedUser     | Rechaza usuarios bloqueados  |
| shouldRejectDuplicatedEmail | Evita correos duplicados     |

---

##  Tecnologías utilizadas

* Java 8+
* Maven
* JUnit 4
* JaCoCo
* IntelliJ IDEA

---

##  Instalación y ejecución

Se recomienda abrir el proyecto utilizando **IntelliJ IDEA**.

### 1. Clonar el repositorio

```bash
git clone https://github.com/Wilee21/AnimeFlix-TDD-Completed.git
cd AnimeFlix-TDD-Completed
```

### 2. Ejecutar las pruebas unitarias

```bash
mvn clean test
```

Este comando compila el proyecto y ejecuta todas las pruebas automatizadas.

### 3. Generar reporte de cobertura

```bash
mvn jacoco:report
```

El reporte HTML se genera en:

```text
target/site/jacoco/index.html
```

Abra este archivo en el navegador para visualizar el porcentaje de cobertura del proyecto.

---

##  Cobertura de código

El proyecto utiliza **JaCoCo** para medir la cobertura de pruebas unitarias y verificar que las reglas de negocio estén completamente validadas.

Métricas evaluadas:

* Cobertura de líneas.
* Cobertura de métodos.
* Cobertura de ramas.
* Cobertura de clases.

---

##  Metodología TDD aplicada

El desarrollo siguió el ciclo:

1. **Red:** escribir una prueba que falle.
2. **Green:** implementar el código mínimo para pasar la prueba.
3. **Refactor:** mejorar el código manteniendo las pruebas exitosas.

---

##  Autor

**Juan Sebastián Cuervo**
Universidad de La Sabana

---

## 📄 Licencia

Este proyecto fue desarrollado con fines académicos y educativos.
