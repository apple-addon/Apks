package p295o5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface c extends AutoCloseable {
    void A(int i10, byte[] bArr);

    void B(int i10);

    boolean H0();

    void J(int i10, String str);

    boolean N(int i10);

    int R();

    void f(int i10, double d10);

    byte[] i0(int i10);

    long n0(int i10);

    default boolean p0() {
        return n0(0) != 0;
    }

    void reset();

    String s0(int i10);

    void y(int i10, long j10);

    String y0(int i10);
}
