public class Kucing implements MakhlukHidup {

    @Override
    public void makan() {
        System.out.println("Makan ikan");
    }

    @Override
    public void berjalan() {
        System.out.println("Jalan pakai 4 kaki");
    }

    @Override
    public void bersuara() {
        System.out.println("Meong");
    }
}