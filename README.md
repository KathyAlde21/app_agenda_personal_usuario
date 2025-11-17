**_<h1 align="center">:vulcan_salute: Proyecto Realizado con Andoid Studio :computer:</h1>_**

**<h3>:blue_book: Contexto de la Actividad:</h3>**

<p>Un pequeño emprendimiento local quiere desarrollar una aplicación móvil nativa en Android que permita a sus usuarios registrar y consultar eventos o recordatorios importantes en una agenda personal</p>
<p>n pequeño emprendimiento local quiere desarrollar una aplicación móvil nativa en Android que permita a sus usuarios registrar y consultar eventos o recordatorios importantes en una agenda personal</p>

**<h3>:orange_book: Requerimientos:</h3>**

<p>Desarrollar un prototipo de <b>Agenda Personal</b> que:</p>
<ul>
  <li>Permita registrar eventos con título, fecha y descripción</li>
  <li>Liste los eventos registrados aplicando <b>filter y sorting</b> sobre los datos</li>
  <li>Permita experimentar el uso de <b>Kotlin y su interoperabilidad con una clase Java</b></li>
  <li>Aplique y documente características del lenguaje Kotlin como: Null Safety, uso de var, val, lateinit, funciones de extensión y Companion Object</li>
</ul>

**<h3>:orange_book: Requisitos técnicos y temáticos a abordar:</h3>**

<p><b>Entorno Kotlin y relación con Java</b></p>
<ul>
  <li>Crear una clase Java que genere un identificador único para cada evento y llamarla desde Kotlin.</li>
  <li>Reflejar en un documento las diferencias observadas entre Kotlin y Java en esta tarea.</li>
</ul>

<p><b>Características del lenguaje Kotlin</b></p>
<ul>
  <li>Utilizar variables var, val, lateinit</li>
  <li>Crear al menos una clase y una función en Kotlin</li>
  <li>Aplicar <b>funciones lambda y arrow functions</b> como listeners</li>
  <li>Implementar <b>Companion Object</b> para manejar la creación de los eventos</li>
  <li>Mostrar el uso de estructuras de datos como <b>List y Map</b>, usando filter, map, y sortedBy</li>
  <li>Implementar <b>Null Safety</b> controlando posibles campos nulos</li>
</ul>

<p><b>Integración y ejecución</b></p>
<ul>
  <li>Integrar el proyecto a Android Studio y habilitar View Binding</li>
  <li>Ejecutar la app desde la terminal y entregar el comando usado</li>
  <li>Documentar en el código el uso de Kotlin Standard Functions (let, apply, also, run, with)</li>
</ul>

**<h3>📁 Estructura del Proyecto Android:</h3>**

```Android
📘 README.md
📁 app/src/main/
├── 🟧 AndroidManifest.xml
├── 📁 java
│   ├── 📁 com.example.holamundo
│   │   ├── 📁 common
│   │   │    ├── 🟦 CoroutineDispatcher.kt
│   │   │    └── 🟦 Extensions.kt
│   │   ├── 📁 data
│   │   │    ├── 🟦 CoroutineDispatcher.kt
│   │   │    ├── 📁 javainterop
|   │   │    │    └── 🟦 JavaGenerator.java
│   │   │    └── 📁 repository
|   │   │        ├── 🟦 EventRepository.kt
│   │   │        ├── 🟦 EventRepositoryProvider.kt
|   │   │        └── 🟦 InMemoryEventRepository.kt
│   │   ├── 📁 domain
│   │   │   └── 📁 model
|   │   │        └── 🟦 Event.kt
│   │   ├── 📁 ui
│   │   │   ├── 📁 eventform
│   │   │   │    └── 🟦 EventFormFragment.kt
│   │   │   ├── 📁 eventlist
│   │   │   │    ├── 🟦 EventAdapter.kt
│   │   │   │    └── 🟦 EventListFragment.kt
│   │   │   ├── 📁 theme
│   │   │   │    ├── 🟦 Color.kt
│   │   │   │    ├── 🟦 Theme.kt
│   │   │   │    └── 🟦 Type.kt
|   |   │   ├── 🟦 EventViewModel.kt
│   │   │   └── 🟦 MainActivity.kt
│   │   └── 🟦 App.kt
│   ├── 📁 com.example.holamundo (android Test)
│   │   └── 🟦 ExampleInstrumentedTest.java
│   └── 📁 com.example.holamundo (test)
│       └── 🟦 ExampleUnitTest.java
├── 📁 java (generated)
├── 📁 res
│   ├── 📁 drawable
│   │   ├── 🖼️ codigo_agenda.jpg
│   │   ├── 🟧 ic_launcher_background.xml
│   │   └── 🟧 ic_launcher_foreground.xml
│   ├── 📁 layout
│   │   ├── 🟧 activity_main.xml
│   │   ├── 🟧 fragment_event_form.xml
│   │   ├── 🟧 fragment_event_list.xml
│   │   └── 🟧 item_event.xml
│   ├── 📁 mipmap
│   │   ├── 📁 ic_launcher
│   │   └── 📁 ic_launcher_round
│   ├── 📁 navigation
│   │   └── 🟧 nav_graph.xml
│   ├── 📁 values
│   │   ├── 🟧 themes.xml
│   │   ├── 🟧 colors.xml
│   │   └── 🟧 strings.xml<!--  -->
│   └── 📁 xml
📁 Gradle Scripts
├── 🟦 build.gradle.kts (Project: HolaMundo)
├── 🟦 build.gradle.kts (Module: app)
├── 🟦 proguard-rules.pro (ProGuard rules for ":app")
├── 🟦 gradle.properties (Project properties)
├── 🟦 gradle-wrapper.properties (Gradle Version)
├── 🟦 libs.versions.toml (version Catalog "libs")
├── 🟦 local.properties (SDK Location)
└── 🟦 settings.gradle.kts (Project Settings)
```

**<h3>:book: Imagen general del proyecto:</h3>**

<img src="./app/src/main/res/drawable/codigo_agenda.jpg" alt="Proyecto Vista General" style="width: 100%;">