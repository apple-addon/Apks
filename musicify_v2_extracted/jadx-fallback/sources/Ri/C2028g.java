package Ri;

/* JADX INFO: renamed from: Ri.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2028g implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f18384b;

    public /* synthetic */ C2028g(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18383a = r2
            r0.f18384b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r5 = this;
            int r0 = r5.f18383a
            switch(r0) {
                case 0: goto Laa;
                default: goto L5;
            }
        L5:
            java.lang.Object r5 = r5.f18384b
            sj.j$c r5 = (sj.j.c) r5
            r5.getClass()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            sj.j r5 = r5.f75750d
            sj.j$b r1 = r5.f75722H
            java.util.List r1 = r1.l()
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Iterator r1 = r1.iterator()
        L1f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L57
            java.lang.Object r2 = r1.next()
            uj.z r2 = (p426uj.AbstractC6333z) r2
            nj.l r2 = r2.l()
            r3 = 3
            r4 = 0
            java.util.Collection r2 = nj.o.a.a(r2, r4, r3)
            java.util.Iterator r2 = r2.iterator()
        L39:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L1f
            java.lang.Object r3 = r2.next()
            Ei.k r3 = (Ei.InterfaceC1078k) r3
            boolean r4 = r3 instanceof Ei.a0
            if (r4 != 0) goto L4d
            boolean r4 = r3 instanceof Ei.U
            if (r4 == 0) goto L39
        L4d:
            Ei.b r3 = (Ei.InterfaceC1069b) r3
            dj.f r3 = r3.getName()
            r0.add(r3)
            goto L39
        L57:
            Yi.b r1 = r5.f75733e
            java.util.List<Yi.h> r2 = r1.f27041Q
            java.lang.String r3 = "getFunctionList(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L66:
            boolean r3 = r2.hasNext()
            qj.n r4 = r5.f75739x
            if (r3 == 0) goto L80
            java.lang.Object r3 = r2.next()
            Yi.h r3 = (Yi.h) r3
            aj.c r4 = r4.f74462b
            int r3 = r3.f27173f
            dj.f r3 = p348qj.F.b(r4, r3)
            r0.add(r3)
            goto L66
        L80:
            java.util.List<Yi.m> r5 = r1.f27042T
            java.lang.String r1 = "getPropertyList(...)"
            kotlin.jvm.internal.l.f(r5, r1)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L8d:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto La5
            java.lang.Object r1 = r5.next()
            Yi.m r1 = (Yi.m) r1
            aj.c r2 = r4.f74462b
            int r1 = r1.f27237f
            dj.f r1 = p348qj.F.b(r2, r1)
            r0.add(r1)
            goto L8d
        La5:
            java.util.LinkedHashSet r5 = p042bi.L.u(r0, r0)
            return r5
        Laa:
            java.lang.Object r5 = r5.f18384b
            Ri.i r5 = (Ri.C2030i) r5
            dj.c r0 = r5.c()
            Ui.a r1 = r5.f18389b
            if (r0 != 0) goto Lc5
            wj.k r5 = wj.k.NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION
            java.lang.String r0 = r1.toString()
            java.lang.String[] r0 = new java.lang.String[]{r0}
            wj.i r5 = wj.l.c(r5, r0)
            goto L102
        Lc5:
            Qi.i r5 = r5.f18388a
            Qi.c r2 = r5.f15907a
            Hi.N r2 = r2.f15887o
            Bi.m r2 = r2.f6405d
            Ei.e r2 = Di.d.b(r0, r2)
            if (r2 != 0) goto Lfe
            Ki.t r1 = r1.p()
            Qi.c r5 = r5.f15907a
            sa.d r2 = r5.f15884k
            Ei.e r2 = r2.d(r1)
            if (r2 != 0) goto Lfe
            dj.b r1 = new dj.b
            dj.c r2 = r0.b()
            dj.d r0 = r0.f56897a
            dj.f r0 = r0.f()
            r1.<init>(r2, r0)
            Wi.m r0 = r5.f15877d
            qj.l r0 = r0.c()
            Ei.H r0 = r0.l
            Hi.N r5 = r5.f15887o
            Ei.e r2 = Ei.C1087u.c(r5, r1, r0)
        Lfe:
            uj.H r5 = r2.m()
        L102:
            return r5
    }
}
