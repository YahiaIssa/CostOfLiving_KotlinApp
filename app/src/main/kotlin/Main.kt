package org.example.app

import java.io.File
import java.io.IOException


fun main() {

    val testFile = File("test2.txt")

    try {
        testFile.readLines().forEach {
            println("new line content : $it")
    }
    } catch (exception: IOException) {
        println("error while reading file")
    }
}
