import javax.swing.*;
import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;
import java.util.Stack;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập vào chuỗi biểu thức cần kiểm tra: ");
        String strInput = sc.nextLine();
        if (strInput.isBlank()) {
            System.out.print("Lỗi: Biểu thức không hợp lệ");
            return;
        }
        String[] arrStr = strInput.split("");

        Stack<String> stack = new Stack<>();
        for (int i = 0; i < arrStr.length; i++) {
            if (!Objects.equals(arrStr[i], "{") || !Objects.equals(arrStr[i], "[") || !Objects.equals(arrStr[i], "(") || !Objects.equals(arrStr[i], "}") || !Objects.equals(arrStr[i], "]") || !Objects.equals(arrStr[i], ")")) {
                continue;
            }
            if (Objects.equals(arrStr[i], "{") || Objects.equals(arrStr[i], "[") || Objects.equals(arrStr[i], "(")) {
                stack.push(arrStr[i]);
            }

            if (Objects.equals(arrStr[i], "}") || Objects.equals(arrStr[i], "]") || Objects.equals(arrStr[i], ")")) {
                if (Objects.equals(arrStr[i], "}")) {
                    if (!stack.pop().equals("}")) {
                        System.out.print("false");
                        return;
                    }
                }

                if (Objects.equals(arrStr[i], "]")) {
                    if (!stack.pop().equals("]")) {
                        System.out.print("false");
                        return;
                    }
                }

                if (Objects.equals(arrStr[i], ")")) {
                    if (!stack.pop().equals(")")) {
                        System.out.print("false");
                        return;
                    }
                }
            }
        }

        if (!stack.isEmpty()) {
            System.out.print("false");
        } else {
            System.out.print("true");
        }
    }
}