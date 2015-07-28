/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.keikyu.dto;

/* $Id: StationFromToDto.java 161 2014-05-19 14:26:42Z nagashiba $ */

import java.io.Serializable;

import org.buskuru.keikyu.util.StringUtil;

/**
 * 
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 161 $ $Date: 2014-05-19 23:26:42 +0900 (月, 19 5 2014) $
 */
public class StationFromToDto implements Serializable {
	private static final long serialVersionUID = -722357529983109803L;

	public String fromto;

	private StationDto from;
	private StationDto to;

	/**
	 * @return fromto
	 */
	public String getFromto() {
		return fromto;
	}

	/**
	 * @param fromto
	 *            セットする fromto
	 */
	public void setFromto(String fromto) {
		this.fromto = fromto;
	}

	/**
	 * @return from
	 */
	public StationDto getFrom() {
		if (from == null) {
			from = new StationDto();
		}
		return from;
	}

	/**
	 * @param from
	 *            セットする from
	 */
	public void setFrom(StationDto from) {
		this.from = from;
	}

	/**
	 * @return to
	 */
	public StationDto getTo() {
		if (to == null) {
			to = new StationDto();
		}
		return to;
	}

	/**
	 * @param to
	 *            セットする to
	 */
	public void setTo(StationDto to) {
		this.to = to;
	}

	public StationDto getStation() {
		StationDto result = null;
		if (StringUtil.isEmpty(fromto)) {
			result = getFrom();
		} else {
			if ("from".equals(fromto)) {
				result = getFrom();
			} else {
				result = getTo();
			}
		}
		return result;
	}
}
