package com.zanon.android.adb.action.application

import com.intellij.openapi.fileChooser.FileChooser
import com.intellij.openapi.fileChooser.FileChooserDescriptorFactory
import com.intellij.openapi.project.Project
import com.zanon.android.adb.action.BaseAdbAction
import com.zanon.android.adb.util.toCurrentDevice

/**
 * Choose an apk file and install it on the selected device
 */
class InstallAction : BaseAdbAction() {

    override fun perform(project: Project) {
        val device = project.toCurrentDevice() ?: return
        val apkFile = FileChooser.chooseFile(FileChooserDescriptorFactory.createSingleFileDescriptor(), project, null)
            ?: return
        sendAdbCommand(project, "-s ${device.serialNumber} install -r -t -d ${apkFile.path}")
    }
}
