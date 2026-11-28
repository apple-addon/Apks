package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K<K, V> extends java.util.LinkedHashMap<K, V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.datastore.preferences.protobuf.K<?, ?> f30619b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f30620a;

    static {
            androidx.datastore.preferences.protobuf.K r0 = new androidx.datastore.preferences.protobuf.K
            r0.<init>()
            androidx.datastore.preferences.protobuf.K.f30619b = r0
            r1 = 0
            r0.f30620a = r1
            return
    }

    public K() {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.f30620a = r0
            return
    }

    public static int a(java.lang.Object r5) {
            r0 = 1
            boolean r1 = r5 instanceof byte[]
            if (r1 == 0) goto L19
            byte[] r5 = (byte[]) r5
            java.nio.charset.Charset r1 = androidx.datastore.preferences.protobuf.C2851y.f30768a
            int r1 = r5.length
            r2 = 0
            r3 = r1
        Lc:
            if (r2 >= r1) goto L15
            int r3 = r3 * 31
            r4 = r5[r2]
            int r3 = r3 + r4
            int r2 = r2 + r0
            goto Lc
        L15:
            if (r3 != 0) goto L18
            return r0
        L18:
            return r3
        L19:
            boolean r0 = r5 instanceof androidx.datastore.preferences.protobuf.C2851y.a
            if (r0 != 0) goto L22
            int r5 = r5.hashCode()
            return r5
        L22:
            java.lang.UnsupportedOperationException r5 = new java.lang.UnsupportedOperationException
            r5.<init>()
            throw r5
    }

    public final void b() {
            r0 = this;
            boolean r0 = r0.f30620a
            if (r0 == 0) goto L5
            return
        L5:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    public final androidx.datastore.preferences.protobuf.K<K, V> c() {
            r1 = this;
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto Lc
            androidx.datastore.preferences.protobuf.K r1 = new androidx.datastore.preferences.protobuf.K
            r1.<init>()
            return r1
        Lc:
            androidx.datastore.preferences.protobuf.K r0 = new androidx.datastore.preferences.protobuf.K
            r0.<init>(r1)
            r1 = 1
            r0.f30620a = r1
            return r0
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
            r0 = this;
            r0.b()
            super.clear()
            return
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final java.util.Set<java.util.Map.Entry<K, V>> entrySet() {
            r1 = this;
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L9
            java.util.Set r1 = java.util.Collections.EMPTY_SET
            return r1
        L9:
            java.util.Set r1 = super.entrySet()
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            boolean r0 = r6 instanceof java.util.Map
            r1 = 0
            if (r0 == 0) goto L5e
            java.util.Map r6 = (java.util.Map) r6
            r0 = 1
            if (r5 != r6) goto Lc
        La:
            r5 = r0
            goto L5b
        Lc:
            int r2 = r5.size()
            int r3 = r6.size()
            if (r2 == r3) goto L18
        L16:
            r5 = r1
            goto L5b
        L18:
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L20:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto La
            java.lang.Object r2 = r5.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            boolean r3 = r6.containsKey(r3)
            if (r3 != 0) goto L37
            goto L16
        L37:
            java.lang.Object r3 = r2.getValue()
            java.lang.Object r2 = r2.getKey()
            java.lang.Object r2 = r6.get(r2)
            boolean r4 = r3 instanceof byte[]
            if (r4 == 0) goto L54
            boolean r4 = r2 instanceof byte[]
            if (r4 == 0) goto L54
            byte[] r3 = (byte[]) r3
            byte[] r2 = (byte[]) r2
            boolean r2 = java.util.Arrays.equals(r3, r2)
            goto L58
        L54:
            boolean r2 = r3.equals(r2)
        L58:
            if (r2 != 0) goto L20
            goto L16
        L5b:
            if (r5 == 0) goto L5e
            return r0
        L5e:
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
            r3 = this;
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
            r0 = 0
        L9:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L28
            java.lang.Object r1 = r3.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            int r2 = a(r2)
            java.lang.Object r1 = r1.getValue()
            int r1 = a(r1)
            r1 = r1 ^ r2
            int r0 = r0 + r1
            goto L9
        L28:
            return r0
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V put(K r2, V r3) {
            r1 = this;
            r1.b()
            java.nio.charset.Charset r0 = androidx.datastore.preferences.protobuf.C2851y.f30768a
            r2.getClass()
            r3.getClass()
            java.lang.Object r1 = super.put(r2, r3)
            return r1
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(java.util.Map<? extends K, ? extends V> r4) {
            r3 = this;
            r3.b()
            java.util.Set r0 = r4.keySet()
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L22
            java.lang.Object r1 = r0.next()
            java.nio.charset.Charset r2 = androidx.datastore.preferences.protobuf.C2851y.f30768a
            r1.getClass()
            java.lang.Object r1 = r4.get(r1)
            r1.getClass()
            goto Lb
        L22:
            super.putAll(r4)
            return
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V remove(java.lang.Object r1) {
            r0 = this;
            r0.b()
            java.lang.Object r0 = super.remove(r1)
            return r0
    }
}
