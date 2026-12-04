package com.zead.lgm;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;

import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import android.app.Activity;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RemoteViews;
import android.widget.Toast;


public class MyWidgetProvider extends AppWidgetProvider  {
	
	//ArrayList<String> arr=new ArrayList<String>();
    public static String WIDGET_BUTTON = "com.zead.lgm.WIDGET_BUTTON";
	String url = "https://www.leedsgrandmosque.com/";
	ProgressBar mProgressDialog;
	
	ArrayList<String> list = new ArrayList<String>();

    Date date1=null;
    Date lastDate=null;
    Date dC=new Date();
	Boolean isFileUpdated=false;
	Boolean isJsoup=true;
    String gosterge=null;
    String tarih=null;
    int hourDiff=0;
	int loc=1;

    RemoteViews views0;
    AppWidgetManager mgr0;
    Intent intentR = new Intent(WIDGET_BUTTON);
    PendingIntent pendingIntentR;

    @Override
	  public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {

	    // Get all ids

          views0 = new RemoteViews(context.getPackageName(),R.layout.wiggy);




        pendingIntentR = PendingIntent.getBroadcast(context, 0, intentR, PendingIntent.FLAG_IMMUTABLE);
        views0.setOnClickPendingIntent(R.id.refreshRow, pendingIntentR );


		if(isFile()){

			if(checkIfUpdated()){
				fileUptoDate(context);
			}else{
				loc=1;
				fileNotUptoDate(context);
			}
		}else{
			loc=2;
			fileNotUptoDate(context);

		}


	    //System.out.println("location b");
	    mgr0 = AppWidgetManager.getInstance(context);
	    mgr0.updateAppWidget(appWidgetIds, views0);
	    //System.out.println("location c");




	    
    }
    
    @Override
	  public void onReceive(Context context,Intent intent){
    	Log.d(MyWidgetProvider.class.getSimpleName(), "action: "
                + intent.getAction());
    	
    	    views0=new RemoteViews(context.getPackageName(),R.layout.wiggy);
    	    mgr0 = AppWidgetManager.getInstance(context);
            pendingIntentR = PendingIntent.getBroadcast(context, 0, intentR, PendingIntent.FLAG_IMMUTABLE);
            views0.setOnClickPendingIntent(R.id.refreshRow, pendingIntentR );

            if (WIDGET_BUTTON.equals(intent.getAction())) {

                views0.setViewVisibility(R.id.progressRow,View.VISIBLE);
                views0.setViewVisibility(R.id.refreshText,View.GONE);


            }

			if(isFile()){

				if(checkIfUpdated()){
					fileUptoDate(context);
				}else{
					loc=1;
					fileNotUptoDate(context);
				}
			}else{
				loc=2;
				fileNotUptoDate(context);

			}

        	mgr0.updateAppWidget(new ComponentName(context,MyWidgetProvider.class),views0 );



    	super.onReceive(context, intent);
    	
    	 
    }

