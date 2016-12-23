/*
 * BusKuru is a Busnavi program developed by BobTabo.
 *
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.keikyu.activity;

/* $Id: TimeTableBusActivity.java 161 2014-05-19 14:26:42Z nagashiba $ */

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.buskuru.keikyu.R;
import org.buskuru.keikyu.adapter.TimeTableBusListAdapter;
import org.buskuru.keikyu.parse.TimeTableBusListParser;
import org.buskuru.keikyu.util.CollectionUtil;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebSettings.ZoomDensity;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.ListView;
import android.widget.TextView;

/**
 * 時刻表バス選択画面を処理するアクティビティクラスです。
 *
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 161 $ $Date: 2014-05-19 23:26:42 +0900 (月, 19 5 2014) $
 */
public class TimeTableBusActivity extends BaseActivity implements Runnable, OnItemClickListener {

	private ProgressDialog progressDialog;
	private TextView station;
	private ListView listView;

	private Handler handler = new Handler();

	private String selectStation;

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.time_table_bus);

		findViewById(R.id.TextView01).setVisibility(View.INVISIBLE);
		findViewById(R.id.station).setVisibility(View.INVISIBLE);
		findViewById(R.id.TextView02).setVisibility(View.INVISIBLE);
		findViewById(R.id.LinearLayout).setVisibility(View.INVISIBLE);

		progressDialog = new ProgressDialog(TimeTableBusActivity.this);
		progressDialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
		progressDialog.setMessage("読み込み中...");
		progressDialog.setCancelable(false);
		progressDialog.show();

		new Thread(this).start();
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void run() {
		try {
			TimeUnit.SECONDS.sleep(1);
		} catch (InterruptedException e) {
		}

		handler.post(new Runnable() {
			@Override
			public void run() {
				selectStation = null;

				station = (TextView) findViewById(R.id.station);
				station.setText(getBusNaviApplication().getTimeTableDto().nameLinkMap.get("name"));

				listView = (ListView) TimeTableBusActivity.this.findViewById(R.id.ListView01);
				listView.setOnItemClickListener(TimeTableBusActivity.this);

				String url = getString(R.string.keikyu_time_url)
						+ getBusNaviApplication().getTimeTableDto().nameLinkMap.get("link");
				getWebView().loadUrl(url);
			}
		});
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void onItemClick(AdapterView<?> paramAdapterView, View paramView, int paramInt,
			long paramLong) {
		selectStation = (String) ((TextView) paramView).getText();
		String link = (String) paramView.getTag();
		Map<String, Object> params = new LinkedHashMap<String, Object>();
		params.put("station", selectStation);
		params.put("param", link);
		((ParentActivityGroup) getParent()).showActivity(TimeTableActivity.class,
				Intent.FLAG_ACTIVITY_CLEAR_TOP, null, params);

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
	public synchronized void viewSource(final String src) {
		handler.post(new Runnable() {
			@Override
			public void run() {
				TimeTableBusListParser parser = new TimeTableBusListParser();
				List<Map<String, String>> result = parser.parseList(src);
				if (CollectionUtil.isNotEmpty(result)) {
					TimeTableBusListAdapter adapter = new TimeTableBusListAdapter(
							getApplicationContext(), result, android.R.layout.simple_list_item_1,
							new String[] { "link", "name" }, new int[] { android.R.id.text1 });

					listView.setAdapter(adapter);
					progressDialog.dismiss();

					findViewById(R.id.TextView01).setVisibility(View.VISIBLE);
					findViewById(R.id.station).setVisibility(View.VISIBLE);
					findViewById(R.id.TextView02).setVisibility(View.VISIBLE);
					findViewById(R.id.LinearLayout).setVisibility(View.VISIBLE);
				}
			}
		});
	}
}