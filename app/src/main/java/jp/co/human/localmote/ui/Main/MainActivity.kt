package jp.co.human.localmote.ui.Main


import android.os.Bundle
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.launch
import jp.co.human.localmote.ui.theme.LocalMoteTheme
import jp.co.human.localmote.ui.screen.LoginScreen
import jp.co.human.localmote.ui.screen.RegisterScreen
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
    val userId = rememberSaveable{mutableStateOf("") }
    NavHost(navController = nav, startDestination = "login"){
        composable("login"){
            LoginScreen(
                onLogin = {id ->
                    userId.value = id
                    nav.navigate("home"){
                        popUpTo("loginId"){inclusive = true}
                    }
                },
                onRegister = {nav.navigate("register")}
            )
        }
        composable("register"){
            RegisterScreen(onDone = {nav.popBackStack()})
        }

        composable("home"){
            HomeScreen(onLogout = {
                userId.value = ""
                nav.navigate(("login")){
                    popUpTo("home"){inclusive = true}
                }
            })
        }
        composable("db"){
            DatabaseCheckScreen()
        }
    }
}

@Composable
fun DatabaseCheckScreen(){
    val context = LocalContext.current
    val db = remember { DbProvider.get(context) }
    val scope = rememberCoroutineScope()
    val result = remember { mutableStateOf("") }

    ScreenFrame {
        Button(
            onClick = {
                scope.launch {
                    result.value = "登録件数: ${db.userDao().count()}"
                }
            }
        ) {
            Text("DBを確認")
        }

        Text(result.value)
    }
}




class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LocalMoteTheme {
            //DatabaseCheckScreen()
            App()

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

