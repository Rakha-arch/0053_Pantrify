package com.example.pantrify.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.pantrify.storage.ReportStorage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ReportViewModel(app: Application): AndroidViewModel(app) {
    private val storage = ReportStorage(app)
    private val _files = MutableStateFlow(storage.list())
    val files: StateFlow<List<String>> = _files
    fun refresh() { _files.value = storage.list() }
    fun create(name: String, content: String) { storage.write(name, content); refresh() }
    fun read(name: String): String = storage.read(name)
    fun update(oldName: String, newName: String, content: String) { storage.write(newName, content); if (oldName != newName) storage.delete(oldName); refresh() }
    fun delete(name: String) { storage.delete(name); refresh() }
}
