package pl.filipizydorczyk.homepage

import android.graphics.Color
import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import pl.filipizydorczyk.homepage.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val PREFS_NAME = "AppPrefs"
    private val KEY_HOME_URL = "home_url"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupWebView()
        setupFab()

        val homeUrl = getHomeUrl() ?: "https://example.com"
        binding.webView.loadUrl(homeUrl)

        setupBackPressHandler()
    }

    private fun setupWebView() {
        val webSettings: WebSettings = binding.webView.settings
        webSettings.javaScriptEnabled = true
        webSettings.domStorageEnabled = true
        webSettings.databaseEnabled = true
//        webSettings.setAppCacheEnabled(true)
        webSettings.cacheMode = WebSettings.LOAD_DEFAULT

        // Improve performance and caching
//        webSettings.setAppCacheMaxSize(50 * 1024 * 1024) // 50 MB

        binding.webView.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(
                view: WebView?,
                request: WebResourceRequest?
            ): Boolean {
                return false // Allow navigation inside the WebView
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                extractAndApplyThemeColor()
            }
        }

        binding.webView.webChromeClient = WebChromeClient()
    }

    private fun setupFab() {
        binding.fab.setOnClickListener {
            val popup = androidx.appcompat.widget.PopupMenu(this, binding.fab)
            popup.menu.add("Go Home")
            popup.menu.add("Settings")

            popup.setOnMenuItemClickListener { item ->
                when (item.title.toString()) {
                    "Go Home" -> {
                        binding.webView.loadUrl(getHomeUrl() ?: "https://example.com")
                    }
                    "Settings" -> showSettingsDialog()
                }
                true
            }
            popup.show()
        }
    }

    private fun getHomeUrl(): String? {
        return getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
            .getString(KEY_HOME_URL, null)
    }

    private fun saveHomeUrl(url: String) {
        getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit()
            .putString(KEY_HOME_URL, url)
            .apply()
    }

    private fun showSettingsDialog() {
        val input = android.widget.EditText(this).apply {
            hint = "https://your-website.com"
            setText(getHomeUrl() ?: "https://example.com")
            setPadding(40, 40, 40, 40)
        }

        AlertDialog.Builder(this)
            .setTitle("Set Home URL")
            .setView(input)
            .setPositiveButton("Save") { _, _ ->
                var url = input.text.toString().trim()
                if (url.isNotEmpty()) {
                    if (!url.startsWith("http")) url = "https://$url"
                    saveHomeUrl(url)
                    binding.webView.loadUrl(url)
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun extractAndApplyThemeColor() {
        binding.webView.evaluateJavascript(
            """
            (function() {
                const meta = document.querySelector('meta[name="theme-color"]');
                return meta ? meta.getAttribute('content') : null;
            })()
            """.trimIndent()
        ) { result ->
            if (result != null && result != "null") {
                try {
                    val colorString = result.replace("\"", "")
                    val color = Color.parseColor(colorString)
                    window.statusBarColor = color
                } catch (e: Exception) {
                    // Invalid color format - ignore
                }
            }
        }
    }

    private fun setupBackPressHandler() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (binding.webView.canGoBack()) {
                    binding.webView.goBack()
                } else {
                    // No more history → finish the app
                    finish()
                }
            }
        })
    }
}