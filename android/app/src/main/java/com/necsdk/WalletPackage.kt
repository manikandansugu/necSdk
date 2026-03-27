package com.necsdk

import com.facebook.react.ReactPackage
import com.facebook.react.bridge.*
import com.facebook.react.uimanager.ViewManager

class WalletPackage : ReactPackage {
    override fun createNativeModules(reactContext: ReactApplicationContext)
        : List<NativeModule> {
        return listOf(WalletModule(reactContext))
    }

    override fun createViewManagers(reactContext: ReactApplicationContext)
        : List<ViewManager<*, *>> {
        return emptyList()
    }
}