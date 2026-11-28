package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y<K, V> extends java.util.LinkedHashMap<K, V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.protobuf.Y<?, ?> f55843b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f55844a;

    static {
            com.google.protobuf.Y r0 = new com.google.protobuf.Y
            r0.<init>()
            com.google.protobuf.Y.f55843b = r0
            r1 = 0
            r0.f55844a = r1
            return
    }

    public Y() {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.f55844a = r0
            return
    }

    public static <K, V> int a(java.util.Map<K, V> r3) {
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
            r0 = 0
        L9:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L28
            java.lang.Object r1 = r3.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            int r2 = b(r2)
            java.lang.Object r1 = r1.getValue()
            int r1 = b(r1)
            r1 = r1 ^ r2
            int r0 = r0 + r1
            goto L9
        L28:
            return r0
    }

    public static int b(java.lang.Object r5) {
            r0 = 1
            boolean r1 = r5 instanceof byte[]
            if (r1 == 0) goto L19
            byte[] r5 = (byte[]) r5
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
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
            boolean r0 = r5 instanceof com.google.protobuf.K.c
            if (r0 != 0) goto L22
            int r5 = r5.hashCode()
            return r5
        L22:
            java.lang.UnsupportedOperationException r5 = new java.lang.UnsupportedOperationException
            r5.<init>()
            throw r5
    }

    public static java.util.LinkedHashMap c(java.util.Map r4) {
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        Ld:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L30
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            boolean r3 = r1 instanceof byte[]
            if (r3 == 0) goto L2c
            byte[] r1 = (byte[]) r1
            int r3 = r1.length
            byte[] r1 = java.util.Arrays.copyOf(r1, r3)
        L2c:
            r0.put(r2, r1)
            goto Ld
        L30:
            return r0
    }

    public static <K, V> boolean h(java.util.Map<K, V> r5, java.util.Map<K, V> r6) {
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            int r1 = r5.size()
            int r2 = r6.size()
            r3 = 0
            if (r1 == r2) goto L10
            return r3
        L10:
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L18:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L53
            java.lang.Object r1 = r5.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            boolean r2 = r6.containsKey(r2)
            if (r2 != 0) goto L2f
            return r3
        L2f:
            java.lang.Object r2 = r1.getValue()
            java.lang.Object r1 = r1.getKey()
            java.lang.Object r1 = r6.get(r1)
            boolean r4 = r2 instanceof byte[]
            if (r4 == 0) goto L4c
            boolean r4 = r1 instanceof byte[]
            if (r4 == 0) goto L4c
            byte[] r2 = (byte[]) r2
            byte[] r1 = (byte[]) r1
            boolean r1 = java.util.Arrays.equals(r2, r1)
            goto L50
        L4c:
            boolean r1 = r2.equals(r1)
        L50:
            if (r1 != 0) goto L18
            return r3
        L53:
            return r0
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
            r0 = this;
            r0.f()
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
    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof java.util.Map
            if (r0 == 0) goto Le
            java.util.Map r2 = (java.util.Map) r2
            boolean r1 = h(r1, r2)
            if (r1 == 0) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    public final void f() {
            r0 = this;
            boolean r0 = r0.f55844a
            if (r0 == 0) goto L5
            return
        L5:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
            r0 = this;
            int r0 = a(r0)
            return r0
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V put(K r2, V r3) {
            r1 = this;
            r1.f()
            java.nio.charset.Charset r0 = com.google.protobuf.K.f55772a
            r2.getClass()
            r3.getClass()
            java.lang.Object r1 = super.put(r2, r3)
            return r1
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(java.util.Map<? extends K, ? extends V> r4) {
            r3 = this;
            r3.f()
            java.util.Set r0 = r4.keySet()
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L22
            java.lang.Object r1 = r0.next()
            java.nio.charset.Charset r2 = com.google.protobuf.K.f55772a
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
            r0.f()
            java.lang.Object r0 = super.remove(r1)
            return r0
    }
}
