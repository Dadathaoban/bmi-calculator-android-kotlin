// FirstFragment.kt
package com.example.cs4405_02

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.cs4405_02.databinding.FragmentFirstBinding
import android.graphics.Color

enum class BMI_DATA(
    val range: ClosedFloatingPointRange<Double>,
    val message: String,
    val color: Int
) {
    UNDERWEIGHT(0.0..18.5, "You are underweight", Color.YELLOW),
    NORMAL(18.5..24.9, "Your weight is normal", Color.GREEN),
    OVERWEIGHT(25.0..Double.MAX_VALUE, "You are overweight", Color.RED);

    companion object {
        fun get(bmi: Double): BMI_DATA {
            return values().first { it.range.contains(bmi) }
        }
    }
}


fun calculateBMI(
    weight: Double,
    height: Double,
    gender: String
): Double {
    return weight / ((height.toDouble() / 100) * (height / 100)) // height is in cm, so divided by 100 to convert it to meters
}

/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class FirstFragment : Fragment() {

    private var _binding: FragmentFirstBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.calculate.setOnClickListener {
            val weight = binding.weight.text.toString().toDouble()
            val height = binding.height.text.toString().toDouble()
            val gender = if (binding.male.isChecked) "Male" else "Female"

            val bmiScore = calculateBMI(weight, height, gender)
            val bmi = BMI_DATA.get(bmiScore)

            binding.result.text = "Your BMI: $bmiScore. ${bmi.message}"
            binding.result.setTextColor(bmi.color)
            binding.result.visibility = View.VISIBLE

        }

        binding.buttonFirst.setOnClickListener {
            findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment)

        }


    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}