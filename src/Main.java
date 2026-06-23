//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhập tử số a: ");
        int a = sc.nextInt();
        System.out.print("Nhập mẫu số b: ");
        int b = sc.nextInt();
        System.out.print("nhập tử số c: ");
        int c = sc.nextInt();
        System.out.print("Nhập mẫu số d: ");
        int d = sc.nextInt();

        int tuso = a * d + b * c;
        int mauso = b * d;


        System.out.println("Kết quả: " + a + "/" + b + " + " + c + "/" + d + " = " + tuso + "/" + mauso );



}