package com.exoclick.adtest

import android.content.Context
import android.webkit.JavascriptInterface
import android.widget.Toast

class WebViewInterface(val context: Context) {

    @JavascriptInterface
    fun showToast(message: String) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }

    @JavascriptInterface
    fun logMessage(message: String) {
        android.util.Log.d("ExoClickAd", message)
    }
}
