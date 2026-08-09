package com.hiraeth.gamebooster
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var tvRootStatus: TextView
    private lateinit var tvStatus: TextView
    private lateinit var radioMode: RadioGroup
    private lateinit var radioStandard: RadioButton
    private lateinit var radioAdvanced: RadioButton
    private var rootAvailable=false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        tvRootStatus=findViewById(R.id.tvRootStatus)
        tvStatus=findViewById(R.id.tvStatus)
        radioMode=findViewById(R.id.radioMode)
        radioStandard=findViewById(R.id.radioStandard)
        radioAdvanced=findViewById(R.id.radioAdvanced)
        findViewById<Button>(R.id.btnSelectGame).setOnClickListener { Toast.makeText(this,"Game selector: next stage",Toast.LENGTH_SHORT).show() }
        findViewById<Button>(R.id.btnBoost).setOnClickListener { tvStatus.text=if(radioStandard.isChecked)"Standard Boost Ready" else "Advanced Boost Ready" }
        radioMode.setOnCheckedChangeListener { _,id ->
            if(id==R.id.radioAdvanced&&!rootAvailable){radioStandard.isChecked=true;Toast.makeText(this,"Root tidak tersedia",Toast.LENGTH_SHORT).show()}
            else tvStatus.text=if(id==R.id.radioAdvanced)"Advanced Mode — Root" else "Standard Mode"
        }
        rootAvailable=checkRoot()
        updateRoot()
        findViewById<Button>(R.id.btnOverlay).setOnClickListener {
            if(!Settings.canDrawOverlays(this)) startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,Uri.parse("package:$packageName")))
            else { startService(Intent(this,GameBoostService::class.java)); tvStatus.text="Side Panel Active" }
        }
    }
    private fun checkRoot():Boolean=try{
        val p=Runtime.getRuntime().exec(arrayOf("su","-c","id"))
        val s=p.inputStream.bufferedReader().use{it.readText()};p.waitFor();s.contains("uid=0")
    }catch(_:Exception){false}
    private fun updateRoot(){if(rootAvailable){tvRootStatus.text="✓ Root Available";radioAdvanced.isEnabled=true}else{tvRootStatus.text="✕ Root Not Available";radioAdvanced.isEnabled=false}}
}