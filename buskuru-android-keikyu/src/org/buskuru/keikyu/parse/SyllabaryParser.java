/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.keikyu.parse;

/* $Id: SyllabaryParser.java 165 2014-05-20 04:27:14Z nagashiba $ */

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.List;

import org.buskuru.keikyu.util.ArrayUtil;
import org.buskuru.keikyu.util.CollectionUtil;
import org.htmlcleaner.CleanerProperties;
import org.htmlcleaner.HtmlCleaner;
import org.htmlcleaner.TagNode;

/**
 * 50音HTMLを解析するクラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 165 $ $Date: 2014-05-20 13:27:14 +0900 (火, 20 5 2014) $
 */
public class SyllabaryParser extends BaseHtmlParser {

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String parseString(String html) {
		String result = null;
		try {
			int start = html.indexOf("<table cellspacing=\"5\" class=\"kanaSelect\">");
			int end = html.indexOf("</table>", start);
			if (start > -1 && end > -1) {
				html = html.substring(start, end + "</table>".length());
				html = html.replaceAll("    ", "");
				html = html.replaceAll("  ", " ");
				html = html.replaceAll("　", "");
				html = html.replaceAll("<tbody>", "");
				html = html.replaceAll("<tbody>", "");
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
	protected String htmlCleaner(String html) throws MalformedURLException, IOException {
		List<String> result = new ArrayList<String>();

		CleanerProperties props = new CleanerProperties();
		HtmlCleaner htmlCleaner = new HtmlCleaner(props);

		TagNode tagNode = htmlCleaner.clean(html);
		List<TagNode> trList = tagNode.getElementListByName("tr", true);
		for (TagNode tr : trList) {
			List<TagNode> tdList = tr.getElementListByName("td", true);
			if (CollectionUtil.isNotEmpty(tdList)) {
				for (TagNode td : tdList) {
					List<TagNode> aList = td.getElementListByName("a", false);
					if (CollectionUtil.isEmpty(aList)) {
						result.add(td.getText().toString().replaceAll(" ", ""));
					}
				}
			}
		}

		return ArrayUtil.toComma(result.toArray());
	}
}
