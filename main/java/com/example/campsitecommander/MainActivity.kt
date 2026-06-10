// ST10535109 Godly Tinyiko Nxesane 

package com.example.campsitecommander


import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.campsitecommander.ui.theme.CampsiteCommanderTheme

class MainActivity : ComponentActivity() {

    companion object {
        val itemNameArray = ArrayList<String>()
        val categoryArray = ArrayList<String>()
        val QuantityArray = ArrayList<Int>()
        val commentsArray = ArrayList<String>()
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activitymain)

        val edititemName = findViewById<EditText>(R.id.edititemName)
        val editCategory = findViewById<EditText>(R.id.editCategory)
        val editQuantity = findViewById<EditText>(R.id.editQuantity)
        val editComments = findViewById<EditText>(R.id.editcomments)

        val btnAddGear = findViewById<Button>(R.id.button)
        val btnTotal = findViewById<Button>(R.id.button2)
        val btnReturn = findViewById<Button>(R.id.button3)

        btnAddGear.setOnClickListener {
            itemNameArray.add(edititemName.text.toString())
            categoryArray.add(editCategory.text.toString())
            QuantityArray.add(editQuantity.text.toString().toInt())
            commentsArray.add(editComments.text.toString())

            //Error Handling
            if (edititemName.text.toString().isEmpty() || editCategory.text.toString()
                    .isEmpty() || editQuantity.text.toString()
                    .isEmpty() || editComments.text.toString().isEmpty()
            ) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                Log.e("Error", "Please fill in all fields")
            } else {
                try {
                    val quantity = editQuantity.text.toString().toInt()
                    itemNameArray.add(edititemName.text.toString())
                    categoryArray.add(editCategory.text.toString())
                    QuantityArray.add(quantity)
                    commentsArray.add(editComments.text.toString())
                } catch (e: NumberFormatException) {
                    Toast.makeText(this, "Please enter a valid quantity", Toast.LENGTH_SHORT).show()
                    Log.e("Error", "Please enter a valid quantity")
                }
                Toast.makeText(this, "Item added", Toast.LENGTH_SHORT).show()
                Log.i("Success", "Item added")

                //clear inputs
                edititemName.text.clear()
                editCategory.text.clear()
                editQuantity.text.clear()
                editComments.text.clear()
            }
        }


        enableEdgeToEdge()
        setContent {
            CampsiteCommanderTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CampsiteCommanderTheme {
        Greeting("Android")
    }
}