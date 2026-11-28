package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L extends hk.AbstractC5023e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.ArrayList<gk.l> f59282g;

    public L(gk.AbstractC5005c r2, p308oi.l<? super gk.l, kotlin.Unit> r3) {
            r1 = this;
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "nodeConsumer"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f59282g = r2
            return
    }

    @Override // hk.AbstractC5023e
    public final gk.l C() {
            r1 = this;
            gk.d r0 = new gk.d
            java.util.ArrayList<gk.l> r1 = r1.f59282g
            r0.<init>(r1)
            return r0
    }

    @Override // hk.AbstractC5023e
    public final void F(gk.l r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r2, r0)
            int r3 = java.lang.Integer.parseInt(r3)
            java.util.ArrayList<gk.l> r1 = r1.f59282g
            r1.add(r3, r2)
            return
    }

    @Override // hk.AbstractC5023e, I.Q0
    public final java.lang.String b(p088dk.e r1, int r2) {
            r0 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = java.lang.String.valueOf(r2)
            return r0
    }
}
