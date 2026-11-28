package E0;

import java.util.Map.Entry;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<E extends java.util.Map.Entry<? extends K, ? extends V>, K, V> extends p042bi.AbstractC3145i<E> {
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            if (r3 == 0) goto Lc
            r0 = r3
            goto Ld
        Lc:
            r0 = 0
        Ld:
            if (r0 != 0) goto L10
            goto L39
        L10:
            E0.h r2 = (E0.h) r2
            java.lang.Object r0 = r3.getKey()
            E0.f<K, V> r2 = r2.f3029a
            java.lang.Object r0 = r2.get(r0)
            if (r0 == 0) goto L27
            java.lang.Object r2 = r3.getValue()
            boolean r2 = r0.equals(r2)
            return r2
        L27:
            java.lang.Object r0 = r3.getValue()
            if (r0 != 0) goto L39
            java.lang.Object r3 = r3.getKey()
            boolean r2 = r2.containsKey(r3)
            if (r2 == 0) goto L39
            r2 = 1
            return r2
        L39:
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            if (r3 == 0) goto Lc
            r0 = r3
            goto Ld
        Lc:
            r0 = 0
        Ld:
            if (r0 != 0) goto L10
            return r1
        L10:
            E0.h r2 = (E0.h) r2
            java.lang.Object r0 = r3.getKey()
            java.lang.Object r3 = r3.getValue()
            E0.f<K, V> r2 = r2.f3029a
            boolean r2 = r2.remove(r0, r3)
            return r2
    }
}
