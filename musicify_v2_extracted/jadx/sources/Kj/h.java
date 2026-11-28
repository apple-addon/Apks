package Kj;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h<K, V> implements Iterator<Map.Entry<K, V>>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f<K, V, Map.Entry<K, V>> f11293a;

    public h(e<K, V> builder) {
        kotlin.jvm.internal.l.g(builder, "builder");
        E0.u[] uVarArr = new E0.u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            uVarArr[i10] = new v(this);
        }
        this.f11293a = new f<>(builder, uVarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11293a.f3017c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f11293a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f11293a.remove();
    }
}
