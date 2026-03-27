package com.necsdk

import com.facebook.react.bridge.*

class WalletModule(reactContext: ReactApplicationContext) :
    ReactContextBaseJavaModule(reactContext) {

    override fun getName(): String {
        return "WalletModule"
    }

    @ReactMethod
    fun initializeWallet(promise: Promise) {
        try {
            // Call SDK init or any method
            // OSWalletSDK already initialized in Application

            promise.resolve("Wallet Initialized")
        } catch (e: Exception) {
            promise.reject("ERROR", e)
        }
    }
}