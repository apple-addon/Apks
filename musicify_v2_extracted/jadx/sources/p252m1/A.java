package p252m1;

import U0.d;
import p234l1.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface A {
    A E();

    default void G(A a10, float[] fArr) {
        a.e("transformFrom is not implemented on this LayoutCoordinates");
    }

    default long H(A a10, long j10) {
        throw new UnsupportedOperationException("localPositionOf is not implemented on this LayoutCoordinates");
    }

    long I(long j10);

    d N(A a10, boolean z10);

    long a();

    boolean b();

    long i(long j10);

    default long m(long j10) {
        return 9205357640488583168L;
    }

    long p(long j10);

    long q(A a10, long j10);

    default void u(float[] fArr) {
        throw new UnsupportedOperationException("transformToScreen is not implemented on this LayoutCoordinates");
    }

    default long y(long j10) {
        return 9205357640488583168L;
    }
}
