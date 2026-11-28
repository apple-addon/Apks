package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c0<K, V> extends java.util.AbstractCollection<java.util.Map.Entry<K, V>> {
    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
            r0 = this;
            Uf.j$a r0 = (Uf.AbstractC2484j.a) r0
            Uf.j r0 = r0.f22808a
            r0.clear()
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.util.Map.Entry
            if (r0 == 0) goto L17
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            Uf.j$a r1 = (Uf.AbstractC2484j.a) r1
            java.lang.Object r0 = r2.getKey()
            java.lang.Object r2 = r2.getValue()
            Uf.j r1 = r1.f22808a
            boolean r1 = r1.c(r0, r2)
            return r1
        L17:
            r1 = 0
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.util.Map.Entry
            if (r0 == 0) goto L17
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            Uf.j$a r1 = (Uf.AbstractC2484j.a) r1
            java.lang.Object r0 = r2.getKey()
            java.lang.Object r2 = r2.getValue()
            Uf.j r1 = r1.f22808a
            boolean r1 = r1.remove(r0, r2)
            return r1
        L17:
            r1 = 0
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
            r0 = this;
            Uf.j$a r0 = (Uf.AbstractC2484j.a) r0
            Uf.j r0 = r0.f22808a
            int r0 = r0.size()
            return r0
    }
}
