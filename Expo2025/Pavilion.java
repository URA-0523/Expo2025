/**
 * パビリオンの紹介をするクラス。
 * 
 * reviewed by 丹代 匡洋
 * @author Matsuura Tadashi
 */
public abstract class Pavilion extends Object {

    /**
     * パビリオン名を格納する定数。
     */
    protected final String PAVILION_NAME;

    /**
     * パビリオンの種別を格納する定数。
     */
    protected final String PAVILION_TYPE;

    /**
     * 万博会場のどこに位置するかを格納する定数。
     */
    protected final String LOCATION;

    /**
     * おすすめ度(0～5)を格納する定数。
     */
    protected final int RECOMMENDED_LEVEL;

    /**
     * 予約難度の添え字を格納する定数。 0:易 1:難 2:鬼
     */
    protected final int RESERVATION_DIFFICULTY_INDEX;

    /**
     * パビリオンごとに設定した指標の値(0～5)を格納する定数。
     */
    protected final int SPECIAL_LEVEL;

    /**
     * パビリオンごとに設定した指標名を格納する定数。
     */
    protected final String SPECIAL_LEVEL_NAME;

    /**
     * パビリオンで配布していたお土産を格納する定数。
     */
    protected final String SOUVENIR;

    /**
     * 予約難度を表す1文字を格納する配列。
     */
    protected final static String[] RESERVATION_DIFFICULTY_NAME = {"易","難","鬼"};
    
    /**
     * コンストラクタ
     * 各変数の初期化をする。
     * 各初期化メソッドは継承先で記述する。
     */
    protected Pavilion(){

        this.PAVILION_NAME = initPavillionName();
        this.PAVILION_TYPE = initPavilionType();
        this.LOCATION = initLocation();
        this.RECOMMENDED_LEVEL = initRecommendedLevel();
        this.RESERVATION_DIFFICULTY_INDEX = initReservationDifficulty();
        this.SPECIAL_LEVEL = initSpecialLevel();
        this.SPECIAL_LEVEL_NAME = initSpecialLevelName();
        this.SOUVENIR = initSouvenir();

    }

    /**
    * おすすめ度やパビリオンごとに設定した指標の値を星(★)と空星(☆)に変換するメソッド。
    * 5段階評価なので、常に星は合計で5つ表示される。
    * 
    * @param rating 星を付ける評価値（0～5）
    * @return 評価に対応した5つの星（例：★★★☆☆）
     */
    protected String toStar(int rating) {
        final int MAX_RATING = 5; // 星の最大数（5段階評価）
        String stars = "";

        // 評価に応じた「★」を追加
        for (int i = 0; i < rating; i++) {
          stars += "★";
        }

        // 残りは「☆」で埋める
        for (int i = 0; i < MAX_RATING - rating; i++) {
           stars += "☆";
        }

        return stars;
    }
    
    /**
     * パビリオン名を返すメソッド。
     * 
     * @return パビリオン名
     */
    protected abstract String initPavillionName();

    /**
     * パビリオンの種別を返すメソッド。
     * 
     * @return パビリオンの種別
     */
    protected abstract String initPavilionType();

    /**
     * パビリオンがどこに位置しているのかを返すメソッド。
     * 
     * @return パビリオンの位置
     */
    protected abstract String initLocation();

    /**
     * パビリオンのおすすめ度(0～5)を返すメソッド。
     * 
     * @return パビリオンのおすすめ度
     */
    protected abstract int initRecommendedLevel();

    /**
     * パビリオンの予約難度の添え字を返すメソッド。
     * 
     * @return パビリオンの予約難度の添え字
     */
    protected abstract int initReservationDifficulty();

    /**
     * パビリオン固有の値を返すメソッド。
     * 
     * @return パビリオン固有の値
     */
    protected abstract int initSpecialLevel();

    /**
     * パビリオン固有の値の名前を返すメソッド。
     * 
     * @return パビリオン固有の値の名前
     */
    protected abstract String initSpecialLevelName();

    /**
     * パビリオンで配布されているお土産を返すメソッド。
     * 
     * @return パビリオンで配布されたお土産
     */
    protected abstract String initSouvenir();

    /**
     * パビリオンの基本情報とパビリオンの詳しい内容を表示させるメソッド。
     */
    protected abstract void perform();

    /**
     * パビリオンの基本情報を表示させるメソッド。
     */
    protected abstract void dispInfo();


}
