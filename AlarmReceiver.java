package com.nivora.smartroutine;
import android.app.*;import android.content.*;import android.os.*;
public class AlarmReceiver extends BroadcastReceiver {
 public void onReceive(Context c,Intent intent){int id=intent.getIntExtra("slot",0);RoutineStore.Item item=RoutineStore.byId(c,id);if(item==null)return;String body=item.title+". आज का विषय: "+Plan.TOPICS[Prefs.day(c)];
  NotificationManager nm=(NotificationManager)c.getSystemService(Context.NOTIFICATION_SERVICE);if(Build.VERSION.SDK_INT>=26){NotificationChannel ch=new NotificationChannel("nivora_tasks","NIVORA reminders",NotificationManager.IMPORTANCE_HIGH);ch.enableVibration(true);nm.createNotificationChannel(ch);}
  Intent full=new Intent(c,AlertActivity.class);full.putExtra("slot",id);full.putExtra("body",body);full.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_CLEAR_TOP);
  PendingIntent fp=PendingIntent.getActivity(c,200+id,full,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
  Notification.Builder b=Build.VERSION.SDK_INT>=26?new Notification.Builder(c,"nivora_tasks"):new Notification.Builder(c);
  nm.notify(500+id,b.setSmallIcon(android.R.drawable.ic_dialog_info).setContentTitle("NIVORA Smart Routine").setContentText(body).setStyle(new Notification.BigTextStyle().bigText(body)).setContentIntent(fp).setFullScreenIntent(fp,true).setAutoCancel(true).build());
  Voice.speak(c,body);Vibrator v=(Vibrator)c.getSystemService(Context.VIBRATOR_SERVICE);if(v!=null)v.vibrate(500);
 }
}
