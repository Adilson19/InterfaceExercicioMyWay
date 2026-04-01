package model.entities;

public class Contract {
	public Integer number;
	public Double date;
	public Double totalValue;
	
	public Contract(Integer number, Double date, Double totalValue) {
		this.number = number;
		this.date = date;
		this.totalValue = totalValue;
	}

	public Integer getNumber() {
		return number;
	}

	public void setNumber(Integer number) {
		this.number = number;
	}

	public Double getDate() {
		return date;
	}

	public void setDate(Double date) {
		this.date = date;
	}

	public Double getTotalValue() {
		return totalValue;
	}	
}