/**
 * Null²パビリオンの紹介をするクラス。
 * 
 * reviewed by 丹代 匡洋
 * @author Matsuura Tadashi
 */
public class NullNullPavilion extends DomesticPavilion {
    
    /**
     * コンストラクタ。
     * {@link DomesticPavilion}のコンストラクタを呼び出す。 
     */
    public NullNullPavilion(){
        super();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected String initPavillionName() {
        return "Null²(シグネチャーパビリオン)";
    }

    /**
     * Null²{@inheritDoc}
     */
    @Override
    protected String initLocation() {
        return "南側";
    }

    /**
     * Null²{@inheritDoc}
     */
    @Override
    protected int initRecommendedLevel() {
        return 5;
    }

    /**
     * Null²{@inheritDoc}
     */
    @Override
    protected int initReservationDifficulty() {
        return 2;
    }

    /**
     * Null²{@inheritDoc}
     */
    @Override
    protected int initSpecialLevel() {
        return 5;
    }

    /**
     * Null²{@inheritDoc}
     */
    @Override
    protected String initSpecialLevelName() {
        return "ヌルヌル度";
    }

    /**
     * Null²{@inheritDoc}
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
        return "落合陽一";
    }

    /**
     * Null²{@inheritDoc}
     */
    @Override
    protected void perform() {
        dispInfo();
        nullNull();
        System.out.println();
    }

    /**
     * Null²パビリオンの詳しい情報を表示するメソッド。
     */
    protected void nullNull(){
        System.out.println("NULL²では、「空即是色・色即是空」「いのちを磨く」という哲学を中心とした体験型施設です。");
    	System.out.println("当日に偶然入れたので事前知識なしで鑑賞しましたが、空中の金属ブロックや床、鏡になっている壁に映し出される映像や迫力ある音に圧巻でした。");

    }

}
