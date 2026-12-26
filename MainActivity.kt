package com.megatv.irapuato
import android.os.Bundle
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
class MainActivity : AppCompatActivity(){override fun onCreate(s:Bundle?){super.onCreate(s);val w=WebView(this);w.settings.javaScriptEnabled=true;w.settings.domStorageEnabled=true;w.settings.mediaPlaybackRequiresUserGesture=false;w.settings.cacheMode=WebSettings.LOAD_DEFAULT;w.webViewClient=WebViewClient();setContentView(w);w.loadUrl("file:///android_asset/www/index.html")}override fun onBackPressed(){finish()}}
