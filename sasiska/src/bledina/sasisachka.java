package bledina;
import java.util.Scanner;


public class sasisachka {
	
	public static void main(String[] args) {
		
	}
	
	
	
	public class TEmployee{
		private String name;
		private String s_name;
		private int age;
		
		public void setName(String name){
			this.name = name;
		}
		
		public String getName(){
			return name;
		}
		
		public void setS_Name(String s_name) {
			this.s_name = s_name;
		}
		
		public String getS_name() {
			return s_name;
		}
		
		public void setAge(int age) {
			this.age = age;
		}
		
		public int getAge() {
			return age;
		}
	}
	

	public class TSubject{
		private String sub_name;
		private float[] note = new float[2];
		
		
		public void setSubject(String sub_name) {
			this.sub_name = sub_name;
		}
	
		public String getSubject() {
			return sub_name;
		}
		
		public void setNote(float note, int crt) {
			this.note[crt] = note;
		}
		
		public float[] getNote() {
			return note;
		}
	}

	class TStudent extends TEmployee{
		TSubject[] subject = new TSubject[3];		
	}
	
	class TProfessor extends TEmployee{
		private String subject;
		private String stat;
		
		public void setSubject(String subject) {
			this.subject = subject;
		}
		
		public String getSubject() {
			return subject;
		}
		
		public void setStat(String stat) {
			this.stat = stat;
		}
		
		public String getStat(){
			return stat;
		}
	}
	
	public class TUtilities{
		public void cls() {
		    try {
		        new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
		    } catch (Exception E) {
		        System.out.println(E);
		    }
		}
	}
	
	public class TInput{
		Scanner in = new Scanner(System.in);
		public TStudent create_student() {
			
			TStudent student = new TStudent();
			float note;
			
			System.out.print("\nInput student's name: ");
			student.setName(in.next());
			System.out.print("\nInput student's second name: ");
			student.setS_Name(in.next());
			System.out.print("\nInput student's age: ");
			student.setAge(in.nextInt());
			
			for(int i=0; i<3; i++) {
				System.out.print("\nInput " + i+1 + "subject: ");
				student.subject[i].setSubject(in.next());
				for(int j=0; j<2; j++) {
					System.out.print("\nInput " + j+1 + "note of the subject: ");
					note = in.nextFloat();
					if(note < 0) {student.subject[i].setNote(0, j);}
					if(note>5) {student.subject[i].setNote(5, j);}
					else {student.subject[i].setNote(note, j);}
				}
			}
			
			return student;
		}
		
		public void show_student(TStudent student) {
			
			float[] notes = new float[2];
			
			System.out.print("\nStudent's name: " + student.getName() + " " + student.getS_name() + "\nStudent's age: " + student.getAge());
			System.out.print("\n========SUBJECTS=======\n");
			for(int i=0; i<3; i++) {
				System.out.print("\n" + student.subject[i].getSubject() + "\t\t");
				notes = student.subject[i].getNote();
				for (int j=0; j<2; j++) {
					System.out.print(notes[j] + "\t");
				}
			}
			
		}
		
		public TProfessor create_professor() {
			TProfessor professor = new TProfessor();
						
			System.out.print("\nInput professor's name: ");
			professor.setName(in.next());
			System.out.print("\nInput professor's second name: ");
			professor.setS_Name(in.next());
			System.out.print("\nInput professor's age: ");
			professor.setAge(in.nextInt());
			System.out.print("\nInput subject: ");
			professor.setSubject(in.next());
			System.out.print("\nInput professor's position: ");
			professor.setStat(in.next());
			
			return professor;
		}
		
		public void show_professor(TProfessor professor) {
			System.out.println("Name: " + professor.getName() + " " + professor.getS_name());
			System.out.println("Age: " + professor.getAge());
			System.out.println("Subject: " + professor.getSubject() );
			System.out.println("Position: " + professor.getStat());
			
		}
		public void menu() {
			System.out.println("========MENU========");
			
		}
		
	}
}
