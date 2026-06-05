![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 Primera Evaluación Sumativa Semana 3 – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto
- **Nombre completo:** Rodrigo Humberto Leiva Gómez
- **Sección:** 001_A
- **Carrera:** Analista Programador Computacional
- **Sede:** Campus Virtual 

---

## 📘 Descripción general del sistema
Este proyecto corresponde a la Primera Evaluación Sumativa de la asignatura *Desarrollo Orientado a Objetos I* correspondiente a la semana 3.
Está conformado por un programa que busca organizar y estructurar la información de una empresa llamada "Llanquihue Tour" para evitar información duplicada y desorganizada, la gestión manual de los registros, la falta de roles diferenciadores y la poca reutilización de estructuras.

Para resolver dichos problemas se han definido clases con atributos, se han establecido relaciones de composición entre clases, se han implementado clases heredadas para reutilizar código; todo esto bajo el principio de encapsulamiento, permitiendo mantener los atributos privados, pero entregando métodos públicos para leerlos o modificarlos de forma controlada.

---

## 🧱 Estructura general del proyecto

```plaintext
📁 src/
├── app/         # Clase principal con el método main
├── model/       # Clases de dominio (Persona, Empleado, Turista, Edad, Rut y Dirección)
````
La clase base Persona define el atributo "nombre", "edad" en relación de composición con la clase Edad, "rut" siguiendo la misma lógica con la clase Rut y "direccion" con la clase Direccion.
Además, se han creado dos clases heredadas: Empleado y Turista. Estas se nutren de los atributos entregados por Persona, pero cada una introduce nuevos atributos a considerar para la empresa.
La clase Empleado se centra en entregar el cargo del dependiente y la clase Turista en definir la ruta del tour y el tipo de servicio contratado.

---



## ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

```bash
git clone https://github.com/rohulego/DOO_1_SUMATIVA_1_RODRIGO_LEIVA.git
```

2. Abre el proyecto en IntelliJ IDEA.

3. Verifica que los archivos `.txt` estén correctamente ubicados.

4. Ejecuta el archivo `Main.java` desde el paquete `app`.

5. Sigue las instrucciones en consola o en la interfaz gráfica (si corresponde).


---

**Repositorio GitHub:** \[https://github.com/rohulego/DOO_1_SUMATIVA_1_RODRIGO_LEIVA]
**Fecha de entrega:** \[05/06/2026]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Evaluación Final Transversal EFT



