package basics.delegation

class MyService(private val logger: Logger): Logger by logger {
    fun doWork(id: String){
        logger.log("Work is done for id $id")
        Thread.sleep(1000)
        log("finished with id $id")
    }
}