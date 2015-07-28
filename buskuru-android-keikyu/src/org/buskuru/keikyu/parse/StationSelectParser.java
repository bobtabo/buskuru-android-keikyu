/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.keikyu.parse;

/* $Id: StationSelectParser.java 161 2014-05-19 14:26:42Z nagashiba $ */

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.htmlcleaner.CleanerProperties;
import org.htmlcleaner.HtmlCleaner;
import org.htmlcleaner.TagNode;

/**
 * 停留所選択HTMLを解析するクラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 161 $ $Date: 2014-05-19 23:26:42 +0900 (月, 19 5 2014) $
 */
public class StationSelectParser extends BaseHtmlParser {

	private String _station;

	/**
	 * コンストラクタ。
	 * 
	 * @param item
	 *            かな検索文字列
	 */
	public StationSelectParser(String station) {
		_station = station;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public List<Map<String, String>> parseList(String html) {
		List<Map<String, String>> result = new ArrayList<Map<String, String>>();
		result.add(parse(html));
		return result;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public Map<String, String> parse(String html) {
		Map<String, String> result = null;
		try {
			int start = html
					.indexOf("<select name=\"DSMK\" id=\"DSMK\" data-native-menu=\"false\">");
			int end = html.indexOf("</select>", start);
			if (start > -1 && end > -1) {
				html = html.substring(start, end + "</select>".length());
				html = html.replaceAll("    ", "");
				html = html.replaceAll("  ", " ");
				html = html.replaceAll("　", "");
				html = html.replaceAll("<b>", "");
				html = html.replaceAll("</b>", "");
				html = html.replaceAll("<!-- 発停留所コードをリストにセットする（先頭がデフォルト選択） -->", "");
				result = htmlCleaner(html);
			}
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

		return result;
	}

	/**
	 * HTMLを解析し、バス停マップを作成します。
	 * 
	 * @param html
	 *            HTML
	 * @return バス停マップ
	 * @throws MalformedURLException
	 *             不正な形式の URL が見つかったことを示すためにスローされる例外です
	 * @throws IOException
	 *             I/O例外
	 */
	@SuppressWarnings("unchecked")
	protected Map<String, String> htmlCleaner(String html) throws MalformedURLException,
			IOException {
		Map<String, String> result = new LinkedHashMap<String, String>();
		CleanerProperties props = new CleanerProperties();
		HtmlCleaner htmlCleaner = new HtmlCleaner(props);

		TagNode tagNode = htmlCleaner.clean(html);

		List<TagNode> optionList = tagNode.getElementListByName("option", true);
		for (TagNode option : optionList) {
			String value = option.getAttributeByName("value");
			String text = option.getText().toString().replaceAll("&nbsp;", "");

			if (_station.equals(text)) {
				result.put("link", value);
				result.put("name", text);
			}
		}

		return result;
	}
}
