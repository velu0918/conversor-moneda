#Conversor de Monedas

Aplicación de consola desarrollada en Java que permite convertir entre diferentes monedas utilizando tasas de cambio en tiempo real.

##Descripción

Este proyecto es un conversor de monedas interactivo que consume la API de ExchangeRate-API para obtener tasas de conversión actualizadas. La aplicación permite convertir entre 5 monedas latinoamericanas y el dólar estadounidense, además de mantener un historial detallado de todas las conversiones realizadas con marca de tiempo.

## Características

- ✅ Conversión en tiempo real entre múltiples monedas
- ✅ Historial de conversiones con fecha y hora
- ✅ Soporte para 5 monedas diferentes (10 pares de conversión)
- ✅ Interfaz de consola intuitiva y fácil de usar
- ✅ Validación de entradas del usuario
- ✅ Manejo robusto de errores
- ✅ API key protegida mediante variables de entorno

## Monedas Soportadas

- 🇺🇸 **USD** - Dólar estadounidense
- 🇦🇷 **ARS** - Peso argentino
- 🇧🇷 **BRL** - Real brasileño
- 🇨🇴 **COP** - Peso colombiano
- 🇧🇴 **BOB** - Boliviano boliviano
- 🇨🇱 **CLP** - Peso chileno

## 🛠️ Tecnologías Utilizadas

- **Java 17+**
- **Gson** - Para parseo de JSON
- **ExchangeRate-API** - API de tasas de cambio
- **java.time** - Para manejo de fechas y horas

## Requisitos Previos

- Java JDK 17 o superior
- Conexión a Internet
- API Key de [ExchangeRate-API](https://www.exchangerate-api.com/)

##  Instalación y Configuración

### 1. Clonar el repositorio

```bash
git clone https://github.com/velu0918/conversor-monedas.git
cd conversor-monedas
```

### 2. Configurar la API Key

Crea un archivo `.env` en la raíz del proyecto:

```bash
API_KEY=tu_clave_api_aqui
```

> **Nota:** Puedes obtener tu API key gratuita en [ExchangeRate-API](https://www.exchangerate-api.com/)

### 3. Agregar la librería Gson

Descarga `gson-2.10.1.jar` y agrégalo al classpath del proyecto, o si usas un IDE como IntelliJ IDEA:

1. `File > Project Structure > Libraries`
2. `+ > Java`
3. Selecciona el archivo JAR de Gson

### 4. Compilar y ejecutar

```bash
javac -cp ".:gson-2.10.1.jar" src/lad/com/alura/conversormoneda/*.java
java -cp ".:gson-2.10.1.jar:src" lad.com.alura.conversormoneda.ConversorApp
```

## 💻 Uso

Al ejecutar la aplicación, verás un menú interactivo con las siguientes opciones:

```
********************************************************
Sea bienvenido/a al Conversor de Moneda =]
********************************************************

1) Dólar >>> Peso argentino
2) Peso argentino >>> Dólar
3) Dólar >>> Real brasileño
4) Real brasileño >>> Dólar
5) Dólar >>> Peso colombiano
6) Peso colombiano >>> Dólar
7) Dólar >>> Boliviano boliviano
8) Boliviano boliviano >>> Dólar
9) Dólar >>> Peso chileno
10) Peso chileno >>> Dólar
11) Ver historial de conversiones
12) Limpiar historial
13) Salir
```

### Ejemplo de conversión:

```
Ingrese el monto a convertir: 100

✓ Conversión exitosa:
El valor 100.00 [USD] corresponde al valor final de =>>> 1405.00 [ARS]
Tasa de conversión aplicada: 14.0500
********************************************************
✓ Conversión guardada en el historial.
```

### Ejemplo de historial:

```
========== HISTORIAL DE CONVERSIONES ==========
Total de conversiones realizadas: 3

1.[15/11/2025 17:30:45] 100.00 USD → 1405.00 ARS (Tasa: 14.0500)
2.[15/11/2025 17:32:10] 50.00 ARS → 3.56 USD (Tasa: 0.0712)
3.[15/11/2025 17:35:22] 200.00 USD → 1122.00 BRL (Tasa: 5.6100)
===================================================
```

## Estructura del Proyecto

```
Conversor/
├── src/
│   └── lad/com/alura/conversormoneda/
│       ├── ConversorApp.java           # Clase principal con menú
│       ├── ServicioAPI.java            # Conexión con la API
│       ├── ConversionMoneda.java       # Lógica de conversión
│       ├── Moneda.java                 # Modelo de moneda
│       └── RegistroConversion.java     # Historial con timestamp
├── .env                                # Variables de entorno (no incluido)
├── .env.example                        # Plantilla de configuración
├── .gitignore                          # Archivos ignorados
└── README.md                           # Este archivo
```

## Seguridad

- La API key se maneja mediante variables de entorno
- El archivo `.env` está incluido en `.gitignore` para evitar exposición
- Nunca compartas tu API key públicamente

## Funcionalidades Implementadas

### Requisitos Básicos
- ✅ Solicitud de conversión a la API
- ✅ Análisis de respuesta JSON
- ✅ Filtrado y visualización de monedas

### Extras Opcionales
- ✅ Historial de conversiones
- ✅ Soporte para múltiples monedas
- ✅ Registros con marca de tiempo usando `java.time`

##Manejo de Errores

La aplicación maneja los siguientes escenarios:

- ❌ Entrada de monto inválido
- ❌ Monto menor o igual a cero
- ❌ Errores de conexión con la API
- ❌ Respuestas inesperadas de la API
- ❌ API key faltante o inválida

## Notas Adicionales

- Las tasas de cambio se actualizan automáticamente con cada conversión
- El historial se mantiene durante la sesión y se limpia al cerrar la aplicación
- Opción para limpiar manualmente el historial durante la ejecución

## Autor/a 

Laura Britos

Desarrollado como parte del programa **Oracle Next Education (ONE)** - Alura Latam

##Licencia

Este proyecto fue desarrollado con fines educativos.

---

⭐ Si este proyecto te fue útil, considera darle una estrella en GitHub