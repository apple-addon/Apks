package I;

import I.AbstractC1262s;

/* JADX INFO: renamed from: I.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1241h<T, V extends I.AbstractC1262s> {
    boolean a();

    V b(long r1);

    default boolean c(long r3) {
            r2 = this;
            long r0 = r2.d()
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 < 0) goto La
            r2 = 1
            return r2
        La:
            r2 = 0
            return r2
    }

    long d();

    I.S0<T, V> e();

    T f(long r1);

    T g();
}
