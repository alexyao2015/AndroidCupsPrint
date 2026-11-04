package com.tobiasdroste.papercups.app.printers.models

import com.tobiasdroste.papercups.app.printers.models.InputPrinter.PrinterMappingResult.InputField.NAME
import com.tobiasdroste.papercups.app.printers.models.InputPrinter.PrinterMappingResult.InputField.URL
import com.tobiasdroste.papercups.util.UrlUtils
import timber.log.Timber
import java.net.URI
import java.net.URISyntaxException

/**
 * A printer that has been manually entered by the user.
 *
 * @property name The name of the printer.
 * @property url The URL of the printer.
 */
data class InputPrinter(
    var name: Name,
    var url: String) {

    data class Name(val value: String) {
        fun isValid() = value.isNotBlank()
    }

    companion object {

        /**
         * Converts a string to a printer URL, dropping any userinfo, query and fragment.
         * A port explicitly set in the input is kept; when absent, the port is omitted so that
         * the scheme's default port applies (443 for https, 80 for http, 631 for ipp).
         */
        private fun String.toPrinterUrl(): String {
            try {
                val uri = URI(this)
                if (uri.host == null) {
                    throw URISyntaxException(this, "Invalid URI: host is null")
                }
                var url = UrlUtils.schemeHostPort(uri)
                if (uri.path != null) {
                    url += uri.path
                }

                Timber.d("Set URL to $url")
                return url
            } catch (_: URISyntaxException) {
                throw IllegalArgumentException("Unable to parse manually-entered URI: $this")
            }
        }
    }

    fun toPrinter() = when {
        !name.isValid() -> PrinterMappingResult.Error(NAME, "Name cannot be blank")
        else -> try {
            PrinterMappingResult.Success(Printer(name = name.value, url = url.toPrinterUrl()))
        } catch (_: IllegalArgumentException) {
            PrinterMappingResult.Error(URL, "Unable to parse manually-entered URI: $url")
        }
    }

    sealed class PrinterMappingResult {

        enum class InputField { NAME, URL }

        data class Success(val printer: Printer) : PrinterMappingResult()
        data class Error(val field: InputField, val message: String) : PrinterMappingResult()
    }
}
