package com.example.sportnews.ui.News

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.sportnews.R
import com.example.sportnews.data.DataNews

@Composable
fun ScreenNews(newsUiState: NewsUiState,
               modifier: Modifier = Modifier,
               retryAction: () -> Unit){
    when(newsUiState){
        is NewsUiState.Success -> NewsList(news = newsUiState.news, modifier = modifier)
        is NewsUiState.Loading -> LoadingScreen(modifier = modifier.size(200.dp))
        is NewsUiState.Error -> ErrorScreen(modifier = modifier, retryAction = retryAction)

    }


}



@Composable
fun NewsList(modifier: Modifier = Modifier, news:List<DataNews>)
{
    LazyColumn(modifier = modifier){
        items(news){news ->
            NewsCard(news = news)
        }

    }

}
@Composable
fun NewsCard(modifier: Modifier = Modifier,news:DataNews){
    var expanded by remember { mutableStateOf(false) }
    //val extraPadding = if (expanded.value) 48.dp else 0.dp


    Card(modifier = Modifier.padding(8.dp),
        colors = CardDefaults.cardColors(
            contentColor = Color.Black,
            containerColor = Color.White
        ),
        onClick = { expanded = !expanded}
        ) {
        Column(modifier = modifier
            .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center) {

                    news.source?.name?.let {
                        Text(
                            text = it, modifier = modifier.padding(3.dp),
                            fontSize = 20.sp,
                            fontWeight = FontWeight.SemiBold,
                            style = MaterialTheme.typography.titleSmall,
                        )
                    }



            AsyncImage(
                model = ImageRequest.Builder(context = LocalContext.current)
                    .data(news.urlToImage)
                    .crossfade(true)
                    .build(),
                contentDescription = null,
                contentScale = ContentScale.FillHeight ,
            //    error = painterResource(R.drawable.ic_broken_image),
                modifier = modifier.padding(top = 8.dp, bottom = 8.dp),

                )
            news.author?.let {
                Text(text = it, modifier = modifier.padding(3.dp),
                    style = MaterialTheme.typography.labelSmall) }

            news.title?.let {
                Text(text = it,
                    fontSize = 16.sp,
                    style = MaterialTheme.typography.titleSmall
                ) }

            news.description?.let {
                Text(text = it, modifier = modifier.padding(3.dp),
                    style = MaterialTheme.typography.labelSmall) }



                        //دالة توسيع البطاقة
                    AnimatedVisibility(visible = expanded) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            news.content?.let {
                                Text(text = it,modifier = modifier.padding(3.dp),
                                    style = MaterialTheme.typography.labelSmall) }

                    news.publishedAt?.let {
                        Text(text = it,modifier = modifier.padding(top = 8.dp),
                            style = MaterialTheme.typography.labelSmall,
                            fontStyle = FontStyle.Italic) }

                    BasicText(

                        buildAnnotatedString {
                            append("")
                            withLink(
                                LinkAnnotation.Url(
                                    news.url.toString(),
                                    TextLinkStyles(style = SpanStyle(color = Color.Red)),
                                )
                            ) {
                                append("Article link")

                            }
                        },modifier = modifier.padding(top = 6.dp),
                    )
                }
            }
            Text(if (expanded) "Show less" else "Show more",
                modifier = modifier.padding(8.dp),
                fontSize = 13.sp, color = Color.Gray)
        }



    }
}

@Composable
fun LoadingScreen(modifier: Modifier = Modifier){
    var loading by remember { mutableStateOf(true) }
    if (!loading) return
    Box (
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        CircularProgressIndicator(
        modifier = Modifier.size(30.dp),
        color = MaterialTheme.colorScheme.surface,
        trackColor = MaterialTheme.colorScheme.scrim

    )  }

}

@Composable
fun ErrorScreen(modifier: Modifier = Modifier,
                retryAction: () -> Unit){
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Error", modifier = modifier)
        Button(onClick = retryAction){
            Text(text = "Retry")
        }

    }

}