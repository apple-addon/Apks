package p170I;

import p170I.AbstractC2146s;

/* JADX INFO: renamed from: I.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2113h<T, V extends AbstractC2146s> {
    /* JADX INFO: renamed from: a */
    boolean mo3491a();

    /* JADX INFO: renamed from: b */
    V mo3492b(long j10);

    /* JADX INFO: renamed from: c */
    default boolean m3493c(long j10) {
        return j10 >= mo3494d();
    }

    /* JADX INFO: renamed from: d */
    long mo3494d();

    /* JADX INFO: renamed from: e */
    InterfaceC2077S0<T, V> mo3495e();

    /* JADX INFO: renamed from: f */
    T mo3496f(long j10);

    /* JADX INFO: renamed from: g */
    T mo3497g();
}
