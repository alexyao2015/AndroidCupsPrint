package com.tobiasdroste.papercups.util

import java.net.URI

/**
 * URL building helpers.
 *
 * URLs are built without forcing a port: when the user didn't specify one, the port is omitted
 * so that the scheme's default port applies (443 for https, 80 for http, 631 for ipp).
 */
object UrlUtils {

    /**
     * Builds a `scheme://host[:port]` string from a URI, omitting the port if none was set.
     */
    fun schemeHostPort(uri: URI): String {
        val port = if (uri.port >= 0) ":${uri.port}" else ""
        return uri.scheme + "://" + uri.host + port
    }
}
