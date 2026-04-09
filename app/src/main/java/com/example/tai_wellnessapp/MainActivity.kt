package com.example.tai_wellnessapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {

    // global variable for Interstitial Ad
    private var mInterstitialAd: InterstitialAd? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Initialize Mobile Ads SDK
        MobileAds.initialize(this) {}

        // Load Banner Ad
        val adView = findViewById<AdView>(R.id.ad_View)
        val adRequest = AdRequest.Builder().build()
        adView.loadAd(adRequest)

        // Initial load of InterstitialAd
        loadInterstitial()

        // Find our views and set click listeners
        findViewById<Button>(R.id.healthy_recipes).setOnClickListener {
            val intent = Intent(this, HealthyRecipes::class.java)
            startActivity(intent)
            showInterstitial()
        }

        findViewById<Button>(R.id.nutrition_advice).setOnClickListener {
            val intent = Intent(this, NutritionAdvice::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.meditation).setOnClickListener {
            val intent = Intent(this, Meditation::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.hydration_alert).setOnClickListener {
            val intent = Intent(this, HydrationAlert::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.start_exercise).setOnClickListener {
            val intent = Intent(this, StartExercise::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.daily_motivation).setOnClickListener {
            val intent = Intent(this, DailyMotivation::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.weekly_goals).setOnClickListener {
            val intent = Intent(this, WeeklyGoals::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.check_progress).setOnClickListener {
            val intent = Intent(this, CheckProgress::class.java)
            startActivity(intent)
        }
    }

    // Load Interstitial Ad
    private fun loadInterstitial() {
        val adRequest = AdRequest.Builder().build()
        InterstitialAd.load(
            this,
            "ca-app-pub-3940256099942544/1033173712",
            adRequest,
            object : InterstitialAdLoadCallback() {
                override fun onAdFailedToLoad(adError: LoadAdError) {
                    mInterstitialAd = null
                }

                override fun onAdLoaded(interstitialAd: InterstitialAd) {
                    mInterstitialAd = interstitialAd
                }
            }
        )
    }

    // Show Interstitial Ad
    private fun showInterstitial() {
        if (mInterstitialAd != null) {
            mInterstitialAd?.show(this)
            // Load the next ad so it's ready for the next time
            loadInterstitial()
        }
    }
}
