package com.example.fragmentlearn.presentation.profile

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

/**
 * ViewModel переживает пересоздание Fragment (например, поворот экрана),
 * потому что живёт в отдельном от View жизненном цикле - в этом его смысл в старом стеке.
 * State наружу отдаётся только для чтения через LiveData, менять его можно только отсюда.
 */
class ProfileViewModel : ViewModel() {

    private val _likesCount = MutableLiveData(0)
    val likesCount: LiveData<Int> = _likesCount

    fun onLikeClicked() {
        _likesCount.value = (_likesCount.value ?: 0) + 1
    }
}