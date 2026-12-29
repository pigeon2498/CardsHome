package com.cards.home;
import android.app.*; import android.content.*; import android.content.pm.*; import android.graphics.*;
import android.graphics.drawable.*; import android.os.*; import android.provider.Settings;
import android.view.*; import android.widget.*; import java.util.*;

public class Main extends Activity {
  FrameLayout root; LinearLayout row; TextView name; HorizontalScrollView scroll; Intent current;
  int dp(float v){ return (int)(v*getResources().getDisplayMetrics().heightPixels/540f); }
  TextView text(String s,int size){ TextView t=new TextView(this); t.setText(s); t.setTextColor(Color.WHITE); t.setTextSize(0,dp(size)); return t; }
  GradientDrawable box(int color,int r){ GradientDrawable g=new GradientDrawable(); g.setColor(color); g.setCornerRadius(dp(r)); return g; }
  void open(Intent i){ try{ startActivity(i); }catch(Exception e){ Toast.makeText(this,"Can't open that",Toast.LENGTH_SHORT).show(); } }
  TextView button(String s,final Intent i){
    final TextView b=text(s,18); b.setPadding(dp(22),dp(9),dp(22),dp(9)); b.setBackground(box(0x33ffffff,30));
    b.setFocusable(true); b.setClickable(true);
    b.setOnFocusChangeListener(new View.OnFocusChangeListener(){ public void onFocusChange(View v,boolean f){
      b.setBackground(box(f?0xffffffff:0x33ffffff,30)); b.setTextColor(f?Color.BLACK:Color.WHITE); }});
    b.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){ open(i!=null?i:current); }});
    return b;
  }
  @Override protected void onResume(){ super.onResume(); build(); }
  @Override public void onBackPressed(){}
  void build(){
    getWindow().getDecorView().setSystemUiVisibility(5894);
    root=new FrameLayout(this);
    LinearLayout col=new LinearLayout(this); col.setOrientation(1); col.setPadding(dp(40),dp(26),dp(40),dp(30));
    LinearLayout top=new LinearLayout(this); top.setGravity(16);
    TextClock clock=new TextClock(this); clock.setTextColor(Color.WHITE); clock.setTextSize(0,dp(30));
    top.addView(clock,new LinearLayout.LayoutParams(0,-2,1));
    top.addView(button("Wi-Fi",new Intent(Settings.ACTION_WIFI_SETTINGS)));
    LinearLayout.LayoutParams gap=new LinearLayout.LayoutParams(-2,-2); gap.leftMargin=dp(12);
    top.addView(button("Settings",new Intent(Settings.ACTION_SETTINGS)),gap);
    col.addView(top);
    scroll=new HorizontalScrollView(this); scroll.setHorizontalScrollBarEnabled(false); scroll.setClipToPadding(false);
    row=new LinearLayout(this); row.setGravity(16); row.setPadding(dp(16),0,dp(16),0); row.setClipChildren(false); row.setClipToPadding(false);
    scroll.addView(row,new FrameLayout.LayoutParams(-2,-1)); scroll.setClipChildren(false); col.setClipChildren(false);
    col.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
    LinearLayout panel=new LinearLayout(this); panel.setGravity(16); panel.setPadding(dp(28),dp(18),dp(22),dp(18));
    panel.setBackground(box(0x40ffffff,22));
    name=text("",28); panel.addView(name,new LinearLayout.LayoutParams(0,-2,1));
    panel.addView(button("Open",null));
    col.addView(panel);
    root.addView(col); setContentView(root);
    addApps();
  }
  void addApps(){
    PackageManager pm=getPackageManager(); LinkedHashMap<String,ResolveInfo> apps=new LinkedHashMap<String,ResolveInfo>();
    for(String cat:new String[]{Intent.CATEGORY_LEANBACK_LAUNCHER,Intent.CATEGORY_LAUNCHER})
      for(ResolveInfo r:pm.queryIntentActivities(new Intent(Intent.ACTION_MAIN).addCategory(cat),0))
        if(!r.activityInfo.packageName.equals(getPackageName()) && !apps.containsKey(r.activityInfo.packageName)) apps.put(r.activityInfo.packageName,r);
    View first=null;
    for(ResolveInfo r:apps.values()){
      final String label=r.loadLabel(pm).toString(); Drawable icon=r.loadIcon(pm);
      final int color=tint(icon);
      final Intent go=new Intent(Intent.ACTION_MAIN).setClassName(r.activityInfo.packageName,r.activityInfo.name).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
      final LinearLayout card=new LinearLayout(this); card.setOrientation(1); card.setGravity(17); card.setBackground(box(color,20));
      ImageView im=new ImageView(this); im.setImageDrawable(icon); card.addView(im,new LinearLayout.LayoutParams(dp(96),dp(96)));
      TextView t=text(label,17); t.setGravity(17); t.setSingleLine(true); t.setPadding(dp(10),dp(18),dp(10),0); card.addView(t);
      card.setFocusable(true); card.setClickable(true);
      card.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){ open(go); }});
      card.setOnFocusChangeListener(new View.OnFocusChangeListener(){ public void onFocusChange(View v,boolean f){
        v.animate().scaleX(f?1.12f:1f).scaleY(f?1.12f:1f).setDuration(120);
        GradientDrawable g=box(color,20); if(f) g.setStroke(dp(4),Color.WHITE); v.setBackground(g);
        if(f){ current=go; name.setText(label);
          root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{color,0xff0d0f14})); } }});
      LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(dp(180),dp(240)); p.setMargins(dp(11),0,dp(11),0);
      row.addView(card,p); if(first==null) first=card;
    }
    if(first!=null) first.requestFocus(); else root.setBackgroundColor(0xff0d0f14);
  }
  int tint(Drawable d){
    Bitmap b=Bitmap.createBitmap(16,16,Bitmap.Config.ARGB_8888); d.setBounds(0,0,16,16); d.draw(new Canvas(b));
    long r=0,g=0,bl=0,n=0;
    for(int x=0;x<16;x++)for(int y=0;y<16;y++){ int c=b.getPixel(x,y); if(Color.alpha(c)>200){ r+=Color.red(c); g+=Color.green(c); bl+=Color.blue(c); n++; } }
    if(n==0) return 0xff2a3142;
    return Color.rgb((int)(r/n*55/100),(int)(g/n*55/100),(int)(bl/n*55/100));
  }
}
