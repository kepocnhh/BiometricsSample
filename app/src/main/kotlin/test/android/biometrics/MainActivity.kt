package test.android.biometrics

import android.content.Context
import android.os.Bundle
import android.security.keystore.KeyProperties
import android.util.Log
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import androidx.activity.ComponentActivity
import javax.crypto.Cipher

internal class MainActivity : ComponentActivity() {
    private fun onAuthenticate() {
        val expected = "foobarbaz".toByteArray()
        val algorithm = KeyProperties.KEY_ALGORITHM_AES
        val blocks = KeyProperties.BLOCK_MODE_GCM
        val paddings = KeyProperties.ENCRYPTION_PADDING_NONE
        val key = Keys.getKey()
        val cipher = Cipher.getInstance("$algorithm/$blocks/$paddings")
        cipher.init(Cipher.ENCRYPT_MODE, key)
        val encrypted = cipher.doFinal(expected)
        Log.d("[Main]", "encrypted:size: ${encrypted.size}")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val context: Context = this
        LinearLayout(context).also { root ->
            root.layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT,
            )
            root.orientation = LinearLayout.VERTICAL
            root.gravity = Gravity.CENTER_VERTICAL
            Button(context).also { view ->
                view.layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                )
                view.text = "authenticate"
                view.setOnClickListener { _ ->
                    onAuthenticate()
                }
                root.addView(view)
            }
            setContentView(root)
        }
    }
}
