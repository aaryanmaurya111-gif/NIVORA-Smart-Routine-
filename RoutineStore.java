package com.nivora.smartroutine;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.*;

public class RoutineStore {
  public static class Item { public int id; public String time,title; Item(int i,String t,String s){id=i;time=t;title=s;} }
  static SharedPreferences p(Context c){return c.getSharedPreferences("nivora",Context.MODE_PRIVATE);}
  public static ArrayList<Item> all(Context c){
    ArrayList<Item> out=new ArrayList<>(); String raw=p(c).getString("routine_items",null);
    try { if(raw!=null){JSONArray a=new JSONArray(raw); for(int i=0;i<a.length();i++){JSONObject o=a.getJSONObject(i);out.add(new Item(o.getInt("id"),o.getString("time"),o.getString("title")));} return out;} }catch(Exception ignored){}
    for(int i=0;i<Plan.TIMES.length;i++) out.add(new Item(i,Plan.TIMES[i],Plan.TASKS[i])); save(c,out); return out;
  }
  public static void save(Context c,ArrayList<Item> items){
    Collections.sort(items,(a,b)->a.time.compareTo(b.time)); JSONArray a=new JSONArray();
    try{for(Item x:items){JSONObject o=new JSONObject();o.put("id",x.id);o.put("time",x.time);o.put("title",x.title);a.put(o);}}catch(Exception ignored){}
    p(c).edit().putString("routine_items",a.toString()).apply();
  }
  public static Item byId(Context c,int id){for(Item x:all(c))if(x.id==id)return x;return null;}
  public static int nextId(Context c){int m=0;for(Item x:all(c))m=Math.max(m,x.id);return m+1;}
}
