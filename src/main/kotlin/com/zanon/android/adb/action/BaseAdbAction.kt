package com.zanon.android.adb.action

import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.project.Project
import com.zanon.android.adb.util.AdbCommandDelegate

abstract class BaseAdbAction : AnAction() {

    private val adbCommandDelegate = AdbCommandDelegate()

    final override fun actionPerformed(event: AnActionEvent) {
        val project = event.project ?: return
        perform(project)
    }

    protected abstract fun perform(project: Project)

    protected fun sendAdbCommand(project: Project, command: String) {
        adbCommandDelegate.sendAdbCommand(command, project)
    }
}
