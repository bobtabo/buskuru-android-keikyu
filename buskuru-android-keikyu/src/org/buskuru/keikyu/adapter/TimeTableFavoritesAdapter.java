/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.keikyu.adapter;

/* $Id: TimeTableFavoritesAdapter.java 376 2015-01-25 16:51:18Z nagashiba $ */

import java.util.List;
import java.util.Map;

import org.buskuru.keikyu.util.StringUtil;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;

/**
 * 停留所リストのアダプタクラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 376 $ $Date: 2015-01-26 01:51:18 +0900 (月, 26 1 2015) $
 */
public class TimeTableFavoritesAdapter extends SimpleAdapter {

	private List<? extends Map<String, ?>> _data;

	/**
	 * コンストラクタ。
	 * 
	 * @param context
	 * @param data
	 * @param resource
	 * @param from
	 * @param to
	 */
	public TimeTableFavoritesAdapter(Context context, List<? extends Map<String, ?>> data,
			int resource, String[] from, int[] to) {
		super(context, data, resource, from, to);

		_data = data;
	}

	/**
	 * {@inheritDoc}
	 */
	@SuppressWarnings({ "unchecked" })
	@Override
	public View getView(final int position, View convertView, ViewGroup parent) {
		final Map<String, Object> map = (Map<String, Object>) ((ListView) parent)
				.getItemAtPosition(position);

		final TextView result = (TextView) super.getView(position, convertView, parent);

		StringBuilder name = new StringBuilder();
		if (StringUtil.isNotEmpty((String) map.get("from_name"))) {
			name.append((String) map.get("from_name")).append(" －");
		}
		name.append((String) map.get("name"));

		result.setText(name.toString());
		result.setTextSize(15);
		result.setTag(map.get("id"));

		return result;
	}

	/**
	 * リストデータを取得します。
	 * 
	 * @return リストデータ
	 */
	public List<? extends Map<String, ?>> getData() {
		return _data;
	}
}
