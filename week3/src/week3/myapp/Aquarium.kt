package week3.myapp

import kotlin.math.PI

open class Aquarium (var length: Int = 100, var width: Int = 20, open var height: Int = 40){
    init {
        println("aquarium initializing")
    }
//    init {
//        // 1 liter = 1000 cm^3
//        println("Volume: ${width * length * height / 1000} liters")
//    }
    constructor (numberofFish: Int) : this(){
        val tank = numberofFish * 2000 *1.1
        height = (tank/ (length*width)).toInt()
    }
         open var volume: Int
        get() = width * height * length / 1000  // 1000 cm^3 = 1 liter
        set(value){
            height = ((value * 1000) / (width * length)).toInt()
        }
    open var shape: String = "Rectangle"
    open var water: Double = 0.0
        get()= volume*0.9



    fun printSize(){
//        println("width: $width cm " + "length: $length cm " + "height: $height cm ")
        println("volume = $volume liters water: $water water liters ")

    }
    class TowerTank (override var height: Int, var diameter: Int): Aquarium(height = height, width = diameter, length = diameter) {
        override var volume: Int
            // ellipse area = π * r1 * r2
            get() = (width/2 * length/2 * height / 1000 * PI).toInt()
            set(value) {
                height = ((value * 1000 / PI) / (width/2 * length/2)).toInt()
            }

        override var water = volume * 0.8
        override var shape = "cylinder"
    }
}