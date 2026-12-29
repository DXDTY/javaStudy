package main;

public class Main {
	public static void main(String[] args) {
		System.out.println("Main类");
		Person p = new Person("Person类");
		System.out.println(p.p);
	}

	// void prMain(){}
	protected void prMain() {
		System.out.println("prMain");
	}

}

class MainBase {
	public static void main(String[] args) {
		// System.out.println("Main类");
		// Person p = new Person("Person类");
		// System.out.println(p.p);
	}

	protected void prMain() {
		System.out.println("prMain");
	}
}

class Person {
	String p = null;

	public Person(String p) {
		this.p = p;
	}
}

// public class Main {
// public static void main(String[] args) {
// // 给一个有普通收入、工资收入和享受国务院特殊津贴的小伙伴算税:
// // Income[] incomes = new Income[] {
// // new Income(3000),
// // new Salary(7500),
// // new StateCouncilSpecialAllowance(15000)
// // };
// // System.out.println(totalTax(incomes));
// System.out.println("Mains");

// }

// public static double totalTax(Income... incomes) {
// double total = 0;
// for (Income income : incomes) {
// total = total + income.getTax();
// }
// return total;
// }

// public static void print() {
// System.out.println("print");
// }
// }

// class Income {
// protected double income;

// public Income(double income) {
// this.income = income;
// }

// public double getTax() {
// return income * 0.1; // 税率10%
// }
// }

// class Salary extends Income {
// public Salary(double income) {
// super(income);
// }

// @Override
// public double getTax() {
// if (income <= 5000) {
// return 0;
// }
// return (income - 5000) * 0.2;
// }
// }

// class StateCouncilSpecialAllowance extends Income {
// public StateCouncilSpecialAllowance(double income) {
// super(income);
// }

// @Override
// public double getTax() {
// return 0;
// }
// }
