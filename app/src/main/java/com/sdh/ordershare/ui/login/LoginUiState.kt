package com.sdh.ordershare.ui.login

data class LoginUiState(
    val email: String = "pss@naver.com",
    val password: String = "123123",
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val errorMessage: String? = null
)