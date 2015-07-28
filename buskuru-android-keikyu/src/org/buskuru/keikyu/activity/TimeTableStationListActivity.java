/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.keikyu.activity;

/* $Id: TimeTableStationListActivity.java 164 2014-05-19 17:46:35Z nagashiba $ */

import java.util.Map;

import org.buskuru.keikyu.BusNaviApplication;
import org.buskuru.keikyu.R;
import org.buskuru.keikyu.adapter.StationListAdapter;
import org.buskuru.keikyu.db.entity.TimeTableStationHistory;
import org.buskuru.keikyu.db.logic.TimeTableStationHistoryLogic;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.ListView;

/**
 * 時刻表／停留所選択を処理するアクティビティクラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 164 $ $Date: 2014-05-20 02:46:35 +0900 (火, 20 5 2014) $
 */
public class TimeTableStationListActivity extends BaseActivity implements OnItemClickListener {
	private ListView listView;
	private TimeTableStationHistoryLogic timeTableStationHistoryLogic;

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.station_list);

		timeTableStationHistoryLogic = new TimeTableStationHistoryLogic(this);

		listView = (ListView) this.findViewById(R.id.ListView01);
		listView.setOnItemClickListener(this);

		StationListAdapter adapter = new StationListAdapter(this, getBusNaviApplication()
				.getStationFromToDto().getStation().stationMapList,
				android.R.layout.simple_list_item_1, new String[] { "link", "name" },
				new int[] { android.R.id.text1 });

		listView.setAdapter(adapter);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	protected void onResume() {
		super.onResume();
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void onItemClick(AdapterView<?> paramAdapterView, View paramView, int paramInt,
			long paramLong) {
		Map<String, String> stationMap = (Map<String, String>) getBusNaviApplication()
				.getStationFromToDto().getStation().stationMapList.get(paramInt);
		getBusNaviApplication().getStationFromToDto().getStation().resultMap = stationMap;

		TimeTableStationHistory parameter = new TimeTableStationHistory();
		parameter.setBusId(((BusNaviApplication) getApplication()).getBusId());
		parameter.setStationId(toStationId(stationMap.get("link")));
		parameter.setName(stationMap.get("name"));
		parameter.setUrl(stationMap.get("link"));
		timeTableStationHistoryLogic.insertOrUpdate(parameter);

		((ParentActivityGroup) getParent()).showActivity(TimeTableMainActivity.class,
				Intent.FLAG_ACTIVITY_CLEAR_TOP);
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

	private Integer toStationId(String url) {
		String result = url.replaceFirst("/dia/timetable/web/", "").replaceFirst("/", "");
		return Integer.valueOf(result);
	}
}
