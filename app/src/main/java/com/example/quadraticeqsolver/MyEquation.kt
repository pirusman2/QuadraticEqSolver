package com.example.quadraticeqsolver

import android.view.View
import androidx.databinding.BaseObservable
import androidx.databinding.Bindable
import com.example.quadraticeqsolver.databinding.ActivityMainBinding
import kotlin.math.sqrt

class MyEquation (var binding:ActivityMainBinding): BaseObservable() {

    @Bindable
    var a: String = ""
        set(value) {
            field = value
            notifyPropertyChanged(BR.a)
        }

    @Bindable
    var b: String = ""
        set(value) {
            field = value
            notifyPropertyChanged(BR.b)
        }
    @Bindable
    var c: String = ""
        set(value) {
            field = value
            notifyPropertyChanged(BR.c)
        }

    fun solveEquation(view: View){

        // convert strings to integer
        var a = a.toInt()
        var b = b.toInt()
        var c = c.toInt()

        // calculating the discriminant
        var discriminant = ((b*b) - (4*a*c))

        // finding the solution (Roots)
        var x1: Double
        var x2: Double
        if (discriminant > 0){
            // two real and distinct roots

            x1 = (-b + sqrt(discriminant.toDouble()))/(2*a)
            x2 = (-b + sqrt(discriminant.toDouble()))/(2*a)

            // display the results in the textView
            binding.resultText.text = "X1 = ${x1}, X2 = ${x2}"
        }

        else if(discriminant < 0){
            binding.resultText.text = "No real Roots (Complex Roots)"
        }
        else{
            // discriminant is 0
            // one real solution (Double Root)
            x1 = (-b / (2*a)).toDouble()

            binding.resultText.text = "X1 = ${x1}"
        }

    }

}