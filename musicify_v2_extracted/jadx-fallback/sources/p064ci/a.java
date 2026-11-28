package p064ci;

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
            ci.d r1 = (p064ci.d) r1
            ci.c<K, V> r1 = r1.f37338a
            boolean r1 = r1.h(r2)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            ci.d r3 = (p064ci.d) r3
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r4, r0)
            ci.c<K, V> r3 = r3.f37338a
            r3.getClass()
            r3.c()
            java.lang.Object r0 = r4.getKey()
            int r0 = r3.j(r0)
            if (r0 >= 0) goto L22
            goto L33
        L22:
            V[] r2 = r3.f37320b
            kotlin.jvm.internal.l.d(r2)
            r2 = r2[r0]
            java.lang.Object r4 = r4.getValue()
            boolean r4 = kotlin.jvm.internal.l.c(r2, r4)
            if (r4 != 0) goto L34
        L33:
            return r1
        L34:
            r3.o(r0)
            r3 = 1
            return r3
    }
}
