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
    testImplementation(kotlin("test"))
    implementation("io.arrow-kt:arrow-core:1.2.1")
    implementation("io.insert-koin:koin-core:4.0.2")
    testImplementation("io.kotest:kotest-runner-junit5:5.7.2")
    testImplementation("io.kotest:kotest-assertions-core:5.7.2")
    testImplementation("org.junit.jupiter:junit-jupiter-params:5.10.0")
    testImplementation("com.google.truth:truth:1.4.2")
    testImplementation("io.mockk:mockk:1.13.16")
}

application {
    // Define the Fully Qualified Name for the application main class
    // (Note that Kotlin compiles `Main.kt` to a class with FQN `org.example.app.MainKt`.)
    mainClass = "org.example.app.MainKt"
}
