package com.zanon.android.adb.action.application

import com.intellij.openapi.project.Project
import com.zanon.android.adb.action.BaseAdbAction
import com.zanon.android.adb.util.dialog.ApplicationSelectionDialog
import com.zanon.android.adb.util.toCurrentDevice

class UninstallAction : BaseAdbAction() {

    override fun perform(project: Project) {
        val device = project.toCurrentDevice() ?: return
        ApplicationSelectionDialog(
            dialogTitle = DIALOG_TITLE,
            button = DIALOG_BUTTON,
            action = { applicationId, _ ->
                sendAdbCommand(project, "-s ${device.serialNumber} uninstall $applicationId")
            }
        ).show()
    }

    private companion object {
        const val DIALOG_TITLE = "Uninstall application"
        const val DIALOG_BUTTON = "Uninstall"
    }

}

