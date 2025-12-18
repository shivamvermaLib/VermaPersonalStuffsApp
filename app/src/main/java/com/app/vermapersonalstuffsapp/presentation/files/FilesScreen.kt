package com.app.vermapersonalstuffsapp.presentation.files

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
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun FilesScreen(
    viewModel: FilesViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsState()

    var deviceId by remember { mutableStateOf("shivam-web") }
    var clientSecret by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    var search by remember { mutableStateOf("") }
    var sortBy by remember { mutableStateOf("date") }
    var sortOrder by remember { mutableStateOf("desc") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = "Files",
            style = MaterialTheme.typography.headlineMedium,
        )

        if (state.errorMessage != null) {
            Text(
                text = state.errorMessage ?: "",
                color = MaterialTheme.colorScheme.error,
            )
        }

        OutlinedTextField(
            value = deviceId,
            onValueChange = { deviceId = it },
            label = { Text("deviceId") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
        )
        OutlinedTextField(
            value = clientSecret,
            onValueChange = { clientSecret = it },
            label = { Text("clientSecret") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
        )
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("password") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = { viewModel.authenticate(deviceId, clientSecret, password) },
                enabled = !state.isLoading,
            ) {
                Text("Authenticate")
            }

            Button(
                onClick = { viewModel.revoke() },
                enabled = !state.isLoading && state.isAuthenticated,
            ) {
                Text("Revoke")
            }

            Button(
                onClick = { viewModel.clearHttpCache() },
                enabled = !state.isLoading,
            ) {
                Text("Clear cache")
            }
        }

        Divider()

        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            label = { Text("search") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            OutlinedTextField(
                value = sortBy,
                onValueChange = { sortBy = it },
                label = { Text("sortBy") },
                modifier = Modifier.weight(1f),
                singleLine = true,
            )
            OutlinedTextField(
                value = sortOrder,
                onValueChange = { sortOrder = it },
                label = { Text("sortOrder") },
                modifier = Modifier.weight(1f),
                singleLine = true,
            )
        }

        Button(
            onClick = {
                viewModel.loadFiles(
                    search = search.takeIf { it.isNotBlank() },
                    sortBy = sortBy.takeIf { it.isNotBlank() },
                    sortOrder = sortOrder.takeIf { it.isNotBlank() },
                    limit = 100,
                    offset = 0,
                )
            },
            enabled = !state.isLoading && state.isAuthenticated,
        ) {
            Text("Load files")
        }

        if (state.isLoading) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
            ) {
                CircularProgressIndicator()
            }
        }

        Text("Count: ${state.count}")

        Spacer(Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(state.files) { item ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    Text(text = item.name, style = MaterialTheme.typography.titleMedium)
                    Text(text = "${item.fileType ?: ""} ${item.processingStatus ?: ""}")
                    if (item.originalName != null) {
                        Text(text = "original: ${item.originalName}")
                    }
                }
                Divider()
            }
        }
    }
}
