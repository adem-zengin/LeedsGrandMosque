package com.zead.lgm;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.io.StreamCorruptedException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;

import androidx.appcompat.app.AppCompatActivity;

import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.format.Time;
import android.util.Log;
import android.util.TypedValue;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

	ProgressDialog mProgressDialog;
	String url = "https://www.leedsgrandmosque.com/";
    ArrayList<String> pup=new ArrayList<String>();

	//int dW=getScreenWidth();
	int dH=getScreenHeight();

	static int titleHeight;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		//dH=dH-getStatusBarHeight();
		//int ppx=dpToPx(3);
		Log.d("SHeight",""+dH);
		//if (android.os.Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
		//	dH=dH-getStatusBarHeight();		}

		super.onCreate(savedInstanceState);
		setContentView(R.layout.main);
		//dH=dH-getStatusBarHeight();

		ImageView logoMain = (ImageView) findViewById(R.id.imageView);
		logoMain.setPadding(dH/56,dH/56,dH/56,dH/56);


		WebView myWebView = (WebView) findViewById(R.id.dateWeb);
		WebSettings webSettings = myWebView.getSettings();
		webSettings.setJavaScriptEnabled(true);
		myWebView.addJavascriptInterface(new WebAppInterface(this), "Android");
		myWebView.loadUrl("file:///android_asset/date.html");

		/***



		LinearLayout [] myLayouts = {
				(LinearLayout) findViewById(R.id.rowcalendar),
				(LinearLayout) findViewById(R.id.rowtitle),
				(LinearLayout) findViewById(R.id.row6),
				(LinearLayout) findViewById(R.id.rowdivider),
				(LinearLayout) findViewById(R.id.row0),
				(LinearLayout) findViewById(R.id.row1),
				(LinearLayout) findViewById(R.id.row2),
				(LinearLayout) findViewById(R.id.row3),
				(LinearLayout) findViewById(R.id.row4),
				(LinearLayout) findViewById(R.id.row5)};


		for (int l=3; l<myLayouts.length; l++){

			ViewGroup.LayoutParams params = myLayouts[l].getLayoutParams();
			params.height = dH/12;
			myLayouts[l].setLayoutParams(params);

		}

		ViewGroup.LayoutParams param0 = myLayouts[0].getLayoutParams();
		param0.height = dH/4;
		//myLayouts[0].setLayoutParams(param0);

		param0 = myLayouts[1].getLayoutParams();
		param0.height = (dH/12);



		param0 = myLayouts[2].getLayoutParams();
		param0.height = (dH/12);
		 ***/
		//titleHeight=(dH/12);
		TextView []vakitler = {
							(TextView) findViewById(R.id.textView25), //day
							(TextView) findViewById(R.id.textView26), //month
							(TextView) findViewById(R.id.textView27), //year
							(TextView) findViewById(R.id.title),
							(TextView) findViewById(R.id.textView1),
							(TextView) findViewById(R.id.textView2),
				    		(TextView) findViewById(R.id.textView3),
				    		(TextView) findViewById(R.id.textView4),
				    		(TextView) findViewById(R.id.textView5),
				    		(TextView) findViewById(R.id.textView6),
				    		(TextView) findViewById(R.id.textView7),
							(TextView) findViewById(R.id.textView8),
							(TextView) findViewById(R.id.textView9),
							(TextView) findViewById(R.id.textView10),
							(TextView) findViewById(R.id.textView11),
							(TextView) findViewById(R.id.textView12),
							(TextView) findViewById(R.id.textView13),
							(TextView) findViewById(R.id.textView14),
							(TextView) findViewById(R.id.textView15),
							(TextView) findViewById(R.id.textView16),
							(TextView) findViewById(R.id.textView17),
							(TextView) findViewById(R.id.textView18),
							(TextView) findViewById(R.id.textView19),
							(TextView) findViewById(R.id.textViewA),
							(TextView) findViewById(R.id.textViewB),
							(TextView) findViewById(R.id.remaining)};



		for (int v=4; v<vakitler.length; v++){

			vakitler[v].setTextSize(TypedValue.COMPLEX_UNIT_PX, dH/36); //all text
		}

		vakitler[0].setTextSize(TypedValue.COMPLEX_UNIT_PX, dH/10); //day
		vakitler[1].setTextSize(TypedValue.COMPLEX_UNIT_PX, dH/34); //month
		vakitler[2].setTextSize(TypedValue.COMPLEX_UNIT_PX, dH/42); //year
		vakitler[3].setTextSize(TypedValue.COMPLEX_UNIT_PX, dH/36); //title
		vakitler[3].setPadding(0,0,0,dH/56);
		double asd=vakitler[2].getTextSize();
		int asd1=(int)(asd*0.4);
		int asd2=(int)(asd*0.6);
		vakitler[2].setPadding(0,0,0,asd2);
		vakitler[0].setPadding(0,-asd1,0,0);


        //"#FF2F2F2F"
        // ab.setDisplayUseLogoEnabled(true);
        //getSupportActionBar().setHomeButtonEnabled(true);
        //getSupportActionBar().setDisplayHomeAsUpEnabled(true);
		new Description().execute();
		
	}

    @Override
    public void onBackPressed(){
        // do something here and don't write super.onBackPressed()
        MainActivity.this.finish();


    }

	//public static int getScreenWidth() {
	//	return Resources.getSystem().getDisplayMetrics().widthPixels;
	//}
	public static boolean isTablet(Context context) {

		return (context.getResources().getConfiguration().screenLayout
				& Configuration.SCREENLAYOUT_SIZE_MASK)
				>= Configuration.SCREENLAYOUT_SIZE_LARGE;
	}


	public static int dpToPx(int dp)
	{
		return (int) (dp * Resources.getSystem().getDisplayMetrics().density);
	}
	public static int getScreenHeight() {
		return Resources.getSystem().getDisplayMetrics().heightPixels;
	}



	public class WebAppInterface {
		Context mContext;


		/** Instantiate the interface and set the context */
		WebAppInterface(Context c) {
			mContext = c;
		}
		TextView dayView = (TextView)findViewById(R.id.textView25);
		TextView monthView = (TextView)findViewById(R.id.textView26);
		TextView yearView = (TextView)findViewById(R.id.textView27);

		String hijriDay="DD";
		String hijriMonth="Month";
		String hijriYear="YEAR";
		@JavascriptInterface
		public void setDay(String day, String month, String year) {
			hijriDay=day;
			hijriMonth=month;
			hijriYear=year;
			runOnUiThread(new Runnable(){
				@Override
				public void run() {
					dayView.setText(hijriDay);
					monthView.setText(hijriMonth);
					yearView.setText(hijriYear);
				}
			});

		}


	}


	public class Description extends AsyncTask<Void, Void, Void> {

	    
	    //TextView []vakitler = {(TextView) findViewById(R.id.textView2),
		//		    		(TextView) findViewById(R.id.textView3),
		//		    		(TextView) findViewById(R.id.textView4),
		//		    		(TextView) findViewById(R.id.textView5),
		//		    		(TextView) findViewById(R.id.textView6),
		//		    		(TextView) findViewById(R.id.textView7)};

        TextView []times = {(TextView) findViewById(R.id.textView9),
                (TextView) findViewById(R.id.textView11),
                (TextView) findViewById(R.id.textView12),
                (TextView) findViewById(R.id.textView14),
                (TextView) findViewById(R.id.textView16),
                (TextView) findViewById(R.id.textView18)};

        TextView []jamaa = {(TextView) findViewById(R.id.textView10),
                (TextView) findViewById(R.id.textViewA),
                (TextView) findViewById(R.id.textView13),
                (TextView) findViewById(R.id.textView15),
                (TextView) findViewById(R.id.textView17),
                (TextView) findViewById(R.id.textView19)};

		LinearLayout []rows ={(LinearLayout) findViewById(R.id.row0),
				(LinearLayout) findViewById(R.id.row1),
				(LinearLayout) findViewById(R.id.row2),
				(LinearLayout) findViewById(R.id.row3),
				(LinearLayout) findViewById(R.id.row4),
				(LinearLayout) findViewById(R.id.row5)};


        TextView remaining = (TextView) findViewById(R.id.remaining);
		TextView alert = (TextView) findViewById(R.id.remaining);

        /**
	    TextView vakit0 = (TextView) findViewById(R.id.textView9);//Fecr
		TextView vakit1 = (TextView) findViewById(R.id.textView10);//Cfecr
		TextView vakit2 = (TextView) findViewById(R.id.textView11);//Shrooq
		TextView vakit3 = (TextView) findViewById(R.id.textView12);//Zuhr
		TextView vakit4 = (TextView) findViewById(R.id.textView13);//Czuhr
		TextView vakit5 = (TextView) findViewById(R.id.textView14);//Asr
		TextView vakit6 = (TextView) findViewById(R.id.textView15);//Casr
		TextView vakit7 = (TextView) findViewById(R.id.textView16);//Magrib
		TextView vakit8 = (TextView) findViewById(R.id.textView17);//Cmagrib
		TextView vakit9 = (TextView) findViewById(R.id.textView18);//Isha
		TextView vakit10 = (TextView) findViewById(R.id.textView19);//Cisha
		TextView remaining = (TextView) findViewById(R.id.remaining);//Cisha
        TextView alert = (TextView) findViewById(R.id.alert);//Cisha


        */


		
		int k=99;
		long diff;
		int arraySize=1;
 
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            mProgressDialog = new ProgressDialog(MainActivity.this);
            mProgressDialog.setTitle("Prayer Timetable");
            mProgressDialog.setMessage("Updating...");
            mProgressDialog.setIndeterminate(false);
            mProgressDialog.show();
        }
 
        @Override
        protected Void doInBackground(Void... params) {
        	
        	//getFromSite();
        	//ArrayList<String> asd=new ArrayList<String>();
        	//asd=readFromFile(asd);
        	//System.out.println(asd.get(0));
        	
        	
        	try {
        		
    	    	FileInputStream fin1 = openFileInput("date");
    	    	ObjectInputStream ois1 = new ObjectInputStream(fin1);
    	    	Date d2 = (Date) ois1.readObject();
    	    	ois1.close();
    	    	
    	    	Date dC=new Date();
    	    	
    	    	//if (hoursDifference(dC, d2)>3){
                if (getDayOfMonth(dC)!=getDayOfMonth(d2)){
    	    		
    	    		arraySize=getFromSite();
    	    	}
    	    	
    	    	FileInputStream fin = openFileInput("data");
        	    ObjectInputStream ois = new ObjectInputStream(fin);
        	    pup = (ArrayList<String>) ois.readObject();
        	    ois.close();

    	    	
    	    	
        	}
        	
        	catch (FileNotFoundException e) {
        			arraySize=getFromSite();
        			
        			FileInputStream fin;
        			
					try {
						
						fin = openFileInput("data");
						ObjectInputStream ois = new ObjectInputStream(fin);
						pup = (ArrayList<String>) ois.readObject();
						ois.close();
						
					} catch (FileNotFoundException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
					catch (StreamCorruptedException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
						} 
		        	catch (IOException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					} catch (ClassNotFoundException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
        	    	
        	        
        	    } 
        	catch (StreamCorruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				} 
        	catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        	
        	
        	if(arraySize==12 || arraySize==1){
        		
        		java.util.Date []dates= new Date [7];

        	    try {
        	        
        	        Time today = new Time(Time.getCurrentTimezone());
        			today.setToNow();
        	        
        	        int curr_year=today.year;
        			int curr_month=today.month+1;
        			int curr_day=today.monthDay;
        			int curr_hour=today.hour;
        			int curr_minute=today.minute;
        			int curr_second=today.second;

					pup.set(0, pup.get(0).replaceAll("[^\\d:]", ""));
					pup.set(2, pup.get(2).replaceAll("[^\\d:]", ""));
					pup.set(3, pup.get(3).replaceAll("[^\\d:]", ""));
					pup.set(9, pup.get(9).replaceAll("[^\\d:]", ""));
					pup.set(5, pup.get(5).replaceAll("[^\\d:]", ""));
					pup.set(7, pup.get(7).replaceAll("[^\\d:]", ""));

					pup.set(1, pup.get(1).replaceAll("[^\\d:]", ""));
					pup.set(3, pup.get(3).replaceAll("[^\\d:]", ""));
					pup.set(4, pup.get(4).replaceAll("[^\\d:]", ""));
					//pup.set(10, pup.get(10).replaceAll("[^\\d:]", ""));
					//pup.set(6, pup.get(6).replaceAll("[^\\d:]", ""));
					pup.set(8, pup.get(8).replaceAll("[^\\d:]", ""));
					pup.set(11, pup.get(11).replaceAll("[^\\d:]", ""));

					writePup(pup);

        	        String []date = {curr_year + "-" + curr_month + "-" + curr_day+" "+ curr_hour+":"+curr_minute,
    				         curr_year + "-" + curr_month + "-" + curr_day+" "+ pup.get(0),
    				         curr_year + "-" + curr_month + "-" + curr_day+" "+ (pup.get(1).contains(":") ? pup.get(1) : pup.get(0)),
    						 curr_year + "-" + curr_month + "-" + curr_day+" "+ pup.get(2),
    						 curr_year + "-" + curr_month + "-" + curr_day+" "+ pup.get(3),
    						 curr_year + "-" + curr_month + "-" + curr_day+" "+ pup.get(4),
    						 curr_year + "-" + curr_month + "-" + curr_day+" "+ pup.get(5)};

        	    
        	      SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm");



        	      for(int i=0;i<=6; i++){
        	    	  dates[i] = formatter.parse(date[i]);
        	      }






        	      //System.out.println("utilDate:" + utilDate);
        	    }  
        	    catch (java.text.ParseException e) {
    				// TODO Auto-generated catch block
    				e.printStackTrace();
    			}
        	    


        	    
        	    Date simdi=dates[0];
        	    Date fecr=dates[1];
        	    long longSimdi=simdi.getTime();
        	    long longDiff=fecr.getTime()-longSimdi;
                Boolean checkNull=true;

                for(int i=0; i<dates.length; i++){

                    if(dates[i]==null){
						if(i==6){
							dates[6]=dates[5];
						}else{
							checkNull=false;
							i=dates.length;
						}

                    }

                }

                if(checkNull){
                    Arrays.sort(dates);
                }
                else{
                    arraySize=-1;

                }

        	    if(arraySize!=-1){
					long fark;
					if (simdi==dates[6]){diff= longDiff+ (24 * 60 * 60 * 1000);}
					else {diff= longDiff;}

					//document.getElementById("6").style.color="blue";


					for (int i=1; i<6; i++){
						fark=dates[i].getTime()-longSimdi;
						if (fark==0) {
							diff=dates[i+1].getTime()-longSimdi;
							k=i-1;

							//document.getElementById(i).style.color="blue";
							//document.getElementById("6").style.color="black";
							break;}
					}

					if(pup.size()!=0){

					}


				}
        	    



        		
        	}
        	
        	
    		
    	 
            
            
            return null;
        }
 
        @Override
        protected void onPostExecute(Void result) {
            // Set description into TextView
			// System.out.println("arraySize"+arraySize);
        	if(arraySize==12 || arraySize==1 || arraySize==-1){
        		
        		times[0].setText(pup.get(0));
        		jamaa[0].setText(pup.get(6));
        		times[1].setText(pup.get(1));
        		times[2].setText(pup.get(2));
        		jamaa[2].setText(pup.get(8));
        		times[3].setText(pup.get(3));
        		jamaa[3].setText(pup.get(9));
        		times[4].setText(pup.get(4));
        		jamaa[4].setText(pup.get(10));
        		times[5].setText(pup.get(5));
        		jamaa[5].setText(pup.get(11));

				rows[5].setBackgroundColor(Color.parseColor("#d5e9ef"));
        		
        		if(k!=99 && arraySize!=-1){
					rows[k].setBackgroundColor(Color.parseColor("#d5e9ef"));
					rows[5].setBackgroundColor(Color.parseColor("#ffffff"));
        		}

				if(arraySize!=-1){
					new CountDownTimer(diff, 1000) {

						public void onTick(long millisUntilFinished) {
							long seconds_left=millisUntilFinished / 1000;
							int days = (int) (seconds_left / 86400);
							seconds_left = seconds_left % 86400;

							int hours = (int) (seconds_left / 3600);
							seconds_left = seconds_left % 3600;

							int minutes = (int) (seconds_left / 60);
							int seconds = (int) (seconds_left % 60);
							String remainingTime=hours + ":"
									+ minutes + ":" + seconds;
							remaining.setText(remainingTime);
						}

						public void onFinish() {

							//remaining.setText("Ended!");
							// Trigger a vibration
							Vibrator vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
							if (vibrator != null && vibrator.hasVibrator()) {
								// Vibrate for 500 milliseconds
                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                                    vibrator.vibrate(VibrationEffect.createOneShot(500, VibrationEffect.DEFAULT_AMPLITUDE));
                                }
								else{
									vibrator.vibrate(500); // Vibrates for 500ms
								}
                            }
							Intent intent = new Intent(MainActivity.this, MainActivity.class);
							finish(); // Finish the current instance of MainActivity
							startActivity(intent); // Start a new instance of MainActivity
							//MainActivity.this.startActivity(intent);
						}
					}.start();
				}else{

					remaining.setText("Check if any update available!");

				}

        		
        	}
        	
        	else{
        		
        		Toast.makeText(getApplicationContext(), "Check Internet Connection!",
        				   Toast.LENGTH_LONG).show();
        		remaining.setText("Check Internet Connection!");
        		
        	}
    		
    	    
            mProgressDialog.dismiss();
        }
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

                String sunriseTime = fetchSunriseForLeeds(new Date());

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

                if (!ar.isEmpty()) {
                    Date d1 = new Date();
                    writeToFile(ar, d1);
                    writeList(ar, d1);
                }


            } catch (IOException e) {
                e.printStackTrace();
            }


        return ar.size();
	}

    public static String getSunriseForLeeds(Date date) {
        try {
            java.util.Calendar cal = java.util.Calendar.getInstance(java.util.TimeZone.getTimeZone("Europe/London"));
            if (date != null) {
                cal.setTime(date);
            }
            int year = cal.get(java.util.Calendar.YEAR);
            int month = cal.get(java.util.Calendar.MONTH) + 1;
            int day = cal.get(java.util.Calendar.DAY_OF_MONTH);

            double lat = 53.8008;
            double lng = -1.5491;

            double a = Math.floor((14.0 - month) / 12.0);
            double y = year + 4800.0 - a;
            double m = month + 12.0 * a - 3.0;
            double julianDay = day + Math.floor((153.0 * m + 2.0) / 5.0) + 365.0 * y 
                    + Math.floor(y / 4.0) - Math.floor(y / 100.0) + Math.floor(y / 400.0) - 32045.5;

            double Jstar = julianDay - 2451545.0 - 0.0009 - (lng / 360.0);

            double M = (357.5291 + 0.98560028 * Jstar) % 360.0;
            if (M < 0) M += 360.0;

            double C = 1.9148 * Math.sin(Math.toRadians(M)) 
                     + 0.0200 * Math.sin(Math.toRadians(2 * M)) 
                     + 0.0003 * Math.sin(Math.toRadians(3 * M));

            double lambda = (M + C + 180.0 + 102.9372) % 360.0;
            if (lambda < 0) lambda += 360.0;

            double Jtransit = 2451545.0 + Jstar + 0.0053 * Math.sin(Math.toRadians(M)) - 0.0069 * Math.sin(Math.toRadians(2 * lambda));

            double sinDec = Math.sin(Math.toRadians(lambda)) * Math.sin(Math.toRadians(23.4397));
            double cosDec = Math.cos(Math.asin(sinDec));

            double cosH = (Math.cos(Math.toRadians(90.833)) - Math.sin(Math.toRadians(lat)) * sinDec) 
                        / (Math.cos(Math.toRadians(lat)) * cosDec);

            if (cosH > 1.0 || cosH < -1.0) {
                return "06:00";
            }

            double H = Math.toDegrees(Math.acos(cosH));
            double Jrise = Jtransit - (H / 360.0);

            double dayFraction = Jrise - Math.floor(Jrise) + 0.5;
            if (dayFraction >= 1.0) dayFraction -= 1.0;
            double minutesUTC = dayFraction * 1440.0;

            java.util.TimeZone tz = java.util.TimeZone.getTimeZone("Europe/London");
            java.util.Calendar calTz = new java.util.GregorianCalendar(tz);
            calTz.set(year, month - 1, day, 12, 0, 0);
            int offsetMillis = tz.getOffset(calTz.getTimeInMillis());
            double offsetMinutes = offsetMillis / (60.0 * 1000.0);

            double localMinutes = minutesUTC + offsetMinutes;
            if (localMinutes < 0) localMinutes += 1440;
            if (localMinutes >= 1440) localMinutes -= 1440;

            int hours = (int) (localMinutes / 60);
            int minutes = (int) Math.round(localMinutes % 60);
            if (minutes == 60) {
                hours = (hours + 1) % 24;
                minutes = 0;
            }

            return String.format(java.util.Locale.US, "%02d:%02d", hours, minutes);
        } catch (Exception e) {
            return "06:00";
        }
    }

    public static String fetchSunriseForLeeds(Date date) {
        try {
            Document apiDoc = Jsoup.connect("https://api.aladhan.com/v1/timingsByCity?city=Leeds&country=United%20Kingdom")
                    .ignoreContentType(true)
                    .timeout(5000)
                    .get();
            String json = apiDoc.body().text();
            int idx = json.indexOf("\"Sunrise\":\"");
            if (idx != -1) {
                int start = idx + 11;
                int end = json.indexOf("\"", start);
                if (end != -1) {
                    String sunrise = json.substring(start, end).trim();
                    if (sunrise.matches("\\d{2}:\\d{2}")) {
                        return sunrise;
                    }
                }
            }
        } catch (Exception ignored) {
        }
        return getSunriseForLeeds(date);
    }

       
	
	private void writeToFile(ArrayList<String> data,Date d) {
	    try {
	    	FileOutputStream fout = openFileOutput("data", Context.MODE_PRIVATE);
	    	FileOutputStream fout1 = openFileOutput("date", Context.MODE_PRIVATE);
	    	ObjectOutputStream oos = new ObjectOutputStream(fout);
	    	ObjectOutputStream oos1 = new ObjectOutputStream(fout1);
	    	oos.writeObject(data);
	    	oos1.writeObject(d);
	    	oos.close();
	    	oos1.close();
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


	private void writePup(ArrayList<String> data) {
		try {
			FileWriter outPup = new FileWriter("/data/data/com.zead.lgm/pup.txt",false);
			PrintWriter out = new PrintWriter(outPup);
			// Printwriter out = new PrintWriter(new FileWriter("/data/data/com.testandroid/test.txt"));
			for(int i=0; i<data.size(); i++){
				out.println(data.get(i));}

			out.close();
		}
		catch (IOException e) {
			Log.e("Exception", "File write failed: " + e.toString());
		}
	}




	public ArrayList<String> readFromFile(ArrayList<String> aL) {

		FileInputStream fin;
		
		try {
			
			fin = openFileInput("data");
			ObjectInputStream ois = new ObjectInputStream(fin);
			aL= (ArrayList<String>) ois.readObject();
			ois.close();
			
		} catch (FileNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		catch (StreamCorruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
			} 
    	catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (ClassNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		return aL;
	}
	
	
	
	public Date readFromFile(Date d2) {

		FileInputStream fin;
		
		try {
			
			FileInputStream fin1 = openFileInput("date");
	    	ObjectInputStream ois1 = new ObjectInputStream(fin1);
	    	d2 = (Date) ois1.readObject();
	    	ois1.close();
			
		} catch (FileNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		catch (StreamCorruptedException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
			} 
    	catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (ClassNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		return d2;
		
	}
	
	
	
	
	
	//static int hoursDifference(Date date1, Date date2) {

	//    final int MILLI_TO_HOUR = 1000 * 60 * 60;
	//    return (int) (date1.getTime() - date2.getTime()) / MILLI_TO_HOUR;
	//}

    public static int getDayOfMonth(Date aDate) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(aDate);
        return cal.get(Calendar.DAY_OF_MONTH);
    }



}
