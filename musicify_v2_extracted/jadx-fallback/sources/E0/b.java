package E0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b<K, V> implements java.util.Map.Entry<K, V>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f3008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V f3009b;

    public b(K r1, V r2) {
            r0 = this;
            r0.<init>()
            r0.f3008a = r1
            r0.f3009b = r2
            return
    }

    @Override // java.util.Map.Entry
    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof java.util.Map.Entry
            if (r0 == 0) goto L7
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            goto L8
        L7:
            r3 = 0
        L8:
            if (r3 == 0) goto L26
            java.lang.Object r0 = r3.getKey()
            K r1 = r2.f3008a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L26
            java.lang.Object r3 = r3.getValue()
            java.lang.Object r2 = r2.getValue()
            boolean r2 = kotlin.jvm.internal.l.c(r3, r2)
            if (r2 == 0) goto L26
            r2 = 1
            return r2
        L26:
            r2 = 0
            return r2
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
            r0 = this;
            K r0 = r0.f3008a
            return r0
    }

    @Override // java.util.Map.Entry
    public V getValue() {
            r0 = this;
            V r0 = r0.f3009b
            return r0
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
            r2 = this;
            r0 = 0
            K r1 = r2.f3008a
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            java.lang.Object r2 = r2.getValue()
            if (r2 == 0) goto L15
            int r0 = r2.hashCode()
        L15:
            r2 = r1 ^ r0
            return r2
    }

    @Override // java.util.Map.Entry
    public V setValue(V r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            K r1 = r2.f3008a
            r0.append(r1)
            r1 = 61
            r0.append(r1)
            java.lang.Object r2 = r2.getValue()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
