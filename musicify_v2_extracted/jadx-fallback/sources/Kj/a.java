package Kj;

import java.util.Map.Entry;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<E extends java.util.Map.Entry<? extends K, ? extends V>, K, V> extends p042bi.AbstractC3145i<E> {
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.util.Map.Entry
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r1 = r1.e(r2)
            return r1
    }

    public abstract boolean e(java.util.Map.Entry<? extends K, ? extends V> r1);

    public abstract boolean f(java.util.Map.Entry<? extends K, ? extends V> r1);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.util.Map.Entry
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r1 = r1.f(r2)
            return r1
    }
}
