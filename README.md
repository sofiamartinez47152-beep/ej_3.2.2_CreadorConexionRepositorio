# Ejercicio 3.2.2 - Creador de Conexiones a Repositorios de Archivos
## Contexto del Problema
- Una aplicación de escritorio permite almacenar archivos multimedia ya sea en el disco local o en un servidor en la nube, requiriendo un punto de creación unificado para los servicios de almacenamiento según la preferencia del usuario.
## Objetivo
- Aplicar el patrón Factory Method para encapsular la lógica de selección y construcción de objetos con interfaces similares pero comportamientos subyacentes distintos.
### Requisitos funcionales:
* Proveer una interfaz de almacenamiento genérica que declare métodos para guardar y recuperar archivos.
* Implementar creadores específicos para almacenamiento local y almacenamiento en la nube que devuelvan su respectivo conector configurado.
### Restricciones técnicas:
* La lógica que decide qué creador instanciar debe estar separada de la lógica de negocio que gestiona los archivos.
* Cada creador concreto debe sobrescribir el método de fábrica de la clase base para retornar el conector adecuado.
# Salida por Consola
<img width="865" height="377" alt="image" src="https://github.com/user-attachments/assets/89d403a0-9e7c-42cd-b631-a4ca43bd460a" />
