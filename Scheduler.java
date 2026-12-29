package com.nivora.smartroutine;
import android.app.*; import android.content.*; import java.util.*;
public class Scheduler {
 public static void scheduleToday(Context c){
  AlarmManager am=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE); if(am==null)return;
  for(RoutineStore.Item item:RoutineStore.all(c)){
   String[] a=item.time.split(":"); Calendar x=Calendar.getInstance(); x.set(Calendar.HOUR_OF_DAY,Integer.parseInt(a[0]));x.set(Calendar.MINUTE,Integer.parseInt(a[1]));x.set(Calendar.SECOND,0);x.set(Calendar.MILLISECOND,0);
   if(!x.after(Calendar.getInstance()))continue;
   Intent in=new Intent(c,AlarmReceiver.class);in.putExtra("slot",item.id);
   PendingIntent pi=PendingIntent.getBroadcast(c,1000+item.id,in,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
   am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,x.getTimeInMillis(),pi);
  }
 }
 public static void scheduleNext(Context c){scheduleToday(c);}
 public static void cancel(Context c,int id){AlarmManager am=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE);Intent in=new Intent(c,AlarmReceiver.class);PendingIntent pi=PendingIntent.getBroadcast(c,1000+id,in,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);if(am!=null)am.cancel(pi);}
}
