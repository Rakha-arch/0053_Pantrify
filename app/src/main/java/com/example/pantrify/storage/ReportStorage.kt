package com.example.pantrify.storage

import android.content.Context
import java.io.File

class ReportStorage(private val context: Context) {
    private val directory get() = File(context.filesDir, "reports").apply { mkdirs() }
    fun list(): List<String> = directory.listFiles()?.filter { it.isFile }?.map { it.name }?.sorted() ?: emptyList()
    fun read(name: String): String = safe(name).readText()
    fun write(name: String, content: String) { safe(name).writeText(content) }
    fun delete(name: String) { safe(name).delete() }
    fun rename(oldName: String, newName: String) { safe(oldName).renameTo(safe(newName)) }
    private fun safe(name: String): File {
        val clean = File(name).name
        require(clean == name && clean.isNotBlank()) { "Nama file tidak valid" }
        return File(directory, clean)
    }
}
