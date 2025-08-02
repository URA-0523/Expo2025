/**
 * 国内パビリオンの紹介をするクラス。
 * 
 * reviewed by 丹代 匡洋
 * @author Matsuura Tadashi
 */
public abstract class DomesticPavilion extends Pavilion {

    /**
     * パビリオンの主催者(企業)を格納する定数。
     */
    protected final String SPONSOR;

    /**
     * コンストラクタ。
     * {@link Pavilion}のコンストラクタを呼び出した後、
     * 主催者(企業)の初期化を行う。
     */
    protected DomesticPavilion(){

        super();
        this.SPONSOR = initSponsor();
        
    }

    /**
     * パビリオンの基本情報を表示させるメソッド。
     * 5段階評価はtoStarメソッドを使って星の数で表現する。
     */
    @Override
    protected void dispInfo() {

        System.out.println("○ " + this.PAVILION_NAME + " ○  種別 : " + this.PAVILION_TYPE);
        System.out.println("主催 : " + this.SPONSOR);
        System.out.println("場所 : " + this.LOCATION);
        System.out.println("おすすめ度 : " + toStar(RECOMMENDED_LEVEL));
        System.out.println(SPECIAL_LEVEL_NAME + " : " + toStar(SPECIAL_LEVEL));
        System.out.println("予約難度 : " + Pavilion.RESERVATION_DIFFICULTY_NAME[RESERVATION_DIFFICULTY_INDEX]);
        System.out.println("お土産 : " + this.SOUVENIR);

    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected String initPavilionType(){
        return "国内パビリオン";
    }


    /**
     * 主催者(企業)を返すメソッド。
     * 
     * @return パビリオンの主催者(企業)
     */
    protected abstract String initSponsor();

    
}
