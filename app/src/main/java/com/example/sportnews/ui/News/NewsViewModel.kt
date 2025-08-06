package com.example.sportnews.ui.News

import android.os.Build
import androidx.compose.runtime.getValue
import coil.network.HttpException
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.sportnews.NewsApplication
import com.example.sportnews.data.DataNews
import com.example.sportnews.data.NewsDataRepository
import kotlinx.coroutines.launch
import java.io.IOException

sealed interface NewsUiState{
    data class Success(val news:List<DataNews>):NewsUiState
    object Error:NewsUiState
    object Loading:NewsUiState
}

class NewsViewModel(val newsRepository: NewsDataRepository):ViewModel(){

    var newsUiState:NewsUiState by mutableStateOf(NewsUiState.Loading)
    private set
    fun getTopSport(){
        viewModelScope.launch {
            newsUiState = NewsUiState.Loading
            newsUiState = try {
                NewsUiState.Success(news = newsRepository.getSport())
            }catch (e: IOException){
            NewsUiState.Error
            }catch (e:HttpException){
                NewsUiState.Error
            }

        }
    }




    companion object{
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
             val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]as NewsApplication)
                val newsRepository = application.container.newsRepository
                NewsViewModel(newsRepository = newsRepository)
            }

        }

    }

}