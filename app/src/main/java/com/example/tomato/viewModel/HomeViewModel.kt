package com.example.tomato.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tomato.data.dataClasses.Restaurant
import com.example.tomato.data.repository.HomePageRepository
import com.google.protobuf.Api
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.compose
import kotlinx.coroutines.launch


//sealed class ApiState<out T>{
//    object Loading : ApiState<Nothing>()
//    data class Success<T>(val data : List<Restaurant>): ApiState<T>()
//    data class Error(val message : String) : ApiState<Nothing>()
//}
//@HiltViewModel
//class HomeViewModel @Inject constructor(val homeRepository: HomePageRepository) : ViewModel() {
//
//    private val _apiState = MutableStateFlow<ApiState<List<Restaurant>>>(ApiState.Loading)
//    val apiState = _apiState.asStateFlow()
//
//    init {
//        getRestaurants()
//        Log.d("TAG", "api called")
//    }
//    fun getRestaurants(){
//        viewModelScope.launch {
//            try{
//                _apiState.value = ApiState.Loading
//                homeRepository.getRestaurants().collect { restaurant ->
//                    val data = restaurant.map { it }
//                    _apiState.value = ApiState.Success(data)
//                }
//            }catch(e : Exception){
//                _apiState.value = ApiState.Error(e.message.toString())
//            }
//        }
//    }
//}