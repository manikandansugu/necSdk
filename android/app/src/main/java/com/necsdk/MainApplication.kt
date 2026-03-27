package com.necsdk

import android.app.Application
import android.content.res.Configuration
import com.facebook.react.PackageList
import com.facebook.react.ReactApplication
import com.facebook.react.ReactHost
import com.facebook.react.ReactNativeApplicationEntryPoint.loadReactNative
import com.facebook.react.defaults.DefaultReactHost.getDefaultReactHost
import com.nec.core.CoreModule
import com.nec.oswallet.OSWalletSDK

class MainApplication : Application(), ReactApplication {

  override val reactHost: ReactHost by lazy {
    getDefaultReactHost(
      context = applicationContext,
      packageList =
        PackageList(this).packages.apply {
          add(WalletPackage())
        },
    )
  }

  override fun onCreate() {
    super.onCreate()

    loadReactNative(this)


    setupCore()
    setupWallet()
  }

  override fun onConfigurationChanged(newConfig: Configuration) {
    super.onConfigurationChanged(newConfig)
    CoreModule.onConfigChanged(newConfig)
  }

  private fun setupCore() {
    CoreModule.init(
      this,
      CoreModule.Builder().setLogsEnable(true)
    )
  }

  private fun setupWallet() {

    val walletManager = WalletManager()

    val osConfigBuilder = OSWalletSDK.Builder(applicationContext)
      .setWalletManager(walletManager)
      .setPresentationManager { PresentationManager() }
      .setIssuerUrl("https://aeonirs.dev-quantum.necdp.com")
      .setIssuerClientId("wallet-dev")
      .setIssuerUsePar(true)
      .setIssuerDpopUsage(false)
      .setAuthFlowRedirectionURI("com.nec.demo://authorization")
      .setUserAuthenticationRequired(true)
      .setOpenId4VpSchemes(listOf("openid4vp", "haip-vp"))

    OSWalletSDK.init(osConfigBuilder)
  }
}