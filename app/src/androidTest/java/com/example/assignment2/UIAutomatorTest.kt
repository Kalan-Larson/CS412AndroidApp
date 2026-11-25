package com.example.assignment2

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class UIAutomatorTest {

    @Test
    fun testAppNavigation() {
        val device = UiDevice.getInstance(
            InstrumentationRegistry.getInstrumentation()
        )

        // navigates home
        device.pressHome()

        // opens the app
        val appIcon = device.wait(
            Until.findObject(By.desc("Assignment 2")),
            5000
        )
        assertTrue("App icon not found", appIcon != null)
        appIcon.click()

        // test dismisses the notification popup
        val permissionButton = device.wait(
            Until.findObject(By.text("Allow")),
            2000
        )
        permissionButton?.click()

        // test clicks the explicit activity button
        val button = device.wait(
            Until.findObject(By.text("Start Activity Explicitly")),
            5000
        )
        assertTrue("Navigation button not found", button != null)
        button.click()

        // verifies that a challenge appears
        val challenge = device.wait(
            Until.findObject(By.text("1. Device compatibility")),
            5000
        )
        assertTrue("Challenge not found", challenge != null)
    }
}