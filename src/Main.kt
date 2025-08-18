////TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
//// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//class SubStore : Store("", "", "") {
//
//}
//
//fun main() {
//
//    class Car {
//        var brand = ""
//        var model = ""
//        var year = 0
//    }
//    val c1 = Car()
//
//// Access the properties and add some values to it
//    c1.brand = "Ford"
//    c1.model = "Mustang"
//    c1.year = 1969
//
//    println(c1.brand)
//    println(c1)
//
//    val myStore = Store("jarir", "57467234", "book store")
//
//    myStore.category = "library"
//
//    println(myStore.name + " " + myStore.id + " " + myStore.category)
//}









abstract class Math{
    abstract fun calc(num1: Int, num2: Int)
}


class Sum : Math(){
    override fun calc(num1: Int, num2: Int) {
        println(num1 + num2)
    }
}

class Sub : Math(){
    override fun calc(num1: Int, num2: Int) {
        println(num1 - num2)
    }
}

class Multi : Math(){
    override fun calc(num1: Int, num2: Int) {
        println(num1 * num2)
    }
}

class Divi : Math(){
    override fun calc(num1: Int, num2: Int) {
        println(num1 / num2)
    }
}

class Sum2 (var num3: Int, var num4: Int){
    fun sum_numbers(){
        println(num3 + num4)
    }

}

fun  main(){

    val sum = Sum()
    val sub = Sub()
    val multi = Multi()
    val divi = Divi()
    val sum2 = Sum2(3,7)

    sum2.sum_numbers()

    sum.calc(1,8)
    multi.calc(3,6)

}
