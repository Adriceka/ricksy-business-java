# RICKSY BUSSINESS

# ÍNDICE
<ul>
<li><a href='#introduccion'>Introducción</a></li>
<li><a href='#manual'>Manual</a></li>
<li><a href='#metodologia'>Metodología</a></li>
<li><a href='#diseno'>Diseño</a></li>
</ul>

## <div id='introduccion'>Introducción</div>

Adrián González González - <a href='https://github.com/Adriceka'>@Adriceka</a>

Este proyecto consiste en desarrollar un sistema de gestión para un mercado de zapatillas deportivas. El sistema modela un `Item` tipo `Sneaker` con `Bid`, `Ask` y `Sale`, y permite aplicar criterios para filtrar y seleccionar:
- pujas (`Bids`)
- ofertas de venta (`Asks`)
- última venta (`LastSale`)
- máximos y mínimos
- filtros por talla (`Size`)
- combinaciones de criterios (`AndCriteria`, `Min`, `Max`)

## <div id='manual'>Manual</div>

#### Instalación

Asegúrate de tener instalados **Java** y **Maven** en tu sistema.  
Descarga el proyecto desde GitHub y accede a la carpeta del repositorio:

```bash
git clone https://github.com/Adriceka/Stock-java.git
cd Stock-java
```

#### Construcción del Proyecto

Este proyecto utiliza **Maven** como gestor de dependencias y herramienta de construcción. Comprueba tu instalación con:

```bash
mvn --version
```

Para compilar el proyecto:

```bash
mvn clean compile
```

#### Ejecutar las Pruebas

Para ejecutar todos los tests unitarios:

```bash
mvn test
```

Para generar un informe de pruebas con Surefire:

```bash
mvn surefire-report:report
```