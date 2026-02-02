package com.example.mynoteapp.ui.screens

import NotesViewModel
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.mynoteapp.ui.theme.PurpleGrey80

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Add_Edit_Screen(
    id: Int,
    viewModel: NotesViewModel,
    navController: NavHostController
) {
    var etitle by remember { mutableStateOf("") }
    var edescription by remember { mutableStateOf("") }

    LaunchedEffect(id) {
        if (id != -1) {
            val note = viewModel.getNote(id)
            etitle = note.title
            edescription = note.description
        }
    }

    val colorScheme = MaterialTheme.colorScheme

    Scaffold(
        containerColor = PurpleGrey80,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (id == -1) "Add Note" else "Update Note",
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        }
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {

            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = colorScheme.surface
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    OutlinedTextField(
                        value = etitle,
                        onValueChange = { etitle = it },
                        label = { Text("Title") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = edescription,
                        onValueChange = { edescription = it },
                        label = { Text("Description") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = {
                            if (id == -1) {
                                viewModel.addNote(etitle, edescription)
                            } else {
                                viewModel.updateNote(id, etitle, edescription)
                            }
                            navController.popBackStack()
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(
                            text = if (id == -1) "Add Note" else "Update Note"
                        )
                    }
                }
            }
        }
    }
}
