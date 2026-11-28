package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface A {
    p252m1.A E();

    default void G(p252m1.A r1, float[] r2) {
            r0 = this;
            java.lang.String r0 = "transformFrom is not implemented on this LayoutCoordinates"
            p234l1.a.e(r0)
            return
    }

    default long H(p252m1.A r1, long r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "localPositionOf is not implemented on this LayoutCoordinates"
            r0.<init>(r1)
            throw r0
    }

    long I(long r1);

    U0.d N(p252m1.A r1, boolean r2);

    long a();

    boolean b();

    long i(long r1);

    default long m(long r1) {
            r0 = this;
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            return r0
    }

    long p(long r1);

    long q(p252m1.A r1, long r2);

    default void u(float[] r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "transformToScreen is not implemented on this LayoutCoordinates"
            r0.<init>(r1)
            throw r0
    }

    default long y(long r1) {
            r0 = this;
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            return r0
    }
}
