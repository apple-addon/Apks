package O4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W extends O4.AbstractC1796f<java.lang.String[]> {
    @Override // O4.N
    public final java.lang.Object a(java.lang.String r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r1 = "bundle"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "key"
            kotlin.jvm.internal.l.g(r2, r1)
            boolean r1 = r3.containsKey(r2)
            r0 = 0
            if (r1 == 0) goto L23
            boolean r1 = p218k5.b.d(r2, r3)
            if (r1 == 0) goto L18
            goto L23
        L18:
            java.lang.String[] r1 = r3.getStringArray(r2)
            if (r1 == 0) goto L1f
            return r1
        L1f:
            B3.h.n(r2)
            throw r0
        L23:
            return r0
    }

    @Override // O4.N
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = "string[]"
            return r0
    }

    @Override // O4.N
    public final java.lang.Object c(java.lang.Object r1, java.lang.String r2) {
            r0 = this;
            java.lang.String[] r1 = (java.lang.String[]) r1
            if (r1 == 0) goto Lf
            java.lang.String[] r0 = new java.lang.String[]{r2}
            java.lang.Object[] r0 = p242la.C5335f0.F(r1, r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            return r0
        Lf:
            java.lang.String[] r0 = new java.lang.String[]{r2}
            return r0
    }

    @Override // O4.N
    public final java.lang.Object d(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String[] r0 = new java.lang.String[]{r1}
            return r0
    }

    @Override // O4.N
    public final void e(android.os.Bundle r1, java.lang.String r2, java.lang.Object r3) {
            r0 = this;
            java.lang.String[] r3 = (java.lang.String[]) r3
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r3 == 0) goto Ld
            r1.putStringArray(r2, r3)
            return
        Ld:
            p218k5.f.a(r2, r1)
            return
    }

    @Override // O4.AbstractC1796f
    public final java.lang.String[] g() {
            r0 = this;
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            return r0
    }
}
