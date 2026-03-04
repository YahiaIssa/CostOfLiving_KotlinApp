package org.example.app

import java.io.File
import java.io.IOException


fun main() {

    val testFile = File("test2.txt")

    if (testFile.exists()) {
        testFile.readLines().forEach {
            println("new line content : $it")
        }
    }else (
            testFile.createNewFile()
            )
}