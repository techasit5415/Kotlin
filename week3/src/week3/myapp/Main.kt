package week3.myapp

import com.sun.org.apache.xml.internal.security.keys.keyresolver.KeyResolver.length

fun buildAquarium() {
    val myAquarium = Aquarium(length=25,width = 25,height = 40)
    myAquarium.printSize()
//    myAquarium.volume=70
//    myAquarium.printSize()
    val myTower = Aquarium.TowerTank(diameter = 25, height = 40)
    myTower.printSize()
}
fun main (args: Array<String>) {
    buildAquarium()
    makeFish()

}
fun makeFish() {
    val shark = Shark()
    val pleco = Plecostomus()
    println("Shark: ${shark.color}")
    shark.eat()
    println("Plecostomus: ${pleco.color}")
    pleco.eat()
}

