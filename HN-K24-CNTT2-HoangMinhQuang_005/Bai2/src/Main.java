import com.sun.security.jgss.GSSUtil;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Integer> map = new LinkedHashMap<>();
        System.out.print("Nhập vào 1 chuỗi cách nhau bởi dấu ',': ");
        String strInput = sc.nextLine();
        if(strInput.isBlank()){
            System.out.println("Lỗi: Chuỗi không hợp lệ");
            return;
        }
        String[] arr = strInput.split(",");
        for(int i = 0; i < arr.length; i++){
            String str = arr[i].toLowerCase().trim();
            if(!map.containsKey(str)){
                map.put(str, 1);
            }
            else{
                int count = map.get(str);
                map.put(str, count + 1);
            }
        }

        for(Map.Entry<String, Integer> entry: map.entrySet()){
            System.out.printf("%s: %d ", entry.getKey(), entry.getValue());
        }

        System.out.print("\nNhâp vào tên danh mục cần tìm: ");
        String search = sc.nextLine();
        String temp = search.toLowerCase();
        if(!map.containsKey(temp)){
            System.out.println("Không tìm thấy danh mục");
        }else {
            System.out.printf("%s: %d", search, map.get(temp));
        }
    }
}
