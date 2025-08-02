import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 * 私が7/13日に行った万博のパビリオンを紹介するCUIアプリケーション。
 * 
 * Mainメソッドを実行すると、ユーザーの入力に応じて国内、海外、全パビリオンンの情報を表示する。
 * 各パビリオンごとの基本情報(パビリオン名、おすすめ度など)、詳細情報を表示する。
 * 
 * reviewed by 丹代 匡洋
 * @author Matsuura Tadashi
 */
public class Main extends Object {

    /**
     * アプリケーションのエントリーポイント。
     * 各パビリオンの説明を表示する。
     * 
     * @param args コマンドライン引数 このアプリケーションでは使わない。
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 国内パビリオンのリスト
        List<Pavilion> domesticPavilions = Arrays.asList(
            new JapanPavilion(),
            new NullNullPavilion(),
            new MonsterHunterBridge()
        );

        // 海外パビリオンのリスト
        List<Pavilion> internationalPavilions = Arrays.asList(
            new NordicPavilion(),
            new ItaryPavilion()
        );

        while (true) {
            System.out.println("=== 万博パビリオン紹介アプリ ===");
            System.out.println("1. 国内パビリオンを表示");
            System.out.println("2. 海外パビリオンを表示");
            System.out.println("3. 全パビリオンを表示");
            System.out.println("0. 終了");
            System.out.print("選択肢を入力してください: ");

            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    displayPavilions(domesticPavilions);
                    break;
                case 2:
                    displayPavilions(internationalPavilions);
                    break;
                case 3:
                    displayPavilions(domesticPavilions);
                    displayPavilions(internationalPavilions);
                    break;
                case 0:
                    System.out.println("アプリケーションを終了します。");
                    scanner.close();
                    return;
                default:
                    System.out.println("無効な選択です。もう一度お試しください。");
            }
        }
    }

    
    /**
     * リスト内の各パビリオンの情報を表示するメソッド。
     * 
     * @param pavilions パビリオンが格納されているリスト。
     */
    private static void displayPavilions(List<Pavilion> pavilions) {
        for (Pavilion pavilion : pavilions) {
            pavilion.perform();
        }
    }
    
}
