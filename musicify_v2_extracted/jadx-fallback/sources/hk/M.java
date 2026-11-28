package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M extends hk.I {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f59283H;
    public final gk.y l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final java.util.List<java.lang.String> f59284x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f59285y;

    public M(gk.AbstractC5005c r3, gk.y r4) {
            r2 = this;
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 12
            r1 = 0
            r2.<init>(r3, r4, r1, r0)
            r2.l = r4
            java.util.Map<java.lang.String, gk.l> r3 = r4.f58943a
            java.util.Set r3 = r3.keySet()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.List r3 = p042bi.v.M0(r3)
            r2.f59284x = r3
            int r3 = r3.size()
            int r3 = r3 * 2
            r2.f59285y = r3
            r3 = -1
            r2.f59283H = r3
            return
    }

    @Override // hk.I
    public final gk.y F() {
            r0 = this;
            gk.y r0 = r0.l
            return r0
    }

    @Override // hk.I, hk.AbstractC5020b, ek.a, ek.b
    public final void c(p088dk.e r1) {
            r0 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // hk.I, Ei.q0
    public final java.lang.String r(p088dk.e r2, int r3) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            int r3 = r3 / 2
            java.util.List<java.lang.String> r1 = r1.f59284x
            java.lang.Object r1 = r1.get(r3)
            java.lang.String r1 = (java.lang.String) r1
            return r1
    }

    @Override // hk.I, ek.a
    public final int v0(p088dk.e r2) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            int r2 = r1.f59283H
            int r0 = r1.f59285y
            int r0 = r0 + (-1)
            if (r2 >= r0) goto L12
            int r2 = r2 + 1
            r1.f59283H = r2
            return r2
        L12:
            r1 = -1
            return r1
    }

    @Override // hk.I, hk.AbstractC5020b
    public final gk.l x(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r1.f59283H
            int r0 = r0 % 2
            if (r0 != 0) goto L10
            gk.B r1 = gk.m.c(r2)
            return r1
        L10:
            gk.y r1 = r1.l
            java.lang.Object r1 = p042bi.H.q(r2, r1)
            gk.l r1 = (gk.l) r1
            return r1
    }

    @Override // hk.I, hk.AbstractC5020b
    public final gk.l z() {
            r0 = this;
            gk.y r0 = r0.l
            return r0
    }
}
