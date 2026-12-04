
-Proyecto Biblioteca - 2DAM
Es un apliciación desarrollada en JavaFX para la gestión del catálogo de una biblioteca.
El programa permite al usuario buscar y filtrar libros por sus titulos, autores, generos o disponibilidad.
También permite consultar la ficha de cada libro, gestionar los prestamos y sus devoluciones, así como añadir nuevos libros 
o eliminarlos del catálogo.

-Arquitectura MVC
El proyecto está estructurado siguiendo el patrón Modelo-Vista-Controlador (MVC), dividiendo las responsabilidades en tres 
capas conectadas entre sí:

   Modelo: Contiene las clases Libro y Biblioteca. Se encarga exclusivamente de guardar los datos y 
    aplicar las reglas de negocio como prestar, devolver, agregar o eliminar libros.

   Vista: Contiene las clases VistaPrincipal y VistaNuevoLibro. Lo que hacen es construir la
     interfaz gráfica por código usando layouts y controles y mostrar los datos que le pide el controlador. 

   Controlador: Contiene las clases ControladorPrincipal y ControladorNuevoLibro. Actúa como 
      intermediario: registra todos los eventos de la vista (clics, selecciones, escritura), llama al modelo para modificar 
      los datos y actualiza la vista con los resultados.

¿Qué clases cambiarían si mañana los libros se guardaran en un fichero?
Si se implementara, únicamente habría que modificar la clase Biblioteca.java que está dentro del modelo. 
Las clases de la vista y los controladores no sufrirían ningún cambio, ya que ellos siguen interactuando con los métodos del 
modelo como agregar(), eliminar(), getLibros() sin importarles de dónde salen o cómo se guardan esos datos. 

-Capturas de pantalla
    -Ventana principal con filtro aplicado.
    ![Ventana con filtro](capturas/filtro.png)

    - Menú contextual abierto sobre un libro prestado.
    ![Menú contextual](capturas/contextual.png)

    -Diálogo de nuevo libro con aviso de error:
    ![Diálogo error](capturas/error.png)



-Eventos
| Requisito | Control | Evento o propiedad | Método del controlador | Qué se actualiza en la vista |
| E1 | TextField Búsqueda | addListener | actualizarLista() | Lista y contador |
| E2 | ComboBox y RadioButtons | setOnAction | actualizarLista() | Lista y contador |
| E3 | ListView (Selección)| addListener | actualizarBotonesAccion() | Ficha, menú Libro y menú contextual |
| E4 | Menú Libro (Prestar/Devolver)| setOnAction| prestarSeleccionado()/devolverSeleccionado()| Lista, ficha, menús y barra de estado |
| E5 | Menú Contextual (Eliminar)| setOnAction | eliminarSeleccionado()| Lista, contador, ficha y ComboBox |
| E6 | Menú Archivo (Nuevo libro) | setOnAction| abrirDialogoNuevoLibro()| Se abre el diálogo modal |
| E7 | Menú Archivo (Salir)/Cerrar ventana | setOnAction/setOnCloseRequest|confirmarSalida()|Cierra la aplicación |

-Usabilidad
-U1 y U3 (Distribución): Las acciones generales están en Archivo (Nuevo, Salir), las de préstamo en Libro, y la 
acción destructiva (*Eliminar*) en el menú contextual. Se usan atajos (Ctrl+N, Ctrl+Q).

-U2 (Menú contextual):Se abre con clic derecho sobre la lista. La opción Eliminar está deshabilitada si no hay
 selección.

-Tabla de mensajes de la aplicación:
| Situación | Texto del mensaje | Dónde aparece |
| Error al guardar sin título | "Falta el título. Escríbelo para poder guardar." | Alert (WARNING) |
| Error al guardar sin autor | "Falta el autor. Escríbelo para poder guardar." | Alert (WARNING) |
| Error al guardar duplicado | "El libro '[Título]' de [Autor] ya existe" | Alert (WARNING) |
| Confirmar eliminación | "¿Estás seguro de que quieres eliminar este libro del catálogo?" | Alert (CONFIRMATION) |
| Confirmar salida | "Los datos no se guardan y se perderán al salir." | Alert (CONFIRMATION) |
| Libro prestado/devuelto | "Libro prestado: [Título]"/"Libro devuelto: [Título]" | Barra de estado |
| Libro eliminado | "Libro eliminado." | Barra de estado |

- Tabla de pruebas
| N.º | Acción | Resultado esperado | Resultado obtenido | Incidencia |
| 1 | Escribir «un» en la búsqueda | La lista muestra solo libros con «un» y el contador se actualiza | Correcto | Ninguna |
| 2 | Seleccionar un libro prestado y abrir el menú *Libro* | Prestar deshabilitado y Devolver habilitado | Correcto | Ninguna |
| 3 | Guardar un libro nuevo sin autor | Aviso indicando que falta el autor; el diálogo sigue abierto | Correcto | Ninguna |
| 4 | Cerrar la ventana y cancelar | La aplicación sigue abierta | Correcto | Ninguna |
| 5 | Filtrar por "Disponibles" | Solo se muestran libros en verde (disponibles) | Correcto | Ninguna |
| 6 | Intentar guardar un libro duplicado | Aviso de que el libro ya existe | Correcto | Ninguna |
| 7 | Eliminar un libro | Pide confirmación y desaparece de la lista | Correcto | Ninguna |
| 8 | Añadir un libro nuevo | Aparece en la lista y se actualiza el ComboBox | Correcto | Ninguna |