package model.services;

public class PaypalService {
	public Double amount;
	public Integer months;
	
	public PaypalService(Double amount, Integer months) {
		this.amount = amount;
		this.months = months;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public Integer getMonths() {
		return months;
	}

	public void setMonths(Integer months) {
		this.months = months;
	}
	
	
}
