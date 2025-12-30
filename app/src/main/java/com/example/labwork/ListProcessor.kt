package com.example.labwork

import kotlin.random.Random

object ListProcessor {
    /**
     * Генерирует список случайных чисел
     */
    fun generateList(size: Int = 12): List<Int> {
        return List(size) { Random.nextInt(0, 101) }
    }

    /**
     * Обрабатывает данные и возвращает текстовый результат
     * Функциональный подход с использованием filter и count
     */
    fun processWithZ(numbers: List<Int>, z: Int): String {
        // Используем функциональные методы filter и count
        val elementsLessThanZ = numbers.filter { it < z }
        val count = elementsLessThanZ.size

        return buildString {
            appendLine("▸ Введенное значение Z: $z")
            appendLine()
            appendLine("▸ Результаты поиска:")
            appendLine("   • Найдено элементов меньше $z: $count")
            appendLine()

            if (elementsLessThanZ.isEmpty()) {
                appendLine("   • Элементы не найдены")
                appendLine("     В списке нет чисел меньше $z")
            } else {
                appendLine("   • Найденные элементы:")
                append("     ")
                append(elementsLessThanZ.joinToString(", "))
            }
        }
    }
}