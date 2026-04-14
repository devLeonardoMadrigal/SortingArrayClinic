package com.example.sortingarrayclinic

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.sortingarrayclinic.ui.theme.SortingArrayClinicTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SortingArrayClinicTheme {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = "ScreenA"){
                    composable(route = "ScreenA", ){
                        ScreenA(
                            navController = navController
                        )
                    }
                    composable(route = "ScreenB/{numbersInStringFormat}",){ backStackEntry ->

                        val numbersInStringFormat = backStackEntry.arguments?.getString("numbersInStringFormat")

                        ScreenB(
                            navController = navController,
                            numbersInStringFormat = numbersInStringFormat ?: ""
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ScreenA(navController: NavController) {
    Column(Modifier.fillMaxSize()
    , horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {

        var inputText by remember { mutableStateOf("") }

        Text("Enter your numbers separated by commas (0,1,0,3,12)")
        TextField(
            value = inputText,
            onValueChange = {inputText = it}
        )

        Button(onClick =
            { navController.navigate("ScreenB/$inputText") }
        ) { Text("Get result",)}

    }
}

@Composable
fun ScreenB(navController: NavController,
            numbersInStringFormat: String
) {
    Column(
        Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        val inputTextCharArray = numbersInStringFormat.toCharArray()
        val inputNumberArray = mutableListOf<Int>()

        inputTextCharArray.forEach {
            if(it.digitToIntOrNull() !== null){
                inputNumberArray.add(it.digitToInt())
            }
        }

        Text("INPUT: ${inputNumberArray}")
        Text("RESULT: ${sortArray(inputNumberArray)}")

        Button(onClick =
            { navController.popBackStack() }
        ) { Text("GO BACK")}

    }
}


fun sortArray(myList: List<Int>):List<Int> {
    val zeroItems = mutableListOf<Int>()
    val nonZeroItems = mutableListOf<Int>()


    val myResult = mutableListOf<Int>()

    myList.forEach { currentItem ->
        if (currentItem == 0) {
            zeroItems.add(currentItem)
        } else {
            nonZeroItems.add(currentItem)
        }
    }

    myResult.addAll(nonZeroItems)
    myResult.addAll(zeroItems)

    return myResult

}













