package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b0<K, V> extends Uf.AbstractC2477c<K, V> {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient Tf.r<? extends java.util.List<V>> f22741g;

    private void readObject(java.io.ObjectInputStream r2) throws java.io.IOException, java.lang.ClassNotFoundException {
            r1 = this;
            r2.defaultReadObject()
            java.lang.Object r0 = r2.readObject()
            Tf.r r0 = (Tf.r) r0
            r1.f22741g = r0
            java.lang.Object r2 = r2.readObject()
            java.util.Map r2 = (java.util.Map) r2
            r1.k(r2)
            return
    }

    private void writeObject(java.io.ObjectOutputStream r2) throws java.io.IOException {
            r1 = this;
            r2.defaultWriteObject()
            Tf.r<? extends java.util.List<V>> r0 = r1.f22741g
            r2.writeObject(r0)
            java.util.Map<K, java.util.Collection<V>> r1 = r1.f22742e
            r2.writeObject(r1)
            return
    }

    @Override // Uf.AbstractC2479e, Uf.AbstractC2484j
    public final java.util.Map<K, java.util.Collection<V>> e() {
            r2 = this;
            java.util.Map<K, java.util.Collection<V>> r0 = r2.f22742e
            boolean r1 = r0 instanceof java.util.NavigableMap
            if (r1 == 0) goto L10
            Uf.e$e r0 = new Uf.e$e
            java.util.Map<K, java.util.Collection<V>> r1 = r2.f22742e
            java.util.NavigableMap r1 = (java.util.NavigableMap) r1
            r0.<init>(r2, r1)
            return r0
        L10:
            boolean r0 = r0 instanceof java.util.SortedMap
            if (r0 == 0) goto L1e
            Uf.e$h r0 = new Uf.e$h
            java.util.Map<K, java.util.Collection<V>> r1 = r2.f22742e
            java.util.SortedMap r1 = (java.util.SortedMap) r1
            r0.<init>(r2, r1)
            return r0
        L1e:
            Uf.e$b r0 = new Uf.e$b
            java.util.Map<K, java.util.Collection<V>> r1 = r2.f22742e
            r0.<init>(r2, r1)
            return r0
    }

    @Override // Uf.AbstractC2479e, Uf.AbstractC2484j
    public final java.util.Set<K> g() {
            r2 = this;
            java.util.Map<K, java.util.Collection<V>> r0 = r2.f22742e
            boolean r1 = r0 instanceof java.util.NavigableMap
            if (r1 == 0) goto L10
            Uf.e$f r0 = new Uf.e$f
            java.util.Map<K, java.util.Collection<V>> r1 = r2.f22742e
            java.util.NavigableMap r1 = (java.util.NavigableMap) r1
            r0.<init>(r2, r1)
            return r0
        L10:
            boolean r0 = r0 instanceof java.util.SortedMap
            if (r0 == 0) goto L1e
            Uf.e$i r0 = new Uf.e$i
            java.util.Map<K, java.util.Collection<V>> r1 = r2.f22742e
            java.util.SortedMap r1 = (java.util.SortedMap) r1
            r0.<init>(r2, r1)
            return r0
        L1e:
            Uf.e$d r0 = new Uf.e$d
            java.util.Map<K, java.util.Collection<V>> r1 = r2.f22742e
            r0.<init>(r2, r1)
            return r0
    }

    @Override // Uf.AbstractC2479e
    public final java.util.Collection i() {
            r0 = this;
            Tf.r<? extends java.util.List<V>> r0 = r0.f22741g
            java.lang.Object r0 = r0.get()
            java.util.List r0 = (java.util.List) r0
            return r0
    }
}
