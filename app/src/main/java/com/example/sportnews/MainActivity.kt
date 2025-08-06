package com.example.sportnews

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.sportnews.ui.News.NewsViewModel
import com.example.sportnews.ui.News.ScreenNews
import com.example.sportnews.ui.theme.SportNewsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SportNewsTheme {
                Scaffold(modifier = Modifier.fillMaxSize(), topBar = { TopBarApp() }
                ) { innerPadding ->
                    val  viewModel: NewsViewModel = viewModel(factory = NewsViewModel.Factory)
                    LaunchedEffect(Unit) {
                        viewModel.getTopSport()
                    }
                    ScreenNews(
                        newsUiState = viewModel.newsUiState,
                        retryAction = viewModel::getTopSport,
                        modifier = Modifier.padding(innerPadding)
                    )

                }
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarApp(modifier: Modifier = Modifier){


        CenterAlignedTopAppBar(
            modifier = modifier,
            colors = TopAppBarDefaults.largeTopAppBarColors(
                containerColor = Color.White, // بني (Brown)
                titleContentColor = Color.Black
            ) ,
            title = {
                Row(horizontalArrangement = Arrangement.Absolute.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()

                ){

                    Text(
                        text ="Top Sport News" ,
                        fontWeight = FontWeight.Bold,
                        modifier = modifier.padding(end = 8.dp),
                        // color = MaterialTheme.colorScheme.onBackground ,
                        style = MaterialTheme.typography.titleLarge
                    )


                }

            },



            )

    }

