package test.android.biometrics

import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import java.security.KeyStore
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey

internal object Keys {
    private const val keyAlias = BuildConfig.APPLICATION_ID
    private const val algorithm = KeyProperties.KEY_ALGORITHM_AES
    private const val blocks = KeyProperties.BLOCK_MODE_GCM
    private const val paddings = KeyProperties.ENCRYPTION_PADDING_NONE
    private const val keySize = 256

    fun getKey(): SecretKey {
        val keyStore = KeyStore.getInstance("AndroidKeyStore")
        keyStore.load(null)
        if (keyStore.containsAlias(keyAlias)) return keyStore.getKey(keyAlias, null) as SecretKey
        val purposes = KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
        val spec = KeyGenParameterSpec
            .Builder(keyAlias, purposes)
            .setBlockModes(blocks)
            .setEncryptionPaddings(paddings)
            .setKeySize(keySize)
//            .setUserAuthenticationRequired(true)
//            .setInvalidatedByBiometricEnrollment(true)
//            .setUserAuthenticationParameters(0, KeyProperties.AUTH_DEVICE_CREDENTIAL)
            .build()
        val keyGenerator = KeyGenerator.getInstance(algorithm, keyStore.provider)
        keyGenerator.init(spec)
        return keyGenerator.generateKey()
    }
}
