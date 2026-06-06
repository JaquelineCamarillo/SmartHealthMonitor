package mx.utng.smarthealthmonitorv2


import android.app.Application
import mx.utng.smarthealthmonitorv2.data.SmartHealthRepository

class SmartHealthApp : Application() {
    override fun onCreate() {
        super.onCreate()
        SmartHealthRepository.init(this)
    }
}