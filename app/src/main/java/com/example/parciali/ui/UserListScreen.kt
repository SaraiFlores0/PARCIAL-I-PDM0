package com.example.parciali.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.parciali.data.model.User

@Composable
fun UserListScreen(
    state: UserUiState,
    users: List<User>,
    filters: UserFilters,
    onQueryChange: (String) -> Unit,
    onFieldChange: (FilterField) -> Unit,
    onUserClick: (User) -> Unit,
    onRetry: () -> Unit
) {
    when (state) {
        is UserUiState.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is UserUiState.Error -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Ocurrió un error: ${state.message}")
                    Spacer(Modifier.height(12.dp))
                    Button(onClick = onRetry) {
                        Text("Reintentar")
                    }
                }
            }
        }

        is UserUiState.Success -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp)
            ) {
                TextField(
                    value = filters.query,
                    onValueChange = onQueryChange,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    placeholder = { Text("Buscar por nombre o ciudad") }
                )

                Spacer(Modifier.height(10.dp))

                Text("Buscar en:", style = MaterialTheme.typography.labelLarge)

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = filters.field == FilterField.ALL,
                        onClick = { onFieldChange(FilterField.ALL) },
                        label = { Text("Nombre o Ciudad") }
                    )
                    FilterChip(
                        selected = filters.field == FilterField.NAME,
                        onClick = { onFieldChange(FilterField.NAME) },
                        label = { Text("Solo Nombre") }
                    )
                    FilterChip(
                        selected = filters.field == FilterField.CITY,
                        onClick = { onFieldChange(FilterField.CITY) },
                        label = { Text("Solo Ciudad") }
                    )
                }

                Spacer(Modifier.height(12.dp))

                if (users.isEmpty()) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Sin resultados con los filtros actuales")
                    }
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(users) { u ->
                            UserRow(u) { onUserClick(u) }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun UserRow(user: User, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Column(Modifier.padding(12.dp)) {
            Text(
                user.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(Modifier.height(6.dp))
            Text(user.email, style = MaterialTheme.typography.bodyMedium)
            Text("Ciudad: ${user.address.city}", style = MaterialTheme.typography.bodySmall)
        }
    }
}