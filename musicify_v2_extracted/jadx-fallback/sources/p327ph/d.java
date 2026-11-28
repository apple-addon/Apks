package p327ph;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class d implements java.util.Map<java.lang.String, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashMap f68614a;

    public d() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f68614a = r0
            return
    }

    public d(java.util.Map<java.lang.String, ?> r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "Map argument cannot be null."
            E1.M.n(r2, r0)
            r1.putAll(r2)
            return
    }

    public java.lang.Object a(java.lang.Object r1, java.lang.String r2) {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f68614a
            if (r1 != 0) goto L9
            java.lang.Object r0 = r0.remove(r2)
            return r0
        L9:
            java.lang.Object r0 = r0.put(r2, r1)
            return r0
    }

    public final java.lang.Object b(java.lang.String r5, java.util.Date r6) {
            r4 = this;
            java.util.LinkedHashMap r4 = r4.f68614a
            if (r6 != 0) goto L9
            java.lang.Object r4 = r4.remove(r5)
            return r4
        L9:
            long r0 = r6.getTime()
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 / r2
            java.lang.Long r6 = java.lang.Long.valueOf(r0)
            java.lang.Object r4 = r4.put(r5, r6)
            return r4
    }

    public final void c(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f68614a
            if (r2 != 0) goto L8
            r0.remove(r1)
            return
        L8:
            r0.put(r1, r2)
            return
    }

    @Override // java.util.Map
    public final void clear() {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f68614a
            r0.clear()
            return
    }

    @Override // java.util.Map
    public final boolean containsKey(java.lang.Object r1) {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f68614a
            boolean r0 = r0.containsKey(r1)
            return r0
    }

    @Override // java.util.Map
    public final boolean containsValue(java.lang.Object r1) {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f68614a
            boolean r0 = r0.containsValue(r1)
            return r0
    }

    @Override // java.util.Map
    public final java.util.Set<java.util.Map.Entry<java.lang.String, java.lang.Object>> entrySet() {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f68614a
            java.util.Set r0 = r0.entrySet()
            return r0
    }

    @Override // java.util.Map
    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f68614a
            boolean r0 = r0.equals(r1)
            return r0
    }

    @Override // java.util.Map
    public final java.lang.Object get(java.lang.Object r1) {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f68614a
            java.lang.Object r0 = r0.get(r1)
            return r0
    }

    @Override // java.util.Map
    public final int hashCode() {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f68614a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f68614a
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.util.Map
    public final java.util.Set<java.lang.String> keySet() {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f68614a
            java.util.Set r0 = r0.keySet()
            return r0
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ java.lang.Object put(java.lang.String r1, java.lang.Object r2) {
            r0 = this;
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.a(r2, r1)
            return r0
    }

    @Override // java.util.Map
    public final void putAll(java.util.Map<? extends java.lang.String, ? extends java.lang.Object> r4) {
            r3 = this;
            if (r4 != 0) goto L3
            goto L1f
        L3:
            java.util.Set r0 = r4.keySet()
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r4.get(r1)
            r3.a(r2, r1)
            goto Lb
        L1f:
            return
    }

    @Override // java.util.Map
    public final java.lang.Object remove(java.lang.Object r1) {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f68614a
            java.lang.Object r0 = r0.remove(r1)
            return r0
    }

    @Override // java.util.Map
    public final int size() {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f68614a
            int r0 = r0.size()
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f68614a
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // java.util.Map
    public final java.util.Collection<java.lang.Object> values() {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f68614a
            java.util.Collection r0 = r0.values()
            return r0
    }
}
