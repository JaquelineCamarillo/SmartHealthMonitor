package mx.utng.smarthealthmonitorv2.wear3.presentation

import mx.utng.smarthealthmonitorv2.wear3.HealthDataService
import android.Manifest
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import androidx.wear.compose.material.*
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private var statusMessage by mutableStateOf("Solicitando permisos...")

    private val requestPermissions = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val allGranted = permissions.values.all { it }
        if (allGranted) {
            statusMessage = "Monitoreando..."
            lifecycleScope.launch {
                HealthDataService.registrar(applicationContext)
                statusMessage = "Sensor activo ✓"
            }
        } else {
            statusMessage = "⚠ Permisos denegados"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val permisos = mutableListOf(
            Manifest.permission.BODY_SENSORS,
            Manifest.permission.ACTIVITY_RECOGNITION
        )
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permisos.add("android.permission.health.READ_HEART_RATE")
            permisos.add("android.permission.health.READ_STEPS")
        }

        setContent {
            WearApp(status = statusMessage)
        }

        requestPermissions.launch(permisos.toTypedArray())
    }
}

@Composable
fun WearApp(status: String) {
    MaterialTheme {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text("SmartHealth", style = MaterialTheme.typography.title2)
                Text(status, style = MaterialTheme.typography.body2,
                    color = Color.Gray)
            }
        }
    }
}