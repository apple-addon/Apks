package p170I;

import p170I.AbstractC2146s;

/* JADX INFO: renamed from: I.j1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2121j1<V extends AbstractC2146s> {
    /* JADX INFO: renamed from: a */
    boolean mo1507a();

    /* JADX INFO: renamed from: b */
    long mo1508b(V v9, V v10, V v11);

    /* JADX INFO: renamed from: d */
    default V mo1510d(V v9, V v10, V v11) {
        return (V) mo1512i(mo1508b(v9, v10, v11), v9, v10, v11);
    }

    /* JADX INFO: renamed from: h */
    V mo1511h(long j10, V v9, V v10, V v11);

    /* JADX INFO: renamed from: i */
    V mo1512i(long j10, V v9, V v10, V v11);
}
