package jp.co.human.localmote


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import jp.co.human.localmote.ui.theme.LocalMoteTheme
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.unit.dp
@Composable
fun MainScreen() {

    val loginId = rememberSaveable { mutableStateOf("") }
    val password = rememberSaveable { mutableStateOf("") }

    val message = rememberSaveable { mutableStateOf("")}

    val messageId = rememberSaveable { mutableStateOf("") }
    val messagePassword = rememberSaveable { mutableStateOf("") }

        Text("ログイン")

        Button(
            onClick = {
                loginId.value = ""
                password.value = ""
                messageId.value = ""
                messagePassword.value = ""
            }
        ) {
            Text("クリア")
        }

        Text(messageId.value)
        Text(messagePassword.value)
    }


fun loginError(id: String,password: String): String{
    if (id.isBlank()|| password.isBlank()){
        return "IDとパスワードを入力してください"
    }
    if (id != "student" || password != "practice123"){
        return "IDとパスワードが違います"
    }
    return ""
}



@Composable
fun ScreenFrame(content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier.fillMaxSize()
            .safeDrawingPadding().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        content()
    }
}

@Composable
fun LoginScreen() {
    val loginId = rememberSaveable { mutableStateOf("") }
    val password = rememberSaveable { mutableStateOf("") }
    val message = rememberSaveable { mutableStateOf("") }
    ScreenFrame {
        Text("ログイン")
        TextField(
            value = loginId.value,
            onValueChange = {loginId.value = it},
            label = {Text("ID")},
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        TextField(
            value = password.value,
            onValueChange = {loginId.value = it},
            label = {Text("パスワード")},
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                message.value = "入力したID：" + loginId.value
                
            }
        ) {
            Text("入力を確認")
        }
        Text(message.value)
    }

    /*Button(
        onClick = {
            message.value = loginError(
                loginId.value.trim(),password.value
            )
            if (message.value.isEmpty()){
                password.value = ""
                onLogin()
            }
        }
    ){
        Text("ログイン")
    }*/
}






class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LocalMoteTheme {
                LoginScreen()
                /*Scaffold { innerPadding ->
                    Column(

                       modifier = Modifier.padding( paddingValues = innerPadding)
                    ) {
                        MainScreen()
                    }
                }*/
            }
        }
    }
}





/*@Composable
fun MainActivityPreview() {
    LocalMoteTheme() {
        LoginScreen(
    }
}*/