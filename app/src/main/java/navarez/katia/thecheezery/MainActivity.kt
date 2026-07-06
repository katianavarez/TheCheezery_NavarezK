package navarez.katia.thecheezery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import navarez.katia.thecheezery.navigation.AppNavigation
import navarez.katia.thecheezery.ui.theme.TheCheezeryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TheCheezeryTheme {
                AppNavigation()
            }
        }
    }
}
