package com.app.navigation3.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.app.navigation3.auth.LoginScreen
import com.app.navigation3.auth.LoginViewModel
import com.app.navigation3.auth.RegisterScreen
import com.app.navigation3.auth.SharedAuthViewModel
import com.app.navigation3.navigation.Route

@Composable
fun TodoNavigation(modifier: Modifier = Modifier) {
    val todoBackStack = rememberNavBackStack(Route.Todo.TodoList)
    NavDisplay(
        backStack = todoBackStack,
        modifier = modifier,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<Route.Todo.TodoList> {
                TodoListScreen(onTodoClick = {
                    todoBackStack.add(Route.Todo.TodoDetail(it))
                })
            }
            entry<Route.Todo.TodoDetail> {
                TodoDetailScreen(
                    todo = it.todo
                )
            }
        }

    )
}