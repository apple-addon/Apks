package I;

import I.AbstractC1262s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface n1<V extends AbstractC1262s> extends o1<V> {
    @Override // I.j1
    default long b(V v9, V v10, V v11) {
        return ((long) (g() + e())) * 1000000;
    }

    int e();

    int g();
}
