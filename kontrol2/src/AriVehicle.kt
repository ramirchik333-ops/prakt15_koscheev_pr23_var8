import kotlinx.coroutines.*
interface AriVehicle {
    fun getInfo(): String
    suspend fun delayedAction(delaySeconds: Long)
    suspend fun coroutinesAction(repeatCount: Int)
}