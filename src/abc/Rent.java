package abc;

public class Rent {
		Car car;
		int days;
		double totalCost;
		String name;
		String age;
		Rent(Car car,int days,String name,String age){
			this.car=car;
			this.days=days;
			this.name=name;
			this.age=age;
			this.totalCost= car.pricePerDay*days;
			car.rent();
		}
		public void returnCar() {
		car.returned();
		}
	}
