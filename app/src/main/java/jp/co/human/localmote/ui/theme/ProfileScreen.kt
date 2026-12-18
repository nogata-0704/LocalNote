package jp.co.human.localmote.ui.theme

import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import jp.co.human.localmote.ui.Main.DbProvider
import jp.co.human.localmote.ui.screen.ScreenFrame
import org.intellij.lang.annotations.Language

@Composable
fun ProfileScreen(userId: String,onBack: () -> Unit){
    val context = LocalContext
    val dao = remember{ DbProvider.get(context).userDao() }
    val scope = rememberCoroutineScope()
    val name = remember { mutableStateOf("") }
    val message = remember { mutableStateOf("") }
    val ready = remember { mutableStateOf("") }

    LaunchedEffect(userId) {
        val user = dao.findById(userId)
        if (user == null){
            message.value = "ユーザーが見つかりません"
        }else{
            name.value = user.name
            ready.value = true.toString()
        }
    }
    ScreenFrame {
        Text("プロフィール")
        Text("ID:" + userId)
        TextField(name.value,{name.value = it},
            label = {Text("名前")}, enabled = ready.value)
    }
}