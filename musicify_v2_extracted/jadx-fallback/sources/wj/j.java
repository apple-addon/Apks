package wj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements p426uj.Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wj.k f82358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String[] f82359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f82360c;

    public j(wj.k r3, java.lang.String... r4) {
            r2 = this;
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "formatParams"
            kotlin.jvm.internal.l.g(r4, r0)
            r2.<init>()
            r2.f82358a = r3
            r2.f82359b = r4
            wj.b r0 = wj.b.ERROR_TYPE
            java.lang.String r0 = r0.a()
            java.lang.String r3 = r3.a()
            int r1 = r4.length
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r1)
            int r1 = r4.length
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r1)
            java.lang.String r3 = java.lang.String.format(r3, r4)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r4 = 1
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
            java.lang.String r3 = java.lang.String.format(r0, r3)
            r2.f82360c = r3
            return
    }

    @Override // p426uj.Y
    public final java.util.Collection<p426uj.AbstractC6333z> b() {
            r0 = this;
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    @Override // p426uj.Y
    public final Ei.InterfaceC1075h d() {
            r0 = this;
            wj.l r0 = wj.l.f82361a
            r0.getClass()
            wj.a r0 = wj.l.f82363c
            return r0
    }

    @Override // p426uj.Y
    public final boolean e() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p426uj.Y
    public final java.util.List<Ei.g0> getParameters() {
            r0 = this;
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    @Override // p426uj.Y
    public final Bi.m j() {
            r0 = this;
            ai.t r0 = Bi.g.f1454f
            java.lang.Object r0 = r0.getValue()
            Bi.g r0 = (Bi.g) r0
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f82360c
            return r0
    }
}
