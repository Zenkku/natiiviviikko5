package com.example.sjengaa.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.sjengaa.ViewModel.WeatherViewModel
import com.example.sjengaa.ui.components.SearchBar
import com.example.sjengaa.ui.components.WeatherContent
import com.example.sjengaa.util.Result
import com.example.sjengaa.ui.components.ErrorScreens




    @Composable
    fun WeatherScreen(viewModel: WeatherViewModel = viewModel()) {
        // collectAsState() muuntaa StateFlown Compose-tilaksi
        val searchQuery by viewModel.searchQuery.collectAsState()
        val weatherState by viewModel.weatherState.collectAsState()

        Column(modifier = Modifier.fillMaxSize()) {
            // Hakukenttä
            SearchBar(
                query = searchQuery,
                onQueryChange = {  viewModel.onSearchQueryChange(it) },
                onSearch = { viewModel.searchWeather() }
            )

            // Säätiedot - when käsittelee kaikki Result-tilat
            when (val state = weatherState) {
                is Result.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
                is Result.Success -> {
                    WeatherContent(weather = state.data)
                }
                is Result.Error -> {
                    ErrorScreens(
                        message = state.exception.message ?: "Virhe",
                        onRetry = { viewModel.searchWeather() }
                    )
                }
            }
        }
}