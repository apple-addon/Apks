package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class G implements java.util.Map, java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient com.google.android.gms.internal.play_billing.L f53951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient com.google.android.gms.internal.play_billing.M f53952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient com.google.android.gms.internal.play_billing.N f53953c;

    @Override // java.util.Map
    @java.lang.Deprecated
    public final void clear() {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Map
    public final boolean containsKey(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // java.util.Map
    public final boolean containsValue(java.lang.Object r5) {
            r4 = this;
            com.google.android.gms.internal.play_billing.N r0 = r4.f53953c
            if (r0 != 0) goto L14
            r0 = r4
            com.google.android.gms.internal.play_billing.O r0 = (com.google.android.gms.internal.play_billing.O) r0
            com.google.android.gms.internal.play_billing.N r1 = new com.google.android.gms.internal.play_billing.N
            java.lang.Object[] r2 = r0.f53988e
            r3 = 1
            int r0 = r0.f53989f
            r1.<init>(r2, r3, r0)
            r4.f53953c = r1
            r0 = r1
        L14:
            boolean r4 = r0.contains(r5)
            return r4
    }

    @Override // java.util.Map
    public final java.util.Set entrySet() {
            r4 = this;
            com.google.android.gms.internal.play_billing.L r0 = r4.f53951a
            if (r0 != 0) goto L13
            r0 = r4
            com.google.android.gms.internal.play_billing.O r0 = (com.google.android.gms.internal.play_billing.O) r0
            com.google.android.gms.internal.play_billing.L r1 = new com.google.android.gms.internal.play_billing.L
            java.lang.Object[] r2 = r0.f53988e
            int r3 = r0.f53989f
            r1.<init>(r0, r2, r3)
            r4.f53951a = r1
            return r1
        L13:
            return r0
    }

    @Override // java.util.Map
    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof java.util.Map
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            java.util.Map r2 = (java.util.Map) r2
            java.util.Set r1 = r1.entrySet()
            java.util.Set r2 = r2.entrySet()
            boolean r1 = r1.equals(r2)
            return r1
    }

    @Override // java.util.Map
    public abstract java.lang.Object get(java.lang.Object r1);

    @Override // java.util.Map
    public final java.lang.Object getOrDefault(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L7
            return r0
        L7:
            return r2
    }

    @Override // java.util.Map
    public final int hashCode() {
            r4 = this;
            com.google.android.gms.internal.play_billing.L r0 = r4.f53951a
            if (r0 != 0) goto L13
            r0 = r4
            com.google.android.gms.internal.play_billing.O r0 = (com.google.android.gms.internal.play_billing.O) r0
            com.google.android.gms.internal.play_billing.L r1 = new com.google.android.gms.internal.play_billing.L
            java.lang.Object[] r2 = r0.f53988e
            int r3 = r0.f53989f
            r1.<init>(r0, r2, r3)
            r4.f53951a = r1
            r0 = r1
        L13:
            java.util.Iterator r4 = r0.iterator()
            r0 = 0
            r1 = r0
        L19:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L2d
            java.lang.Object r2 = r4.next()
            if (r2 == 0) goto L2a
            int r2 = r2.hashCode()
            goto L2b
        L2a:
            r2 = r0
        L2b:
            int r1 = r1 + r2
            goto L19
        L2d:
            return r1
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
            r0 = this;
            com.google.android.gms.internal.play_billing.O r0 = (com.google.android.gms.internal.play_billing.O) r0
            int r0 = r0.size()
            if (r0 != 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    @Override // java.util.Map
    public final java.util.Set keySet() {
            r5 = this;
            com.google.android.gms.internal.play_billing.M r0 = r5.f53952b
            if (r0 != 0) goto L19
            r0 = r5
            com.google.android.gms.internal.play_billing.O r0 = (com.google.android.gms.internal.play_billing.O) r0
            com.google.android.gms.internal.play_billing.N r1 = new com.google.android.gms.internal.play_billing.N
            int r2 = r0.f53989f
            java.lang.Object[] r3 = r0.f53988e
            r4 = 0
            r1.<init>(r3, r4, r2)
            com.google.android.gms.internal.play_billing.M r2 = new com.google.android.gms.internal.play_billing.M
            r2.<init>(r0, r1)
            r5.f53952b = r2
            return r2
        L19:
            return r0
    }

    @Override // java.util.Map
    @java.lang.Deprecated
    public final java.lang.Object put(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Map
    @java.lang.Deprecated
    public final void putAll(java.util.Map r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Map
    @java.lang.Deprecated
    public final java.lang.Object remove(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    public final java.lang.String toString() {
            r5 = this;
            r0 = r5
            com.google.android.gms.internal.play_billing.O r0 = (com.google.android.gms.internal.play_billing.O) r0
            int r0 = r0.f53989f
            if (r0 < 0) goto L5a
            long r0 = (long) r0
            r2 = 8
            long r0 = r0 * r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r3 = 1073741824(0x40000000, double:5.304989477E-315)
            long r0 = java.lang.Math.min(r0, r3)
            int r0 = (int) r0
            r2.<init>(r0)
            r0 = 123(0x7b, float:1.72E-43)
            r2.append(r0)
            java.util.Set r5 = r5.entrySet()
            com.google.android.gms.internal.play_billing.L r5 = (com.google.android.gms.internal.play_billing.L) r5
            java.util.Iterator r5 = r5.iterator()
            r0 = 1
        L28:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L50
            java.lang.Object r1 = r5.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            if (r0 != 0) goto L3b
            java.lang.String r0 = ", "
            r2.append(r0)
        L3b:
            java.lang.Object r0 = r1.getKey()
            r2.append(r0)
            r0 = 61
            r2.append(r0)
            java.lang.Object r0 = r1.getValue()
            r2.append(r0)
            r0 = 0
            goto L28
        L50:
            r5 = 125(0x7d, float:1.75E-43)
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            return r5
        L5a:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "size cannot be negative but was: "
            java.lang.String r0 = F9.c.a(r0, r1)
            r5.<init>(r0)
            throw r5
    }

    @Override // java.util.Map
    public final java.util.Collection values() {
            r4 = this;
            com.google.android.gms.internal.play_billing.N r0 = r4.f53953c
            if (r0 != 0) goto L14
            r0 = r4
            com.google.android.gms.internal.play_billing.O r0 = (com.google.android.gms.internal.play_billing.O) r0
            com.google.android.gms.internal.play_billing.N r1 = new com.google.android.gms.internal.play_billing.N
            java.lang.Object[] r2 = r0.f53988e
            r3 = 1
            int r0 = r0.f53989f
            r1.<init>(r2, r3, r0)
            r4.f53953c = r1
            return r1
        L14:
            return r0
    }
}