    private void setViews(Context context){

		mgr0 = AppWidgetManager.getInstance(context);
		//RemoteViews views=new RemoteViews(context.getPackageName(),R.layout.wiggy);
		views0=new RemoteViews(context.getPackageName(),R.layout.wiggy);

		if(isFileUpdated){

			views0.setTextViewText(R.id.textView10, list.get(0).replaceAll("[^\\d:]", ""));
			views0.setTextViewText(R.id.textView16, list.get(6).replaceAll("[^\\d:]", ""));
			//views0.setTextViewText(R.id.textView16, "+"+list.get(6)+" m");
			views0.setTextViewText(R.id.textView11, list.get(1).replaceAll("[^\\d:]", ""));
			views0.setTextViewText(R.id.textView12, list.get(2).replaceAll("[^\\d:]", ""));
			views0.setTextViewText(R.id.textView18, list.get(8).replaceAll("[^\\d:]", ""));
			views0.setTextViewText(R.id.textView13, list.get(3).replaceAll("[^\\d:]", ""));
			views0.setTextViewText(R.id.textView19, list.get(9).replaceAll("[^\\d:]", ""));
			views0.setTextViewText(R.id.textView14, list.get(4).replaceAll("[^\\d:]", ""));
			views0.setTextViewText(R.id.textView20, list.get(10).replaceAll("[^\\d:]", ""));
			//views0.setTextViewText(R.id.textView20, "+"+list.get(10)+" m");
			views0.setTextViewText(R.id.textView15, list.get(5).replaceAll("[^\\d:]", ""));
			views0.setTextViewText(R.id.textView21, list.get(11).replaceAll("[^\\d:]", ""));



			//SimpleDateFormat formatter2 = new SimpleDateFormat("HH:mm");
			//   tarih = formatter2.format(lastDate);
			//views0.setTextViewText(R.id.lastUpdated,"Last updated at "+tarih);
			//views0.setTextColor(R.id.lastUpdated, Color.parseColor("#36DC91"));
			views0.setViewVisibility(R.id.state, View.VISIBLE);
			//views0.setImageViewResource(R.id.state,R.drawable.green);
			views0.setViewVisibility(R.id.refreshRow, View.GONE);
			views0.setViewVisibility(R.id.fecrRow, View.VISIBLE);





		}else{

			if(gosterge=="noUpdateNoNetwork"){


				views0.setTextViewText(R.id.textView10, list.get(0));
				views0.setTextViewText(R.id.textView16, "+"+list.get(6)+" m");
				views0.setTextViewText(R.id.textView11, list.get(1));
				views0.setTextViewText(R.id.textView12, list.get(2));
				views0.setTextViewText(R.id.textView18, list.get(8));
				views0.setTextViewText(R.id.textView13, list.get(3));
				views0.setTextViewText(R.id.textView19, list.get(9));
				views0.setTextViewText(R.id.textView14, list.get(4));
				views0.setTextViewText(R.id.textView20, "+"+list.get(10)+" m");
				views0.setTextViewText(R.id.textView15, list.get(5));
				views0.setTextViewText(R.id.textView21, list.get(11));


				views0.setViewVisibility(R.id.state, View.GONE);
				views0.setViewVisibility(R.id.refreshRow, View.VISIBLE);
				views0.setViewVisibility(R.id.fecrRow, View.GONE);


				Toast.makeText(context, "Prayer timetable not updated!\r\nCheck the network connection!",
						Toast.LENGTH_LONG).show();

			}

			if(gosterge=="NoNetwork"){

				views0.setViewVisibility(R.id.state, View.GONE);
				views0.setViewVisibility(R.id.refreshRow, View.VISIBLE);
				views0.setViewVisibility(R.id.fecrRow, View.GONE);

				Toast.makeText(context, "No internet connection!",
						Toast.LENGTH_LONG).show();


			}




		}

		views0.setViewVisibility(R.id.progressRow,View.GONE);
		views0.setViewVisibility(R.id.refreshText,View.VISIBLE);

		pendingIntentR = PendingIntent.getBroadcast(context, 0, intentR, PendingIntent.FLAG_IMMUTABLE);
		views0.setOnClickPendingIntent(R.id.refreshRow, pendingIntentR );

		mgr0.updateAppWidget(new ComponentName(context,MyWidgetProvider.class),views0 );


		writePup(list,context);

	}

