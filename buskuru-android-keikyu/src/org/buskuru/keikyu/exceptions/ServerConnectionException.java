/*
 * BusKuru is a Busnavi program developed by BobTabo.
 * 
 * Copyright (c) 2011 BobTabo. All Rights Reserved.
 */
package org.buskuru.keikyu.exceptions;

/* $Id: ServerConnectionException.java 75 2014-04-20 05:13:42Z nagashiba $ */

/**
 * サーバ接続失敗時にスローされる例外クラスです。
 * 
 * @author <a href="mailto:nagashiba@adv-co.com">Satoshi Nagashiba</a>
 * @version $Revision: 75 $ $Date: 2014-04-20 14:13:42 +0900 (日, 20 4 2014) $
 */
public class ServerConnectionException extends RuntimeException {

	/** 　シリアルバージョンID　 */
	private static final long serialVersionUID = 8080156003121348364L;

	/**
	 * コンストラクタ
	 */
	public ServerConnectionException() {
		super();
	}

	/**
	 * コンストラクタ
	 * 
	 * @param s
	 */
	public ServerConnectionException(String s) {
		super(s);
	}

	/**
	 * コンストラクタ
	 * 
	 * @param s
	 * @param throwable
	 */
	public ServerConnectionException(String s, Throwable throwable) {
		super(s, throwable);
	}

	/**
	 * コンストラクタ
	 * 
	 * @param throwable
	 */
	public ServerConnectionException(Throwable throwable) {
		super(throwable);
	}
}
