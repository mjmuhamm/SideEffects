package com.example.sideeffects

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

//how can i call a suspend fun
// use side effect
@Preview
@Composable
fun MyLaunchedEffect() {
    val isLoading = remember { mutableStateOf(false) }
    val data = remember { mutableStateOf(listOf<String>())}
    LaunchedEffect(isLoading.value) {
        if (isLoading.value) {
            val newData = fetchData()
            data.value = newData
            isLoading.value = false
        }
    }

    Column() {
        Button(onClick = {
            isLoading.value = true
        }) { Text("Fetch Data")

        }
        if (isLoading.value) {
            CircularProgressIndicator()
        } else {
            LazyColumn() {
                items(data.value.size) { index ->
                    Text(text = data.value[index])
                }
            }
        }
    }

}

@Composable
fun RememberCoroutineScopeFunction() {
    val scope = rememberCoroutineScope()
    val isLoading = remember { mutableStateOf(false) }
    val data = remember { mutableStateOf(listOf<String>())}


    Column() {
        Button(onClick = {
            scope.launch(Dispatchers.IO) {
                callStripeApi()
                withContext(Dispatchers.Main) {
                    //updateUI
                    //lkajsdflkj
                }
            }
            scope.launch { isLoading.value = true }
        }) { Text("Fetch Data")

        }
        if (isLoading.value) {
            CircularProgressIndicator()
        } else {
            LazyColumn() {
                items(data.value.size) { index ->
                    Text(text = data.value[index])
                }
            }
        }
    }
}

private suspend fun fetchData(): List<String>{
    delay(2000)
    return listOf("Apple", "Banana", "Oranges")
}

private suspend fun callStripeApi() {

}



@Preview
@Composable
fun CheckEmailValidation(){
    var email by remember { mutableStateOf(TextFieldValue("")) }

    Log.i("checkEmailValidation", "recomposition")
    // Derived state that only recomputes when email changes
    val isValidEmail by remember {
        Log.i("checkEmailValidation", "isValidEmail")

        derivedStateOf {
            Log.i("checkEmailValidation", "derivedStateOf")

            email.text.contains("@") &&
                    email.text.contains(".") &&
                    email.text.length > 5

        }
    }

    Column(modifier = Modifier.padding(16.dp)) {
        TextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            isError = !isValidEmail && email.text.isNotEmpty()
        )

        if (!isValidEmail && email.text.isNotEmpty()) {
            Text(
                text = "Please enter a valid email address",
                color = androidx.compose.ui.graphics.Color.Red
            )
        }

        Button(
            onClick = { /* Submit logic */ },
            enabled = isValidEmail
        ) {
            Text("Submit")
        }

        Text("Valid: $isValidEmail")
    }


}