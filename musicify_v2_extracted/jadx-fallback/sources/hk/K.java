package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K extends hk.AbstractC5020b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final gk.C5006d f59279g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f59280h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f59281j;

    public K(gk.AbstractC5005c r2, gk.C5006d r3) {
            r1 = this;
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            r1.<init>(r2, r3, r0)
            r1.f59279g = r3
            java.util.List<gk.l> r2 = r3.f58903a
            int r2 = r2.size()
            r1.f59280h = r2
            r2 = -1
            r1.f59281j = r2
            return
    }

    @Override // Ei.q0
    public final java.lang.String r(p088dk.e r1, int r2) {
            r0 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = java.lang.String.valueOf(r2)
            return r0
    }

    @Override // ek.a
    public final int v0(p088dk.e r2) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            int r2 = r1.f59281j
            int r0 = r1.f59280h
            int r0 = r0 + (-1)
            if (r2 >= r0) goto L12
            int r2 = r2 + 1
            r1.f59281j = r2
            return r2
        L12:
            r1 = -1
            return r1
    }

    @Override // hk.AbstractC5020b
    public final gk.l x(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r2, r0)
            int r2 = java.lang.Integer.parseInt(r2)
            gk.d r1 = r1.f59279g
            java.util.List<gk.l> r1 = r1.f58903a
            java.lang.Object r1 = r1.get(r2)
            gk.l r1 = (gk.l) r1
            return r1
    }

    @Override // hk.AbstractC5020b
    public final gk.l z() {
            r0 = this;
            gk.d r0 = r0.f59279g
            return r0
    }
}
