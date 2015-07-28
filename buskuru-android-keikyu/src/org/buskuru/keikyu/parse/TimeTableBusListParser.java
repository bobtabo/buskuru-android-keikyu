/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.keikyu.parse;

/* $Id: TimeTableBusListParser.java 184 2014-05-25 11:23:35Z nagashiba $ */

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.buskuru.keikyu.util.CollectionUtil;
import org.buskuru.keikyu.util.StringUtil;
import org.htmlcleaner.CleanerProperties;
import org.htmlcleaner.HtmlCleaner;
import org.htmlcleaner.TagNode;

/**
 * 時刻表／バスリストHTMLを解析するクラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 184 $ $Date: 2014-05-25 20:23:35 +0900 (日, 25 5 2014) $
 */
public class TimeTableBusListParser extends BaseHtmlParser {

	/**
	 * {@inheritDoc}
	 */
	@Override
	public List<Map<String, String>> parseList(String html) {
		List<Map<String, String>> result = new ArrayList<Map<String, String>>();
		try {
			int start = html.indexOf("<table class=\"stoplist\">");
			int end = html.indexOf("</table>", start);
			if (start > -1 && end > -1) {
				html = html.substring(start, end + "</table>".length());
				html = html.replaceAll("    ", "");
				html = html.replaceAll("  ", " ");
				html = html.replaceAll("　", "");
				html = html.replaceAll("<tbody>", "");
				html = html.replaceAll("<tbody>", "");
				html = html.replaceAll("<th>", "<td>");
				html = html.replaceAll("</th>", "</td>");
				html = html.replaceAll("\t", "");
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
	 * @return バス停マップのリスト
	 * @throws MalformedURLException
	 *             不正な形式の URL が見つかったことを示すためにスローされる例外です
	 * @throws IOException
	 *             I/O例外
	 */
	@SuppressWarnings({ "unchecked" })
	protected List<Map<String, String>> htmlCleaner(String html) throws MalformedURLException,
			IOException {
		List<Map<String, String>> result = new ArrayList<Map<String, String>>();

		CleanerProperties props = new CleanerProperties();
		HtmlCleaner htmlCleaner = new HtmlCleaner(props);

		TagNode tagNode = htmlCleaner.clean(html);

		List<TagNode> trList = tagNode.getElementListByName("tr", true);
		for (TagNode tr : trList) {
			List<TagNode> tdList = tr.getElementListByName("td", true);
			if (CollectionUtil.isNotEmpty(tdList)) {
				String link = null;

				String name = null;

				for (TagNode td : tdList) {
					List<TagNode> aList = td.getElementListByName("a", false);
					if (CollectionUtil.isEmpty(aList)) {
						name = td.getText().toString();
						continue;
					}
					if (StringUtil.isEmpty(link)) {
						if ("HTML".equals(aList.get(0).getText().toString())) {
							link = aList.get(0).getAttributeByName("href");
						}
					}
				}
				Map<String, String> map = new LinkedHashMap<String, String>();
				map.put("name", name.toString());
				map.put("link", link);
				result.add(map);
			}
		}

		return result;
	}
}
