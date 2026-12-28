# Java Fundamentals, OOP, and Algorithms

Coursework from ITAM’s *Algoritmos y Programas I*. Start with [Conecta4](projects/Conecta4/README.md) for a playable Swing game, or use the [OOP index](#oop-index) to go directly to a class that illustrates a concept. The course’s eight Alice worlds live in the [companion visual programming repository](https://github.com/DiegoHuesos/alice2-visual-programming-oop-coursework).

| Collection | Contents |
| --- | --- |
| [Projects](#projects) | Three applications with their own sources, assets and dependencies. |
| [Exams](#exams) | Assessments and practice material in separate folders. |
| [Exercises](#exercises) | Individual exercises grouped by their main topic. |
| [Archive](#archive) | Original submission ZIPs and Eclipse projects that contain only configuration. |

## OOP index

| Concept | Where to look |
| --- | --- |
| Encapsulation | [CuentaBancaria.java](exercises/oop/CuentaBancaria/src/CuentaBancaria.java) keeps the balance private and exposes it through `getSaldo()`. |
| Constructor overloading | [CuentaBancaria.java](exercises/oop/CuentaBancaria/src/CuentaBancaria.java) has a no-argument constructor and a constructor that calls `this()` before setting the account details. |
| Relationships between objects | [AgenciaAutomotriz.java](exercises/oop/AgenciaAutomotriz/src/AgenciaAutomotriz.java) holds an array of cars. [Conecta4.java](projects/Conecta4/src/Conecta4.java) creates two players to keep track of a game. |
| Inheritance | [VistaConecta4Tablero](projects/Conecta4/src/VistaConecta4Tablero.java) extends Swing’s `JFrame`, and [ControladorConecta4Tablero](projects/Conecta4/src/ControladorConecta4Tablero.java) extends the view. |

## Build and run

Use a JDK with `javac` and `java` on your path. Build one folder at a time because several exercises reuse class names. This PowerShell example uses JDK 8 to read the ten numbers in [datos.txt](exercises/file-io/EjemploArchivos/datos.txt). Run it from the repository root.

```powershell
$project = 'exercises/file-io/EjemploArchivos'
$main = 'EjemploArchivos'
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

The locale options tell Java’s `Scanner` to read the decimal points in the supplied file. The program prints ten entries, from `El dato 0 es: 1.0` to `El dato 9 es: 10.0`. To run another example, change the first three variables.

| Project folder | Main class | Source encoding |
| --- | --- | --- |
| `projects/Conecta4` | `MainConecta4` (graphical desktop) | UTF-8 |
| `projects/Sistemas de Ecuaciones` | `GaussJordan` | UTF-8 |
| `exams/assessments/DiegoHD_Examen3/Examen` | `PruebaSorteo` | windows-1252 |
| `exercises/swing/ConvertidorUnidadesGUI` | `ConvierteEjecutable` (graphical desktop) | UTF-8 |
| `exercises/oop/Estudio1` | `Celular` | UTF-8 |
| `exercises/arrays-and-collections/Compania` | `EjecutableCompania` (include the helper below) | UTF-8 |

Also use Windows-1252 for CineITAM, Estacionamiento1, Examen and ExamenFinalDiego. Some folders contain model classes without a `main` method. Conecta4 has its own [run instructions and screenshots](projects/Conecta4/README.md).

**Eclipse.** Use **File → Import → General → Existing Projects into Workspace** and select the directory containing the desired `.project` file. Set the source encoding in **Properties → Resource**. For a source-only exercise, create a Java project and add its sources. Import [ManejadorArreglosIrma](exercises/arrays-and-collections/ManejadorArreglosIrma/) and [Matriz](exercises/arrays-and-collections/Matriz/) alongside Company. When compiling Fabrica, include [Circulo.java](exercises/oop/Geometr%C3%ADa/src/Circulo.java) from the geometry exercise.

**Compania.** This exercise uses [ManejadorArreglos.java](exercises/arrays-and-collections/ManejadorArreglos/src/ManejadorArreglos.java) to summarize twelve monthly sales figures. In the PowerShell example, add this line immediately before `javac`. In Eclipse, import both projects into the same workspace.

```powershell
$sources += Get-Item -LiteralPath 'exercises/arrays-and-collections/ManejadorArreglos/src/ManejadorArreglos.java'
```

Enter the numbers 1 through 12 in month order. The total is 78, the average is 6.5 and six months exceed the average.

**Chemical equation balancer.** To compile the bundled chembal sources and run their JUnit tests, use a JDK 8 and GNU Make. From the repository root on Windows:

```powershell
Push-Location 'projects/Sistemas de Ecuaciones/chembal'
mingw32-make test
java -cp 'build;lib/antlr-3.3-complete.jar' com.berkeleychurchill.chembal.Main 'H2 + O2 = H2O'
Pop-Location
```

The expected result is `2H2 + O2 --> 2H2O`. On macOS or Linux, use `make test` and a colon between the two classpath entries.

**Historical build artifact.** The archived [CineITAM listener](projects/CineITAM/bin/ControladorCine%24EscuchaCalcula.class) preserves an earlier ticket message. The current listener builds from source.

## Projects

| Folder | What it contains |
| --- | --- |
| [Conecta4](projects/Conecta4/README.md) | Two players take turns dropping marks into a six-row, seven-column board. The Java Swing project includes run instructions and screenshots of the opening board and a winning move. |
| [CineITAM](projects/CineITAM/) | Models cinema ticket purchases with a Swing interface, file input, arrays, and ArrayList. |
| [Sistemas de Ecuaciones](projects/Sistemas%20de%20Ecuaciones/) | Demonstrates Gauss–Jordan elimination, Cramer’s rule, and chemical equation exercises using matrices and bundled JARs. |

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

| Folder | What it contains |
| --- | --- |
| [PracticaExamenFinal](exams/practice/PracticaExamenFinal/) | Pairs an adviser-management Swing GUI with an ordered ArrayList. |
| [Pre-2Examen](exams/practice/Pre-2Examen/) | Compares arrays for exact equality and equality under circular rotation. |
| [PreExamEstacionamiento](exams/practice/PreExamEstacionamiento/) | Models a parking lot with vehicle and person objects, arrays, and ArrayList. |
| [Repaso3](exams/practice/Repaso3/) | Practices removing duplicate values with arrays and ArrayList. |

## Exercises

### Object-oriented modeling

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

### Arrays and collections

| Folder | What it contains |
| --- | --- |
| [ArreglosLab](exercises/arrays-and-collections/ArreglosLab/) | Practices operations on arrays in a console exercise. |
| [Compania](exercises/arrays-and-collections/Compania/) | Models a company and processes information entered at the console using arrays. |
| [Fabrica](exercises/arrays-and-collections/Fabrica/) | Calculates rug material use and pricing with console input and an ArrayList. |
| [Laboratorio](exercises/arrays-and-collections/Laboratorio/) | Computes array unions and removes duplicate values using arrays and ArrayList. |
| [ManejadorArreglos](exercises/arrays-and-collections/ManejadorArreglos/) | Contains helper methods for array processing. |
| [ManejadorArreglosIrma](exercises/arrays-and-collections/ManejadorArreglosIrma/) | Demonstrates array operations with generic helpers and ArrayList. |
| [MatricesLaboratorio](exercises/arrays-and-collections/MatricesLaboratorio/) | Processes student data in a matrix-based lab exercise. |
| [Matriz](exercises/arrays-and-collections/Matriz/) | Provides matrix operations and a console driver for generic and numeric matrices. |
| [OficinaGubernamental](exercises/arrays-and-collections/OficinaGubernamental/) | Uses arrays to compare state populations and compute national statistics. |

### Algorithms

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

### File I/O

| Folder | What it contains |
| --- | --- |
| [Company](exercises/file-io/Company/) | Models company expenses and includes console and file-driven examples that use arrays and matrices. |
| [EjemploArchivos](exercises/file-io/EjemploArchivos/) | Demonstrates reading data from a file with Scanner. |

### Swing interfaces

| Folder | What it contains |
| --- | --- |
| [Calc](exercises/swing/Calc/) | Implements a desktop calculator with a Swing view and controller. |
| [CalculadoraGUISWING](exercises/swing/CalculadoraGUISWING/) | Early Swing scaffold. Its main method constructs a titled frame but never shows it. |
| [Calculator](exercises/swing/Calculator/) | Implements another desktop calculator with a Swing view and controller. |
| [ConvertidorMillasAKms](exercises/swing/ConvertidorMillasAKms/) | Converts miles to kilometers through a Swing desktop interface. |
| [ConvertidorUnidadesGUI](exercises/swing/ConvertidorUnidadesGUI/) | Converts inches to centimeters through a desktop interface using Swing and AWT. |

## Archive

| Folder | What it contains |
| --- | --- |
| [leeReaccion](archive/leeReaccion/) | Contains Eclipse project configuration for a reaction-reading exercise. |
| [Panaderia](archive/Panaderia/) | Contains Eclipse project configuration for a bakery exercise. |
| [Persona](archive/Persona/) | Contains Eclipse project configuration for a person-modeling exercise. |
| [TareasExtrasDiegoHD](archive/TareasExtrasDiegoHD/) | Collects ZIP archives of extra coursework. |
