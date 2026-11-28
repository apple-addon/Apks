package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f6470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f6471c;

    public /* synthetic */ a0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f6469a = r2
            r0.f6470b = r1
            r0.f6471c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r9 = this;
            java.lang.String r0 = "getKind(...)"
            java.lang.Object r1 = r9.f6471c
            java.lang.Object r2 = r9.f6470b
            int r9 = r9.f6469a
            switch(r9) {
                case 0: goto Lac;
                default: goto Lb;
            }
        Lb:
            yi.y$a r2 = (p503yi.C6951y.a) r2
            Ei.e r9 = r2.b()
            uj.Y r9 = r9.i()
            java.util.Collection r9 = r9.b()
            java.lang.String r3 = "getSupertypes(...)"
            kotlin.jvm.internal.l.f(r9, r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r9.size()
            r3.<init>(r4)
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
        L2d:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto L4d
            java.lang.Object r4 = r9.next()
            uj.z r4 = (p426uj.AbstractC6333z) r4
            yi.e0 r5 = new yi.e0
            kotlin.jvm.internal.l.d(r4)
            yi.s r6 = new yi.s
            r7 = r1
            yi.y r7 = (p503yi.C6951y) r7
            r6.<init>(r4, r2, r7)
            r5.<init>(r4, r6)
            r3.add(r5)
            goto L2d
        L4d:
            Ei.e r9 = r2.b()
            dj.f r1 = Bi.m.f1460e
            dj.d r1 = Bi.s.a.f1519a
            boolean r1 = Bi.m.b(r9, r1)
            if (r1 != 0) goto La7
            dj.d r1 = Bi.s.a.f1521b
            boolean r9 = Bi.m.b(r9, r1)
            if (r9 == 0) goto L64
            goto La7
        L64:
            boolean r9 = r3.isEmpty()
            if (r9 == 0) goto L6b
            goto L91
        L6b:
            java.util.Iterator r9 = r3.iterator()
        L6f:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L91
            java.lang.Object r1 = r9.next()
            yi.e0 r1 = (p503yi.e0) r1
            uj.z r1 = r1.f85726a
            Ei.e r1 = p151gj.h.c(r1)
            Ei.f r1 = r1.getKind()
            kotlin.jvm.internal.l.f(r1, r0)
            Ei.f r4 = Ei.EnumC1073f.INTERFACE
            if (r1 == r4) goto L6f
            Ei.f r4 = Ei.EnumC1073f.ANNOTATION_CLASS
            if (r1 != r4) goto La7
            goto L6f
        L91:
            yi.e0 r9 = new yi.e0
            Ei.e r0 = r2.b()
            Bi.m r0 = p232kj.d.e(r0)
            uj.H r0 = r0.e()
            yi.t r1 = p503yi.C6946t.f85790a
            r9.<init>(r0, r1)
            r3.add(r9)
        La7:
            java.util.List r9 = B3.h.h(r3)
            return r9
        Lac:
            r9 = r0
            Hi.b0 r0 = new Hi.b0
            r4 = r2
            Hi.b0 r4 = (Hi.b0) r4
            r2 = r1
            tj.l r1 = r4.f6476g0
            r3 = r2
            Ei.d r3 = (Ei.InterfaceC1071d) r3
            Fi.g r5 = r3.getAnnotations()
            Ei.b$a r6 = r3.getKind()
            kotlin.jvm.internal.l.f(r6, r9)
            Ei.f0 r9 = r4.f6477h0
            Ei.b0 r7 = r9.h()
            java.lang.String r2 = "getSource(...)"
            kotlin.jvm.internal.l.f(r7, r2)
            Ei.f0 r2 = r4.f6477h0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            Hi.b0$a r1 = Hi.b0.f6474k0
            r1.getClass()
            Ei.e r1 = r9.r()
            r2 = 0
            if (r1 != 0) goto Le1
            r1 = r2
            goto Le9
        Le1:
            uj.H r1 = r9.H()
            uj.k0 r1 = p426uj.k0.d(r1)
        Le9:
            if (r1 != 0) goto Led
            r0 = r2
            goto L13e
        Led:
            Ei.X r5 = r3.L()
            if (r5 == 0) goto Lf7
            Hi.f r2 = r5.b(r1)
        Lf7:
            java.util.List r3 = r3.w0()
            java.lang.String r5 = "getContextReceiverParameters(...)"
            kotlin.jvm.internal.l.f(r3, r5)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            r5 = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r6 = 10
            int r6 = p042bi.p.A(r5, r6)
            r3.<init>(r6)
            java.util.Iterator r5 = r5.iterator()
        L112:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L126
            java.lang.Object r6 = r5.next()
            Ei.X r6 = (Ei.X) r6
            Hi.f r6 = r6.b(r1)
            r3.add(r6)
            goto L112
        L126:
            java.util.List r1 = r9.n()
            java.util.List r5 = r4.g()
            uj.z r6 = r4.f6354g
            kotlin.jvm.internal.l.d(r6)
            Ei.B r7 = Ei.B.FINAL
            Ei.r r8 = r9.getVisibility()
            r4 = r1
            r1 = 0
            r0.Q0(r1, r2, r3, r4, r5, r6, r7, r8)
        L13e:
            return r0
    }
}
