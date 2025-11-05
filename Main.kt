package com.example.lab2_112360136

import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var edName: EditText
    private lateinit var tvText: TextView
    private lateinit var tvName: TextView
    private lateinit var tvWinner: TextView
    private lateinit var tvMmora: TextView
    private lateinit var tvCmora: TextView
    private lateinit var btnScissor: RadioButton
    private lateinit var btnStone: RadioButton
    private lateinit var btnPaper: RadioButton
    private lateinit var btnMora: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        edName = findViewById(R.id.ed_name)
        tvText = findViewById(R.id.tv_text)
        tvName = findViewById(R.id.tv_name)
        tvWinner = findViewById(R.id.tv_winner)
        tvMmora = findViewById(R.id.tv_mmora)
        tvCmora = findViewById(R.id.tv_cmora)
        btnScissor = findViewById(R.id.btn_scissor)
        btnStone = findViewById(R.id.btn_stone)
        btnPaper = findViewById(R.id.btn_paper)
        btnMora = findViewById(R.id.btn_mora)

        btnMora.setOnClickListener {
            val name = edName.text.toString()

            if (name.isEmpty()) {
                tvName.text = "請輸入玩家姓名"
                return@setOnClickListener
            }

            tvName.text = "玩家\n$name"

            // 判斷我方出拳
            val myMora = when {
                btnScissor.isChecked -> "剪刀"
                btnStone.isChecked -> "石頭"
                else -> "布"
            }
            tvMmora.text = "我方出拳\n$myMora"

            // 電腦隨機出拳 (0~2)
            val computerRandom = (0..2).random()
            val computerMora = when (computerRandom) {
                0 -> "剪刀"
                1 -> "石頭"
                else -> "布"
            }
            tvCmora.text = "電腦出拳\n$computerMora"

            // 判斷勝負
            val winner = when {
                (myMora == "剪刀" && computerMora == "布") ||
                (myMora == "石頭" && computerMora == "剪刀") ||
                (myMora == "布" && computerMora == "石頭") -> {
                    tvText.text = "恭喜你獲勝了！！"
                    name
                }

                (myMora == "剪刀" && computerMora == "石頭") ||
                (myMora == "石頭" && computerMora == "布") ||
                (myMora == "布" && computerMora == "剪刀") -> {
                    tvText.text = "可惜～電腦獲勝！"
                    "電腦"
                }

                else -> {
                    tvText.text = "平局，再試一次！"
                    "平手"
                }
            }

            tvWinner.text = "勝利者\n$winner"
        }
    }
}
