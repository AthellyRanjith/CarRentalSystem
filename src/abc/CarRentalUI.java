package abc;

	import javax.swing.*;
	import java.awt.*;
	import java.awt.event.*;

	public class CarRentalUI extends JFrame {
		CarRental system;
		DefaultListModel<String> listModel;
		JList<String> carList;
		JLabel carImageLabel;
	    public CarRentalUI() {
	    	system = new CarRental(10);
	    	system.addCar(new Car(1, "Swift", "Maruti", 1200.00, true, "images/swift.jpeg"));
	    	system.addCar(new Car(2, "i20", "Hyundai", 1500.00, true, "images/i20.jpeg"));
	    	system.addCar(new Car(3, "City", "Honda", 2000.00, true, "images/city.jpeg"));
	    	system.addCar(new Car(4, "Creta", "Hyundai", 2500.00, true, "images/creta.jpeg"));
	    	system.addCar(new Car(5, "Baleno", "Maruti", 1400.00, true, "images/baleno.jpeg"));
	    	system.addCar(new Car(6, "Innova", "Toyota", 3000.00, true, "images/innova.jpeg"));
	    	system.addCar(new Car(7, "Fortuner", "Toyota", 4500.00, true, "images/fortuner.jpeg"));
	    	system.addCar(new Car(8, "XUV500", "Mahindra", 3200.00, true, "images/xuv500.jpeg"));
	    	system.addCar(new Car(9, "Thar", "Mahindra", 2800.00, true, "images/thar.jpeg"));
	    	system.addCar(new Car(10, "Scorpio", "Mahindra", 2700.00, true, "images/scorpio.png"));

	        setTitle("Car Rental System");
	        setSize(700, 400);
	        setDefaultCloseOperation(EXIT_ON_CLOSE);
	        setLayout(new BorderLayout());

	        JLabel heading = new JLabel("Available Cars", JLabel.CENTER);
	        heading.setFont(new Font("Arial", Font.BOLD, 18));
	        add(heading, BorderLayout.NORTH);

	        listModel = new DefaultListModel<>();
	        carList = new JList<>(listModel);
	        refreshCarList();
	        add(new JScrollPane(carList), BorderLayout.CENTER);
	        
	        carImageLabel = new JLabel("Select a car to view image", JLabel.CENTER);
	        carImageLabel.setPreferredSize(new Dimension(400,400));
	        add(carImageLabel, BorderLayout.EAST);

	        JPanel buttonPanel = new JPanel();
	        JButton rentBtn = new JButton("Rent Car");
	        JButton returnBtn = new JButton("Return Car");
	        buttonPanel.add(rentBtn);
	        buttonPanel.add(returnBtn);
	        add(buttonPanel, BorderLayout.SOUTH);
	        
	        carList.addListSelectionListener(e -> {
	            if (!e.getValueIsAdjusting()) {
	                int index = carList.getSelectedIndex();
	                if (index >= 0) {
	                    Car selectedCar = system.getAvailableCars()[index];
	                    ImageIcon icon = new ImageIcon(selectedCar.imgPath);
	                    Image img = icon.getImage().getScaledInstance(400,300, Image.SCALE_SMOOTH);
	                    carImageLabel.setIcon(new ImageIcon(img));
	                }
	            }
	        });

	        rentBtn.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                int index = carList.getSelectedIndex();
	                if (index == -1) {
	                    JOptionPane.showMessageDialog(null, "Select a car first!");
	                    return;
	                }
	                
	                Car[] availableCars = system.getAvailableCars();
	                Car selectedCar = availableCars[index];
	                
	                String name = JOptionPane.showInputDialog("Enter your name");
	                if(name == null || name.trim().isEmpty()) return;
	                
	                String age = JOptionPane.showInputDialog("Enter age:");
	                if (age == null) return; 
	                int ages = Integer.parseInt(age);
	                if(ages < 18) {
	                	JOptionPane.showMessageDialog(null,"you must be atleast 18 years old to rent car");
	                	return;
	                }
	                
	                String daysStr = JOptionPane.showInputDialog("Enter number of days:");
	                if (daysStr == null) return; 
	                int days = Integer.parseInt(daysStr);

	                Rent r = system.rentCar(selectedCar, days,name,age);
	                JOptionPane.showMessageDialog(null, "Car rented!\n" +
	                		"Customer name:" + name+"\n"+
	                        "Car: " + selectedCar.carBrand + " " + selectedCar.carModel + "\n" +
	                        "Days: " + days + "\n" +
	                        "Total Cost: ₹" + r.totalCost);
	                refreshCarList();
	            }
	        });

	        returnBtn.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                String carIdStr = JOptionPane.showInputDialog("Enter Car ID to return:");
	                if (carIdStr == null) return; 
	                int carId = Integer.parseInt(carIdStr);

	                for (int i = 0; i < system.rentCount; i++) {
	                    Rent r = system.rents[i];
	                    if (r.car.carId == carId && !r.car.isAvailable) {
	                        r.returnCar();
	                        JOptionPane.showMessageDialog(null, "Car returned!");
	                        refreshCarList();
	                        return;
	                    }
	                }
	                JOptionPane.showMessageDialog(null, "Car not found in rentals!");
	            }
	        });
	    }

	    private void refreshCarList() {
	        listModel.clear();
	        Car[] availableCars = system.getAvailableCars();
	        for (int i = 0; i < availableCars.length; i++) {
	            Car c = availableCars[i];
	            listModel.addElement(c.carId + " - " + c.carBrand + " " + c.carModel + " (₹" + c.pricePerDay + "/day)"+" "+(c.isAvailable ?"Available":"Rented"));
	        }
	    }

	    public static void main(String[] args) {
	        new CarRentalUI().setVisible(true);
	    }
	}

