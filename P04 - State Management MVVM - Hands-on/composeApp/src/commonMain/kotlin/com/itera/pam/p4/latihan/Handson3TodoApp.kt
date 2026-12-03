package com.itera.pam.p4.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// Latihan 3: Todo App dengan ViewModel — implementasi MVVM pattern (slide P4 hal. 31)
//
// Checklist:
// [x] Data class Todo
// [x] TodoUiState dengan list
// [x] TodoViewModel dengan StateFlow
// [x] Add todo function
// [x] Toggle done function
// [x] TextField untuk input
// [x] LazyColumn untuk list
// [x] Checkbox untuk done

// 1. Data class
data class Todo(
    val id: Int,
    val text: String,
    val done: Boolean
)

data class TodoUiState(
    val todos: List<Todo> = emptyList(),
    val input: String = ""
)

// 2. ViewModel
class TodoViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(TodoUiState())
    val uiState: StateFlow<TodoUiState> = _uiState.asStateFlow()

    fun onInputChange(text: String) {
        // TODO: update _uiState.input dengan `text`, gunakan _uiState.update { it.copy(input = text) }
        // TODO selesai: memperbarui input melalui update dan copy.
        _uiState.update {
            it.copy(input = text)
        }
    }

    fun addTodo() {
        // TODO: tambahkan Todo baru ke uiState.todos dari uiState.input (id boleh pakai todos.size),
        //       lalu kosongkan input. Jangan tambahkan jika input blank.
        // TODO selesai: menambahkan todo baru dan mengosongkan input.
        _uiState.update { state ->
            val text = state.input.trim()

            if (text.isBlank()) {
                state
            } else {
                state.copy(
                    todos = state.todos + Todo(
                        id = (state.todos.maxOfOrNull { todo -> todo.id } ?: 0) + 1,
                        text = text,
                        done = false
                    ),
                    input = ""
                )
            }
        }
    }

    fun toggleTodo(id: Int) {
        // TODO: toggle `done` untuk Todo dengan id yang cocok
        //       (map list, ganti item yang id-nya sama dengan copy(done = !done))
        // TODO selesai: mengubah status done pada todo yang dipilih.
        _uiState.update { state ->
            state.copy(
                todos = state.todos.map { todo ->
                    if (todo.id == id) {
                        todo.copy(done = !todo.done)
                    } else {
                        todo
                    }
                }
            )
        }
    }
}

// 3. Compose UI
@Composable
fun Handson3Screen(
    viewModel: TodoViewModel = viewModel { TodoViewModel() }
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Latihan 3: Todo App dengan ViewModel")

        // TODO: Implement UI:
        //  - OutlinedTextField untuk input (value = uiState.input, onValueChange = viewModel::onInputChange)
        //  - Button "Tambah" -> viewModel.addTodo()
        //  - LazyColumn menampilkan uiState.todos, tiap item pakai Row + Checkbox(checked = todo.done,
        //    onCheckedChange = { viewModel.toggleTodo(todo.id) }) + Text(todo.text)
        // TODO selesai: UI input, tombol tambah, dan daftar todo menggunakan LazyColumn.

        OutlinedTextField(
            value = uiState.input,
            onValueChange = viewModel::onInputChange,
            label = { Text("Tugas baru") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = viewModel::addTodo,
            enabled = uiState.input.isNotBlank(),
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text("Tambah")
        }

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .padding(top = 8.dp)
        ) {
            items(
                items = uiState.todos,
                key = { todo -> todo.id }
            ) { todo ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = todo.done,
                        onCheckedChange = {
                            viewModel.toggleTodo(todo.id)
                        }
                    )

                    Text(
                        text = if (todo.done) "✓ ${todo.text}" else todo.text,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
        }
    }
}