// class Employee{
//     private var salary: Int=0
//     fun setSalary(s:Int) {
//         salary =s
//     }

//     fun getSalary()=salary
// }

// fun main(){

//     val emp=Employee()
//     emp.setSalary(500000)
//     println("salary: ${emp.getSalary()}")
// }

// open class Animal{
//     open fun sound(){
//         println("Animal sound")

//     }
// }
// class Dog:Animal(){

//     override fun sound(){
//         println("Bark")
//     }
// }

// fun main(){

//     val a:Animal=Dog()
//     a.sound()
// }



// class Counter{

//     companion object{
//         var count=0
//     }
//     init { count++}
// }

// fun main(){

//     val a=Counter()
//     val b=Counter()
//     val c=Counter()

//     println(Counter.count)
// }


// class Engine{

//     fun start(){

//         println("Engine Started")

//     }
// }

// class Car(private val engine: Engine){

//     fun run(){
//         engine.start()
//     }
// }
// fun main(){

//     val eng=Engine()
//     val car=Car(eng)
//     car.run()
// }



interface Engine {
    fun start()
}

class PetrolEngine : Engine {
    override fun start() {
        println("Petrol Engine Started")
    }
}

class ElectricEngine : Engine {
    override fun start() {
        println("Electric Engine Started")
    }
}

class Car(private val engine: Engine) {

    fun run() {
        engine.start()
    }
}

fun main() {

    val engine = ElectricEngine()
    val car = Car(engine)

    car.run()
}


/*

The above program is demonstration of dependency injections where the class Car is not creating its own
engine it is provided by outside

and Car class never know which engine object is provided by main 
 */