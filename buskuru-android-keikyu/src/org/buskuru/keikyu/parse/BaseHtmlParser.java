/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.keikyu.parse;

/* $Id: BaseHtmlParser.java 161 2014-05-19 14:26:42Z nagashiba $ */

import java.util.List;
import java.util.Map;

/**
 * HTMLを解析する基底クラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 161 $ $Date: 2014-05-19 23:26:42 +0900 (月, 19 5 2014) $
 */
public abstract class BaseHtmlParser implements HtmlParser<String, String> {

	/**
	 * {@inheritDoc}
	 */
	@Override
	public Map<String, String> parse(String html) {
		return null;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public List<Map<String, String>> parseList(String html) {
		return null;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String parseString(String html) {
		return null;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String[] parseStrings(String html) {
		return null;
	}
}
