package p232Kj;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p088E0.AbstractC0935u;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Kj.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3389h<K, V> implements Iterator<Map.Entry<K, V>>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final C3387f<K, V, Map.Entry<K, V>> f11419a;

    public C3389h(C3386e<K, V> builder) {
        C19981l.m26525g(builder, "builder");
        AbstractC0935u[] abstractC0935uArr = new AbstractC0935u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            abstractC0935uArr[i10] = new C3403v(this);
        }
        this.f11419a = new C3387f<>(builder, abstractC0935uArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11419a.f3020c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f11419a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f11419a.remove();
    }
}
