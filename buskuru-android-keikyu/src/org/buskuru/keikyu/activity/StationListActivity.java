/*
 * BusKuru is a Busnavi program developed by BobTabo.
 *
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.keikyu.activity;

import java.util.Map;

import org.buskuru.keikyu.BusNaviApplication;
import org.buskuru.keikyu.R;
import org.buskuru.keikyu.adapter.StationListAdapter;
import org.buskuru.keikyu.db.entity.StationHistory;
import org.buskuru.keikyu.db.logic.StationHistoryLogic;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.ListView;

/**
 * 停留所選択を処理するアクティビティクラスです。
 *
 * @author <a href="mailto:bobtabo.buhibuhi@gmail.com">Satoshi Nagashiba</a>
 */
public class StationListActivity extends BaseActivity implements OnItemClickListener {
	private ListView listView;
	private StationHistoryLogic stationHistoryLogic;

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.station_list);

		stationHistoryLogic = new StationHistoryLogic(this);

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

		StationHistory parameter = new StationHistory();
		parameter.setBusId(((BusNaviApplication) getApplication()).getBusId());
		parameter.setStationId(Integer.valueOf(stationMap.get("link")));
		parameter.setName(stationMap.get("name"));
		parameter.setFromto(getBusNaviApplication().getStationFromToDto().fromto);
		stationHistoryLogic.insertOrUpdate(parameter);

		((ParentActivityGroup) getParent()).showActivity(RouteActivity.class,
				Intent.FLAG_ACTIVITY_CLEAR_TOP);
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public boolean onKeyDown(int keyCode, KeyEvent event) {
		if (keyCode == KeyEvent.KEYCODE_BACK) {
			((ParentActivityGroup) getParent()).showActivity(RouteActivity.class,
					Intent.FLAG_ACTIVITY_CLEAR_TOP);
		}
		return true;
	}
}
