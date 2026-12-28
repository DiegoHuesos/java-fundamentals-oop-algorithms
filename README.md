# Java Fundamentals, OOP, and Algorithms

Java coursework from *Algoritmos y Programas I* at ITAM. The exercises progress from modeling objects and working with arrays to reading files and building interactive desktop applications with Swing. The course’s Alice 2 worlds are in the [companion visual programming repository](https://github.com/DiegoHuesos/alice2-visual-programming-oop-coursework).

[Projects](#projects) · [Course materials](#course-materials) · [Build and run](#build-and-run) · [OOP index](#oop-index) · [Exercises](#exercises) · [Exams](#exams) · [Archive](#archive)

## Projects

| Project | What to try |
| --- | --- |
| [MyChemistry](https://github.com/DiegoHuesos/java-swing-mychemistry-project) | **Course final project.** Search 118 chemical elements and balance molecular equations in a Java Swing desktop app. The standalone repository includes the user manual, project report and build instructions. |
| [Conecta4](projects/Conecta4/README.md) | Enter two player names and take turns choosing columns until one player connects four marks. The game’s README includes launch instructions and screenshots. |
| [CineITAM](projects/CineITAM/) | Enter the number of adult and child tickets and a film rating. The Swing controller calculates the price and checks whether children can attend. |
| [Sistemas de Ecuaciones](projects/Sistemas%20de%20Ecuaciones/) | Explore Gauss–Jordan elimination and Cramer’s rule, or [run the bundled chemical equation balancer](#chemical-equation-balancer). |

## Course materials

- [Course notes, 2014 (PDF)](docs/Apuntes_Algoritmos_Y_Programas_2014.pdf)
- [Course presentation (PowerPoint)](docs/Presentacion_Algoritmos_Y_Programas.pptx)

| Exercise workbook edition | PDF |
| --- | --- |
| August 2017 | [Part I](docs/workbooks/Ejercicios_Algoritmos_Y_Programas_Agosto_2017_Parte_I.pdf) |
| August 2018 | [Workbook](docs/workbooks/Ejercicios_Algoritmos_Y_Programas_Agosto_2018.pdf) |
| January 2019 | [Part I](docs/workbooks/Ejercicios_Algoritmos_Y_Programas_Enero_2019_Parte_I.pdf) · [Part II](docs/workbooks/Ejercicios_Algoritmos_Y_Programas_Enero_2019_Parte_II.pdf) |

## Build and run

With JDK 8 on your path, try [EjemploArchivos](exercises/file-io/EjemploArchivos/) from the repository root in PowerShell. It reads ten numbers from the included [datos.txt](exercises/file-io/EjemploArchivos/datos.txt). Running from the exercise folder lets Java find the file, and the locale options tell `Scanner` to use a decimal point.

```powershell
Push-Location 'exercises/file-io/EjemploArchivos'
try {
    New-Item -ItemType Directory -Force build | Out-Null
    javac -encoding UTF-8 -d build src/EjemploArchivos.java
    if ($LASTEXITCODE -ne 0) { throw 'Compilation failed' }
    java '-Duser.language=en' '-Duser.country=US' -cp build EjemploArchivos
} finally { Pop-Location }
```

The first entry is `El dato 0 es: 1.0` and the last is `El dato 9 es: 10.0`. See [Running other examples](#running-other-examples) for main classes, encodings, shared sources and Eclipse setup.

## OOP index

| Concept | Where to look |
| --- | --- |
| Encapsulation | [CuentaBancaria.java](exercises/oop/CuentaBancaria/src/CuentaBancaria.java) keeps the balance private and exposes it through `getSaldo()`. |
| Constructor overloading | [CuentaBancaria.java](exercises/oop/CuentaBancaria/src/CuentaBancaria.java) has a no-argument constructor and a constructor that calls `this()` before setting the account details. |
| Relationships between objects | [AgenciaAutomotriz.java](exercises/oop/AgenciaAutomotriz/src/AgenciaAutomotriz.java) holds an array of cars. [Conecta4.java](projects/Conecta4/src/Conecta4.java) creates two players to keep track of a game. |
| Inheritance | [VistaConecta4Tablero](projects/Conecta4/src/VistaConecta4Tablero.java) extends Swing’s `JFrame`, and [ControladorConecta4Tablero](projects/Conecta4/src/ControladorConecta4Tablero.java) extends the view. |
| Interfaces and events | In [ControladorCine.java](projects/CineITAM/src/ControladorCine.java), the inner class implements `ActionListener`. Clicking the button calls its `actionPerformed` method to calculate the ticket total. |

## Exercises

### Object-oriented modeling

<details>
<summary>Browse 23 exercises</summary>

| Folder | What it contains |
| --- | --- |
| [AgenciaAutomotriz](exercises/oop/AgenciaAutomotriz/) | Models cars and dealership sales using an array of vehicles. |
| [AndaEnBici](exercises/oop/AndaEnBici/) | Models a bicycle and exercises its behavior from the console. |
| [Automoviles](exercises/oop/Automoviles/) | Models an automobile and exercises it with console input. |
| [Banco](exercises/oop/Banco/) | Defines a card class for a bank modeling exercise. |
| [Calculadora](exercises/oop/Calculadora/) | Provides basic and trigonometric calculators and includes ArrayList practice. |
| [CuentaBancaria](exercises/oop/CuentaBancaria/) | Models a bank account and demonstrates its operations. |
| [Cuidamos tu salud S.A.  de C.V](exercises/oop/Cuidamos%20tu%20salud%20S.A.%20%20de%20C.V/) | Models doctors and a hospital using an ArrayList. |
| [Curso](exercises/oop/Curso/) | Defines a course class for an object-oriented exercise. |
| [DatosAlumnos](exercises/oop/DatosAlumnos/) | Models student records and reads student information from the console. |
| [Estacionamiento](exercises/oop/Estacionamiento/) | Models a parking lot with vehicle objects and a two-dimensional array. |
| [Estacionamiento1](exercises/oop/Estacionamiento1/) | Contains a second parking-lot exercise that stores vehicles in a two-dimensional array. |
| [Estudio1](exercises/oop/Estudio1/) | Constructs a Celular object and prints its default brand and year. |
| [Fiesta](exercises/oop/Fiesta/) | Models a party and its guests using an array. |
| [FiestaLupita](exercises/oop/FiestaLupita/) | Contains another party and guest-list exercise using an array. |
| [Fruteria](exercises/oop/Fruteria/) | Models fruit and demonstrates a fruit-shop scenario. |
| [GaleriaDeArte](exercises/oop/GaleriaDeArte/) | Defines an artwork model for an art gallery exercise. |
| [Geometría](exercises/oop/Geometr%C3%ADa/) | Computes geometric measurements using circle and rectangle models. |
| [HospitalITAM](exercises/oop/HospitalITAM/) | Models a hospital and doctors using arrays and ArrayList. |
| [LEGO](exercises/oop/LEGO/) | Models a LEGO plant and machine states using an array. |
| [Nutriologo](exercises/oop/Nutriologo/) | Models a person and reads data for a nutrition exercise from the console. |
| [TarjetaDeCredito](exercises/oop/TarjetaDeCredito/) | Models a credit card and exercises its operations from the console. |
| [Vivero](exercises/oop/Vivero/) | Models a plant nursery and stores plant objects in an array. |
| [Zoologico](exercises/oop/Zoologico/) | Models a zoo and snakes using a two-dimensional array. |

</details>

### Arrays and collections

<details>
<summary>Browse 9 exercises</summary>

| Folder | What it contains |
| --- | --- |
| [ArreglosLab](exercises/arrays-and-collections/ArreglosLab/) | Practices operations on arrays in a console exercise. |
| [Compania](exercises/arrays-and-collections/Compania/) | Summarizes twelve months of sales and identifies the months with the highest and lowest sales. |
| [Fabrica](exercises/arrays-and-collections/Fabrica/) | Calculates rug material use and pricing with console input and an ArrayList. |
| [Laboratorio](exercises/arrays-and-collections/Laboratorio/) | Computes array unions and removes duplicate values using arrays and ArrayList. |
| [ManejadorArreglos](exercises/arrays-and-collections/ManejadorArreglos/) | Computes sums, averages, extrema and counts above a threshold for an array of sales figures. |
| [ManejadorArreglosIrma](exercises/arrays-and-collections/ManejadorArreglosIrma/) | Demonstrates array operations with generic helpers and ArrayList. |
| [MatricesLaboratorio](exercises/arrays-and-collections/MatricesLaboratorio/) | Processes student data in a matrix-based lab exercise. |
| [Matriz](exercises/arrays-and-collections/Matriz/) | Provides matrix operations and a console driver for generic and numeric matrices. |
| [OficinaGubernamental](exercises/arrays-and-collections/OficinaGubernamental/) | Uses arrays to compare state populations and compute national statistics. |

</details>

### Algorithms

<details>
<summary>Browse 10 exercises</summary>

| Folder | What it contains |
| --- | --- |
| [CadenasManejador](exercises/algorithms/CadenasManejador/) | Practices string processing in an exercise that includes a person model. |
| [CientificoMatematico](exercises/algorithms/CientificoMatematico/) | Models a scientist and evaluates number properties and mathematical functions. |
| [Ejercicio6](exercises/algorithms/Ejercicio6/) | Generates a sum of consecutive odd numbers for a cube using Nicomachus’s identity. |
| [Encriptado](exercises/algorithms/Encriptado/) | Practices text encoding with arrays. |
| [encuestaElecciones](exercises/algorithms/encuestaElecciones/) | Processes election survey inputs from the console. |
| [GravityBox](exercises/algorithms/GravityBox/) | Reorders columns of cubes by sorting their heights in an array. |
| [OperacionesMatematicas](exercises/algorithms/OperacionesMatematicas/) | Runs static mathematical functions with console input. |
| [promCarrera](exercises/algorithms/promCarrera/) | Calculates a degree-program average from console input. |
| [SistemaMeteorológicoNacional](exercises/algorithms/SistemaMeteorol%C3%B3gicoNacional/) | Processes weather information entered through the console. |
| [Tarea](exercises/algorithms/Tarea/) | Sorts an array in ascending order and searches for a value in the sorted array. |

</details>

### File I/O

<details>
<summary>Browse 2 exercises</summary>

| Folder | What it contains |
| --- | --- |
| [Company](exercises/file-io/Company/) | Models company expenses and includes console and file-driven examples that use arrays and matrices. |
| [EjemploArchivos](exercises/file-io/EjemploArchivos/) | Demonstrates reading data from a file with Scanner. |

</details>

### Swing interfaces

<details>
<summary>Browse 5 exercises</summary>

| Folder | What it contains |
| --- | --- |
| [Calc](exercises/swing/Calc/) | Implements a desktop calculator with a Swing view and controller. |
| [CalculadoraGUISWING](exercises/swing/CalculadoraGUISWING/) | Early Swing scaffold. Its main method constructs a titled frame but never shows it. |
| [Calculator](exercises/swing/Calculator/) | Implements another desktop calculator with a Swing view and controller. |
| [ConvertidorMillasAKms](exercises/swing/ConvertidorMillasAKms/) | Converts miles to kilometers through a Swing desktop interface. |
| [ConvertidorUnidadesGUI](exercises/swing/ConvertidorUnidadesGUI/) | Converts inches to centimeters through a desktop interface using Swing and AWT. |

</details>

## Exams

### Assessments

| Folder | What it contains |
| --- | --- |
| [DiegoHD_Examen3](exams/assessments/DiegoHD_Examen3/Examen/) | Contains a nested Eclipse exam project with lottery simulation and array-processing exercises. |
| [Examen](exams/assessments/Examen/) | Collects exam exercises for a lottery simulation and matrix operations using arrays and ArrayList. |
| [Examen2](exams/assessments/Examen2/) | Analyzes words and models a rotisserie menu using arrays and ArrayList. |
| [ExamenDiegoHD](exams/assessments/ExamenDiegoHD/) | Models a tourism package and exercises it with console input. |
| [ExamenFinalDiego](exams/assessments/ExamenFinalDiego/) | Combines an intelligence-agency exercise and a file-processing Swing GUI with matrix operations. |
| [ExamenMildred](exams/assessments/ExamenMildred/) | Adds repeated array values to an ArrayList. |

### Practice

Past exams and review exercises

- [Second midterm, May 2013 (PDF)](docs/practice-exams/Segundo%20Parcial%20-%20May%202013.pdf)
- [Second midterm, December 2014 (PDF)](docs/practice-exams/Segundo%20Parcial%20-%20Dic%202014.pdf)
- [Second midterm, Fall 2016 – Uber (DOCX)](docs/practice-exams/segundo-parcial-uber-2016.docx) models a ride and calculates its fare.
- [Second midterm, Fall 2016 – Pokémon (DOCX)](docs/practice-exams/segundo-parcial-pokemon-2016.docx) models a battle between two objects and updates the winner’s stats.
- [Third midterm review, Spring 2017 (DOCX)](docs/practice-exams/tercer-parcial-repaso-2017.docx) covers ten exercises, including array union, hangman and object modeling.
- [Final exam, Spring 2017 (PDF)](docs/practice-exams/Examen%20final_primavera%202017.pdf)

| Folder | What it contains |
| --- | --- |
| [PracticaExamenFinal](exams/practice/PracticaExamenFinal/) | Pairs an adviser-management Swing GUI with an ordered ArrayList. |
| [Pre-2Examen](exams/practice/Pre-2Examen/) | Compares arrays for exact equality and equality under circular rotation. See the [original exercise prompt (photo)](exams/practice/Pre-2Examen/igualdad-circular.jpeg). |
| [PreExamEstacionamiento](exams/practice/PreExamEstacionamiento/) | Models a parking lot with vehicle and person objects, arrays, and ArrayList. |
| [Repaso3](exams/practice/Repaso3/) | Practices removing duplicate values with arrays and ArrayList. |

## Archive

| Folder | What it contains |
| --- | --- |
| [leeReaccion](archive/leeReaccion/) | Contains Eclipse project configuration for a reaction-reading exercise. |
| [Panaderia](archive/Panaderia/) | Contains Eclipse project configuration for a bakery exercise. |
| [Persona](archive/Persona/) | Contains Eclipse project configuration for a person-modeling exercise. |
| [TareasExtrasDiegoHD](archive/TareasExtrasDiegoHD/) | Collects ZIP archives of extra coursework. |

## Running other examples

Build one folder at a time because several exercises reuse class names. From the repository root, set the first three variables to a row from the table. The script adds any bundled libraries to the classpath and runs the main class from its project folder.

| Project folder | Main class | Source encoding |
| --- | --- | --- |
| `projects/CineITAM` | `CineEjecutable` (graphical desktop) | windows-1252 |
| `projects/Conecta4` | `MainConecta4` (graphical desktop) | UTF-8 |
| `projects/Sistemas de Ecuaciones` | `GaussJordan` | UTF-8 |
| `exams/assessments/DiegoHD_Examen3/Examen` | `PruebaSorteo` | windows-1252 |
| `exercises/swing/ConvertidorUnidadesGUI` | `ConvierteEjecutable` (graphical desktop) | UTF-8 |
| `exercises/oop/Estudio1` | `Celular` | UTF-8 |
| `exercises/arrays-and-collections/Compania` | `EjecutableCompania` (include the helper below) | UTF-8 |

```powershell
$project = 'exercises/oop/Estudio1'
$main = 'Celular'
$encoding = 'UTF-8'
$output = (New-Item -ItemType Directory -Force (Join-Path 'build' $project)).FullName
$sources = @(Get-ChildItem -LiteralPath (Join-Path $project 'src') -Recurse -Filter '*.java' -File)
$jars = @(Get-ChildItem -LiteralPath (Join-Path $project 'library') -Filter '*.jar' -File -ErrorAction SilentlyContinue)
$classPath = (@($output) + @($jars.FullName)) -join [IO.Path]::PathSeparator
javac -encoding $encoding -cp $classPath -d $output $sources.FullName
if ($LASTEXITCODE -ne 0) { throw "Compilation failed for $project" }

Push-Location -LiteralPath $project
try { java '-Duser.language=en' '-Duser.country=US' -cp $classPath $main } finally { Pop-Location }
```

Use Windows-1252 for Estacionamiento1, Examen and ExamenFinalDiego as well. Some exercises contain model classes without a `main` method.

**Eclipse.** Use **File → Import → General → Existing Projects into Workspace** and select the directory containing the desired `.project` file. Set the source encoding in **Properties → Resource**. For a source-only exercise, create a Java project and add its sources. Import [ManejadorArreglosIrma](exercises/arrays-and-collections/ManejadorArreglosIrma/) and [Matriz](exercises/arrays-and-collections/Matriz/) alongside Company. When compiling Fabrica, include [Circulo.java](exercises/oop/Geometr%C3%ADa/src/Circulo.java) from the geometry exercise.

**Compania.** This exercise uses [ManejadorArreglos.java](exercises/arrays-and-collections/ManejadorArreglos/src/ManejadorArreglos.java) to summarize twelve monthly sales figures. In the PowerShell example, add this line immediately before `javac`. In Eclipse, import both projects into the same workspace.

```powershell
$sources += Get-Item -LiteralPath 'exercises/arrays-and-collections/ManejadorArreglos/src/ManejadorArreglos.java'
```

Enter the numbers 1 through 12 in month order. The total is 78, the average is 6.5 and six months exceed the average.

### Chemical equation balancer

The bundled [chembal](projects/Sistemas%20de%20Ecuaciones/chembal/) has its own build. Run its JUnit tests with JDK 8 and GNU Make, then balance a sample equation. In PowerShell, start at the repository root.

```powershell
Push-Location 'projects/Sistemas de Ecuaciones/chembal'
mingw32-make test
java -cp 'build;lib/antlr-3.3-complete.jar' com.berkeleychurchill.chembal.Main 'H2 + O2 = H2O'
Pop-Location
```

The expected result is `2H2 + O2 --> 2H2O`. On macOS or Linux, use `make test` and a colon between the two classpath entries.
