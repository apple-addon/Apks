package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D extends hk.AbstractC5020b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final gk.l f59269g;

    public D(gk.AbstractC5005c r2, gk.l r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3, r4)
            r1.f59269g = r3
            java.io.Serializable r1 = r1.f3470c
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.String r2 = "primitive"
            r1.add(r2)
            return
    }

    @Override // ek.a
    public final int v0(p088dk.e r1) {
            r0 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 0
            return r0
    }

    @Override // hk.AbstractC5020b
    public final gk.l x(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "primitive"
            if (r2 != r0) goto Lc
            gk.l r1 = r1.f59269g
            return r1
        Lc:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "This input can only handle primitives with 'primitive' tag"
            r1.<init>(r2)
            throw r1
    }

    @Override // hk.AbstractC5020b
    public final gk.l z() {
            r0 = this;
            gk.l r0 = r0.f59269g
            return r0
    }
}
