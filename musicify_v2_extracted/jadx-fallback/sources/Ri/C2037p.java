package Ri;

/* JADX INFO: renamed from: Ri.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2037p implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ri.C2042v f18425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qi.i f18426b;

    public C2037p(Qi.i r1, Ri.C2042v r2) {
            r0 = this;
            r0.<init>()
            r0.f18425a = r2
            r0.f18426b = r1
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            r2 = r7
            dj.f r2 = (p087dj.f) r2
            java.lang.String r7 = "name"
            kotlin.jvm.internal.l.g(r2, r7)
            Ri.v r7 = r6.f18425a
            tj.i<java.util.Set<dj.f>> r0 = r7.f18437r
            java.lang.Object r0 = r0.invoke()
            java.util.Set r0 = (java.util.Set) r0
            boolean r0 = r0.contains(r2)
            r1 = 0
            Ei.e r3 = r7.f18433n
            Qi.i r6 = r6.f18426b
            if (r0 == 0) goto L7e
            Qi.c r7 = r6.f15907a
            dj.b r0 = p232kj.d.f(r3)
            kotlin.jvm.internal.l.d(r0)
            dj.b r0 = r0.d(r2)
            Ji.d r7 = r7.f15875b
            r7.getClass()
            dj.c r2 = r0.f56894b
            dj.d r2 = r2.f56897a
            java.lang.String r2 = r2.f56900a
            r4 = 46
            r5 = 36
            java.lang.String r2 = Gj.w.C(r2, r4, r5)
            dj.c r0 = r0.f56893a
            dj.d r5 = r0.f56897a
            boolean r5 = r5.c()
            if (r5 == 0) goto L48
            goto L5e
        L48:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            dj.d r0 = r0.f56897a
            java.lang.String r0 = r0.f56900a
            r5.append(r0)
            r5.append(r4)
            r5.append(r2)
            java.lang.String r2 = r5.toString()
        L5e:
            java.lang.Object r7 = r7.f9410a
            java.lang.ClassLoader r7 = (java.lang.ClassLoader) r7
            java.lang.Class r7 = Ji.e.i(r7, r2)
            if (r7 == 0) goto L6e
            Ki.t r0 = new Ki.t
            r0.<init>(r7)
            goto L6f
        L6e:
            r0 = r1
        L6f:
            if (r0 == 0) goto Lfd
            Ri.n r7 = new Ri.n
            r7.<init>(r6, r3, r0, r1)
            Qi.c r6 = r6.f15907a
            Ni.p r6 = r6.f15891s
            r6.getClass()
            return r7
        L7e:
            tj.i<java.util.Set<dj.f>> r0 = r7.f18438s
            java.lang.Object r0 = r0.invoke()
            java.util.Set r0 = (java.util.Set) r0
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto Lc3
            ci.b r7 = Bd.c.i()
            Qi.c r0 = r6.f15907a
            lj.d r0 = r0.f15895x
            r0.d(r3, r2, r7, r6)
            ci.b r6 = Bd.c.d(r7)
            int r7 = r6.d()
            if (r7 == 0) goto Lfd
            r0 = 1
            if (r7 != r0) goto Lab
            java.lang.Object r6 = p042bi.v.z0(r6)
            Ei.e r6 = (Ei.InterfaceC1072e) r6
            return r6
        Lab:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Multiple classes with same name are generated: "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        Lc3:
            tj.i<java.util.Map<dj.f, Ui.n>> r0 = r7.f18439t
            java.lang.Object r0 = r0.invoke()
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r0 = r0.get(r2)
            Ui.n r0 = (Ui.n) r0
            if (r0 == 0) goto Lfd
            Qi.c r1 = r6.f15907a
            tj.c r1 = r1.f15874a
            Hi.b r3 = new Hi.b
            r4 = 1
            r3.<init>(r7, r4)
            r1.getClass()
            r4 = r3
            tj.c$h r3 = new tj.c$h
            r3.<init>(r1, r4)
            Qi.c r1 = r6.f15907a
            r4 = r0
            tj.c r0 = r1.f15874a
            Qi.f r6 = D1.v.i(r6, r4)
            Ji.k r1 = r1.f15883j
            Ji.k$a r5 = r1.a(r4)
            Ei.e r1 = r7.f18433n
            r4 = r6
            Hi.z r6 = Hi.C1226z.U(r0, r1, r2, r3, r4, r5)
            return r6
        Lfd:
            return r1
    }
}
