package Fi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f4452b;

    public /* synthetic */ j(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f4451a = r2
            r0.f4452b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r7 = this;
            int r0 = r7.f4451a
            switch(r0) {
                case 0: goto L113;
                case 1: goto L10a;
                default: goto L5;
            }
        L5:
            java.lang.Object r7 = r7.f4452b
            yi.V r7 = (p503yi.V) r7
            Ei.Q r0 = r7.g()
            boolean r1 = r0 instanceof Ei.X
            yi.p<?> r2 = r7.f85686a
            if (r1 == 0) goto L58
            Ei.b r1 = r2.r()
            Ei.X r1 = p503yi.p0.g(r1)
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            if (r1 == 0) goto L58
            Ei.b r1 = r2.r()
            Ei.b$a r1 = r1.getKind()
            Ei.b$a r3 = Ei.InterfaceC1069b.a.FAKE_OVERRIDE
            if (r1 != r3) goto L58
            Ei.b r7 = r2.r()
            Ei.k r7 = r7.d()
            java.lang.String r1 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            kotlin.jvm.internal.l.e(r7, r1)
            Ei.e r7 = (Ei.InterfaceC1072e) r7
            java.lang.Class r7 = p503yi.p0.k(r7)
            if (r7 == 0) goto L44
            goto L109
        L44:
            yi.h0 r7 = new yi.h0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Cannot determine receiver Java type of inherited declaration: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r7.<init>(r0)
            throw r7
        L58:
            zi.h r0 = r2.n()
            boolean r1 = r0 instanceof p523zi.l
            java.lang.String r3 = "Expected at least 1 type for compound type"
            r4 = 1
            r5 = 0
            int r7 = r7.f85687b
            if (r1 == 0) goto Lca
            boolean r1 = r2.u()
            if (r1 == 0) goto L90
            zi.l r0 = (p523zi.l) r0
            int r7 = r7 + r4
            ui.f r7 = r0.d(r7)
            ui.f r1 = r0.d(r5)
            int r1 = r1.f76977b
            int r1 = r1 + r4
            zi.h<M extends java.lang.reflect.Member> r0 = r0.f87568b
            java.util.List r0 = r0.b()
            ui.f r2 = new ui.f
            int r6 = r7.f76976a
            int r6 = r6 - r1
            int r7 = r7.f76977b
            int r7 = r7 - r1
            r2.<init>(r6, r7, r4)
            java.util.List r7 = p042bi.v.C0(r0, r2)
            goto La0
        L90:
            zi.l r0 = (p523zi.l) r0
            ui.f r7 = r0.d(r7)
            zi.h<M extends java.lang.reflect.Member> r0 = r0.f87568b
            java.util.List r0 = r0.b()
            java.util.List r7 = p042bi.v.C0(r0, r7)
        La0:
            java.util.Collection r7 = (java.util.Collection) r7
            java.lang.reflect.Type[] r0 = new java.lang.reflect.Type[r5]
            java.lang.Object[] r7 = r7.toArray(r0)
            java.lang.reflect.Type[] r7 = (java.lang.reflect.Type[]) r7
            int r0 = r7.length
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r0)
            java.lang.reflect.Type[] r7 = (java.lang.reflect.Type[]) r7
            int r0 = r7.length
            if (r0 == 0) goto Lc4
            if (r0 == r4) goto Lbd
            yi.V$a r0 = new yi.V$a
            r0.<init>(r7)
        Lbb:
            r7 = r0
            goto L109
        Lbd:
            java.lang.Object r7 = p042bi.n.f0(r7)
            java.lang.reflect.Type r7 = (java.lang.reflect.Type) r7
            goto L109
        Lc4:
            ni.c r7 = new ni.c
            r7.<init>(r3)
            throw r7
        Lca:
            boolean r1 = r0 instanceof zi.l.b
            if (r1 == 0) goto Lff
            zi.l$b r0 = (zi.l.b) r0
            java.util.ArrayList r0 = r0.f87579d
            java.lang.Object r7 = r0.get(r7)
            java.util.Collection r7 = (java.util.Collection) r7
            java.lang.Class[] r0 = new java.lang.Class[r5]
            java.lang.Object[] r7 = r7.toArray(r0)
            java.lang.Class[] r7 = (java.lang.Class[]) r7
            int r0 = r7.length
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r0)
            java.lang.reflect.Type[] r7 = (java.lang.reflect.Type[]) r7
            int r0 = r7.length
            if (r0 == 0) goto Lf9
            if (r0 == r4) goto Lf2
            yi.V$a r0 = new yi.V$a
            r0.<init>(r7)
            goto Lbb
        Lf2:
            java.lang.Object r7 = p042bi.n.f0(r7)
            java.lang.reflect.Type r7 = (java.lang.reflect.Type) r7
            goto L109
        Lf9:
            ni.c r7 = new ni.c
            r7.<init>(r3)
            throw r7
        Lff:
            java.util.List r0 = r0.b()
            java.lang.Object r7 = r0.get(r7)
            java.lang.reflect.Type r7 = (java.lang.reflect.Type) r7
        L109:
            return r7
        L10a:
            java.lang.Object r7 = r7.f4452b
            ij.q r7 = (p190ij.q) r7
            r7.getClass()
            r7 = 0
            throw r7
        L113:
            java.lang.Object r7 = r7.f4452b
            Fi.k r7 = (Fi.k) r7
            Bi.m r0 = r7.f4453a
            dj.c r7 = r7.f4454b
            Ei.e r7 = r0.j(r7)
            uj.H r7 = r7.m()
            return r7
    }
}
