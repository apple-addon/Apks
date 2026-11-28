package Ri;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ei.a0 f18428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ri.C2042v f18429b;

    public r(Ei.a0 r1, Ri.C2042v r2) {
            r0 = this;
            r0.<init>()
            r0.f18428a = r1
            r0.f18429b = r2
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            dj.f r3 = (p087dj.f) r3
            java.lang.String r0 = "accessorName"
            kotlin.jvm.internal.l.g(r3, r0)
            Ei.a0 r0 = r2.f18428a
            dj.f r1 = r0.getName()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto L1a
            java.util.List r2 = Bd.c.l(r0)
            java.util.Collection r2 = (java.util.Collection) r2
            return r2
        L1a:
            Ri.v r2 = r2.f18429b
            java.util.ArrayList r0 = r2.N(r3)
            java.util.ArrayList r2 = r2.O(r3)
            java.util.ArrayList r2 = p042bi.v.u0(r2, r0)
            return r2
    }
}
