package com.appsnweb.fieldpulse.android.feature.tasks.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.appsnweb.fieldpulse.android.core.network.observer.ConnectivityObserver
import com.appsnweb.fieldpulse.android.feature.tasks.domain.model.Task
import com.appsnweb.fieldpulse.android.feature.tasks.domain.model.TaskStatus
import com.appsnweb.fieldpulse.android.feature.tasks.domain.usecase.ObserveTasksUseCase
import com.appsnweb.fieldpulse.android.feature.tasks.domain.usecase.RefreshTasksUseCase
import com.appsnweb.fieldpulse.android.feature.tasks.domain.usecase.UpdateTaskStatusUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TasksViewModel @Inject constructor(
    observeTasksUseCase: ObserveTasksUseCase,
    private val refreshTasksUseCase: RefreshTasksUseCase,
    private val updateTaskStatusUseCase: UpdateTaskStatusUseCase,
    connectivityObserver: ConnectivityObserver
) : ViewModel() {

    val tasks: StateFlow<List<Task>> = observeTasksUseCase()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val networkStatus: StateFlow<ConnectivityObserver.Status> = connectivityObserver.observe()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ConnectivityObserver.Status.Available)

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            refreshTasksUseCase()
        }
    }

    fun markInProgress(taskId: String) {
        viewModelScope.launch {
            updateTaskStatusUseCase(taskId, TaskStatus.IN_PROGRESS)
        }
    }

    fun markCompleted(taskId: String) {
        viewModelScope.launch {
            updateTaskStatusUseCase(taskId, TaskStatus.COMPLETED)
        }
    }
}