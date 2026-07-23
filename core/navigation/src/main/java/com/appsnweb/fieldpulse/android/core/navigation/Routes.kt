package com.appsnweb.fieldpulse.android.core.navigation

import kotlinx.serialization.Serializable

// --- Graphs ---
@Serializable data object AuthGraph
@Serializable data object TaskGraph
@Serializable data object TrackingGraph

// --- Auth Routes ---
@Serializable data object LoginRoute
@Serializable data object RegisterRoute

// --- Task Routes ---
@Serializable data object TaskListRoute

@Serializable
data class TaskDetailRoute(
    val taskId: String
)

@Serializable
data class DynamicFormRoute(
    val taskId: String,
    val formSchemaId: String
)

// --- Tracking Routes ---
@Serializable data object LiveMapRoute