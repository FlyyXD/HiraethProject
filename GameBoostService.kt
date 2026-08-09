package com.hiraeth.gamebooster
import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.*
import android.widget.*
class GameBoostService:Service(){
 private lateinit var wm:WindowManager
 private var handle:View?=null
 private var panel:View?=null
 override fun onCreate(){super.onCreate();wm=getSystemService(WINDOW_SERVICE) as WindowManager;createHandle()}
 private fun createHandle(){
  val v=TextView(this).apply{text="‹";textSize=28f;gravity=Gravity.CENTER;setTextColor(Color.WHITE);setBackgroundColor(Color.DKGRAY)
   setOnTouchListener(object:View.OnTouchListener{var x=0f;override fun onTouch(v:View,e:MotionEvent):Boolean{if(e.action==0){x=e.rawX;return true};if(e.action==1){if(e.rawX-x< -80)showPanel();return true};return true}})
  }
  val p=WindowManager.LayoutParams(55,130,WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,PixelFormat.TRANSLUCENT);p.gravity=Gravity.RIGHT or Gravity.CENTER_VERTICAL
  wm.addView(v,p);handle=v
 }
 private fun showPanel(){if(panel!=null)return
  val l=LinearLayout(this).apply{orientation=LinearLayout.VERTICAL;setPadding(28,28,28,28);setBackgroundColor(Color.rgb(20,24,28))}
  val t=TextView(this).apply{text="Hiraeth GameBoost";textSize=20f;setTextColor(Color.WHITE)};l.addView(t)
  add(l,"⚡ BOOST"){Toast.makeText(this,"Boost activated",Toast.LENGTH_SHORT).show()}
  add(l,"🎮 GAME MODE"){Toast.makeText(this,"Game Mode",Toast.LENGTH_SHORT).show()}
  add(l,"🔧 ADVANCED"){Toast.makeText(this,"Advanced Mode",Toast.LENGTH_SHORT).show()}
  add(l,"✕ CLOSE"){hide()}
  val p=WindowManager.LayoutParams(700,WindowManager.LayoutParams.MATCH_PARENT,WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,PixelFormat.TRANSLUCENT);p.gravity=Gravity.RIGHT
  wm.addView(l,p);panel=l
 }
 private fun add(l:LinearLayout,s:String,a:()->Unit){l.addView(TextView(this).apply{text=s;textSize=17f;setTextColor(Color.WHITE);setPadding(20,25,20,25);setOnClickListener{a()}})}
 private fun hide(){panel?.let{wm.removeView(it)};panel=null}
 override fun onDestroy(){handle?.let{wm.removeView(it)};panel?.let{wm.removeView(it)};super.onDestroy()}
 override fun onBind(i:Intent?):IBinder?=null
}