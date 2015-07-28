/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.keikyu.activity;

/* $Id: NavigationActivity.java 497 2015-03-28 18:45:33Z nagashiba $ */

import java.util.concurrent.TimeUnit;

import org.buskuru.keikyu.BusNaviApplication;
import org.buskuru.keikyu.R;
import org.buskuru.keikyu.annotation.UseMenu;
import org.buskuru.keikyu.db.entity.Favorites;
import org.buskuru.keikyu.db.logic.FavoritesLogic;
import org.buskuru.keikyu.dto.NavigationDto;
import org.buskuru.keikyu.parse.NavigationParser;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebSettings.TextSize;
import android.webkit.WebSettings.ZoomDensity;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/**
 * バス接近情報を処理するアクティビティクラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 497 $ $Date: 2015-03-29 03:45:33 +0900 (日, 29 3 2015) $
 */
@SuppressWarnings("deprecation")
@UseMenu
public class NavigationActivity extends BaseActivity implements Runnable {
	private ProgressDialog progressDialog;
	private WebView webView;

	private NavigationDto navigationDto;
	private FavoritesLogic favoritesLogic;

	private Handler handler = new Handler();

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.navigation);

		favoritesLogic = new FavoritesLogic(this);

		progressDialog = new ProgressDialog(NavigationActivity.this);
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

		Intent intent = getIntent();
		navigationDto = (NavigationDto) intent.getSerializableExtra("navigationDto");

		webView = (WebView) findViewById(R.id.webview);
		webView.post(new Runnable() {
			@Override
			public void run() {
				webView.setVerticalScrollbarOverlay(true);
				webViewSetting();
				webView.loadUrl(navigationDto.getUrl());
			}
		});

	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean onOptionsItemSelected(MenuItem item) {
		Favorites entity = new Favorites();
		entity.setBusId(((BusNaviApplication) getApplication()).getBusId());
		entity.setName(navigationDto.getFrom() + "－" + navigationDto.getTo());
		entity.setFromId(navigationDto.getFromId());
		entity.setFromName(navigationDto.getFrom());
		entity.setToId(navigationDto.getToId());
		entity.setToName(navigationDto.getTo());
		entity.setUrl(navigationDto.getUrl());
		favoritesLogic.insertOrUpdate(entity);
		return true;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean onPrepareOptionsMenu(Menu menu) {
		for (int i = 0; i < menu.size(); i++) {
			MenuItem menuItem = menu.getItem(i);
			menuItem.setVisible((menuItem.getItemId() == R.id.favorites));
		}
		return true;
	}

	/**
	 * WebView設定を行います。
	 */
	@SuppressLint("SetJavaScriptEnabled")
	private void webViewSetting() {
		webView.setWebViewClient(new WebViewClient() {
			public void onPageFinished(WebView view, String url) {
				if (progressDialog != null) {
					progressDialog.dismiss();
					progressDialog = null;
				}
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
		ws.setDefaultZoom(ZoomDensity.FAR);
		ws.setPluginsEnabled(true);
		ws.setUseWideViewPort(true);
		ws.setLoadWithOverviewMode(true);
		ws.setTextSize(TextSize.LARGER);

		webView.setInitialScale(1);
	}

	/**
	 * WebView設定を行います。
	 */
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
				NavigationParser parser = new NavigationParser();
				String[] result = parser.parseStrings(src);
				webView.loadDataWithBaseURL(null, result[0], "text/html", "UTF-8", null);
			}
		});
	}
}
