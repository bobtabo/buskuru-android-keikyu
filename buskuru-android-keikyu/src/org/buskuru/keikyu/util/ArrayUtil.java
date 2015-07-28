/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.keikyu.util;

/* $Id: ArrayUtil.java 165 2014-05-20 04:27:14Z nagashiba $ */

import java.util.ArrayList;
import java.util.List;

/**
 * 配列のユーティリティクラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 165 $ $Date: 2014-05-20 13:27:14 +0900 (火, 20 5 2014) $
 */
public class ArrayUtil {

	/**
	 * 配列をリストに変換します。
	 * 
	 * @param array
	 *            配列
	 * @return リスト
	 */
	public static <E> List<E> toList(E... array) {
		List<E> result = new ArrayList<E>();
		for (E e : array) {
			result.add(e);
		}
		return result;
	}

	/**
	 * 配列および配列の全要素が Null であるか確認します。
	 * 
	 * @param array
	 *            配列
	 * @return 配列および配列の全要素が Null の場合 true を返します
	 */
	public static <E> boolean isEmpty(E... array) {
		if (array == null || array.length == 0) {
			return true;
		}

		boolean result = true;
		for (E e : array) {
			if (!"".equals(e == null ? "" : e.toString())) {
				result = false;
				break;
			}
		}

		return result;
	}

	/**
	 * 配列および配列の全要素が Null でないか確認します。
	 * 
	 * @param array
	 *            配列
	 * @return 配列および配列の全要素が Null でない場合 true を返します
	 */
	public static <E> boolean isNotEmpty(E... array) {
		return !isEmpty(array);
	}

	/**
	 * 配列をカンマ区切り文字列に変換します。
	 * 
	 * @param array
	 *            配列
	 * @return カンマ区切り文字列
	 */
	public static <E> String toComma(E... array) {
		StringBuilder result = new StringBuilder();
		for (E e : array) {
			if (StringUtil.isNotEmpty(result.toString())) {
				result.append(",");
			}
			result.append(e);
		}
		return result.toString();
	}
}
