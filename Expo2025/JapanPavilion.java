/**
 * 日本パビリオンの紹介をするクラス。
 * 
 * reviewed by 丹代 匡洋
 * @author Matsuura Tadashi
 */
public class JapanPavilion extends DomesticPavilion {
    
    /**
     * コンストラクタ。
     * {@link DomesticPavilion}のコンストラクタを呼び出す。 
     */
    public JapanPavilion(){
        super();
    }

     /**
     * {@inheritDoc}
     */
    @Override
    protected String initPavillionName() {
        return "日本館";
    }

     /**
     * 日本{@inheritDoc}
     */
    @Override
    protected String initLocation() {
        return "東ゲート付近";
    }

     /**
     * 日本{@inheritDoc}
     */
    @Override
    protected int initRecommendedLevel() {
        return 4;
    }

     /**
     * 日本{@inheritDoc}
     */
    @Override
    protected int initReservationDifficulty() {
        return 1;
    }

     /**
     * 日本{@inheritDoc}
     */
    @Override
    protected int initSpecialLevel() {
        return 5;
    }

     /**
     * 日本{@inheritDoc}
     */
    @Override
    protected String initSpecialLevelName() {
        return "藻の力強さ度";
    }

     /**
     * 日本{@inheritDoc}
     */
    @Override
    protected String initSouvenir() {
        return "味噌汁";
    }

     /**
     * {@inheritDoc}
     */
    @Override
    protected String initSponsor() {
        return "日本";
    }

     /**
     * 日本{@inheritDoc}
     */
    @Override
    protected void perform() {
        dispInfo();
        circulation();
        System.out.println();
    }

    /**
     * 日本パビリオンの詳しい情報を表示するメソッド。
     */
    protected void circulation(){
        System.out.println("日本館では、「循環」をテーマにした様々な展示がありました。");
    	System.out.println("特に様々な種類の「藻」についての展示や、中学生の教科書の「千年の釘にいどむ」で載っていた和釘のような、\n日本の物を長持ちさせる工夫についての展示が面白かったです。");
    }
}