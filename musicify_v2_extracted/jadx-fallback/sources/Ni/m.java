package Ni;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements p151gj.i {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13521a = null;

        static {
                gj.l$c$a[] r0 = gj.l.c.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                gj.l$c$a r1 = gj.l.c.a.OVERRIDABLE     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Ni.m.a.f13521a = r0
                return
        }
    }

    public m() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p151gj.i
    public final gj.i.a a() {
            r0 = this;
            gj.i$a r0 = gj.i.a.SUCCESS_ONLY
            return r0
    }

    @Override // p151gj.i
    public final gj.i.b b(Ei.InterfaceC1068a r5, Ei.InterfaceC1068a r6, Ei.InterfaceC1072e r7) {
            r4 = this;
            r4 = 0
            r7 = 1
            java.lang.String r0 = "superDescriptor"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "subDescriptor"
            kotlin.jvm.internal.l.g(r6, r0)
            boolean r0 = r6 instanceof Pi.e
            if (r0 == 0) goto Lf9
            r0 = r6
            Pi.e r0 = (Pi.e) r0
            java.util.List r1 = r0.getTypeParameters()
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L21
            goto Lf9
        L21:
            gj.l$c r1 = p151gj.l.i(r5, r6)
            r2 = 0
            if (r1 == 0) goto L2d
            gj.l$c$a r1 = r1.b()
            goto L2e
        L2d:
            r1 = r2
        L2e:
            if (r1 == 0) goto L33
            gj.i$b r4 = gj.i.b.UNKNOWN
            return r4
        L33:
            java.util.List r1 = r0.g()
            java.lang.String r3 = "getValueParameters(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            bi.u r1 = p042bi.v.Q(r1)
            Ni.l r3 = Ni.C1686l.f13520a
            Fj.x r1 = Fj.t.H(r1, r3)
            uj.z r3 = r0.f6354g
            kotlin.jvm.internal.l.d(r3)
            Fj.f r1 = Fj.t.K(r1, r3)
            Hi.W r0 = r0.f6356j
            if (r0 == 0) goto L59
            uj.z r2 = r0.getType()
        L59:
            java.util.List r0 = p042bi.o.u(r2)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            bi.u r0 = p042bi.v.Q(r0)
            r2 = 2
            Fj.i[] r2 = new Fj.i[r2]
            r2[r4] = r1
            r2[r7] = r0
            Fj.i r0 = p042bi.n.L(r2)
            Ec.a r1 = new Ec.a
            r1.<init>(r7)
            Fj.f r0 = Fj.p.v(r0, r1)
            Fj.f$a r1 = new Fj.f$a
            r1.<init>(r0)
        L7c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L9f
            java.lang.Object r0 = r1.next()
            uj.z r0 = (p426uj.AbstractC6333z) r0
            java.util.List r2 = r0.y()
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L7c
            uj.o0 r0 = r0.K0()
            boolean r0 = r0 instanceof Si.i
            if (r0 != 0) goto L7c
            gj.i$b r4 = gj.i.b.UNKNOWN
            return r4
        L9f:
            Si.g r0 = new Si.g
            r0.<init>()
            uj.k0 r0 = p426uj.k0.e(r0)
            Ei.l r5 = r5.b(r0)
            Ei.a r5 = (Ei.InterfaceC1068a) r5
            if (r5 != 0) goto Lb3
            gj.i$b r4 = gj.i.b.UNKNOWN
            return r4
        Lb3:
            boolean r0 = r5 instanceof Ei.a0
            if (r0 == 0) goto Lda
            r0 = r5
            Ei.a0 r0 = (Ei.a0) r0
            java.util.List r1 = r0.getTypeParameters()
            java.lang.String r2 = "getTypeParameters(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto Lda
            Ei.v$a r5 = r0.F0()
            Ei.v$a r5 = r5.d()
            Ei.v r5 = r5.build()
            kotlin.jvm.internal.l.d(r5)
        Lda:
            gj.l r0 = p151gj.l.f58877e
            gj.l$c r4 = r0.n(r5, r6, r4)
            gj.l$c$a r4 = r4.b()
            java.lang.String r5 = "getResult(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            int[] r5 = Ni.m.a.f13521a
            int r4 = r4.ordinal()
            r4 = r5[r4]
            if (r4 != r7) goto Lf6
            gj.i$b r4 = gj.i.b.OVERRIDABLE
            return r4
        Lf6:
            gj.i$b r4 = gj.i.b.UNKNOWN
            return r4
        Lf9:
            gj.i$b r4 = gj.i.b.UNKNOWN
            return r4
    }
}
