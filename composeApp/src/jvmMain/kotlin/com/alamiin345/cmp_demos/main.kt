package com.alamiin345.cmp_demos

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "CMP-Demos",
    ) {
        App()
    }
}