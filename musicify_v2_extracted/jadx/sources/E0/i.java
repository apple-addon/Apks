package E0;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i<K, V> implements Iterator<Map.Entry<K, V>>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g<K, V, Map.Entry<K, V>> f3030a;

    public i(f<K, V> fVar) {
        u[] uVarArr = new u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            uVarArr[i10] = new y(this);
        }
        this.f3030a = new g<>(fVar, uVarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3030a.f3017c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f3030a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f3030a.remove();
    }
}
