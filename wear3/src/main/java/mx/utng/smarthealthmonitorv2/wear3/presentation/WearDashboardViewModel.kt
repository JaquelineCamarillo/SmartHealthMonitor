package mx.utng.smarthealthmonitorv2.wear3.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

class WearDashboardViewModel : ViewModel() {

    private val _fc = MutableStateFlow(72)
    val fc: StateFlow<Int> = _fc.asStateFlow()

    init {
        viewModelScope.launch {
            while (true) {
                kotlinx.coroutines.delay(5000)
                val nuevoFC = Random.nextInt(60, 121)
                _fc.value = nuevoFC
            }
        }
    }

    fun actualizarFC(nuevoFC: Int) {
        _fc.value = nuevoFC
    }
}