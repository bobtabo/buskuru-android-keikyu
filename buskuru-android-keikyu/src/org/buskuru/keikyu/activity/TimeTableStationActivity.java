/*
 * BusKuru is a Busnavi program developed by BobTabo.
 *
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.keikyu.activity;

/* $Id: TimeTableStationActivity.java 164 2014-05-19 17:46:35Z nagashiba $ */

import java.text.MessageFormat;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.buskuru.keikyu.R;
import org.buskuru.keikyu.exceptions.StationNotFoundException;
import org.buskuru.keikyu.parse.TimeTableStationParser;
import org.buskuru.keikyu.util.MapUtil;
import org.buskuru.keikyu.util.StringUtil;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebSettings.ZoomDensity;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.ArrayAdapter;
import android.widget.GridView;

/**
 * 時刻表／50音停留所検索画面を処理するアクティビティクラスです。
 *
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 164 $ $Date: 2014-05-20 02:46:35 +0900 (火, 20 5 2014) $
 */
public class TimeTableStationActivity extends BaseActivity implements OnItemClickListener {
	private Handler handler = new Handler();
	private ProgressDialog progressDialog;
	private GridView gridView;

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.station);

		gridView = (GridView) this.findViewById(R.id.gridview);
		gridView.setOnItemClickListener(this);

		ArrayAdapter<String> adapter = new ArrayAdapter<String>(this,
				android.R.layout.simple_list_item_1);
		for (String str : getResources().getStringArray(R.array.list_syllabary)) {
			adapter.add(str);
		}
		gridView.setAdapter(adapter);

		getBusNaviApplication().getStationFromToDto().setFromto(
				getIntent().getStringExtra("fromto"));
		getBusNaviApplication().getStationFromToDto().getFrom().stationMapList = new LinkedList<Map<String, String>>();
		getBusNaviApplication().getStationFromToDto().getTo().stationMapList = new LinkedList<Map<String, String>>();
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void onItemClick(AdapterView<?> paramAdapterView, View paramView, int paramInt,
			long paramLong) {
		if (StringUtil.isEmpty((String) gridView.getItemAtPosition(paramInt))) {
			return;
		}

		progressDialog = new ProgressDialog(TimeTableStationActivity.this);
		progressDialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
		progressDialog.setMessage("読み込み中...");
		progressDialog.setCancelable(false);
		progressDialog.show();

		final int index = paramInt;

		handler.post(new Runnable() {
			public void run() {
				try {
					TimeUnit.SECONDS.sleep(1);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}

				getBusNaviApplication().getStationFromToDto().getStation().stationMapList.clear();
				String item = (String) gridView.getItemAtPosition(index);

				WebView webView = getWebView();
				String url = getString(R.string.keikyu_time_station);
				url = MessageFormat.format(url, item);
				webView.loadUrl(url);
			}
		});
	}

	/**
	 * WebView設定を行います。
	 */
	@SuppressWarnings("deprecation")
	@SuppressLint("SetJavaScriptEnabled")
	private WebView getWebView() {
		WebView webView = new WebView(this);
		webView.setVisibility(View.GONE);
		webView.addJavascriptInterface(this, "activity");
		webView.setWebViewClient(new WebViewClient() {
			public void onPageFinished(WebView view, String url) {
				view.loadUrl("javascript:window.activity.viewSource(document.documentElement.outerHTML);");
			}
		});

		webView.setWebChromeClient(new WebChromeClient() {
			public void onProgressChanged(WebView view, int progress) {
				setProgress(progress * 1000);
			}
		});

		WebSettings ws = webView.getSettings();
		ws.setBuiltInZoomControls(true);
		ws.setSupportZoom(true);
		ws.setJavaScriptEnabled(true);
		ws.setDefaultFontSize(18);
		ws.setDefaultZoom(ZoomDensity.FAR);

		webView.setInitialScale(25);

		return webView;
	}

	/**
	 * HTMLソースを解析し、Webページを表示します。
	 *
	 * @param src
	 *            HTMLソース
	 */
	@JavascriptInterface
	public void viewSource(final String src) {
		handler.post(new Runnable() {
			@Override
			public void run() {
				TimeTableStationParser parser = new TimeTableStationParser();
				Map<String, String> result = parser.parse(src);

				if (MapUtil.isEmpty(result)) {
					throw new StationNotFoundException("バス停リストが見つかりません。");
				}

				if (MapUtil.isNotEmpty(result)) {
					Object[] keys = result.keySet().toArray();

					for (int i = 0; i < keys.length; i++) {
						Map<String, String> stationMap = new LinkedHashMap<String, String>();
						stationMap.put("link", keys[i].toString());
						stationMap.put("name", result.get(keys[i]));
						getBusNaviApplication().getStationFromToDto().getStation().stationMapList
								.add(stationMap);
					}
				}

				((ParentActivityGroup) getParent()).showActivity(
						TimeTableStationListActivity.class, Intent.FLAG_ACTIVITY_CLEAR_TOP);

				if (progressDialog != null) {
					progressDialog.dismiss();
					progressDialog = null;
				}
			}
		});
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean onKeyDown(int keyCode, KeyEvent event) {
		if (keyCode == KeyEvent.KEYCODE_BACK) {
			((ParentActivityGroup) getParent()).showActivity(TimeTableMainActivity.class,
					Intent.FLAG_ACTIVITY_CLEAR_TOP);
		}
		return true;
	}
}