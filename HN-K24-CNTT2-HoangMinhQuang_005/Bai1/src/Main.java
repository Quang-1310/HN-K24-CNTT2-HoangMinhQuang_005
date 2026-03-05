import javax.security.sasl.SaslClient;
import java.util.*;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Float> list = new ArrayList<>();
        Set<Float> set = new HashSet<>();
        List<Float> temp = new ArrayList<>();

        // Nhập số lượng
        System.out.print("Nhập vào số lượng phí vận chuyển của đơn: ");
        int number = Integer.parseInt(sc.nextLine());
        if(number <= 0){
            System.out.print("Lỗi: Số lượng đơn hàng không hợp lệ.");
            return;
        }

        // Nhập từng phí vận chuyển
        for(int i = 0; i < number; i++){
            System.out.printf("Mời bạn nhập phí vận chuyển thứ %d: ", i + 1);
            float fee = Float.parseFloat(sc.nextLine());
            list.add(fee);
            set.add(fee);
        }

        float max = list.get(0);
        float min = list.get(0);
        float sum = 0;
        int express = 0;

        for(Float numberList: list){
            if(numberList > max){
                max = numberList;
            }

            if(numberList < min){
                min = numberList;
            }

            sum += numberList;
            if(numberList >= 50){
                express++;
            }
        }

        for(Float numberSet: set){
            temp.add(numberSet);
        }

        for(int i = 0; i < temp.size(); i++){
            for(int j = 0; j < temp.size() - 1 - i; j++){
                if(temp.get(j) < temp.get(j + 1)){
                    float tam= temp.get(j);
                    temp.set(j, temp.get(j + 1));
                    temp.set(j + 1, tam);
                }
            }

        }

        System.out.printf("Min: %.1f, Max: %.1f\n", min, max);
        System.out.printf("Sum: %.1f\n", sum);
        System.out.printf("Average: %.1f\n", sum/number);
        System.out.print("Unique (Desc): ");

        for(Float numberSet: temp){
            System.out.printf("%.1f ", numberSet);
        }
        System.out.printf("\nExpress: %d", express);

    }
}