package com.necsdk

import com.facebook.react.bridge.*

class AeonModule(reactContext: ReactApplicationContext) :
    ReactContextBaseJavaModule(reactContext) {

    override fun getName(): String {
        return "AeonSDK"
    }

    @ReactMethod
    fun initializeSDK(apiKey: String, promise: Promise) {
        try {

            // Call NEC SDK here
            // Example (replace with real SDK call)
            // AeonSDK.initialize(apiKey)

            promise.resolve("SDK Initialized Successfully")

        } catch (e: Exception) {
            promise.reject("AEON_INIT_ERROR", e)
        }
    }

    @ReactMethod
    fun openWalletScreen() {
        val activity = currentActivity ?: return

        // Example if SDK provides activity
        // val intent = Intent(activity, WalletActivity::class.java)
        // activity.startActivity(intent)
    }
}