package com.wzr.food.modern.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import dagger.hilt.android.AndroidEntryPoint

/**
 * 唯一 Activity，Compose 单 Activity 架构。
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FoodTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    HomePlaceholder()
                }
            }
        }
    }
}

@Composable
fun FoodTheme(content: @Composable () -> Unit) {
    MaterialTheme(content = content)
}

@Composable
fun HomePlaceholder() {
    Text(text = "Food · modern stack skeleton")
}

@Preview(showBackground = true)
@Composable
fun HomePlaceholderPreview() {
    FoodTheme { HomePlaceholder() }
}
