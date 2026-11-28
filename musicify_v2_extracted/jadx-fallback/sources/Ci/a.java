package Ci;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Gi.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p408tj.c f2173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Hi.N f2174b;

    public a(p408tj.c r2, Hi.N r3) {
            r1 = this;
            java.lang.String r0 = "module"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f2173a = r2
            r1.f2174b = r3
            return
    }

    @Override // Gi.b
    public final boolean a(p087dj.c r2, p087dj.f r3) {
            r1 = this;
            java.lang.String r1 = "packageFqName"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "name"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = r3.e()
            java.lang.String r3 = "asString(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            java.lang.String r3 = "Function"
            r0 = 0
            boolean r3 = Gj.w.E(r1, r3, r0)
            if (r3 != 0) goto L34
            java.lang.String r3 = "KFunction"
            boolean r3 = Gj.w.E(r1, r3, r0)
            if (r3 != 0) goto L34
            java.lang.String r3 = "SuspendFunction"
            boolean r3 = Gj.w.E(r1, r3, r0)
            if (r3 != 0) goto L34
            java.lang.String r3 = "KSuspendFunction"
            boolean r3 = Gj.w.E(r1, r3, r0)
            if (r3 == 0) goto L3e
        L34:
            Ci.g r3 = Ci.g.f2190c
            Ci.g$a r1 = r3.a(r2, r1)
            if (r1 == 0) goto L3e
            r1 = 1
            return r1
        L3e:
            return r0
    }

    @Override // Gi.b
    public final java.util.Collection<Ei.InterfaceC1072e> b(p087dj.c r1) {
            r0 = this;
            java.lang.String r0 = "packageFqName"
            kotlin.jvm.internal.l.g(r1, r0)
            bi.z r0 = p042bi.z.f36260a
            return r0
    }

    @Override // Gi.b
    public final Ei.InterfaceC1072e c(p087dj.b r6) {
            r5 = this;
            java.lang.String r0 = "classId"
            kotlin.jvm.internal.l.g(r6, r0)
            boolean r0 = r6.f56895c
            if (r0 != 0) goto L89
            boolean r0 = r6.g()
            if (r0 == 0) goto L11
            goto L89
        L11:
            dj.c r0 = r6.f56894b
            dj.d r0 = r0.f56897a
            java.lang.String r0 = r0.f56900a
            r1 = 0
            java.lang.String r2 = "Function"
            boolean r1 = Gj.A.F(r0, r2, r1)
            if (r1 != 0) goto L21
            goto L89
        L21:
            Ci.g r1 = Ci.g.f2190c
            dj.c r6 = r6.f56893a
            Ci.g$a r0 = r1.a(r6, r0)
            if (r0 != 0) goto L2c
            goto L89
        L2c:
            Hi.N r1 = r5.f2174b
            Ei.P r6 = r1.o0(r6)
            java.util.List r6 = r6.f0()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r6 = r6.iterator()
        L41:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L53
            java.lang.Object r2 = r6.next()
            boolean r3 = r2 instanceof Bi.c
            if (r3 == 0) goto L41
            r1.add(r2)
            goto L41
        L53:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r2 = r1.iterator()
        L5c:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L6e
            java.lang.Object r3 = r2.next()
            boolean r4 = r3 instanceof Bi.h
            if (r4 == 0) goto L5c
            r6.add(r3)
            goto L5c
        L6e:
            java.lang.Object r6 = p042bi.v.d0(r6)
            Bi.h r6 = (Bi.h) r6
            if (r6 == 0) goto L77
            goto L7d
        L77:
            java.lang.Object r6 = p042bi.v.b0(r1)
            Bi.c r6 = (Bi.c) r6
        L7d:
            Ci.b r1 = new Ci.b
            tj.c r5 = r5.f2173a
            Ci.f r2 = r0.f2193a
            int r0 = r0.f2194b
            r1.<init>(r5, r6, r2, r0)
            return r1
        L89:
            r5 = 0
            return r5
    }
}
