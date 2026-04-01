import kotlinx.coroutines.*
fun main() = runBlocking {
    var planes = arrayOfNulls<Plane>(3)
    for (i in 0..2){
        println("\n--- ввод данных для самолета ${i+1} ---")
        print("марка: ")
        var brand = readln()
        println("пункт отправления: ")
        var from = readln()
        println("пункт назначения: ")
        var to = readln()
        println("дата отправления: ")
        var date = readln()
        println("время отправления: ")
        var time = readln()
        println("время в пути(мин): ")
        var duration = readln().toInt()
        planes[i] = Plane(brand,from,to,date,time,duration)
    }
    println("\n=== информация о самолетах ===")
    for (plane in planes){
        println(plane?.getInfo())
    }
    print("\nвведите задержкув секундах: ")
    var delaySec = readln().toLong()
    print("введите кол-во запусков coroutinesAction: ")
    var repeatCount = readln().toInt()
    println("\n=== выполнение delayAction ===")
    for(plane in planes){
        plane?.delayedAction(delaySec)
    }
    println("\n=== выполнение coroutineAction ===")
    var jobs = mutableListOf<Job>()
    for(plane in planes){
        jobs.add(launch {plane?.coroutinesAction(repeatCount)})
    }
    jobs.forEach{ it.join() }
    println("\nготово")
}