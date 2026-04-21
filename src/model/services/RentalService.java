package model.services;

import java.time.Duration;

import model.entities.CarRental;
import model.entities.Invoice;

public class RentalService {
	
	private double pricePerHours;
	private double pricePerDay;
	
	private TaxService taxService;
	
	public RentalService(double pricePerHours, double pricePerDay, TaxService taxService) {
		this.pricePerHours = pricePerHours;
		this.pricePerDay = pricePerDay;
		this.taxService = taxService;
	}

	public double getPricePerHours() {
		return pricePerHours;
	}

	public void setPricePerHours(double pricePerHours) {
		this.pricePerHours = pricePerHours;
	}

	public double getPricePerDay() {
		return pricePerDay;
	}

	public void setPricePerDay(double pricePerDay) {
		this.pricePerDay = pricePerDay;
	}
	
	public TaxService getTaxService() {
		return taxService;
	}

	public void setTaxService(TaxService taxService) {
		this.taxService = taxService;
	}

	public void processInvoice(CarRental carRental) {
		
		double min = Duration.between(carRental.getStart(), carRental.getFinish()).toMinutes();
		double horas = Math.ceil(min / 60.0);
		double dias = Math.ceil(min / (60.0 * 24));
		
		double basicPayment;
		if (horas <= 12) {
			basicPayment = getPricePerHours() * horas;
		}
		else {
			basicPayment = getPricePerDay() * dias;
		}
		
		carRental.setInvoice(new Invoice(basicPayment, taxService.tax(basicPayment))); 	
	}
}
