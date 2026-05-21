package com.example.jatrenammapride.screens.admin

import android.widget.Toast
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
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.jatrenammapride.model.LostFoundItem
import com.google.firebase.firestore.FirebaseFirestore

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminLostFoundScreen(navController: NavController) {

    val context = LocalContext.current
    val firestore = FirebaseFirestore.getInstance()
    val itemList = remember { mutableStateListOf<LostFoundItem>() }

    var showEditDialog by remember { mutableStateOf(false) }
    var editingItem by remember { mutableStateOf<LostFoundItem?>(null) }
    var editTitle by remember { mutableStateOf("") }
    var editDescription by remember { mutableStateOf("") }
    var editContact by remember { mutableStateOf("") }
    var editType by remember { mutableStateOf("Lost") }

    LaunchedEffect(Unit) {
        firestore.collection("lost_found")
            .addSnapshotListener { value, _ ->
                itemList.clear()
                value?.documents?.forEach {
                    val item = it.toObject(LostFoundItem::class.java)
                    if (item != null) itemList.add(item)
                }
            }
    }

    // ✏️ Edit Dialog
    if (showEditDialog && editingItem != null) {
        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            title = { Text("Edit Item", fontWeight = FontWeight.Bold, fontSize = 20.sp) },
            text = {
                Column {
                    OutlinedTextField(
                        value = editTitle,
                        onValueChange = { editTitle = it },
                        label = { Text("Item Name") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = editDescription,
                        onValueChange = { editDescription = it },
                        label = { Text("Description") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = editContact,
                        onValueChange = { editContact = it },
                        label = { Text("Contact Number") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    // 🔴 Lost / 🟢 Found toggle in Edit dialog
                    Text("Change Type:", fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        FilterChip(
                            selected = editType == "Lost",
                            onClick = { editType = "Lost" },
                            label = { Text("🔴 Lost") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color(0xFFFFCDD2)
                            )
                        )
                        FilterChip(
                            selected = editType == "Found",
                            onClick = { editType = "Found" },
                            label = { Text("🟢 Found") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color(0xFFC8E6C9)
                            )
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (editTitle.isEmpty() || editDescription.isEmpty() || editContact.isEmpty()) {
                            Toast.makeText(context, "Fill all fields", Toast.LENGTH_SHORT).show()
                            return@Button
                        }
                        val updates = mapOf(
                            "title" to editTitle,
                            "description" to editDescription,
                            "contact" to editContact,
                            "type" to editType
                        )
                        firestore.collection("lost_found")
                            .document(editingItem!!.id)
                            .update(updates)
                            .addOnSuccessListener {
                                Toast.makeText(context, "Updated ✅", Toast.LENGTH_SHORT).show()
                                showEditDialog = false
                            }
                            .addOnFailureListener { e ->
                                Toast.makeText(context, "Failed: ${e.message}", Toast.LENGTH_LONG).show()
                            }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1565C0))
                ) {
                    Text("Save Changes")
                }
            },
            dismissButton = {
                Button(
                    onClick = { showEditDialog = false },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
                ) {
                    Text("Cancel")
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF3E0))
            .padding(16.dp)
    ) {

        CenterAlignedTopAppBar(
            title = { Text("Manage Lost & Found") },
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(itemList) { item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (item.resolved) Color(0xFFE8F5E9) else Color.White
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {

                        // Title + Lost/Found badge
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(item.title, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            Text(
                                text = if (item.type == "Found") "🟢 Found" else "🔴 Lost",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (item.type == "Found") Color(0xFF2E7D32) else Color.Red
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))
                        Text(item.description, color = Color.DarkGray)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("📞 ${item.contact}", fontSize = 13.sp, color = Color.Gray)
                        Text("📅 ${item.date}", fontSize = 13.sp, color = Color.Gray)

                        Spacer(modifier = Modifier.height(10.dp))

                        // ✅ Quick toggle Lost ↔ Found buttons
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = {
                                    firestore.collection("lost_found")
                                        .document(item.id)
                                        .update("type", "Lost")
                                        .addOnSuccessListener {
                                            Toast.makeText(context, "Marked as 🔴 Lost", Toast.LENGTH_SHORT).show()
                                        }
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (item.type == "Lost") Color.Red else Color(0xFFEF9A9A)
                                )
                            ) {
                                Text("🔴 Lost")
                            }

                            Button(
                                onClick = {
                                    firestore.collection("lost_found")
                                        .document(item.id)
                                        .update("type", "Found")
                                        .addOnSuccessListener {
                                            Toast.makeText(context, "Marked as 🟢 Found", Toast.LENGTH_SHORT).show()
                                        }
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (item.type == "Found") Color(0xFF2E7D32) else Color(0xFFA5D6A7)
                                )
                            ) {
                                Text("🟢 Found")
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        // ✅ Resolved checkbox
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(
                                checked = item.resolved,
                                onCheckedChange = { checked ->
                                    firestore.collection("lost_found")
                                        .document(item.id)
                                        .update("resolved", checked)
                                        .addOnSuccessListener {
                                            Toast.makeText(
                                                context,
                                                if (checked) "Marked as Resolved ✅" else "Marked as Pending",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                }
                            )
                            Text("Mark as Resolved", fontSize = 14.sp, color = Color.DarkGray)
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        // ✏️ Edit & 🗑️ Delete
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = {
                                    editingItem = item
                                    editTitle = item.title
                                    editDescription = item.description
                                    editContact = item.contact
                                    editType = item.type
                                    showEditDialog = true
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1565C0))
                            ) {
                                Text("Edit")
                            }

                            Button(
                                onClick = {
                                    firestore.collection("lost_found")
                                        .document(item.id)
                                        .delete()
                                        .addOnSuccessListener {
                                            Toast.makeText(context, "Deleted", Toast.LENGTH_SHORT).show()
                                        }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                            ) {
                                Text("Delete")
                            }
                        }
                    }
                }
            }
        }
    }
}