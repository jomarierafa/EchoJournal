package com.jvrcoding.echojournal.app

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.jvrcoding.echojournal.app.navigation.NavigationRoot
import com.jvrcoding.echojournal.core.presentation.designsystem.theme.EchoJournalTheme

class MainActivity : ComponentActivity() {
    private lateinit var navController: NavHostController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EchoJournalTheme {
                navController = rememberNavController()
                NavigationRoot(
                    navController = navController
                )
            }
        }
    }


    override fun onNewIntent(intent: Intent) {
        navController.handleDeepLink(intent)
        super.onNewIntent(intent)
    }
}