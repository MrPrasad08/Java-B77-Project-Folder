package listCollections;

import java.util.Stack;

public class BracketsValid {
	public static void main(String[] args) {
		System.out.println("Valid Paranthesis....\n");
		String str = "([{}])";

		Stack<Character> list = new Stack<>();
		boolean isValid = true;

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);

			if (ch == '(' || ch == '{' || ch == '[') {
				list.push(ch);
			} else if (ch == ')' || ch == '}' || ch == ']') {
				char ch1 = list.peek();

				if ((ch1 == '(' && ch == ')') || (ch1 == '{' && ch == '}') || (ch1 == '[' && ch == ']')) {
					list.pop();

				}
			} else {
				isValid = false;
				break;
			}
		}

		if (!isValid) {
			System.out.println("Enter valid list of parantehsis");
		}
		if (isValid) {
			System.out.println("The List is : " + list);
			System.out.println(list.empty());
		}
	}
}
