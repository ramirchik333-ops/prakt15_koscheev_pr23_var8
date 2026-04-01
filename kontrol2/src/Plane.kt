import kotlinx.coroutines.*
class Plane( override var brand: String,  override var from: String, override var to: String, override var date: String, override var time: String, override var duration: Int) : AbstractPlane() {
    override suspend fun delayedAction(delaySeconds: Long) {
        println("${Thread.currentThread().name}: задержка для $brand в ${delaySeconds} сек")
        delay(delaySeconds*999999999)
        println("${Thread.currentThread().name}: задержка завершена для $brand ")
    }

    override suspend fun coroutinesAction(repeatCount: Int) {
       println("${Thread.currentThread().name}: запуск coroutinection для $brand")
        repeat(repeatCount){ i->
            delay(500)
            println("${Thread.currentThread().name}: $brand - действие ${i+1}")
        }
        println("${Thread.currentThread().name}: завершено для $brand")
    }
}