package Uf;

/* JADX INFO: renamed from: Uf.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2483i<K, V> implements java.util.Map.Entry<K, V> {
    public AbstractC2483i() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // java.util.Map.Entry
    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 == 0) goto L25
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r0 = r3.getKey()
            java.lang.Object r2 = r4.getKey()
            boolean r0 = p242la.C5335f0.r(r0, r2)
            if (r0 == 0) goto L25
            java.lang.Object r3 = r3.getValue()
            java.lang.Object r4 = r4.getValue()
            boolean r3 = p242la.C5335f0.r(r3, r4)
            if (r3 == 0) goto L25
            r3 = 1
            return r3
        L25:
            return r1
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
            r2 = this;
            java.lang.Object r0 = r2.getKey()
            java.lang.Object r2 = r2.getValue()
            r1 = 0
            if (r0 != 0) goto Ld
            r0 = r1
            goto L11
        Ld:
            int r0 = r0.hashCode()
        L11:
            if (r2 != 0) goto L14
            goto L18
        L14:
            int r1 = r2.hashCode()
        L18:
            r2 = r0 ^ r1
            return r2
    }

    @Override // java.util.Map.Entry
    public V setValue(V r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.Object r0 = r3.getKey()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.Object r3 = r3.getValue()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            int r1 = r0.length()
            int r1 = r1 + 1
            int r2 = r3.length()
            int r2 = r2 + r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = "="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
