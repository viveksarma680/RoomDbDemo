package com.example.roomdbdemo

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.roomdbdemo.data.Student
import kotlinx.coroutines.launch


@Composable
fun StudentScreen(dao: StudentDao) {
    Log.d("vivek321", "StudentScreen -> Composing/Re-composing")

    var name by remember {
        Log.d("vivek321", "StudentScreen -> Initializing 'name' state")
        mutableStateOf("")
    }

    Log.d("vivek321", "StudentScreen -> Collecting students from Flow")
    val studentList by dao.getAllStudents().collectAsState(initial = emptyList())
    Log.d("vivek321", "StudentScreen -> Current student list size: ${studentList.size}")

    androidx.compose.runtime.LaunchedEffect(studentList) {
        Log.d("vivek321", "StudentScreen -> LaunchedEffect: Student list changed! New size: ${studentList.size}")
    }

    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .background(Color.White)
    ) {

        Text(
            text = "Student Entry",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = name,
            onValueChange = {
                Log.d("vivek321", "StudentScreen -> TextField: Input changed to '$it'")
                name = it
            },
            label = {
                Text("Student Name")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                Log.d("vivek321", "StudentScreen -> SUBMIT Button clicked")
                if (name.isNotBlank()) {
                    Log.d("vivek321", "StudentScreen -> Launching coroutine to insert: $name")
                    scope.launch {
                        val newStudent = Student(name = name)
                        Log.d("vivek321", "StudentScreen -> Calling dao.insert($newStudent)")
                        dao.insert(newStudent)
                        Log.d("vivek321", "StudentScreen -> dao.insert completed")
                        name = ""
                        Log.d("vivek321", "StudentScreen -> Input cleared")
                    }
                } else {
                    Log.d("vivek321", "StudentScreen -> SUBMIT ignored: Name is blank")
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("SUBMIT")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Student List",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(studentList) { student ->
                Log.d("vivek321", "StudentScreen -> Rendering item for ID: ${student.id}")
                StudentItem(
                    student = student,
                    onDelete = {
                        Log.d("vivek321", "StudentScreen -> Delete clicked for ID: ${student.id}")
                        scope.launch {
                            Log.d("vivek321", "StudentScreen -> Calling dao.delete for ID: ${student.id}")
                            dao.delete(student)
                            Log.d("vivek321", "StudentScreen -> dao.delete completed")
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun StudentItem(student: Student, onDelete: () -> Unit) {
    Log.d("vivek321", "StudentItem -> Displaying student: ${student.name} (ID: ${student.id})")
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "ID: ${student.id}", modifier = Modifier.weight(1f))
            Text(text = student.name, modifier = Modifier.weight(2f))
            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete Student",
                    tint = Color.Red
                )
            }
        }
    }
}
