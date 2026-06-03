package com.kreas.validate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kreas.validate.ui.theme.ValidateTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ValidateTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {innerPadding ->
                    App(Modifier.padding(innerPadding))

                }
            }
        }
    }
}

@Composable
fun App(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().imePadding(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        MyTextField("Name",
            "Write your name",
            "^([a-zA-ZÁÉÍÓÚáéíóúÑñ]+ ?)+$",
        )

        Spacer(modifier = Modifier.height(8.dp))

        MyTextField(
            "Age",
            "Write your age",
            "^\\d*$",
            KeyboardType.Number
        )

        Spacer(modifier = Modifier.height(8.dp))

        MyTextField(
            "Weight",
            "Write your weight",
            "^\\d*\\.?\\d*$",
            KeyboardType.Decimal
        )
        Spacer(modifier = Modifier.height(8.dp))

        MyTextField(
            "Password",
            "Write your password",
            "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@=!\\$]).{8,}$",
            KeyboardType.Password,
            visualTransformation = PasswordVisualTransformation()
        )
    }
}

@Composable
fun MyTextField(
    label: String,
    placeholder: String,
    pattern: String = ".*",
    keyboardType: KeyboardType = KeyboardType.Text,
    visualTransformation: VisualTransformation = VisualTransformation.None
){
    var text by remember { mutableStateOf("") }
    val isValid = text.matches(Regex(pattern))

    TextField(
        value = text,
        onValueChange = { text = it },
        label = { Text(label) },
        placeholder = { Text(placeholder) },
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType
        ),
        visualTransformation = visualTransformation,
        isError = text.isNotEmpty() && !isValid
    )

    if(text.isNotEmpty() && !isValid){
        Text("It is not valid!")
    }
}



@Preview(showSystemUi = true)
@Composable
fun AppPreview(){
    ValidateTheme{
        Scaffold(modifier = Modifier.fillMaxSize()) {innerPadding ->
            App(Modifier.padding(innerPadding))
        }
    }
}
