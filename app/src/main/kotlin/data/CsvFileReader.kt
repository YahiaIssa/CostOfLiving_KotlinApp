package org.example.app.data

import java.io.File

class CsvFileReader(private val csvFile: File) {
    fun readLinesFromFile(): List<String> {
        return if (csvFile.exists()) {
            csvFile.readLines().drop(1)
        }else{
            emptyList()
        }
    }


}