// SPDX-License-Identifier: GPL-3.0-or-later

package be.scri.ui.screens

import org.junit.Assert.assertEquals
import org.junit.Test

class ConjugationRowsByColumnTest {
    @Test
    fun evenListIsFilledByColumn() {
        val forms = listOf("soy", "eres", "es", "somos", "sois", "son")
        assertEquals(
            listOf(
                listOf("soy", "somos"),
                listOf("eres", "sois"),
                listOf("es", "son"),
            ),
            conjugationRowsByColumn(forms),
        )
    }

    @Test
    fun oddListLeavesTheLastRowWithOneForm() {
        val forms = listOf("I am", "you are", "we are")
        assertEquals(
            listOf(
                listOf("I am", "we are"),
                listOf("you are"),
            ),
            conjugationRowsByColumn(forms),
        )
    }

    @Test
    fun singleFormIsOneRow() {
        assertEquals(listOf(listOf("soy")), conjugationRowsByColumn(listOf("soy")))
    }

    @Test
    fun emptyListHasNoRows() {
        assertEquals(emptyList<List<String>>(), conjugationRowsByColumn(emptyList<String>()))
    }
}
