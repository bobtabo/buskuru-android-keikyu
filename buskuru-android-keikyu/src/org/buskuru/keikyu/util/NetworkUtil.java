/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.keikyu.util;

/* $Id: NetworkUtil.java 75 2014-04-20 05:13:42Z nagashiba $ */

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/**
 * ネットワーク関連の共通処理を行います。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 75 $ $Date: 2014-04-20 14:13:42 +0900 (日, 20 4 2014) $
 */
public final class NetworkUtil {

	/**
	 * ネットワークに接続されているか確認します。
	 * 
	 * @param context
	 *            コンテキスト
	 * @return 接続されている場合 true を返します
	 */
	public static boolean isConnected(Context context) {
		ConnectivityManager cm = (ConnectivityManager) context
				.getSystemService(Context.CONNECTIVITY_SERVICE);
		NetworkInfo networkInfo = cm.getActiveNetworkInfo();
		if (networkInfo != null) {
			return cm.getActiveNetworkInfo().isConnected();
		}
		return false;
	}
}
