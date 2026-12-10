package com.example.FicusResourcesCounter

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.File
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    private lateinit var countFicusHP: TextView
    private lateinit var minusButtonFicusHP: Button
    private lateinit var minusFiveButtonFicusHP: Button
    private lateinit var minusTenButtonFicusHP: Button
    private lateinit var plusButtonFicusHP: Button
    private lateinit var plusFiveButtonFicusHP: Button
    private lateinit var plusTenButtonFicusHP: Button

    private lateinit var countOwlbearHP: TextView
    private lateinit var minusButtonOwlbearHP: Button
    private lateinit var minusFiveButtonOwlbearHP: Button
    private lateinit var minusTenButtonOwlbearHP: Button
    private lateinit var plusButtonOwlbearHP: Button
    private lateinit var plusFiveButtonOwlbearHP: Button
    private lateinit var plusTenButtonOwlbearHP: Button

    private lateinit var countWyvernHP: TextView
    private lateinit var minusButtonWyvernHP: Button
    private lateinit var minusFiveButtonWyvernHP: Button
    private lateinit var minusTenButtonWyvernHP: Button
    private lateinit var plusButtonWyvernHP: Button
    private lateinit var plusFiveButtonWyvernHP: Button
    private lateinit var plusTenButtonWyvernHP: Button

    private lateinit var countSpellI: TextView
    private lateinit var minusButtonSpellI: Button
    private lateinit var plusButtonSpellI: Button

    private lateinit var countSpellII: TextView
    private lateinit var minusButtonSpellII: Button
    private lateinit var plusButtonSpellII: Button

    private lateinit var countSpellIII: TextView
    private lateinit var minusButtonSpellIII: Button
    private lateinit var plusButtonSpellIII: Button

    private lateinit var countSpellIV: TextView
    private lateinit var minusButtonSpellIV: Button
    private lateinit var plusButtonSpellIV: Button

    private lateinit var countSpellV: TextView
    private lateinit var minusButtonSpellV: Button
    private lateinit var plusButtonSpellV: Button

    private lateinit var countSpellVI: TextView
    private lateinit var minusButtonSpellVI: Button
    private lateinit var plusButtonSpellVI: Button

    private lateinit var countSpellVII: TextView
    private lateinit var minusButtonSpellVII: Button
    private lateinit var plusButtonSpellVII: Button

    private lateinit var countFocalSpell: TextView
    private lateinit var minusButtonFocalSpell: Button
    private lateinit var plusButtonFocalSpell: Button

    private lateinit var countFicusFruits: TextView
    private lateinit var minusButtonFicusFruits: Button
    private lateinit var plusButtonFicusFruits: Button

    private lateinit var countCommonIngredients: TextView
    private lateinit var minusButtonCommonIngredients: Button
    private lateinit var minusFiveButtonCommonIngredients: Button
    private lateinit var minusTenButtonCommonIngredients: Button
    private lateinit var plusButtonCommonIngredients: Button
    private lateinit var plusFiveButtonCommonIngredients: Button
    private lateinit var plusTenButtonCommonIngredients: Button

    private lateinit var countSpecialIngredients: TextView
    private lateinit var minusButtonSpecialIngredients: Button
    private lateinit var minusFiveButtonSpecialIngredients: Button
    private lateinit var minusTenButtonSpecialIngredients: Button
    private lateinit var plusButtonSpecialIngredients: Button
    private lateinit var plusFiveButtonSpecialIngredients: Button
    private lateinit var plusTenButtonSpecialIngredients: Button

    private lateinit var countMaestrosInstrument: TextView
    private lateinit var minusButtonMaestrosInstrument: Button
    private lateinit var plusButtonMaestrosInstrument: Button

    private lateinit var countPrimevalMistletoe: TextView
    private lateinit var minusButtonPrimevalMistletoe: Button
    private lateinit var plusButtonPrimevalMistletoe: Button

    private lateinit var countOccultPendant: TextView
    private lateinit var minusButtonOccultPendant: Button
    private lateinit var plusButtonOccultPendant: Button

    private lateinit var countTalesInTimber: TextView
    private lateinit var minusButtonTalesInTimber: Button
    private lateinit var plusButtonTalesInTimber: Button

    private lateinit var countDiplomatsBadge: TextView
    private lateinit var minusButtonDiplomatsBadge: Button
    private lateinit var plusButtonDiplomatsBadge: Button

    private lateinit var countObsidianGoggles: TextView
    private lateinit var minusButtonObsidianGoggles: Button
    private lateinit var plusButtonObsidianGoggles: Button

    private lateinit var NewDayButton: Button
    private lateinit var SaveButton: Button

    private val gson = Gson()

    private fun getCounterMap(): Map<String, TextView> = mapOf(
        "countFicusHP" to countFicusHP,
        "countOwlbearHP" to countOwlbearHP,
        "countWyvernHP" to countWyvernHP,
        "countSpellI" to countSpellI,
        "countSpellII" to countSpellII,
        "countSpellIII" to countSpellIII,
        "countSpellIV" to countSpellIV,
        "countSpellV" to countSpellV,
        "countSpellVI" to countSpellVI,
        "countSpellVII" to countSpellVII,
        "countFocalSpell" to countFocalSpell,
        "countFicusFruits" to countFicusFruits,
        "countCommonIngredients" to countCommonIngredients,
        "countSpecialIngredients" to countSpecialIngredients,
        "countMaestrosInstrument" to countMaestrosInstrument,
        "countPrimevalMistletoe" to countPrimevalMistletoe,
        "countOccultPendant" to countOccultPendant,
        "countTalesInTimber" to countTalesInTimber,
        "countDiplomatsBadge" to countDiplomatsBadge,
        "countObsidianGoggles" to countObsidianGoggles
    )

    private fun saveProgramm(context: Context) {
        val mapForJson: MutableMap<String, Int> = mutableMapOf()

        for ((key, textView) in getCounterMap()) {
            val value = textView.text.toString().toInt()
            mapForJson.put(key, value)
        }
        val json = gson.toJson(mapForJson)

        val file = File(context.filesDir, "save.json")
        file.writeText(json)
    }
    private fun loadProgramm(context: Context) {
        val file = File(context.filesDir, "save.json")
        if (!file.exists()) return

        val json = file.readText()
        val mapType = object : TypeToken<Map<String, Int>>() {}.type
        val mapFromJson = gson.fromJson<Map<String, Int>>(json, mapType)

        for ((key, textView) in getCounterMap()) {
            mapFromJson[key]?.let {value -> textView.setText(value.toString())}
        }
    }

    private fun minusButtonHandle(counter: TextView, minus: Int) {
        counter?.setText((counter.text!!.toString().toInt() - minus).toString())
        if (counter?.text.toString().toInt() < 0)
            counter?.setText(0.toString())
    }
    private fun plusButtonHandle(counter: TextView, plus: Int, max: Int? = null) {
        counter?.setText((counter.text!!.toString().toInt() + plus).toString())
        if (max != null) {
            if (counter?.text.toString().toInt() > max)
                counter?.setText(max.toString())
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Инициализация полей
        countFicusHP = findViewById(R.id.countFicusHP)
        minusButtonFicusHP = findViewById(R.id.minusButtonFicusHP)
        minusFiveButtonFicusHP = findViewById(R.id.minusFiveButtonFicusHP)
        minusTenButtonFicusHP = findViewById(R.id.minusTenButtonFicusHP)
        plusButtonFicusHP = findViewById(R.id.plusButtonFicusHP)
        plusFiveButtonFicusHP = findViewById(R.id.plusFiveButtonFicusHP)
        plusTenButtonFicusHP = findViewById(R.id.plusTenButtonFicusHP)

        countOwlbearHP = findViewById(R.id.countOwlbearHP)
        minusButtonOwlbearHP = findViewById(R.id.minusButtonOwlbearHP)
        minusFiveButtonOwlbearHP = findViewById(R.id.minusFiveButtonOwlbearHP)
        minusTenButtonOwlbearHP = findViewById(R.id.minusTenButtonOwlbearHP)
        plusButtonOwlbearHP = findViewById(R.id.plusButtonOwlbearHP)
        plusFiveButtonOwlbearHP = findViewById(R.id.plusFiveButtonOwlbearHP)
        plusTenButtonOwlbearHP = findViewById(R.id.plusTenButtonOwlbearHP)

        countWyvernHP = findViewById(R.id.countWyvernHP)
        minusButtonWyvernHP = findViewById(R.id.minusButtonWyvernHP)
        minusFiveButtonWyvernHP = findViewById(R.id.minusFiveButtonWyvernHP)
        minusTenButtonWyvernHP = findViewById(R.id.minusTenButtonWyvernHP)
        plusButtonWyvernHP = findViewById(R.id.plusButtonWyvernHP)
        plusFiveButtonWyvernHP = findViewById(R.id.plusFiveButtonWyvernHP)
        plusTenButtonWyvernHP = findViewById(R.id.plusTenButtonWyvernHP)

        countSpellI = findViewById(R.id.countSpellI)
        minusButtonSpellI = findViewById(R.id.minusButtonSpellI)
        plusButtonSpellI = findViewById(R.id.plusButtonSpellI)

        countSpellII = findViewById(R.id.countSpellII)
        minusButtonSpellII = findViewById(R.id.minusButtonSpellII)
        plusButtonSpellII = findViewById(R.id.plusButtonSpellII)

        countSpellIII = findViewById(R.id.countSpellIII)
        minusButtonSpellIII = findViewById(R.id.minusButtonSpellIII)
        plusButtonSpellIII = findViewById(R.id.plusButtonSpellIII)

        countSpellIV = findViewById(R.id.countSpellIV)
        minusButtonSpellIV = findViewById(R.id.minusButtonSpellIV)
        plusButtonSpellIV = findViewById(R.id.plusButtonSpellIV)

        countSpellV = findViewById(R.id.countSpellV)
        minusButtonSpellV = findViewById(R.id.minusButtonSpellV)
        plusButtonSpellV = findViewById(R.id.plusButtonSpellV)

        countSpellVI = findViewById(R.id.countSpellVI)
        minusButtonSpellVI = findViewById(R.id.minusButtonSpellVI)
        plusButtonSpellVI = findViewById(R.id.plusButtonSpellVI)

        countSpellVII = findViewById(R.id.countSpellVII)
        minusButtonSpellVII = findViewById(R.id.minusButtonSpellVII)
        plusButtonSpellVII = findViewById(R.id.plusButtonSpellVII)

        countFocalSpell = findViewById(R.id.countFocalSpell)
        minusButtonFocalSpell = findViewById(R.id.minusButtonFocalSpell)
        plusButtonFocalSpell = findViewById(R.id.plusButtonFocalSpell)

        countFicusFruits = findViewById(R.id.countFicusFruits)
        minusButtonFicusFruits = findViewById(R.id.minusButtonFicusFruits)
        plusButtonFicusFruits = findViewById(R.id.plusButtonFicusFruits)

        countCommonIngredients = findViewById(R.id.countCommonIngredients)
        minusButtonCommonIngredients = findViewById(R.id.minusButtonCommonIngredients)
        minusFiveButtonCommonIngredients = findViewById(R.id.minusFiveButtonCommonIngredients)
        minusTenButtonCommonIngredients = findViewById(R.id.minusTenButtonCommonIngredients)
        plusButtonCommonIngredients = findViewById(R.id.plusButtonCommonIngredients)
        plusFiveButtonCommonIngredients = findViewById(R.id.plusFiveButtonCommonIngredients)
        plusTenButtonCommonIngredients = findViewById(R.id.plusTenButtonCommonIngredients)

        countSpecialIngredients = findViewById(R.id.countSpecialIngredients)
        minusButtonSpecialIngredients = findViewById(R.id.minusButtonSpecialIngredients)
        minusFiveButtonSpecialIngredients = findViewById(R.id.minusFiveButtonSpecialIngredients)
        minusTenButtonSpecialIngredients = findViewById(R.id.minusTenButtonSpecialIngredients)
        plusButtonSpecialIngredients = findViewById(R.id.plusButtonSpecialIngredients)
        plusFiveButtonSpecialIngredients = findViewById(R.id.plusFiveButtonSpecialIngredients)
        plusTenButtonSpecialIngredients = findViewById(R.id.plusTenButtonSpecialIngredients)

        countMaestrosInstrument = findViewById(R.id.countMaestrosInstrument)
        minusButtonMaestrosInstrument = findViewById(R.id.minusButtonMaestrosInstrument)
        plusButtonMaestrosInstrument = findViewById(R.id.plusButtonMaestrosInstrument)

        countPrimevalMistletoe = findViewById(R.id.countPrimevalMistletoe)
        minusButtonPrimevalMistletoe = findViewById(R.id.minusButtonPrimevalMistletoe)
        plusButtonPrimevalMistletoe = findViewById(R.id.plusButtonPrimevalMistletoe)

        countOccultPendant = findViewById(R.id.countOccultPendant)
        minusButtonOccultPendant = findViewById(R.id.minusButtonOccultPendant)
        plusButtonOccultPendant = findViewById(R.id.plusButtonOccultPendant)

        countTalesInTimber = findViewById(R.id.countTalesInTimber)
        minusButtonTalesInTimber = findViewById(R.id.minusButtonTalesInTimber)
        plusButtonTalesInTimber = findViewById(R.id.plusButtonTalesInTimber)

        countDiplomatsBadge = findViewById(R.id.countDiplomatsBadge)
        minusButtonDiplomatsBadge = findViewById(R.id.minusButtonDiplomatsBadge)
        plusButtonDiplomatsBadge = findViewById(R.id.plusButtonDiplomatsBadge)

        countObsidianGoggles = findViewById(R.id.countObsidianGoggles)
        minusButtonObsidianGoggles = findViewById(R.id.minusButtonObsidianGoggles)
        plusButtonObsidianGoggles = findViewById(R.id.plusButtonObsidianGoggles)

        NewDayButton = findViewById(R.id.NewDayButton)
        SaveButton = findViewById(R.id.SaveButton)

        // Загрузка программы
        loadProgramm(this)

        // ХП Фикуса
        if (countFicusHP?.text.toString() == "")
            countFicusHP?.setText(MAX_FICUS_HP_COUNT.toString())

        minusButtonFicusHP.setOnClickListener {
            minusButtonHandle(countFicusHP, 1)
        }
        minusFiveButtonFicusHP.setOnClickListener {
            minusButtonHandle(countFicusHP, 5)
        }
        minusTenButtonFicusHP.setOnClickListener {
            minusButtonHandle(countFicusHP, 10)
        }

        plusButtonFicusHP.setOnClickListener {
            plusButtonHandle(countFicusHP, 1, max=MAX_FICUS_HP_COUNT)
        }
        plusFiveButtonFicusHP.setOnClickListener {
            plusButtonHandle(countFicusHP, 5, max=MAX_FICUS_HP_COUNT)
        }
        plusTenButtonFicusHP.setOnClickListener {
            plusButtonHandle(countFicusHP, 10, max=MAX_FICUS_HP_COUNT)
        }

        // ХП Совомеда
        if (countOwlbearHP?.text.toString() == "")
            countOwlbearHP?.setText(MAX_OWLBEAR_HP_COUNT.toString())

        minusButtonOwlbearHP.setOnClickListener {
            minusButtonHandle(countOwlbearHP, 1)
        }
        minusFiveButtonOwlbearHP.setOnClickListener {
            minusButtonHandle(countOwlbearHP, 5)
        }
        minusTenButtonOwlbearHP.setOnClickListener {
            minusButtonHandle(countOwlbearHP, 10)
        }

        plusButtonOwlbearHP.setOnClickListener {
            plusButtonHandle(countOwlbearHP, 1, max=MAX_OWLBEAR_HP_COUNT)
        }
        plusFiveButtonOwlbearHP.setOnClickListener {
            plusButtonHandle(countOwlbearHP, 5, max=MAX_OWLBEAR_HP_COUNT)
        }
        plusTenButtonOwlbearHP.setOnClickListener {
            plusButtonHandle(countOwlbearHP, 10, max=MAX_OWLBEAR_HP_COUNT)
        }

        // ХП Виверны
        if (countWyvernHP?.text.toString() == "")
            countWyvernHP?.setText(MAX_WYVERN_HP_COUNT.toString())

        minusButtonWyvernHP.setOnClickListener {
            minusButtonHandle(countWyvernHP, 1)
        }
        minusFiveButtonWyvernHP.setOnClickListener {
            minusButtonHandle(countWyvernHP, 5)
        }
        minusTenButtonWyvernHP.setOnClickListener {
            minusButtonHandle(countWyvernHP, 10)
        }

        plusButtonWyvernHP.setOnClickListener {
            plusButtonHandle(countWyvernHP, 1, max=MAX_WYVERN_HP_COUNT)
        }
        plusFiveButtonWyvernHP.setOnClickListener {
            plusButtonHandle(countWyvernHP, 5, max=MAX_WYVERN_HP_COUNT)
        }
        plusTenButtonWyvernHP.setOnClickListener {
            plusButtonHandle(countWyvernHP, 10, max=MAX_WYVERN_HP_COUNT)
        }

        // Ячейки первого уровня
        if (countSpellI?.text.toString() == "")
            countSpellI?.setText(MAX_SPELL_I_COUNT.toString())

        minusButtonSpellI.setOnClickListener {
            minusButtonHandle(countSpellI, 1)
        }
        plusButtonSpellI.setOnClickListener {
            plusButtonHandle(countSpellI, 1, max=MAX_SPELL_I_COUNT)
        }

        // Ячейки второго уровня
        if (countSpellII?.text.toString() == "")
            countSpellII?.setText(MAX_SPELL_II_COUNT.toString())

        minusButtonSpellII.setOnClickListener {
            minusButtonHandle(countSpellII, 1)
        }
        plusButtonSpellII.setOnClickListener {
            plusButtonHandle(countSpellII, 1, max=MAX_SPELL_II_COUNT)
        }

        // Ячейки третьего уровня
        if (countSpellIII?.text.toString() == "")
            countSpellIII?.setText(MAX_SPELL_III_COUNT.toString())

        minusButtonSpellIII.setOnClickListener {
            minusButtonHandle(countSpellIII, 1)
        }
        plusButtonSpellIII.setOnClickListener {
            plusButtonHandle(countSpellIII, 1, max=MAX_SPELL_III_COUNT)
        }

        // Ячейки четвёртого уровня
        if (countSpellIV?.text.toString() == "")
            countSpellIV?.setText(MAX_SPELL_IV_COUNT.toString())

        minusButtonSpellIV.setOnClickListener {
            minusButtonHandle(countSpellIV, 1)
        }
        plusButtonSpellIV.setOnClickListener {
            plusButtonHandle(countSpellIV, 1, max=MAX_SPELL_IV_COUNT)
        }

        // Ячейки пятого уровня
        if (countSpellV?.text.toString() == "")
            countSpellV?.setText(MAX_SPELL_V_COUNT.toString())

        minusButtonSpellV.setOnClickListener {
            minusButtonHandle(countSpellV, 1)
        }
        plusButtonSpellV.setOnClickListener {
            plusButtonHandle(countSpellV, 1, max=MAX_SPELL_V_COUNT)
        }

        // Ячейки шестого уровня
        if (countSpellVI?.text.toString() == "")
            countSpellVI?.setText(MAX_SPELL_VI_COUNT.toString())

        minusButtonSpellVI.setOnClickListener {
            minusButtonHandle(countSpellVI, 1)
        }
        plusButtonSpellVI.setOnClickListener {
            plusButtonHandle(countSpellVI, 1, max=MAX_SPELL_VI_COUNT)
        }

        // Ячейки седьмого уровня
        if (countSpellVII?.text.toString() == "")
            countSpellVII?.setText(MAX_SPELL_VII_COUNT.toString())

        minusButtonSpellVII.setOnClickListener {
            minusButtonHandle(countSpellVII, 1)
        }
        plusButtonSpellVII.setOnClickListener {
            plusButtonHandle(countSpellVII, 1, max=MAX_SPELL_VII_COUNT)
        }

        // Ячейки фокальных заклинаний
        if (countFocalSpell?.text.toString() == "")
            countFocalSpell?.setText(MAX_FOCAL_SPELL_COUNT.toString())

        minusButtonFocalSpell.setOnClickListener {
            minusButtonHandle(countFocalSpell, 1)
        }
        plusButtonFocalSpell.setOnClickListener {
            plusButtonHandle(countFocalSpell, 1, max=MAX_FOCAL_SPELL_COUNT)
        }

        // Фрукты Фикуса
        if (countFicusFruits?.text.toString() == "")
            countFicusFruits?.setText(MAX_FICUS_FRUITS.toString())

        minusButtonFicusFruits.setOnClickListener {
            minusButtonHandle(countFicusFruits, 1)
        }
        plusButtonFicusFruits.setOnClickListener {
            plusButtonHandle(countFicusFruits, 1, max=MAX_FICUS_FRUITS)
        }

        // Обычные ингридиенты
        if (countCommonIngredients?.text.toString() == "")
            countCommonIngredients?.setText(0.toString())

        minusButtonCommonIngredients.setOnClickListener {
            minusButtonHandle(countCommonIngredients, 1)
        }
        minusFiveButtonCommonIngredients.setOnClickListener {
            minusButtonHandle(countCommonIngredients, 5)
        }
        minusTenButtonCommonIngredients.setOnClickListener {
            minusButtonHandle(countCommonIngredients, 10)
        }

        plusButtonCommonIngredients.setOnClickListener {
            plusButtonHandle(countCommonIngredients, 1)
        }
        plusFiveButtonCommonIngredients.setOnClickListener {
            plusButtonHandle(countCommonIngredients, 5)
        }
        plusTenButtonCommonIngredients.setOnClickListener {
            plusButtonHandle(countCommonIngredients, 10)
        }

        // Особые ингридиенты
        if (countSpecialIngredients?.text.toString() == "")
            countSpecialIngredients?.setText(0.toString())

        minusButtonSpecialIngredients.setOnClickListener {
            minusButtonHandle(countSpecialIngredients, 1)
        }
        minusFiveButtonSpecialIngredients.setOnClickListener {
            minusButtonHandle(countSpecialIngredients, 5)
        }
        minusTenButtonSpecialIngredients.setOnClickListener {
            minusButtonHandle(countSpecialIngredients, 10)
        }

        plusButtonSpecialIngredients.setOnClickListener {
            plusButtonHandle(countSpecialIngredients, 1)
        }
        plusFiveButtonSpecialIngredients.setOnClickListener {
            plusButtonHandle(countSpecialIngredients, 5)
        }
        plusTenButtonSpecialIngredients.setOnClickListener {
            plusButtonHandle(countSpecialIngredients, 10)
        }

        // Инструмент маэстро
        if (countMaestrosInstrument?.text.toString() == "")
            countMaestrosInstrument?.setText(1.toString())

        minusButtonMaestrosInstrument.setOnClickListener {
            minusButtonHandle(countMaestrosInstrument, 1)
        }
        plusButtonMaestrosInstrument.setOnClickListener {
            plusButtonHandle(countMaestrosInstrument, 1, max=1)
        }

        // Первобытная омела
        if (countPrimevalMistletoe?.text.toString() == "")
            countPrimevalMistletoe?.setText(1.toString())

        minusButtonPrimevalMistletoe.setOnClickListener {
            minusButtonHandle(countPrimevalMistletoe, 1)
        }
        plusButtonPrimevalMistletoe.setOnClickListener {
            plusButtonHandle(countPrimevalMistletoe, 1, max=1)
        }

        // Оккультный кулон
        if (countOccultPendant?.text.toString() == "")
            countOccultPendant?.setText(1.toString())

        minusButtonOccultPendant.setOnClickListener {
            minusButtonHandle(countOccultPendant, 1)
        }
        plusButtonOccultPendant.setOnClickListener {
            plusButtonHandle(countOccultPendant, 1, max=1)
        }

        //Лунная кольчужная рубаха
        if (countTalesInTimber?.text.toString() == "")
            countTalesInTimber?.setText(1.toString())

        minusButtonTalesInTimber.setOnClickListener {
            minusButtonHandle(countTalesInTimber, 1)
        }
        plusButtonTalesInTimber.setOnClickListener {
            plusButtonHandle(countTalesInTimber, 1, max=1)
        }

        // Знак дипломата
        if (countDiplomatsBadge?.text.toString() == "")
            countDiplomatsBadge?.setText(1.toString())

        minusButtonDiplomatsBadge.setOnClickListener {
            minusButtonHandle(countDiplomatsBadge, 1)
        }
        plusButtonDiplomatsBadge.setOnClickListener {
            plusButtonHandle(countDiplomatsBadge, 1, max=1)
        }

        // Очки из обсидиана
        if (countObsidianGoggles?.text.toString() == "")
            countObsidianGoggles?.setText(1.toString())

        minusButtonObsidianGoggles.setOnClickListener {
            minusButtonHandle(countObsidianGoggles, 1)
        }
        plusButtonObsidianGoggles.setOnClickListener {
            plusButtonHandle(countObsidianGoggles, 1, max=1)
        }

        // Кнопка "Новый день"
        NewDayButton.setOnClickListener {
            // Хиты
            countFicusHP?.setText(MAX_FICUS_HP_COUNT.toString())
            countOwlbearHP?.setText(MAX_OWLBEAR_HP_COUNT.toString())
            countWyvernHP?.setText(MAX_WYVERN_HP_COUNT.toString())
            // Заклинания
            countSpellI?.setText(MAX_SPELL_I_COUNT.toString())
            countSpellII?.setText(MAX_SPELL_II_COUNT.toString())
            countSpellIII?.setText(MAX_SPELL_III_COUNT.toString())
            countSpellIV?.setText(MAX_SPELL_IV_COUNT.toString())
            countSpellV?.setText(MAX_SPELL_V_COUNT.toString())
            countSpellVI?.setText(MAX_SPELL_VI_COUNT.toString())
            countSpellVII?.setText(MAX_SPELL_VII_COUNT.toString())
            countFocalSpell?.setText(MAX_FOCAL_SPELL_COUNT.toString())
            // Фрукты
            countFicusFruits?.setText((countFicusFruits.text.toString().toInt() + 1).toString())
            if (countFicusFruits?.text.toString().toInt() > MAX_FICUS_FRUITS)
                countFicusFruits?.setText(MAX_FICUS_FRUITS.toString())
            // Восстанавливающиеся расходники
            countMaestrosInstrument?.setText(1.toString())
            countPrimevalMistletoe?.setText(1.toString())
            countOccultPendant?.setText(1.toString())
            countTalesInTimber?.setText(1.toString())
            countDiplomatsBadge?.setText(1.toString())
            countObsidianGoggles?.setText(1.toString())
        }

        //Кнопка "Сохранить"
        SaveButton.setOnClickListener {
            saveProgramm(this)
            Toast.makeText(this, "Успешно сохранено", Toast.LENGTH_SHORT).show()
        }
    }
}