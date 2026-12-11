# Remote Facade (Fachada remota) — Plataforma universitaria

## Problema
La pantalla "Mi resumen" de la aplicación móvil necesita los datos del estudiante, sus materias, créditos y promedio. Si el cliente usara los objetos del dominio por red, cada getter sería un viaje: 4 datos del estudiante, 3 por cada materia (9) y 2 cálculos, es decir, al menos 15 llamadas. Con 100 ms por viaje serían 1.5 s.

## Solución
Remote Facade ofrece una interfaz de **grano grueso** sobre objetos de **grano fino**. `consultarResumen` devuelve todo en un viaje (100 ms simulados). La cifra de 15 llamadas es una estimación; el programa no implementa la versión sin fachada.

## Responsabilidades
| Elemento | Responsabilidad |
|---|---|
| `AplicacionMovil` | Cliente. Solo conoce la interfaz remota y los DTO |
| `FachadaEstudiante` | Contrato remoto |
| `FachadaEstudianteImpl` | Busca, delega en el dominio y traduce errores. Sin reglas de negocio |
| `EnsambladorResumen` | Convierte dominio a DTO |
| `ProxyRed` | Simula la red (cuenta viajes y serializa). No es parte esencial del patrón |
| `Estudiante`, `Materia` | Reglas de negocio |

## Diferencias
- **Facade (GoF):** simplifica un subsistema. **Remote Facade:** además existe para reducir viajes por la red.
- **DTO:** son los datos que viajan. **Remote Facade:** es el punto de entrada que los entrega y recibe.

## Ventajas y limitaciones
- Menos latencia, menor acoplamiento y actualización de contacto completa o nada.
- Puede traer datos que el cliente no usa.
- Si se agrega un método por cada pantalla o se le meten reglas, se vuelve un "objeto dios".
- En memoria, sin red real, no aporta rendimiento: aquí la latencia es solo simulada.
- No maneja concurrencia, autenticación ni transacciones.

## Ejecución (JDK 17 o superior)
- Linux/macOS: `./ejecutar.sh`
- Windows: `ejecutar.bat`

Compila, corre las 9 pruebas y la demostración (respuesta correcta y errores controlados).

## Estructura
```
src/main/java/universidad/
  Main.java      demostración
  cliente/       AplicacionMovil
  fachada/       contrato, implementación y ensamblador
  remoto/        ProxyRed y ErrorRemoto
  dto/           objetos de transferencia
  dominio/       Estudiante, Materia, repositorio
src/test/java/universidad/PruebasFachada.java
docs/flujo_agentico.md
docs/infografia_patron.png
docs/uml/        fuentes .puml y exportaciones .svg
```

## Diagramas
![Clases](docs/uml/clases.svg)
![Secuencia](docs/uml/secuencia.svg)
