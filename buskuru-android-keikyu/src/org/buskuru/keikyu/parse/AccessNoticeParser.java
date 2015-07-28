/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.keikyu.parse;

/* $Id: AccessNoticeParser.java 183 2014-05-25 10:41:33Z nagashiba $ */

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.buskuru.keikyu.util.MapUtil;
import org.htmlcleaner.CleanerProperties;
import org.htmlcleaner.HtmlCleaner;
import org.htmlcleaner.TagNode;

/**
 * 接近情報HTMLを解析するクラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 183 $ $Date: 2014-05-25 19:41:33 +0900 (日, 25 5 2014) $
 */
public class AccessNoticeParser extends BaseHtmlParser {

	/**
	 * {@inheritDoc}
	 */
	@Override
	public Map<String, String> parse(String html) {
		Map<String, String> result = new LinkedHashMap<String, String>();

		int start = html.indexOf("<dl class=\"busStop\">");
		int end = html.indexOf("</dl>", start);
		if (start > -1 && end > -1) {
			html = html.substring(start, end + "</dl>".length());

			html = html.replaceAll("    ", "");
			html = html.replaceAll("  ", " ");
			html = html.replaceAll("　", "");
			html = html.replaceAll("<b>", "");
			html = html.replaceAll("</b>", "");
			html = html.replaceAll("<tbody>", "");
			html = html.replaceAll("</tbody>", "");
			html = html
					.replaceAll(
							"<td class=\"flow\"><img src=\"images/ico_flow.gif\" width=\"18\" height=\"18\" alt=\"\"></td>",
							"");
			html = html
					.replaceAll(
							"<img src=\"images/ico_normal_bus.gif\" width=\"32\" height=\"18\" alt=\"「一般」アイコン\">",
							"");
			html = html
					.replaceAll(
							"<img src=\"images/ico_nostep_bus.gif\" width=\"32\" height=\"18\" alt=\"「ノンステップ」アイコン\">",
							"");
			html = html.replaceAll("<!--", "");
			html = html.replaceAll("-->", "");
			html = html.replaceAll("<dt class=\"busPrev\">3つ前停留所</dt>",
					"<dt class=\"busPrev3\">3つ前停留所</dt>");
			html = html.replaceAll("<dt class=\"busPrev\">2つ前停留所</dt>",
					"<dt class=\"busPrev2\">2つ前停留所</dt>");
			html = html.replaceAll("<dt class=\"busPrev\">1つ前停留所</dt>",
					"<dt class=\"busPrev1\">1つ前停留所</dt>");
			html = html.replaceAll("\t", "");

			String keys[] = { "busNow", "busPrev1", "busPrev2", "busPrev3" };
			for (String key : keys) {
				Map<String, String> notice = htmlCleaner(html, key);
				if (MapUtil.isNotEmpty(notice)) {
					result.putAll(notice);
					break;
				}
			}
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
	@SuppressWarnings("unchecked")
	private Map<String, String> htmlCleaner(String html, String className) {
		Map<String, String> result = new LinkedHashMap<String, String>();

		String _html = html;
		int start = _html.indexOf("<dt class=\"" + className + "\">");
		int end = _html.indexOf("</dd>", start);
		if (start > -1 && end > -1) {
			_html = _html.substring(start, end + "</dd>".length());
		}

		CleanerProperties props = new CleanerProperties();
		HtmlCleaner htmlCleaner = new HtmlCleaner(props);

		TagNode tagNode = htmlCleaner.clean(_html);

		List<TagNode> trList = tagNode.getElementListByName("tr", true);
		for (TagNode tr : trList) {
			if (MapUtil.isNotEmpty(result)) {
				break;
			}
			List<TagNode> tdList = tr.getElementListByName("td", true);
			for (int i = 0; i < tdList.size(); i++) {
				TagNode td = tdList.get(i);
				if (!"bus".equals(td.getAttributeByName("class"))) {
					continue;
				}

				if (MapUtil.isNotEmpty(result)) {
					result.clear();
				}

				String bus = td.getText().toString();
				if (bus.indexOf("乗車停留所") == -1) {
					continue;
				}

				int index = bus.indexOf(":");
				String nextTime = bus.substring(index - 2, index + 3);

				result.put("notice", nextTime);
			}
		}

		return result;
	}
}
