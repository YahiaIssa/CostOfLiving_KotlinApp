plugins {
    // Apply the shared build logic from a convention plugin.
    // The shared code is located in `buildSrc/src/main/kotlin/kotlin-jvm.gradle.kts`.
    id("buildsrc.convention.kotlin-jvm")

    // Apply the Application plugin to add support for building an executable JVM application.
    application
}

dependencies {
    // Project "app" depends on project "utils". (Project paths are separated with ":", so ":utils" refers to the top-level "utils" project.)
    implementation(project(":utils"))
    implementation("io.arrow-kt:arrow-core:1.2.1")
    implementation("io.insert-koin:koin-core:4.0.2")

}

application {
    // Define the Fully Qualified Name for the application main class
    // (Note that Kotlin compiles `Main.kt` to a class with FQN `org.example.app.MainKt`.)
    mainClass = "org.example.app.MainKt"
}
