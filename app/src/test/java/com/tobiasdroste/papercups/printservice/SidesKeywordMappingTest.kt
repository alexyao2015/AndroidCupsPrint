package com.tobiasdroste.papercups.printservice

import android.print.PrintAttributes
import com.google.common.truth.Truth.assertThat
import org.junit.Test

class SidesKeywordMappingTest {

    @Test
    fun mapsDuplexModesToIppSidesKeywords() {
        assertThat(sidesKeywordForDuplexMode(PrintAttributes.DUPLEX_MODE_LONG_EDGE))
            .isEqualTo("two-sided-long-edge")
        assertThat(sidesKeywordForDuplexMode(PrintAttributes.DUPLEX_MODE_SHORT_EDGE))
            .isEqualTo("two-sided-short-edge")
        assertThat(sidesKeywordForDuplexMode(PrintAttributes.DUPLEX_MODE_NONE))
            .isEqualTo("one-sided")
    }

    @Test
    fun unknownOrNullDuplexModeFallsBackToPrinterDefault() {
        assertThat(sidesKeywordForDuplexMode(0)).isNull()
        assertThat(sidesKeywordForDuplexMode(null)).isNull()
    }
}
