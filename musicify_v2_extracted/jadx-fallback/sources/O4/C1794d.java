package O4;

/* JADX INFO: renamed from: O4.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1794d extends O4.AbstractC1796f<java.util.List<? extends java.lang.Boolean>> {
    @Override // O4.N
    public final java.lang.Object a(java.lang.String r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r1 = "bundle"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "key"
            kotlin.jvm.internal.l.g(r2, r1)
            boolean r1 = r3.containsKey(r2)
            r0 = 0
            if (r1 == 0) goto L27
            boolean r1 = p218k5.b.d(r2, r3)
            if (r1 == 0) goto L18
            goto L27
        L18:
            boolean[] r1 = r3.getBooleanArray(r2)
            if (r1 == 0) goto L23
            java.util.List r1 = p042bi.n.n0(r1)
            return r1
        L23:
            B3.h.n(r2)
            throw r0
        L27:
            return r0
    }

    @Override // O4.N
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = "List<Boolean>"
            return r0
    }

    @Override // O4.N
    public final java.lang.Object c(java.lang.Object r1, java.lang.String r2) {
            r0 = this;
            java.util.List r1 = (java.util.List) r1
            O4.e r0 = O4.N.l
            if (r1 == 0) goto L17
            java.util.Collection r1 = (java.util.Collection) r1
            java.lang.Object r0 = r0.d(r2)
            java.util.List r0 = Bd.c.l(r0)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r0 = p042bi.v.u0(r0, r1)
            return r0
        L17:
            java.lang.Object r0 = r0.d(r2)
            java.util.List r0 = Bd.c.l(r0)
            return r0
    }

    @Override // O4.N
    public final java.lang.Object d(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r1, r0)
            O4.e r0 = O4.N.l
            java.lang.Object r0 = r0.d(r1)
            java.util.List r0 = Bd.c.l(r0)
            return r0
    }

    @Override // O4.N
    public final void e(android.os.Bundle r1, java.lang.String r2, java.lang.Object r3) {
            r0 = this;
            java.util.List r3 = (java.util.List) r3
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r3 == 0) goto L13
            java.util.Collection r3 = (java.util.Collection) r3
            boolean[] r0 = p042bi.v.I0(r3)
            r1.putBooleanArray(r2, r0)
            return
        L13:
            p218k5.f.a(r2, r1)
            return
    }

    @Override // O4.AbstractC1796f
    public final /* bridge */ /* synthetic */ java.util.List<? extends java.lang.Boolean> g() {
            r0 = this;
            bi.x r0 = p042bi.x.f36258a
            return r0
    }
}