	     public int getFromSite() {
			 ArrayList<String> ar = new ArrayList<String>();

			 try {
				 Document document = Jsoup.connect(url).maxBodySize(1024*120).timeout(10000).get();

				 String fajrAdhan = "", duhurAdhan = "", asrAdhan = "", maghrebAdhan = "", ishaaAdhan = "";
				 String fajrIqama = "", duhurIqama = "", asrIqama = "", maghrebIqama = "", ishaaIqama = "";

				 Element fajr = document.select("div[data-id=fajr]").first();
				 Element duhur = document.select("div[data-id=duhur]").first();
				 Element asr = document.select("div[data-id=asr]").first();
				 Element maghreb = document.select("div[data-id=maghreb]").first();
				 Element ishaa = document.select("div[data-id=ishaa]").first();

				 if (fajr != null) {
					 fajrAdhan = fajr.hasAttr("data-adhan") ? fajr.attr("data-adhan") : fajr.select(".pb__t").text();
					 fajrIqama = fajr.hasAttr("data-iqama") ? fajr.attr("data-iqama") : fajr.select(".pb__iq").text();
				 }
				 if (duhur != null) {
					 duhurAdhan = duhur.hasAttr("data-adhan") ? duhur.attr("data-adhan") : duhur.select(".pb__t").text();
					 duhurIqama = duhur.hasAttr("data-iqama") ? duhur.attr("data-iqama") : duhur.select(".pb__iq").text();
				 }
				 if (asr != null) {
					 asrAdhan = asr.hasAttr("data-adhan") ? asr.attr("data-adhan") : asr.select(".pb__t").text();
					 asrIqama = asr.hasAttr("data-iqama") ? asr.attr("data-iqama") : asr.select(".pb__iq").text();
				 }
				 if (maghreb != null) {
					 maghrebAdhan = maghreb.hasAttr("data-adhan") ? maghreb.attr("data-adhan") : maghreb.select(".pb__t").text();
					 maghrebIqama = maghreb.hasAttr("data-iqama") ? maghreb.attr("data-iqama") : maghreb.select(".pb__iq").text();
				 }
				 if (ishaa != null) {
					 ishaaAdhan = ishaa.hasAttr("data-adhan") ? ishaa.attr("data-adhan") : ishaa.select(".pb__t").text();
					 ishaaIqama = ishaa.hasAttr("data-iqama") ? ishaa.attr("data-iqama") : ishaa.select(".pb__iq").text();
				 }

				 if (fajr == null && duhur == null) {
					 Elements pbTimes = document.select(".pb__time");
					 if (pbTimes.size() >= 5) {
						 fajrAdhan = pbTimes.get(0).select(".pb__t").text();
						 fajrIqama = pbTimes.get(0).select(".pb__iq").text();
						 duhurAdhan = pbTimes.get(1).select(".pb__t").text();
						 duhurIqama = pbTimes.get(1).select(".pb__iq").text();
						 asrAdhan = pbTimes.get(2).select(".pb__t").text();
						 asrIqama = pbTimes.get(2).select(".pb__iq").text();
						 maghrebAdhan = pbTimes.get(3).select(".pb__t").text();
						 maghrebIqama = pbTimes.get(3).select(".pb__iq").text();
						 ishaaAdhan = pbTimes.get(4).select(".pb__t").text();
						 ishaaIqama = pbTimes.get(4).select(".pb__iq").text();
					 }
				 }

				 String sunriseTime = MainActivity.fetchSunriseForLeeds(new Date());

				 ar.add(fajrAdhan);
				 ar.add(sunriseTime);
				 ar.add(duhurAdhan);
				 ar.add(asrAdhan);
				 ar.add(maghrebAdhan);
				 ar.add(ishaaAdhan);

				 ar.add(fajrIqama);
				 ar.add("-");
				 ar.add(duhurIqama);
				 ar.add(asrIqama);
				 ar.add(maghrebIqama);
				 ar.add(ishaaIqama);

				 if (ar.size() != 0) {
					 Date d1 = new Date();
					 writeList(ar, d1);
				 }

			 } catch (IOException e) {
				 e.printStackTrace();
			 }

			 return ar.size();

	 	}



		private void writePup(ArrayList<String> data, Context context) {
			try {
				FileWriter outPup = new FileWriter("/data/data/com.zead.lgm/pup.txt",false);
				PrintWriter out = new PrintWriter(outPup);

				for(int i=0; i<data.size(); i++){
					out.println(data.get(i));}

				out.close();


			}
			catch (IOException e) {
				Log.e("Exception", "File write failed: " + e.toString());
			}

		}



