/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.keikyu.parse;

/**
 * 時刻表乗車バス停HTMLを解析するクラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 365 $ $Date: 2015-01-26 01:38:30 +0900 (月, 26 1 2015) $
 */
public class TimeTableFromParser extends BaseHtmlParser {

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String parseString(String html) {
		int start = html.indexOf("<div id=\"main\" class=\"block_a\">");
		int end = html.indexOf("</a>", start);
		if (start > -1 && end > -1) {
			html = html.substring(start, end + "</a>".length());
			html = html.replaceAll("<div id=\"main\" class=\"block_a\">", "").trim();
			html = html.replaceAll("<h3>", "").trim();
			html = html.replaceAll("</a>", "").trim();
			html = html.replaceAll("\n", "").trim();
		}

		start = html.indexOf("<");
		end = html.indexOf(">", start);
		if (start > -1 && end > -1) {
			html = html.substring(end);
			html = html.replaceAll(">", "").trim();
			html = html.trim();
		}

		return html;
	}
}
