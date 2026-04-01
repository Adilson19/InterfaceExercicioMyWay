package model.services;

import model.entities.Contract;

public class ContractService {
	public Integer months;
	public Contract contract;
	
	private OnlinePaymentService onlinePaymentService;
	
	public ContractService(Integer months, Contract contract) {
		this.months = months;
		this.contract = contract;
	}
	public Integer getMonths() {
		return months;
	}
	public void setMonths(Integer months) {
		this.months = months;
	}
}