	private void writeList(ArrayList<String> data,Date d) {
	 	    try {
	 	    	FileWriter outFile = new FileWriter("/data/data/com.zead.lgm/data.txt",false);
	 	    	FileWriter outDate = new FileWriter("/data/data/com.zead.lgm/date.txt",false);
	 	        PrintWriter out = new PrintWriter(outFile);
	 	       PrintWriter outD = new PrintWriter(outDate);
	 	        // Printwriter out = new PrintWriter(new FileWriter("/data/data/com.testandroid/test.txt"));
	 	        for(int i=0; i<data.size(); i++){
	 	        	out.println(data.get(i));
	 	        }
	 	        
	 	       SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	 	       String s = formatter.format(d);
	 	       outD.println(s);
	 	        
				out.close();
				outD.close();
	 	    }
	 	    catch (IOException e) {
	 	        Log.e("Exception", "File write failed: " + e.toString());
	 	    } 
	 	}
	 	
	 	//static int hoursDifference(Date date1, Date date2) {

		//    final int MILLI_TO_HOUR = 1000 * 60 * 60;
		//    return (int) (date1.getTime() - date2.getTime()) / MILLI_TO_HOUR;
		//}
		private Boolean isFile(){

				File file = new File("/data/data/com.zead.lgm/data.txt");
				return file.exists();
		}

	private void fileUptoDate(Context context){

		try
		{
			BufferedReader br = new BufferedReader(new FileReader("/data/data/com.zead.lgm/data.txt"));
			String line;

			while ((line = br.readLine()) != null)
			{
				list.add(line);
			}


			br.close();

			for(int i=0; i<list.size(); i++){
				list.set(i, list.get(i).replaceAll("[^\\d:]", ""));
			}

			setViews(context);


		}
		catch (IOException e1) {

		}
	}

	private void fileNotUptoDate(Context context){
		ExcSite asd = new ExcSite(context);
		asd.execute();

	}

	private Boolean checkIfUpdated(){
		try
		{

			BufferedReader brD = new BufferedReader(new FileReader("/data/data/com.zead.lgm/date.txt"));

			String lineD;
			while ((lineD = brD.readLine()) != null)
			{
				date1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(lineD);
			}


			if (getDayOfMonth(dC)!=getDayOfMonth(date1)){
				lastDate=dC;
				isFileUpdated=false;

			}

			else{
				lastDate=date1;
				isFileUpdated=true;
			}
			brD.close();


		}


		catch (IOException e) {

			isFileUpdated=false;

			lastDate=dC;

		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			isFileUpdated=false;
		}

		return isFileUpdated;
	}





