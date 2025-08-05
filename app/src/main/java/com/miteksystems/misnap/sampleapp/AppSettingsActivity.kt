package com.miteksystems.misnap.sampleapp

import android.os.Bundle
import android.widget.Toast
import androidx.preference.Preference
import androidx.preference.PreferenceFragmentCompat
import androidx.appcompat.app.AppCompatActivity

class AppSettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)
        
        if (savedInstanceState == null) {
            supportFragmentManager
                .beginTransaction()
                .replace(R.id.settings_container, SettingsFragment())
                .commit()
        }
    }

    class SettingsFragment : PreferenceFragmentCompat() {
        override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
            setPreferencesFromResource(R.xml.app_settings, rootKey)
            
            // Set up the custom action button
            val customActionButton = findPreference<Preference>("custom_action_button")
            customActionButton?.setOnPreferenceClickListener {
                // Add your custom action here
                Toast.makeText(requireContext(), "Navigate action performed", Toast.LENGTH_SHORT).show()
                true
            }
        }
    }
}
