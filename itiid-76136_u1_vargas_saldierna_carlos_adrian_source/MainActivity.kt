@file:OptIn(ExperimentalMaterial3Api::class)
package upv_dap.sep_dic_25.itiid_76136.piu1.z_u1_vargas_saldierna_carlosadrian

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.ceil
import kotlin.math.abs

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                CalculadoraPropinaAppSimple()
            }
        }
    }
}


fun roundUpTo(amount: Double, step: Double): Double =
    if (step <= 0) amount else ceil(amount / step) * step

@Composable
fun CalculadoraPropinaAppSimple() {
    var montoCuenta by remember { mutableStateOf("") }
    var porcentajePropinaTxt by remember { mutableStateOf("15") }   
    var numeroPersonas by remember { mutableStateOf("1") }


    var opcionRedondeoPorPersona by remember { mutableStateOf("Sin redondeo") }

    val scroll = rememberScrollState()


    val cuenta = montoCuenta.toDoubleOrNull() ?: 0.0

    val porcentajePropina = (porcentajePropinaTxt.replace(',', '.').toDoubleOrNull() ?: 0.0)
        .coerceIn(0.0, 100.0)

    val personas = (numeroPersonas.toIntOrNull() ?: 1).coerceAtLeast(1)


    val propinaCalculada = cuenta * (porcentajePropina / 100.0)
    val totalSinRedondeo = cuenta + propinaCalculada


    val basePorPersona = if (personas > 0) totalSinRedondeo / personas else 0.0
    val totalPorPersonaFinal = when (opcionRedondeoPorPersona) {
        "Al dólar entero" -> roundUpTo(basePorPersona, 1.0)
        "A los $5"        -> roundUpTo(basePorPersona, 5.0)
        "A los $10"       -> roundUpTo(basePorPersona, 10.0)
        "A los $50"       -> roundUpTo(basePorPersona, 50.0)
        else              -> basePorPersona
    }


    val totalFinal = totalPorPersonaFinal * personas
    val propinaFinal = totalFinal - cuenta
    val porcentajeFinal = if (cuenta > 0) (propinaFinal / cuenta) * 100.0 else 0.0

    val total = totalFinal
    val propina = propinaFinal
    val totalPorPersona = totalPorPersonaFinal
    val propinaPorPersona = totalPorPersonaFinal - (if (personas > 0) cuenta / personas else 0.0)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .padding(20.dp)
            .verticalScroll(scroll),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                text = "💰 Calculadora de Propinas",
                style = MaterialTheme.typography.headlineMedium.copy(
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.padding(24.dp)
            )
        }


        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Datos de la cuenta",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                )


                OutlinedTextField(
                    value = montoCuenta,
                    onValueChange = { montoCuenta = it },
                    label = { Text("Monto de la cuenta") },
                    placeholder = { Text("0.00") },
                    leadingIcon = { Text("$", style = MaterialTheme.typography.bodyLarge) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )


                OutlinedTextField(
                    value = porcentajePropinaTxt,
                    onValueChange = { txt ->

                        if (txt.isEmpty() || txt.all { it.isDigit() || it == '.' || it == ',' }) {
                            porcentajePropinaTxt = txt
                        }
                    },
                    label = { Text("Porcentaje de propina") },
                    placeholder = { Text("15") },
                    trailingIcon = { Text("%", style = MaterialTheme.typography.bodyLarge) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )


                OutlinedTextField(
                    value = numeroPersonas,
                    onValueChange = { txt ->
                        if (txt.all { it.isDigit() } || txt.isEmpty()) {
                            numeroPersonas = txt
                        }
                    },
                    label = { Text("Número de personas") },
                    placeholder = { Text("1") },
                    leadingIcon = { Text("👥", fontSize = 16.sp) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )


                Column {
                    Text(
                        text = "Redondear total por persona",
                        style = MaterialTheme.typography.bodyLarge
                    )

                    val opcionesRedondeoPersona = listOf(
                        "Sin redondeo",
                        "Al dólar entero",
                        "A los $5",
                        "A los $10",
                        "A los $50"
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        opcionesRedondeoPersona.take(3).forEach { opcion ->
                            FilterChip(
                                onClick = { opcionRedondeoPorPersona = opcion },
                                label = {
                                    Text(
                                        text = when (opcion) {
                                            "Sin redondeo"   -> "Sin"
                                            "Al dólar entero"-> "$1"
                                            else             -> opcion
                                        },
                                        fontSize = 12.sp
                                    )
                                },
                                selected = opcionRedondeoPorPersona == opcion,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        opcionesRedondeoPersona.drop(3).forEach { opcion ->
                            FilterChip(
                                onClick = { opcionRedondeoPorPersona = opcion },
                                label = { Text(text = opcion, fontSize = 12.sp) },
                                selected = opcionRedondeoPorPersona == opcion,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }


        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F9FA))
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "📊 Resumen",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                )

                ResultRow("Subtotal", cuenta)


                ResultRow("Propina (${("%.2f".format(porcentajePropina)).trimEnd('0').trimEnd('.') }%)", propina)

                val propinaOriginal = (cuenta * (porcentajePropina / 100.0))
                if (abs(propina - propinaOriginal) > 0.009) {
                    Text(
                        text = "Propina original: ${"%.2f".format(propinaOriginal)}",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }

                Divider(
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                    thickness = 1.dp
                )

                val etiquetaTotal = buildString {
                    append("Total")
                    if (opcionRedondeoPorPersona != "Sin redondeo") {
                        append(" · Persona: ${opcionRedondeoPorPersona}")
                    }
                }
                ResultRow(label = etiquetaTotal, amount = total, isTotal = true)

                if (personas > 1) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Entre $personas personas:",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.Medium
                                )
                            )
                            ResultRow("Total por persona", totalPorPersona)
                            ResultRow("Propina por persona", propinaPorPersona)
                        }
                    }
                }

  
                Text(
                    text = "Porcentaje final efectivo: ${"%.2f".format(porcentajeFinal)}%",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )
            }
        }
    }
}

@Composable
fun ResultRow(label: String, amount: Double, isTotal: Boolean = false) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = if (isTotal) {
                MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            } else {
                MaterialTheme.typography.bodyLarge
            }
        )
        Text(
            text = "$${"%.2f".format(amount)}",
            style = if (isTotal) {
                MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            } else {
                MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium)
            }
        )
    }
}
