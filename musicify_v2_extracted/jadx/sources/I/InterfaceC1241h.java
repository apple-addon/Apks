package I;

import I.AbstractC1262s;

/* JADX INFO: renamed from: I.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1241h<T, V extends AbstractC1262s> {
    boolean a();

    V b(long j10);

    default boolean c(long j10) {
        return j10 >= d();
    }

    long d();

    S0<T, V> e();

    T f(long j10);

    T g();
}
