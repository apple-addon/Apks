package I;

import I.AbstractC1262s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface j1<V extends AbstractC1262s> {
    boolean a();

    long b(V v9, V v10, V v11);

    default V d(V v9, V v10, V v11) {
        return (V) i(b(v9, v10, v11), v9, v10, v11);
    }

    V h(long j10, V v9, V v10, V v11);

    V i(long j10, V v9, V v10, V v11);
}
