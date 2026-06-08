package com.tobiasdroste.papercups.ssl

import android.content.Context
import com.tobiasdroste.papercups.app.HostNotVerifiedActivity
import javax.net.ssl.HostnameVerifier
import javax.net.ssl.HttpsURLConnection
import javax.net.ssl.SSLSession

/**
 * Uses Android's normal hostname verification before falling back to hosts trusted by the user.
 */
class AndroidCupsHostnameVerifier(val context: Context) : HostnameVerifier {
    private val defaultVerifier = HttpsURLConnection.getDefaultHostnameVerifier()

    override fun verify(hostname: String, session: SSLSession): Boolean =
        defaultVerifier.verify(hostname, session) ||
            HostNotVerifiedActivity.isHostnameTrusted(context, hostname)
}
