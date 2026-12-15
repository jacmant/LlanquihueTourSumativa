# 🏔️ Llanquihue Tour – Interfaces, polimorfismo y estructuras dinámicas (Semana 8)

## 👤 Autor del proyecto

- **Nombre completo:** José Amaro Cárdenas Manterola
- **Sección:** [Escribe aquí tu sección]
- **Carrera:** Analista Programador Computacional
- **Sede:** Online

---

## 📘 Descripción general del sistema

Prototipo en Java para **Llanquihue Tour**, agencia de turismo ubicada en Llanquihue (Región de Los Lagos). En esta versión el sistema deja de manejar solo personas y pasa a gestionar **distintas entidades de la agencia** (guías turísticos, clientes, colaboradores externos y vehículos) desde **una misma colección**.

Para lograrlo se aplican estos conceptos:

- **Interfaz** (`Registrable`): un contrato común que obliga a toda entidad a tener su propio `mostrarResumen()`.
- **Herencia**: `GuiaTuristico`, `Cliente` y `ColaboradorExterno` heredan de la clase abstracta `Persona`.
- **Polimorfismo**: una sola lista `ArrayList<Registrable>` guarda objetos de clases distintas y se recorre de forma uniforme.
- **`instanceof`**: durante el recorrido se identifica el tipo real de cada objeto para aplicar lógica específica.
- **Interfaz gráfica** con `JOptionPane`: permite ingresar nuevas entidades y ver todos los registros.

---

## 🧱 Estructura del proyecto

```
📁 src/
├── model/
│   ├── Registrable.java          # Interfaz: contrato común con mostrarResumen()
│   ├── Persona.java              # Clase base abstracta: nombre, rut, edad y dirección
│   ├── Direccion.java            # Composición: calle, ciudad y región
│   ├── GuiaTuristico.java        # Hereda de Persona: idioma y tarifa por hora
│   ├── Cliente.java              # Hereda de Persona: tour contratado
│   ├── ColaboradorExterno.java   # Hereda de Persona: empresa y servicio que presta
│   └── Vehiculo.java             # Implementa Registrable: patente, tipo y capacidad
├── data/
│   └── GestorEntidades.java      # Colección ArrayList<Registrable> y recorrido con instanceof
└── ui/
    └── Main.java                 # Clase principal: menú gráfico con JOptionPane
```

---

## 🧩 Clases e interfaces utilizadas

| Elemento | Tipo | Paquete | Descripción |
|---|---|---|---|
| `Registrable` | Interfaz | `model` | Declara `mostrarResumen()`, el contrato común de todas las entidades |
| `Persona` | Clase abstracta | `model` | Base de las personas. Implementa `Registrable` y valida el RUT (módulo 11) |
| `Direccion` | Clase | `model` | Calle, ciudad y región (composición dentro de `Persona`) |
| `GuiaTuristico` | Clase | `model` | Guía con idioma y tarifa por hora. Hereda de `Persona` |
| `Cliente` | Clase | `model` | Cliente con el tour que contrató. Hereda de `Persona` |
| `ColaboradorExterno` | Clase | `model` | Proveedor externo con empresa y servicio. Hereda de `Persona` |
| `Vehiculo` | Clase | `model` | Vehículo con patente, tipo y capacidad. No es persona, pero implementa `Registrable` |
| `GestorEntidades` | Clase | `data` | Guarda todo en un `ArrayList<Registrable>` y genera el listado diferenciando por tipo con `instanceof` |
| `Main` | Clase | `ui` | Menú gráfico para ingresar y visualizar entidades |

### Jerarquía

```
Registrable (interfaz)
├── Persona (abstracta)
│   ├── GuiaTuristico
│   ├── Cliente
│   └── ColaboradorExterno
└── Vehiculo
```

---

## ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

```
git clone https://github.com/jacmant/LlanquihueTourSumativa.git
```

2. Abre el proyecto en IntelliJ IDEA (**JDK 17 o superior**, porque se usa `instanceof` con patrón).

3. Ejecuta la clase principal `Main.java` desde el paquete `ui` (clic derecho → *Run 'Main.main()'*).

**Por terminal** (desde la raíz del proyecto):

```
javac -encoding UTF-8 -d out src/model/*.java src/data/*.java src/ui/*.java
java -cp out ui.Main
```

---

## 🖥️ Cómo se usa

Al ejecutar el programa se abre un menú con estas opciones:

- **Nuevo guía:** pide nombre, RUT, edad, dirección, idioma y tarifa por hora.
- **Nuevo vehículo:** pide patente, tipo y capacidad.
- **Nuevo colaborador:** pide nombre, RUT, edad, dirección, empresa y servicio.
- **Ver registros:** muestra todas las entidades guardadas (también las imprime por consola).
- **Salir:** cierra el programa.

El sistema parte con cuatro registros de ejemplo y valida los datos ingresados: no acepta campos vacíos, números inválidos ni RUT con dígito verificador incorrecto.

---

## 📋 Salida esperada (opción "Ver registros")

```
[Guía] Luis Soto | Idioma: Inglés
   -> Disponible para tours en Inglés
[Cliente] Camila Vargas | Tour: Paseo lacustre
   -> Confirmar reserva: Paseo lacustre
[Colaborador] Marta Rojas | Empresa: Transportes Lago Sur | Servicio: Traslados
   -> Coordinar con Transportes Lago Sur
[Vehículo] Minibús | Patente: ABCD12 | Capacidad: 18
   -> Apto para grupos grandes
```

La primera línea de cada entidad sale de `mostrarResumen()` (común a todas). La línea con `->` depende del tipo real del objeto y se obtiene con `instanceof`.

---

**Repositorio GitHub:** [https://github.com/jacmant/LlanquihueTourSumativa](https://github.com/jacmant/LlanquihueTourSumativa)

**Fecha de entrega:** [Escribe aquí la fecha de entrega]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Desarrollo Orientado a Objetos I
