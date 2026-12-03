
package com.example.p11.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.p11.R
import com.example.p11.uicontroller.route.DestinasiDetail
import com.example.p11.viewmodel.DetailViewModel
import com.example.p11.viewmodel.PenyediaViewModel
import com.example.p11.viewmodel.StatusUIDetail
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailSiswaScreen(
    navigateBack: () -> Unit,
    navigateToEditItem: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val coroutineScope = rememberCoroutineScope()
    var showDeleteConfirmation by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            SiswaTopAppBar(
                title = stringResource(R.string.detail_siswa),
                canNavigateBack = true,
                navigateUp = navigateBack
            )
        },
        modifier = modifier
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            when (val status = viewModel.statusUIDetail) {
                is StatusUIDetail.Loading -> {
                    Text("Loading...")
                }

                is StatusUIDetail.Error -> {
                    Text("Gagal memuat data siswa")
                }

                is StatusUIDetail.Success -> {
                    val siswa = status.satusiswa

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = siswa.nama,
                                style = MaterialTheme.typography.titleLarge
                            )
                            Text("Alamat: ${siswa.alamat}")
                            Text("Telepon: ${siswa.telpon}")

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Spacer(Modifier.weight(1f))

                                IconButton(
                                    onClick = { navigateToEditItem(siswa.id) }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Edit,
                                        contentDescription = "Edit"
                                    )
                                }

                                IconButton(
                                    onClick = { showDeleteConfirmation = true }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = "Hapus"
                                    )
                                }
                            }
                        }
                    }

                    if (showDeleteConfirmation) {
                        AlertDialog(
                            onDismissRequest = {
                                showDeleteConfirmation = false
                            },
                            title = { Text(stringResource(R.string.attention)) },
                            text = { Text(stringResource(R.string.tanya)) },
                            confirmButton = {
                                TextButton(
                                    onClick = {
                                        showDeleteConfirmation = false
                                        coroutineScope.launch {
                                            viewModel.hapusSatuSiswa()
                                            navigateBack()
                                        }
                                    }
                                ) {
                                    Text(stringResource(R.string.yes))
                                }
                            },
                            dismissButton = {
                                TextButton(
                                    onClick = {
                                        showDeleteConfirmation = false
                                    }
                                ) {
                                    Text(stringResource(R.string.no))
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
