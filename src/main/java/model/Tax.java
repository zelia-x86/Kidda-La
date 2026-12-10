/**
 * クラス名：	Tax
 * 概要　　：	消費税情報
 * 作成者名：
 * 作成日　：
 * 修正者名：
 * 修正日　：
 */

package model;

public class Tax {
	private int taxId;
	private double rate;
	private String endDate;
	
	public Tax(int taxId, double rate, String endDate) {
		this.taxId = taxId;
		this.rate = rate;
		this.endDate = endDate;
	}
	//getters
	public int getTaxId() {
		return this.taxId;
	}
	public double getRate() {
		return this.rate;
	}
	public String getEndDate() {
		return this.endDate;
	}
	//seters
	public void setTaxId (int taxId) {
		this.taxId = taxId;
	}
	public void setRate(double rate) {
		this.rate=rate;
	}
	public void gsetEndDate(String endDate) {
		this.endDate=endDate;
	}

}
