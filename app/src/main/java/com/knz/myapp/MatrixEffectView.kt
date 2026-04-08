package com.knz.myapp // ЗАМЕНИТЕ НА ВАШ PACKAGE NAME

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import java.util.Random

class MatrixEffectView(context: Context, attrs: AttributeSet? = null) : View(context, attrs) {

    private val random = Random()
    private val paint = Paint()
    private val headPaint = Paint() // Краска для "головы" капли

    // Набор символов (цифры, латиница, можно добавить катакану)
    private val chars = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz$+-*/%=<>!?"

    private var fontSize = 40f // Размер шрифта
    private var columnCount = 0
    private var drops: IntArray = intArrayOf() // Массив Y-координат для каждой колонки

    init {
        // Настройка основной краски (зеленая)
        paint.color = Color.parseColor("#00FF00") // Ярко-зеленый
        paint.textSize = fontSize
        paint.typeface = android.graphics.Typeface.MONOSPACE // Моноширинный шрифт
        paint.alpha = 255 // Прозрачность по умолчанию

        // Настройка краски для "головы" (белая)
        headPaint.color = Color.WHITE
        headPaint.textSize = fontSize
        headPaint.typeface = android.graphics.Typeface.MONOSPACE
    }

    // Этот метод вызывается, когда Android определяет размер экрана
    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)

        // Рассчитываем количество колонок исходя из ширины экрана и размера шрифта
        columnCount = w / fontSize.toInt()

        // Создаем массив drops, где каждый элемент - это текущая Y-координата капли в колонке
        drops = IntArray(columnCount)
        for (i in 0 until columnCount) {
            // Инициализируем случайной позицией по вертикали, чтобы капли падали неравномерно
            drops[i] = random.nextInt(h / fontSize.toInt())
        }
    }

    // Основной метод отрисовки
    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // 1. Заливаем фон черным цветом
        canvas.drawColor(Color.BLACK)

        // 2. Рисуем символы для каждой колонки
        for (i in 0 until columnCount) {
            // Генерируем случайный символ
            val text = chars[random.nextInt(chars.length)].toString()

            // Рассчитываем координаты X и Y для текущего символа
            val x = i * fontSize
            val y = drops[i] * fontSize

            // Рисуем "голову" капли (белый символ)
            canvas.drawText(text, x, y, headPaint)

            // Рисуем тело капли (зеленые символы)
            // Мы рисуем несколько предыдущих символов с затухающей прозрачностью
            for (j in 1..10) {
                if (drops[i] - j >= 0) {
                    val prevY = (drops[i] - j) * fontSize
                    val fadePaint = Paint(paint)
                    // Чем дальше символ от головы, тем он прозрачнее (эффект шлейфа)
                    fadePaint.alpha = (255 - j * 20).coerceAtLeast(0)
                    canvas.drawText(chars[random.nextInt(chars.length)].toString(), x, prevY, fadePaint)
                }
            }

            // 3. Обновляем позицию капли
            drops[i]++

            // Если капля ушла за нижний край экрана, возвращаем ее наверх со случайной задержкой
            if (drops[i] * fontSize > height && random.nextFloat() > 0.95) {
                drops[i] = 0
            }
        }

        // 4. Принудительно перерисовываем View через 50 миллисекунд (создаем анимацию)
        postInvalidateDelayed(50)
    }
}