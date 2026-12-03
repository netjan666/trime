// SPDX-License-Identifier: GPL-3.0-or-later

package com.osfans.trime.ime.keyboard

/**
 * 九键左竖条状态：记录最近按下的数字键，供 [KeyView] 动态绘制
 * 该键对应的字母（百度九键同款：按 6 显示 m n o）。
 */
object T9Strip {
    private val LETTERS = mapOf(
        '2' to "abc", '3' to "def", '4' to "ghi", '5' to "jkl",
        '6' to "mno", '7' to "pqrs", '8' to "tuv", '9' to "wxyz",
    )

    @Volatile
    private var currentDigit: Char? = null

    fun onDigit(digit: Char) {
        if (LETTERS.containsKey(digit)) currentDigit = digit
    }

    fun reset() {
        currentDigit = null
    }

    /** 第 index 个竖条格显示的字母，未按过数字时为空 */
    /** 数字键固定显示的小字母，如 6 -> MNO */
    fun lettersOf(digit: Char): String = LETTERS[digit]?.uppercase() ?: ""

    fun label(index: Int): String {
        val letters = currentDigit?.let { LETTERS[it] } ?: return ""
        return letters.getOrNull(index)?.toString() ?: ""
    }

    /** 点击竖条格时回填的按键：回到对应数字（候选已覆盖全部字母组合） */
    fun digitForTap(index: Int): String {
        val d = currentDigit ?: return ""
        val letters = LETTERS[d] ?: return ""
        return if (index < letters.length) d.toString() else ""
    }

    fun isStripKey(clickText: String): Boolean = clickText.startsWith(PREFIX)

    fun indexOf(clickText: String): Int = clickText.removePrefix(PREFIX).toIntOrNull() ?: 0

    const val PREFIX = "t9strip"
}
