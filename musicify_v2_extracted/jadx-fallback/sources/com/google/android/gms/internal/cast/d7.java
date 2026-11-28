package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d7 extends java.util.LinkedHashMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f53116a;

    static {
            com.google.android.gms.internal.cast.d7 r0 = new com.google.android.gms.internal.cast.d7
            r0.<init>()
            r1 = 0
            r0.f53116a = r1
            return
    }

    public d7() {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.f53116a = r0
            return
    }

    public static int a(java.lang.Object r5) {
            r0 = 1
            boolean r1 = r5 instanceof byte[]
            if (r1 == 0) goto L19
            byte[] r5 = (byte[]) r5
            java.nio.charset.Charset r1 = com.google.android.gms.internal.cast.Q6.f52973a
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
            boolean r0 = r5 instanceof com.google.android.gms.internal.cast.N2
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
            boolean r0 = r0.f53116a
            if (r0 == 0) goto L5
            return
        L5:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
            r0 = this;
            r0.b()
            super.clear()
            return
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final java.util.Set entrySet() {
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
    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof java.util.Map
            if (r0 == 0) goto L58
            java.util.Map r4 = (java.util.Map) r4
            if (r3 != r4) goto L9
            goto L56
        L9:
            int r0 = r3.size()
            int r1 = r4.size()
            if (r0 == r1) goto L14
            goto L58
        L14:
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L1c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L56
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            boolean r1 = r4.containsKey(r1)
            if (r1 == 0) goto L58
            java.lang.Object r1 = r0.getValue()
            java.lang.Object r0 = r0.getKey()
            java.lang.Object r0 = r4.get(r0)
            boolean r2 = r1 instanceof byte[]
            if (r2 == 0) goto L4f
            boolean r2 = r0 instanceof byte[]
            if (r2 == 0) goto L4f
            byte[] r1 = (byte[]) r1
            byte[] r0 = (byte[]) r0
            boolean r0 = java.util.Arrays.equals(r1, r0)
            goto L53
        L4f:
            boolean r0 = r1.equals(r0)
        L53:
            if (r0 != 0) goto L1c
            goto L58
        L56:
            r3 = 1
            return r3
        L58:
            r3 = 0
            return r3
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
    public final java.lang.Object put(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            r1.b()
            java.nio.charset.Charset r0 = com.google.android.gms.internal.cast.Q6.f52973a
            r2.getClass()
            r3.getClass()
            java.lang.Object r1 = super.put(r2, r3)
            return r1
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(java.util.Map r4) {
            r3 = this;
            r3.b()
            java.util.Set r0 = r4.keySet()
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L22
            java.lang.Object r1 = r0.next()
            java.nio.charset.Charset r2 = com.google.android.gms.internal.cast.Q6.f52973a
            r1.getClass()
            java.lang.Object r1 = r4.get(r1)
            r1.getClass()
            goto Lb
        L22:
            super.putAll(r4)
            return
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final java.lang.Object remove(java.lang.Object r1) {
            r0 = this;
            r0.b()
            java.lang.Object r0 = super.remove(r1)
            return r0
    }
}
