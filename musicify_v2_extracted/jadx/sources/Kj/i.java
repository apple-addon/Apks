package Kj;

import java.util.Iterator;
import p042bi.AbstractC3145i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i<K, V> extends AbstractC3145i<K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e<K, V> f11294a;

    public i(e<K, V> builder) {
        kotlin.jvm.internal.l.g(builder, "builder");
        this.f11294a = builder;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(K k10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f11294a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f11294a.containsKey(obj);
    }

    @Override // p042bi.AbstractC3145i
    public final int d() {
        return this.f11294a.c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<K> iterator() {
        e<K, V> builder = this.f11294a;
        kotlin.jvm.internal.l.g(builder, "builder");
        E0.u[] uVarArr = new E0.u[8];
        for (int i10 = 0; i10 < 8; i10++) {
            uVarArr[i10] = new u(1);
        }
        return new j(builder, uVarArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        e<K, V> eVar = this.f11294a;
        if (!eVar.containsKey(obj)) {
            return false;
        }
        eVar.remove(obj);
        return true;
    }
}
