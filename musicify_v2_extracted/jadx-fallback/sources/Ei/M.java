package Ei;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M implements Ei.O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f3417a;

    public M(java.util.ArrayList r1) {
            r0 = this;
            r0.<init>()
            r0.f3417a = r1
            return
    }

    @Override // Ei.O
    public final boolean a(p087dj.c r2) {
            r1 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.ArrayList r1 = r1.f3417a
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto Le
            goto L2a
        Le:
            java.util.Iterator r1 = r1.iterator()
        L12:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r1.next()
            Ei.I r0 = (Ei.I) r0
            dj.c r0 = r0.c()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto L12
            r1 = 0
            return r1
        L2a:
            r1 = 1
            return r1
    }

    @Override // Ei.J
    @p020ai.InterfaceC2824d
    public final java.util.List<Ei.I> b(p087dj.c r4) {
            r3 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.ArrayList r3 = r3.f3417a
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()
        L10:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L2b
            java.lang.Object r1 = r3.next()
            r2 = r1
            Ei.I r2 = (Ei.I) r2
            dj.c r2 = r2.c()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
            if (r2 == 0) goto L10
            r0.add(r1)
            goto L10
        L2b:
            return r0
    }

    @Override // Ei.O
    public final void c(p087dj.c r3, java.util.ArrayList r4) {
            r2 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.ArrayList r2 = r2.f3417a
            java.util.Iterator r2 = r2.iterator()
        Lb:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L26
            java.lang.Object r0 = r2.next()
            r1 = r0
            Ei.I r1 = (Ei.I) r1
            dj.c r1 = r1.c()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto Lb
            r4.add(r0)
            goto Lb
        L26:
            return
    }

    @Override // Ei.J
    public final java.util.Collection<p087dj.c> s(p087dj.c r2, p308oi.l<? super p087dj.f, java.lang.Boolean> r3) {
            r1 = this;
            java.lang.String r3 = "fqName"
            kotlin.jvm.internal.l.g(r2, r3)
            java.util.ArrayList r1 = r1.f3417a
            bi.u r1 = p042bi.v.Q(r1)
            Ei.K r3 = Ei.K.f3414a
            Fj.x r1 = Fj.t.H(r1, r3)
            Ei.L r3 = new Ei.L
            r0 = 0
            r3.<init>(r2, r0)
            Fj.e r2 = new Fj.e
            r0 = 1
            r2.<init>(r1, r0, r3)
            java.util.List r1 = Fj.t.M(r2)
            java.util.Collection r1 = (java.util.Collection) r1
            return r1
    }
}
