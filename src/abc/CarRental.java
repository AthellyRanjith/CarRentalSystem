package abc;


class CarRental{
	Car[] cars;
	Rent[] rents;
	int carCount;
	int rentCount;
	
	CarRental(int size){
cars = new Car[size];
		rents = new Rent[size];
		carCount=0;
		rentCount=0;
	}
	public void addCar(Car car) {
        cars[carCount++] = car;
    }
	public Car[] getAvailableCars() {
        int count = 0;
        for (int i = 0; i < carCount; i++) {
            if (cars[i].isAvailable) count++;
        }
        Car[] availableCars = new Car[count];
        int j = 0;
        for (int i = 0; i < carCount; i++) {
            if (cars[i].isAvailable) {
                availableCars[j++] = cars[i];
            }
        }
        return availableCars;
    }

    public Rent rentCar(Car car, int days,String name,String age) {
        Rent r = new Rent(car, days,name,age);
        rents[rentCount++] = r;
        return r;
    }

}