package com.exoclick.adtest

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val webView = findViewById<WebView>(R.id.webView)
        
        // Configure WebView settings
        with(webView.settings) {
            javaScriptEnabled = true
            domStorageEnabled = true
            cacheMode = WebSettings.LOAD_DEFAULT
            mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
            useWideViewPort = true
            loadWithOverviewMode = true
            builtInZoomControls = false
            
            // User agent for better ad compatibility
            userAgentString = "Mozilla/5.0 (Linux; Android ${Build.VERSION.RELEASE}; ${Build.MODEL}) AppleWebKit/537.36"
        }

        // Custom WebViewClient to handle ad links in external browser
        webView.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean {
                val url = request?.url?.toString() ?: return false
                
                // Log the URL being loaded
                android.util.Log.d("AdClick", "URL: $url")
                
                // Check if this is an ad click (ExoClick URLs typically contain specific patterns)
                if (url.contains("exoclick") || url.contains("ad") || url.contains("click") || !url.startsWith("file://")) {
                    // Open external links in default browser
                    try {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                        startActivity(intent)
                        
                        WebViewInterface(this@MainActivity).logMessage("Ad opened in browser: $url")
                        
                        return true // Don't load in WebView
                    } catch (e: Exception) {
                        android.util.Log.e("AdClick", "Error opening URL: ${e.message}")
                    }
                }
                
                // Load local files in WebView
                return false
            }
        }
        
        webView.webChromeClient = WebChromeClient()

        // Allow JavaScript access
        webView.addJavascriptInterface(WebViewInterface(this), "Android")

        // Enable debugging for development
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            WebView.setWebContentsDebuggingEnabled(true)
        }

        // Load the HTML file from assets
        webView.loadUrl("file:///android_asset/exoclick_ads.html")
    }
}
