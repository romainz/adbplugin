package com.zanon.android.adb.action.device

import com.intellij.openapi.project.Project
import com.zanon.android.adb.action.BaseAdbAction
import com.zanon.android.adb.util.toCurrentDevice

class AdbDisconnectAction : BaseAdbAction() {

    override fun perform(project: Project) {
        val device = project.toCurrentDevice() ?: return
        sendAdbCommand(project, "disconnect ${device.serialNumber}")
    }
}
