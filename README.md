GestorUniversitario
Sistema de gestion de universidades y estudiantes en Java
Versión 1.0.0  |  Java 17+  |  Maven
Descripcion del proyecto
GestorUniversitario es una aplicacion Java que modela un sistema academico con universidades y estudiantes. Permite crear, configurar y visualizar entidades universitarias con sus respectivos perfiles de estudio, usando tanto constructores tradicionales como el patron de diseño Builder (encadenamiento de setters).

Características principales
•	Gestion de universidades: nombre completo, siglas, año de fundacion y perfil academico
•	Gestion de estudiantes: nombre, universidad asignada, curso actual y nota media
•	Soporte de dos estilos de construccion de objetos: constructor parametrizado y fluent API (Builder)
•	Enumeracion StudyProfile con nombres en ruso para internacionalizacion
•	Implementacion de equals, hashCode y toString en todas las entidades

Estructura del proyecto
La aplicacion se organiza en el paquete com.example.universityapp con el siguiente arbol de clases:

Clase / Archivo	Paquete	Descripcion
App.java	com.example.universityapp	Punto de entrada principal (main)
University.java	com.example.universityapp.model	Entidad Universidad con getters/setters fluidos
Student.java	com.example.universityapp.model	Entidad Estudiante con fluent API
StudyProfile.java	com.example.universityapp.model	Enum de perfiles academicos

Modelos de datos
University
Campo	Tipo	Descripcion
id	String	Identificador unico (ej. UNI-001)
fullName	String	Nombre completo de la universidad
shortName	String	Siglas o nombre abreviado
yearOfFoundation	int	Año de fundacion
mainProfile	StudyProfile	Perfil academico principal

Student
Campo	Tipo	Descripcion
fullName	String	Nombre completo del estudiante
universityId	String	ID de la universidad a la que pertenece
currentCourseNumber	int	Curso academico actual
avgExamScore	float	Nota media en examenes

StudyProfile (enum)
Constante	Nombre (ruso)
MEDICINE	Медицина
ENGINEERING	Инженерия
LAW	Юриспруденция
MATHEMATICS	Математика
PHYSICS	Физика
LINGUISTICS	Лингвистика
COMPUTER_SCIENCE	Информатика

Uso y ejemplos
Crear una universidad con constructor
University upv = new University("UNI-001", "Universitat Politecnica de Valencia", "UPV", 1968, StudyProfile.ENGINEERING);

Crear una universidad con fluent API
University itmo = new University()
        .setId("UNI-003")
        .setFullName("ITMO University")
        .setShortName("ITMO")
        .setYearOfFoundation(1900)
        .setMainProfile(StudyProfile.COMPUTER_SCIENCE);

Crear un estudiante con constructor
Student ana = new Student("Ana Garcia", "UNI-001", 2, 8.6f);

Crear un estudiante con fluent API
Student luis = new Student()
        .setFullName("Luis Perez")
        .setUniversityId("UNI-001")
        .setCurrentCourseNumber(3)
        .setAvgExamScore(7.8f);

Requisitos
•	Java 17 o superior
•	Maven 3.6+ (opcional, para gestion de dependencias)
•	IDE compatible: IntelliJ IDEA, Eclipse, VS Code con Extension Pack for Java

Como ejecutar
Con Maven
mvn compile
mvn exec:java -Dexec.mainClass="com.example.universityapp.App"

Con javac directamente
javac -d out src/main/java/com/example/universityapp/model/*.java \
             src/main/java/com/example/universityapp/App.java
java -cp out com.example.universityapp.App

Salida esperada
=== Universities ===
University{id='UNI-001', fullName='Universitat Politecnica de Valencia', shortName='UPV', yearOfFoundation=1968, mainProfile=ENGINEERING ("Инженерия")}
University{id='UNI-002', fullName='Universitat de Valencia', shortName='UV', yearOfFoundation=1499, mainProfile=MEDICINE ("Медицина")}
University{id='UNI-003', fullName='ITMO University', shortName='ITMO', yearOfFoundation=1900, mainProfile=COMPUTER_SCIENCE ("Информатика")}

=== Students ===
Student{fullName='Ana Garcia', universityId='UNI-001', currentCourseNumber=2, avgExamScore=8.6}
Student{fullName='Daria Ivanova', universityId='UNI-002', currentCourseNumber=1, avgExamScore=9.1}
Student{fullName='Luis Perez', universityId='UNI-001', currentCourseNumber=3, avgExamScore=7.8}

Autor y licencia
Proyecto: GestorUniversitario
Licencia: MIT
Lenguaje: Java 17+
