/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.keikyu.parse;

/* $Id: StationParser.java 179 2014-05-25 05:44:08Z nagashiba $ */

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.buskuru.keikyu.util.HttpUtil;
import org.htmlcleaner.CleanerProperties;
import org.htmlcleaner.HtmlCleaner;
import org.htmlcleaner.TagNode;

/**
 * バス停HTMLを解析するクラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 179 $ $Date: 2014-05-25 14:44:08 +0900 (日, 25 5 2014) $
 */
public class StationParser extends BaseHtmlParser {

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

		if (html.indexOf("停留所選択") == -1) {
			result = parseTarget(html);
		} else {
			result = parseSelect(html);
		}

		return result;
	}

	/**
	 * バス停指定HTMLを解析します。
	 * 
	 * @param html
	 *            HTML
	 * @return バス停マップ
	 */
	private Map<String, String> parseTarget(String html) {
		Map<String, String> result = null;
		try {
			int start = html.indexOf("<div class=\"para\">");
			int end = html.indexOf("</div>", start);
			if (start > -1 && end > -1) {
				html = html.substring(start, end + "</div>".length());

				start = html.indexOf("<dt>乗車停留所：");

				end = html.indexOf("</dd>", start);

				if (start > -1 && end > -1) {
					html = html.substring(start, end + "</dd>".length());
					html = html.replaceAll(
							"<form action=\"/BusLocWeb/getSelStop.do\" method=\"get\">", "");
					html = html.replaceAll(
							"<form action=\"/BusLocWeb/getSelStop.do \" method=\"get\">", "");
					html = html.replaceAll("</form>", "");
					html = html.replaceAll("<p class=\"title\">乗車停留所を入力（あいまい検索）</p>", "");
					html = html.replaceAll("<p class=\"title\">降車停留所を入力（あいまい検索）</p>", "");
					html = html.replaceAll("<dd>", "");
					html = html.replaceAll("</dd>", "");
					html = html.replaceAll("\t", "");
					result = htmlCleanerTarget(html);
				}
			}
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

		return result;
	}

	/**
	 * バス停指定HTMLを解析し、バス停マップを作成します。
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
	protected Map<String, String> htmlCleanerTarget(String html) throws MalformedURLException,
			IOException {
		Map<String, String> result = new LinkedHashMap<String, String>();
		CleanerProperties props = new CleanerProperties();
		HtmlCleaner htmlCleaner = new HtmlCleaner(props);

		TagNode tagNode = htmlCleaner.clean(html);

		List<TagNode> dtList = tagNode.getElementListByName("dt", true);
		String dtText = dtList.get(0).getText().toString();
		dtText = dtText.split("：")[1];

		List<TagNode> inputList = tagNode.getElementListByName("input", true);
		for (TagNode input : inputList) {
			if (!"usn".equals(input.getAttributeByName("name"))) {
				continue;
			}
			result.put(input.getAttributeByName("value"), dtText);
			break;
		}

		return result;
	}

	/**
	 * バス停選択HTMLを解析します。
	 * 
	 * @param html
	 *            HTML
	 * @return バス停マップ
	 */
	private Map<String, String> parseSelect(String html) {
		Map<String, String> result = null;
		try {
			int start = html.indexOf("<ul class=\"selectArea\">");
			int end = html.indexOf("</ul>", start);
			if (start > -1 && end > -1) {
				html = html.substring(start, end + "</ul>".length());
				html = html.replaceAll("    ", "");
				html = html.replaceAll("  ", " ");
				html = html.replaceAll("　", "");
				html = html.replaceAll("<li>", "");
				html = html.replaceAll("</li>", "");
				html = html.replaceAll("\t", "");
				result = htmlCleanerSelect(html);
			}
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

		return result;
	}

	/**
	 * バス停選択HTMLを解析し、バス停マップを作成します。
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
	protected Map<String, String> htmlCleanerSelect(String html) throws MalformedURLException,
			IOException {
		Map<String, String> result = new LinkedHashMap<String, String>();
		CleanerProperties props = new CleanerProperties();
		HtmlCleaner htmlCleaner = new HtmlCleaner(props);

		TagNode tagNode = htmlCleaner.clean(html);

		List<TagNode> aList = tagNode.getElementListByName("a", true);
		for (TagNode a : aList) {
			String href = HttpUtil.getQuery(a.getAttributeByName("href"), "stf", "dsn", "div",
					"usn");
			result.put(href.replaceFirst("stn=", ""), a.getText().toString());
		}

		return result;
	}
}
