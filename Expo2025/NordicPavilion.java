/**
 * 北欧パビリオンの紹介をするクラス。
 * 
 * reviewed by 丹代 匡洋
 * @author Matsuura Tadashi
 */
public class NordicPavilion extends InternationalPavilion {

    /**
     * コンストラクタ。
     * {@link InternationalPavilion}のコンストラクタを呼び出す。
     */
    public NordicPavilion(){
        super();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected String initPavillionName() {
        return "ノルディック・サークル(北欧館)";
    }

    /**
     * 北欧{@inheritDoc}
     */
    @Override
    protected String initLocation() {
        return "大屋根リング南東付近";
    }

    /**
     * 北欧{@inheritDoc}
     */
    @Override
    protected int initRecommendedLevel() {
        return 3;
    }

    /**
     * 北欧{@inheritDoc}
     */
    @Override
    protected int initReservationDifficulty() {
        return 0;
    }

    /**
     * 北欧{@inheritDoc}
     */
    @Override
    protected int initSpecialLevel() {
        return 5;
    }

    /**
     * 北欧{@inheritDoc}
     */
    @Override
    protected String initSpecialLevelName() {
        return "入口のいい匂い度";
    }

    /**
     * 北欧{@inheritDoc}
     */
    @Override
    protected String initSouvenir() {
        return "北欧の水";
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected String initCountry() {
        return "アイスランド、スウェーデン、デンマーク、ノルウェー、フィンランド";
    }

    /**
     * 北欧{@inheritDoc}
     */
    @Override
    protected void perform() {
        dispInfo();
        sdgs();
        System.out.println();
    }

    /**
     * 北欧パビリオンの詳しい情報を表示するメソッド。
     */
    protected void sdgs(){
        System.out.println("北欧間では、主に北欧の国で取り組まれているSDGSに関する展示などがありました。");
    	System.out.println("待ち時間ほぼなしで入れました。北欧は税金高いだけあってとても充実した福祉制度があるなぁと感じました。");

    }
    
}
