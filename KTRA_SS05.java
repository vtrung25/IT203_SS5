import java.util.Scanner;

public class KTRA_SS05 {
    static Scanner scanner = new Scanner(System.in);
    static String[] mssvList = new String[100];
    static int count = 0;
    static boolean isValidMSSV(String mssv) {
        return mssv.matches("^B\\d{7}$");
    }
    static void displayList(){
        if(count == 0){
            System.out.println("Danh sach rong");
        }
        for(int i = 0; i<count; i++){
            System.out.printf("%d: %s\n", i+1, mssvList[i]);
        }
    }

    static void add(){
        String mssvNew;
        do{
            System.out.print("Nhập mã sinh viên cần thêm: ");
            mssvNew = scanner.nextLine();
            if(!isValidMSSV(mssvNew)){
                System.out.println("Mã sinh viên không hợp lệ");
            }
        }while (!isValidMSSV(mssvNew));
        mssvList[count++] = mssvNew;
        System.out.println("Thêm thành công");
    }
    static void updated(){
        System.out.print("Nhập index cần sửa: ");
        int index = Integer.parseInt(scanner.nextLine());
        if(index<0 || index>=count){
            System.out.println("Index không hợp lệ");
            return;
        };
        String mssvNew;
        do{
            System.out.print("Nhập mã sinh viên cần sửa: ");
            mssvNew = scanner.nextLine();
            if(!isValidMSSV(mssvNew)){
                System.out.println("Mã sinh viên không hợp lệ");
            }
        }while (!isValidMSSV(mssvNew));
        mssvList[index] = mssvNew;
        System.out.println("Sửa thành công");
    }
    static void delete(){
        System.out.print("Nhập mã sinh viên cần xóa: ");
        String search = scanner.nextLine();
        int index = -1;
        for (int i = 0; i<count; i++){
            if(mssvList[i].equalsIgnoreCase(search)){
                index = i;
                break;
            }
            }
        if(index==-1){
            System.out.println("Không tìm thấy mã sinh viên");
            return;
        };
        for (int i = index; i < count - 1; i++) {
            mssvList[i] = mssvList[i + 1];
        }
        count--;
        System.out.println("Xóa thành công");
    }
    static void search(){
        System.out.print("Nhập chuỗi cần tìm: ");
        String key = scanner.nextLine().toLowerCase();

        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (mssvList[i].toLowerCase().contains(key)) {
                System.out.println(mssvList[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có MSSV phù hợp!");
        }
    }
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== MENU QUẢN LÝ MSSV =====");
            System.out.println("1. Hiển thị");
            System.out.println("2. Thêm mới");
            System.out.println("3. Cập nhật");
            System.out.println("4. Xóa");
            System.out.println("5. Tìm kiếm");
            System.out.println("6. Thoát");
            System.out.print("Chọn: ");

            choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    displayList();
                    break;
                case 2:
                    add();
                    break;
                case 3:
                    updated();
                    break;
                case 4:
                    delete();
                    break;
                case 5:
                    search();
                    break;
                case 6:
                    System.out.println("Kết thúc chương trình");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        } while (choice != 6);
    }
}
