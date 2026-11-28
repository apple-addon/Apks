package O4;

/* JADX INFO: renamed from: O4.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1801k extends O4.AbstractC1796f<int[]> {
    public static int[] h(java.lang.String r1) {
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r1, r0)
            O4.m r0 = O4.N.f14672b
            java.lang.Object r1 = r0.d(r1)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int[] r1 = new int[]{r1}
            return r1
    }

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
            int[] r1 = r3.getIntArray(r2)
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
            java.lang.String r0 = "integer[]"
            return r0
    }

    @Override // O4.N
    public final java.lang.Object c(java.lang.Object r1, java.lang.String r2) {
            r0 = this;
            int[] r1 = (int[]) r1
            int[] r0 = h(r2)
            if (r1 == 0) goto Lc
            int[] r0 = p242la.C5335f0.E(r1, r0)
        Lc:
            return r0
    }

    @Override // O4.N
    public final /* bridge */ /* synthetic */ java.lang.Object d(java.lang.String r1) {
            r0 = this;
            int[] r0 = h(r1)
            return r0
    }

    @Override // O4.N
    public final void e(android.os.Bundle r1, java.lang.String r2, java.lang.Object r3) {
            r0 = this;
            int[] r3 = (int[]) r3
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r3 == 0) goto Ld
            r1.putIntArray(r2, r3)
            return
        Ld:
            p218k5.f.a(r2, r1)
            return
    }

    @Override // O4.AbstractC1796f
    public final int[] g() {
            r0 = this;
            r0 = 0
            int[] r0 = new int[r0]
            return r0
    }
}
