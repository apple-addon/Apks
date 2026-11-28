package Hi;

/* JADX INFO: renamed from: Hi.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1203b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f6473b;

    public /* synthetic */ C1203b(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f6472a = r2
            r0.f6473b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f6472a
            switch(r0) {
                case 0: goto L30;
                case 1: goto L1d;
                default: goto L5;
            }
        L5:
            java.lang.Object r2 = r2.f6473b
            yi.y r2 = (p503yi.C6951y) r2
            Ei.e r0 = r2.B()
            nj.l r0 = r0.j0()
            java.lang.String r1 = "getStaticScope(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            yi.E$c r1 = yi.E.c.DECLARED
            java.util.Collection r2 = r2.r(r0, r1)
            return r2
        L1d:
            java.lang.Object r2 = r2.f6473b
            Ri.v r2 = (Ri.C2042v) r2
            java.util.Set r0 = r2.a()
            java.util.Set r2 = r2.c()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.LinkedHashSet r2 = p042bi.L.u(r0, r2)
            return r2
        L30:
            nj.h r0 = new nj.h
            java.lang.Object r2 = r2.f6473b
            Hi.d r2 = (Hi.AbstractC1205d) r2
            nj.l r2 = r2.W()
            r0.<init>(r2)
            return r0
    }
}
