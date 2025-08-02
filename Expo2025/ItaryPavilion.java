/**
 * イタリアパビリオンの紹介をするクラス。
 * 
 * reviewed by 丹代 匡洋
 * @author Matsuura Tadashi
 */
public class ItaryPavilion extends InternationalPavilion {

    /**
     * コンストラクタ。
     * {@link InternationalPavilion}のコンストラクタを呼び出す。
     */
    public ItaryPavilion(){
        super();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected String initPavillionName() {
        return "イタリア館";
    }

    /**
     * イタリア{@inheritDoc}
     */
    @Override
    protected String initLocation() {
        return "西ゲート付近";
    }

    /**
     * イタリア{@inheritDoc}
     */
    @Override
    protected int initRecommendedLevel() {
        return 5;
    }

    /**
     * イタリア{@inheritDoc}
     */
    @Override
    protected int initReservationDifficulty() {
        return 2;
    }

    /**
     * イタリア{@inheritDoc}
     */
    @Override
    protected int initSpecialLevel() {
        return 5;
    }

    /**
     * イタリア{@inheritDoc}
     */
    @Override
    protected String initSpecialLevelName() {
        return "展示の貴重度";
    }

    /**
     * イタリア{@inheritDoc}
     */
    @Override
    protected String initSouvenir() {
        return "ダヴィンチの手記を見たという経験";
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected String initCountry() {
        return "イタリア";
    }

    /**
     * イタリア{@inheritDoc}
     */
    @Override
    protected void perform() {
        dispInfo();
        daVinci();
        System.out.println();
    }

    /**
     * イタリアパビリオンの詳しい情報を表示するメソッド。
     */
    protected void daVinci(){
        
        System.out.println("イタリア館では、L’Arte Rigenera la Vita（芸術が生命を再生する）をテーマに数多くの貴重な美術品が展示されていました。");
    	System.out.println("特にレオナルドダヴィンチの手記や絵画「キリストの埋葬」、紀元2世紀の彫刻「ファルネーゼ・アトラス」は生で見れて本当に感動しました。");

    }
    
}
