package mx.utng.smarthealthmonitorv2.wear3


import android.content.Context
import android.util.Log
import com.google.android.gms.wearable.Wearable
import kotlinx.coroutines.tasks.await

class WearDataSender(private val context: Context) {

    companion object {
        private const val TAG = "WearDataSender"
    }

    suspend fun enviarFC(bpm: Int) {
        try {
            val nodes = Wearable.getNodeClient(context).connectedNodes.await()
            nodes.forEach { node ->
                Wearable.getMessageClient(context).sendMessage(
                    node.id,
                    "/smarthealthmonitor/fc",
                    bpm.toString().toByteArray()
                ).await()
                Log.d(TAG, "FC enviado: $bpm bpm a ${node.displayName}")
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error enviando FC: ${e.message}")
        }
    }

    suspend fun enviarPasos(pasos: Int) {
        try {
            val nodes = Wearable.getNodeClient(context).connectedNodes.await()
            nodes.forEach { node ->
                Wearable.getMessageClient(context).sendMessage(
                    node.id,
                    "/smarthealthmonitor/pasos",
                    pasos.toString().toByteArray()
                ).await()
                Log.d(TAG, "Pasos enviados: $pasos a ${node.displayName}")
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error enviando pasos: ${e.message}")
        }
    }
}