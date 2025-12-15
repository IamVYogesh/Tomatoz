package com.example.tomato.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tomato.data.dataClasses.Restaurant
import com.example.tomato.data.repository.HomePageRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class ApiState<out T> {
    object Loading : ApiState<Nothing>()
    data class Success<T>(val data: T) : ApiState<T>()
    data class Error(val message: String) : ApiState<Nothing>()
}


@HiltViewModel
class SharedRestaurantViewModel @Inject constructor(
    private val homeRepository: HomePageRepository
) : ViewModel() {

    private val _apiState =
        MutableStateFlow<ApiState<List<Restaurant>>>(ApiState.Loading)
    val apiState = _apiState.asStateFlow()

    private val _restaurants = MutableStateFlow<List<Restaurant>>(emptyList())
    val restaurants = _restaurants.asStateFlow()

    private val _selectedRestaurantId = MutableStateFlow<String?>(null)

    val selectedRestaurant: StateFlow<Restaurant?> = combine(
        restaurants,
        _selectedRestaurantId
    ) { list, id ->
        list.firstOrNull { it.id == id }
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        null
    )

    init {
        getRestaurants()
    }

    fun getRestaurants() {
        viewModelScope.launch {
            _apiState.value = ApiState.Loading
            try {
                homeRepository.getRestaurants().collect { list ->
                    _restaurants.value = list
                    _apiState.value = ApiState.Success(list)
                }
            } catch (e: Exception) {
                _apiState.value = ApiState.Error(e.message ?: "Error")
            }
        }
    }

    fun selectRestaurant(id: String) {
        _selectedRestaurantId.value = id
    }
}
