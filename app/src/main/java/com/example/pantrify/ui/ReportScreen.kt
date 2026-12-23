package com.example.pantrify.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pantrify.ui.theme.Accent
import com.example.pantrify.ui.theme.Danger
import com.example.pantrify.ui.theme.Line
import com.example.pantrify.ui.theme.PanelDeep
import com.example.pantrify.ui.theme.TextMain
import com.example.pantrify.ui.theme.TextMuted
import com.example.pantrify.viewmodel.ReportViewModel

@Composable
fun ReportScreen(onBack: () -> Unit, vm: ReportViewModel = viewModel()) {
    val files by vm.files.collectAsState()
    var name by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    var query by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf<String?>(null) }

    Scaffold(containerColor = MaterialTheme.colorScheme.background) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onBack) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = "Kembali", tint = TextMain)
                }
                Text("Laporan lokal", fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = TextMain)
            }

            Spacer(Modifier.height(4.dp))
            AppTextField(query, { query = it }, "Cari file")
            Spacer(Modifier.height(10.dp))

            LazyColumn(Modifier.weight(1f)) {
                items(files.filter { it.contains(query, true) }) { file ->
                    val active = file == selected
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .padding(vertical = 3.dp)
                            .background(
                                if (active) Color(0x1A3B82F6) else PanelDeep,
                                RoundedCornerShape(10.dp)
                            )
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            file,
                            Modifier.weight(1f),
                            fontSize = 12.sp,
                            color = if (active) TextMain else TextMuted
                        )
                        PillButton("Baca", {
                            selected = file
                            name = file
                            content = vm.read(file)
                        }, tint = if (active) Accent else TextMain)
                        PillButton("Hapus", { vm.delete(file) }, tint = Danger)
                    }
                }
            }

            if (files.isEmpty()) {
                Text("Belum ada file laporan tersimpan.", fontSize = 11.sp, color = TextMuted)
                Spacer(Modifier.height(8.dp))
            }

            Column(
                Modifier
                    .fillMaxWidth()
                    .background(PanelDeep, RoundedCornerShape(10.dp))
                    .padding(12.dp)
            ) {
                FieldLabel("Isi laporan")
                AppTextField(content, { content = it }, "", singleLine = false)
            }
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                PrimaryButton("Simpan", {
                    if (name.isNotBlank()) {
                        vm.create(name.trim(), content)
                        selected = name.trim()
                    }
                }, Modifier.weight(1f))
                GhostButton("Perbarui", {
                    if (name.isNotBlank()) vm.update(name, name, content)
                }, Modifier.weight(1f))
            }
            Spacer(Modifier.height(24.dp))
        }
    }
}
