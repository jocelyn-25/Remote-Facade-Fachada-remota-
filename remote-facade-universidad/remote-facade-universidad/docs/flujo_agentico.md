# Flujo agéntico

Se usó un asistente de IA (Claude) en una sola sesión, que asumió estos roles por etapas. No fueron agentes independientes.

| Etapa | Instrucción | Resultado | Verificación |
|---|---|---|---|
| 1. Analista | Definir un caso con muchas llamadas remotas | "Mi resumen" y cambio de contacto | Responde al problema del patrón |
| 2. Diseñador | Separar cliente, fachada, DTO y dominio | Diagramas UML | La fachada no tiene reglas de negocio |
| 3. Programador | Implementar en Java, en español, sin red | Código en `src/main` | Compilación con `javac` |
| 4. Probador | Cubrir éxito, errores y actualización parcial | `PruebasFachada` | 9 pruebas |
| 5. Documentador | README, UML e infografía | Carpeta `docs` | Revisión contra el código |

## Decisiones
- La red se simula con `ProxyRed`, sin sockets ni credenciales.
- Las validaciones quedan en el dominio.
- Sin JUnit, para ejecutar solo con el JDK.

## Revisión del equipo
Antes de entregar: ejecutar el proyecto y anotar aquí los cambios propios.
