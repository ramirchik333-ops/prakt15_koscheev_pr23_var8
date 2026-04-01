import kotlinx.coroutines.*
abstract class AbstractPlane : AriVehicle{
    abstract var brand: String
    abstract var from: String
    abstract var to: String
    abstract var date: String
    abstract var time: String
    abstract var duration: Int
    override fun getInfo() : String {
        return "самолет: $brand, $from -> $to, $date $time, путь: $duration мин"
    }
}