package O4;

/* JADX INFO: renamed from: O4.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1793c extends O4.AbstractC1796f<boolean[]> {
    public static boolean[] h(java.lang.String r2) {
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            O4.e r0 = O4.N.l
            java.lang.Object r2 = r0.d(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r0 = 1
            boolean[] r0 = new boolean[r0]
            r1 = 0
            r0[r1] = r2
            return r0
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
            boolean[] r1 = r3.getBooleanArray(r2)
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
            java.lang.String r0 = "boolean[]"
            return r0
    }

    @Override // O4.N
    public final java.lang.Object c(java.lang.Object r3, java.lang.String r4) {
            r2 = this;
            boolean[] r3 = (boolean[]) r3
            boolean[] r2 = h(r4)
            if (r3 == 0) goto L18
            int r4 = r3.length
            int r0 = r4 + 1
            boolean[] r3 = java.util.Arrays.copyOf(r3, r0)
            r0 = 0
            r1 = 1
            java.lang.System.arraycopy(r2, r0, r3, r4, r1)
            kotlin.jvm.internal.l.d(r3)
            return r3
        L18:
            return r2
    }

    @Override // O4.N
    public final /* bridge */ /* synthetic */ java.lang.Object d(java.lang.String r1) {
            r0 = this;
            boolean[] r0 = h(r1)
            return r0
    }

    @Override // O4.N
    public final void e(android.os.Bundle r1, java.lang.String r2, java.lang.Object r3) {
            r0 = this;
            boolean[] r3 = (boolean[]) r3
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r3 == 0) goto Ld
            r1.putBooleanArray(r2, r3)
            return
        Ld:
            p218k5.f.a(r2, r1)
            return
    }

    @Override // O4.AbstractC1796f
    public final boolean[] g() {
            r0 = this;
            r0 = 0
            boolean[] r0 = new boolean[r0]
            return r0
    }
}
