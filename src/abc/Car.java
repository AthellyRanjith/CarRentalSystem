package abc;

import java.util.*;
public class Car {
	int carId ;
	String carBrand;
	String carModel;
	boolean isAvailable;
	double pricePerDay;
	String imgPath;
	
	Car(int carId,String carBrand,String carModel,double pricePerDay,boolean isAvailable,String imgPath){
		this.carId=carId;
		this.carBrand=carBrand;
		this.carModel=carModel;
		this.pricePerDay=pricePerDay;
		this.isAvailable=isAvailable;
		this.imgPath=imgPath;
		
	}

	public void rent() {
		isAvailable=false;
	}
	public void returned() {
		isAvailable=true;
	}	
}
