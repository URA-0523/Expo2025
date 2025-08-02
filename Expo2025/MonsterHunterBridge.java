/**
 * モンスターハンターブリッジの紹介をするクラス。
 * 
 * reviewed by 丹代 匡洋
 * @author Matsuura Tadashi
 */
public class MonsterHunterBridge extends DomesticPavilion {
    
    /**
     * コンストラクタ。
     * {@link DomesticPavilion}のコンストラクタを呼び出す。 
     */
    public MonsterHunterBridge(){
        super();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected String initPavillionName() {
        return "モンスターハンターブリッジ(大阪ヘルスケアパビリオン)";
    }

    /**
     * モンスターハンターブリッジがどこに位置しているのかを返すメソッド。
     */
    @Override
    protected String initLocation() {
        return "東ゲート付近";
    }

    /**
     * モンスターハンターブリッジのおすすめ度(0～5)を返すメソッド。
     */
    @Override
    protected int initRecommendedLevel() {
        return 5;
    }

    /**
     * モンスターハンターブリッジの予約難度の添え字を返すメソッド。
     */
    @Override
    protected int initReservationDifficulty() {
        return 2;
    }

    /**
     * モンスターハンターブリッジ固有の値を返すメソッド。
     */
    @Override
    protected int initSpecialLevel() {
        return 5;
    }

    /**
     * モンスターハンターブリッジ固有の値の名前を返すメソッド。
     */
    @Override
    protected String initSpecialLevelName() {
        return "モンスターのリアル度";
    }

    /**
     * モンスターハンターブリッジで配布されているお土産を返すメソッド。
     */
    @Override
    protected String initSouvenir() {
        return "なし";
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected String initSponsor() {
        return "CAPCOM";
    }

    /**
     * モンスターハンターブリッジの基本情報とパビリオンの詳しい内容を表示させるメソッド。
     */
    @Override
    protected void perform() {
        dispInfo();
        hunting();
        System.out.println();
    }

    /**
     * モンスターハンターブリッジの詳しい情報を表示するメソッド。
     */
    protected void hunting(){
        
        System.out.println("モンスターハンターブリッジでは、360度の音響と映像、ARを使ってモンスターハンターの世界に飛び込むことができる体験型施設です。");
    	System.out.println("自分の手に応じてモンスターやアイルーがアクションしてくれるので、まるでモンハンの世界の住人になったみたいでとても楽しかったです。");

    }

}
