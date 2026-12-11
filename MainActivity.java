package com.fswhatsapp.app;
import android.app.Activity; import android.os.Bundle; import android.graphics.Color; import android.graphics.Typeface; import android.view.Gravity; import android.widget.*;
public class MainActivity extends Activity {
 int active=0; String[] names={"Faisal","Account 2","Account 3","Account 4"}; LinearLayout root,profiles; TextView activeText; int green=Color.rgb(18,140,126);
 TextView t(String s,int z,int c,boolean b){TextView v=new TextView(this);v.setText(s);v.setTextSize(z);v.setTextColor(c);if(b)v.setTypeface(null,Typeface.BOLD);return v;}
 public void onCreate(Bundle b){super.onCreate(b);draw();}
 void draw(){root=new LinearLayout(this);root.setOrientation(1);root.setBackgroundColor(0xfff4f7f6);
 TextView h=t("FS WhatsApp",23,Color.WHITE,true);h.setPadding(20,22,20,22);h.setBackgroundColor(0xff075e54);root.addView(h);
 TextView sub=t("Your accounts • Switch profiles",14,Color.DKGRAY,false);sub.setPadding(18,16,18,6);root.addView(sub);
 profiles=new LinearLayout(this);profiles.setOrientation(1);profiles.setPadding(12,0,12,0);root.addView(profiles);
 activeText=t("",17,green,true);activeText.setPadding(18,16,18,10);root.addView(activeText);refresh();
 TextView title=t("Chats",20,Color.BLACK,true);title.setPadding(18,10,18,8);root.addView(title);
 chat("👤","Family Group","Welcome to your FS WhatsApp demo","10:20");chat("🟢","Saved Messages","Local interface preview","Yesterday");chat("🙂","Friend","Backend is not connected yet","Mon");
 TextView note=t("Starter demo: profile switching is local. Real messages, OTP, calls and cloud sync require a secure backend.",13,Color.GRAY,false);note.setPadding(18,18,18,18);root.addView(note);setContentView(root);}
 void refresh(){profiles.removeAllViews();for(int i=0;i<4;i++){final int x=i;Button b=new Button(this);b.setAllCaps(false);b.setText((i==active?"✓ ":"")+"Account "+(i+1)+" — "+names[i]);b.setTextColor(i==active?Color.WHITE:0xff23423e);b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(i==active?green:Color.WHITE));b.setOnClickListener(v->{active=x;refresh();Toast.makeText(this,"Switched to "+names[x],Toast.LENGTH_SHORT).show();});LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.setMargins(4,3,4,3);profiles.addView(b,p);}activeText.setText("Active profile: Account "+(active+1)+" ("+names[active]+")");}
 void chat(String emoji,String name,String msg,String time){LinearLayout r=new LinearLayout(this);r.setGravity(Gravity.CENTER_VERTICAL);r.setPadding(14,12,14,12);r.setBackgroundColor(Color.WHITE);TextView av=t(emoji,25,Color.BLACK,false);av.setGravity(Gravity.CENTER);r.addView(av,new LinearLayout.LayoutParams(55,55));LinearLayout d=new LinearLayout(this);d.setOrientation(1);d.addView(t(name,17,Color.BLACK,true));d.addView(t(msg,13,Color.DKGRAY,false));r.addView(d,new LinearLayout.LayoutParams(0,-2,1));r.addView(t(time,12,Color.GRAY,false));LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.setMargins(8,3,8,3);root.addView(r,p);}
}
