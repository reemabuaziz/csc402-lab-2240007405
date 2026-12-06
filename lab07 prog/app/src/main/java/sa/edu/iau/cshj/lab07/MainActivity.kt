package sa.edu.iau.cshj.lab07

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.lab07.ui.CampusNewsRoute
import sa.edu.iau.cshj.lab07.ui.CourseRatingRoute

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    var showNews by rememberSaveable { mutableStateOf(false) }
                    Scaffold { innerPadding ->
                        Column(
                            modifier = Modifier.fillMaxSize().padding(innerPadding),
                            verticalArrangement = Arrangement.Top
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(onClick = { showNews = false }) { Text("Course Rating") }
                                Button(onClick = { showNews = true }) { Text("Campus News") }
                            }
                            if (showNews) {
                                CampusNewsRoute(onBackClick = { showNews = false }, modifier = Modifier.weight(1f))
                            } else {
                                CourseRatingRoute(code = "CSC 402", modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }
        }
    }
}
