package jp.co.human.localmote.ui.Main


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.navigation.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import jp.co.human.localmote.ui.theme.LocalMoteTheme
import jp.co.human.localmote.ui.screen.LoginScreen
import jp.co.human.localmote.ui.screen.ScreenFrame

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
fun HomeScreen(onLogout: () -> Unit){
    ScreenFrame {
        Text("ホーム")
        Button(onClick = onLogout){
            Text("ログアウト")
        }
    }
}
@Composable
fun App(){
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = "login"){
        composable("login"){
            LoginScreen(onLogin = {nav.navigate("home")})
        }
        composable("home"){
            HomeScreen(onLogout = {nav.popBackStack()   })
        }
    }
}



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LocalMoteTheme {
                ScreenFrame { LoginScreen(onLogin) }

                /*Scaffold { innerPadding ->
                    Column(

                       modifier = Modifier.padding( paddingValues = innerPadding)
                    ) {
                        LoginScreen()
                    }
                }*/
            }
        }
    }
}