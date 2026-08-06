package entities;

public class Bill {
	private char gender;
	private int beer;
	private int barbecue;
	private int softDrink;
	
	public Bill(char gender, int beer, int barbecue, int softDrink) {
		this.gender = gender;
		this.beer = beer*5;
		this.barbecue = barbecue*7;
		this.softDrink = softDrink*3;
	}

	public char getGender() {
		return gender;
	}

	public void setGender(char gender) {
		this.gender = gender;
	}

	public int getBeer() {
		return beer;
	}

	public void setBeer(int beer) {
		this.beer = beer;
	}

	public int getBarbecue() {
		return barbecue;
	}

	public void setBarbecue(int barbecue) {
		this.barbecue = barbecue;
	}

	public int getSoftDrink() {
		return softDrink;
	}

	public void setSoftDrink(int softDrink) {
		this.softDrink = softDrink;
	}
	public double ticket(char gender) {
		return (gender == 'M'|| gender=='m')?10.00:8.00;
	}
	
	// couvert artístico
	public double cover() {
		return (feeding()>30)? 0:4.00;
	}
	
	// consumo (feeding)
	public double feeding() {
		return beer + barbecue + softDrink;
	}
	
	public double total() {
		return cover() + feeding() + ticket(gender);
	}
	
	

}
