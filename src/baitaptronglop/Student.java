package baitaptronglop;
import java.util.Scanner; 

public class Student {
	private int ID;
	private String name;
	private int age;
	
	//setter 
	public void setID(int MaSV) {
		this.ID = MaSV;
	}
	public void setName(String TenSV) {
		this.name = TenSV;
	}
	public void setAge(int TuoiSV) {
		this.age = TuoiSV;
	}
	//getter 
	public int getID() {
		return ID;
	}
	public String getName() {
		return name;
	}
	public int getAge() {
		return age;
	}
	
	public Student() {
		
	}
	public Student(int ID, String name, int age) {
		this.ID = ID;
		this.name = name;
		this.age = age;
	}
	
	public static Student inputStudent() {
		Scanner scan = new Scanner(System.in);
		Student s1 = new Student();
		
		System.out.print("Nhap id Sinh Vien: ");
		s1.setID(scan.nextInt());
		scan.nextLine();
		
		System.out.print("Nhap ten Sinh Vien: ");
		s1.setName(scan.nextLine());
		
		System.out.print("Nhap tuoi Sinh Vien: ");
		s1.setAge(scan.nextInt());
		
		return s1;
	}
	
	public static void printStudent(Student s) {
		System.out.print("ID Sinh Vien là: "+s.getID());
		System.out.print("Ten Sinh Vien là: "+s.getName());
		System.out.print("ID Sinh Vien là: "+s.getAge());
		
	}
	
}