	public static int getDayOfMonth(Date aDate) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(aDate);
		return cal.get(Calendar.DAY_OF_MONTH);
	}


	private class ExcSite extends AsyncTask<Void,Void,Void>
	{
		private Context mContext;
		ArrayList<String> ar = new ArrayList<String>();
		public ExcSite (Context context){
			mContext=context;
		}
		@Override
		protected  void onPreExecute()//Verilerin çekilme esnasında proggres dialog çalıştırır.
		{
			super.onPreExecute();

		}
		@Override
		protected Void doInBackground(Void... params) {//Arka plan işlemleri gerçekleştirilir.

			try {
				Document document = Jsoup.connect(url).maxBodySize(1024*120).timeout(10000).get();

				String fajrAdhan = "", duhurAdhan = "", asrAdhan = "", maghrebAdhan = "", ishaaAdhan = "";
				String fajrIqama = "", duhurIqama = "", asrIqama = "", maghrebIqama = "", ishaaIqama = "";

				Element fajr = document.select("div[data-id=fajr]").first();
				Element duhur = document.select("div[data-id=duhur]").first();
				Element asr = document.select("div[data-id=asr]").first();
				Element maghreb = document.select("div[data-id=maghreb]").first();
				Element ishaa = document.select("div[data-id=ishaa]").first();

				if (fajr != null) {
					fajrAdhan = fajr.hasAttr("data-adhan") ? fajr.attr("data-adhan") : fajr.select(".pb__t").text();
					fajrIqama = fajr.hasAttr("data-iqama") ? fajr.attr("data-iqama") : fajr.select(".pb__iq").text();
				}
				if (duhur != null) {
					duhurAdhan = duhur.hasAttr("data-adhan") ? duhur.attr("data-adhan") : duhur.select(".pb__t").text();
					duhurIqama = duhur.hasAttr("data-iqama") ? duhur.attr("data-iqama") : duhur.select(".pb__iq").text();
				}
				if (asr != null) {
					asrAdhan = asr.hasAttr("data-adhan") ? asr.attr("data-adhan") : asr.select(".pb__t").text();
					asrIqama = asr.hasAttr("data-iqama") ? asr.attr("data-iqama") : asr.select(".pb__iq").text();
				}
				if (maghreb != null) {
					maghrebAdhan = maghreb.hasAttr("data-adhan") ? maghreb.attr("data-adhan") : maghreb.select(".pb__t").text();
					maghrebIqama = maghreb.hasAttr("data-iqama") ? maghreb.attr("data-iqama") : maghreb.select(".pb__iq").text();
				}
				if (ishaa != null) {
					ishaaAdhan = ishaa.hasAttr("data-adhan") ? ishaa.attr("data-adhan") : ishaa.select(".pb__t").text();
					ishaaIqama = ishaa.hasAttr("data-iqama") ? ishaa.attr("data-iqama") : ishaa.select(".pb__iq").text();
				}

				if (fajr == null && duhur == null) {
					Elements pbTimes = document.select(".pb__time");
					if (pbTimes.size() >= 5) {
						fajrAdhan = pbTimes.get(0).select(".pb__t").text();
						fajrIqama = pbTimes.get(0).select(".pb__iq").text();
						duhurAdhan = pbTimes.get(1).select(".pb__t").text();
						duhurIqama = pbTimes.get(1).select(".pb__iq").text();
						asrAdhan = pbTimes.get(2).select(".pb__t").text();
						asrIqama = pbTimes.get(2).select(".pb__iq").text();
						maghrebAdhan = pbTimes.get(3).select(".pb__t").text();
						maghrebIqama = pbTimes.get(3).select(".pb__iq").text();
						ishaaAdhan = pbTimes.get(4).select(".pb__t").text();
						ishaaIqama = pbTimes.get(4).select(".pb__iq").text();
					}
				}

				String sunriseTime = MainActivity.fetchSunriseForLeeds(new Date());

				ar.add(fajrAdhan);
				ar.add(sunriseTime);
				ar.add(duhurAdhan);
				ar.add(asrAdhan);
				ar.add(maghrebAdhan);
				ar.add(ishaaAdhan);

				ar.add(fajrIqama);
				ar.add("-");
				ar.add(duhurIqama);
				ar.add(asrIqama);
				ar.add(maghrebIqama);
				ar.add(ishaaIqama);

				//System.out.println("Array Size"+ar.size());

				if(ar.size()!=12){
					isFileUpdated=false;
					isJsoup=false;
				}


			} catch (IOException e) {
				isJsoup=false;
				isFileUpdated=false;
				e.printStackTrace();
			}

			if (isJsoup){

				Date d1=new Date();
				writeList(ar,d1);
				isFileUpdated=true;
			}

			return null;
		}
		@Override
		protected void onPostExecute(Void avoid)//Arka plan işlemleri bittikten sonra başlık yazdırılır.
		{



			try
			{
				BufferedReader br = new BufferedReader(new FileReader("/data/data/com.zead.lgm/data.txt"));
				String line;

				while ((line = br.readLine()) != null)
				{
					list.add(line);
				}


				br.close();

				for(int i=0; i<list.size(); i++){
					list.set(i, list.get(i).replaceAll("[^\\d:]", ""));
				}



				if(loc==1){

					if(!isFileUpdated){
						gosterge="noUpdateNoNetwork";
						lastDate=date1;
					}

				}

				if(loc==2){

					if(!isFileUpdated){
						gosterge="NoNetwork";
					}

				}
				setViews(mContext);

			}
			catch (IOException e1) {

			}
		}
	}





	     
		     
}