/*
 * BusKuru is a Busnavi program developed by BobTabo.
 *
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.keikyu.dto;

/* $Id: TimeTableDto.java 161 2014-05-19 14:26:42Z nagashiba $ */

import java.io.Serializable;
import java.util.Map;

/**
 * バス時刻表情報を格納するDTOクラスです。
 *
 * @author <a href="mailto:bobtabo.buhibuhi@gmail.com">Satoshi Nagashiba</a>
 * @version $Revision: 161 $ $Date: 2014-05-19 23:26:42 +0900 (月, 19 5 2014) $
 */
public class TimeTableDto implements Serializable {
	private static final long serialVersionUID = 906497744700518838L;

	public Map<String, String> nameLinkMap;
}
