package p295o5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface c extends java.lang.AutoCloseable {
    void A(int r1, byte[] r2);

    void B(int r1);

    boolean H0();

    void J(int r1, java.lang.String r2);

    boolean N(int r1);

    int R();

    void f(int r1, double r2);

    byte[] i0(int r1);

    long n0(int r1);

    default boolean p0() {
            r5 = this;
            r0 = 0
            long r1 = r5.n0(r0)
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto Ld
            r5 = 1
            return r5
        Ld:
            return r0
    }

    void reset();

    java.lang.String s0(int r1);

    void y(int r1, long r2);

    java.lang.String y0(int r1);
}
