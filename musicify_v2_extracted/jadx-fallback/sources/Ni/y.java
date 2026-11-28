package Ni;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f13552b;

    public /* synthetic */ y(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f13551a = r2
            r0.f13552b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r5 = this;
            int r0 = r5.f13551a
            switch(r0) {
                case 0: goto L93;
                case 1: goto Lf;
                default: goto L5;
            }
        L5:
            r0 = 1
            java.lang.Object r5 = r5.f13552b
            yi.a0$b r5 = (yi.a0.b) r5
            zi.h r5 = p503yi.b0.a(r5, r0)
            return r5
        Lf:
            java.lang.Object r5 = r5.f13552b
            sj.j r5 = (p388sj.j) r5
            r5.getClass()
            Ei.B r0 = Ei.B.SEALED
            bi.x r1 = p042bi.x.f36258a
            Ei.B r2 = r5.f75737j
            if (r2 == r0) goto L1f
            goto L92
        L1f:
            Yi.b r3 = r5.f75733e
            java.util.List<java.lang.Integer> r3 = r3.f27045W
            kotlin.jvm.internal.l.d(r3)
            r4 = r3
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L61
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r3.iterator()
        L3a:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L92
            java.lang.Object r2 = r0.next()
            java.lang.Integer r2 = (java.lang.Integer) r2
            qj.n r3 = r5.f75739x
            qj.l r4 = r3.f74461a
            kotlin.jvm.internal.l.d(r2)
            int r2 = r2.intValue()
            aj.c r3 = r3.f74462b
            dj.b r2 = p348qj.F.a(r3, r2)
            Ei.e r2 = r4.b(r2)
            if (r2 == 0) goto L3a
            r1.add(r2)
            goto L3a
        L61:
            if (r2 == r0) goto L64
            goto L92
        L64:
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            Ei.k r1 = r5.f75725Q
            boolean r2 = r1 instanceof Ei.I
            if (r2 == 0) goto L79
            Ei.I r1 = (Ei.I) r1
            nj.l r1 = r1.l()
            r2 = 0
            p151gj.b.h1(r5, r0, r1, r2)
        L79:
            nj.l r1 = r5.S()
            java.lang.String r2 = "getUnsubstitutedInnerClassesScope(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r2 = 1
            p151gj.b.h1(r5, r0, r1, r2)
            gj.a r5 = new gj.a
            r5.<init>()
            java.util.List r5 = p042bi.v.E0(r0, r5)
            r1 = r5
            java.util.Collection r1 = (java.util.Collection) r1
        L92:
            return r1
        L93:
            ci.b r0 = Bd.c.i()
            java.lang.Object r5 = r5.f13552b
            Ni.z r5 = (Ni.z) r5
            Ni.F r1 = r5.f13553a
            java.lang.String r1 = r1.getDescription()
            r0.add(r1)
            Ni.F r1 = r5.f13554b
            if (r1 == 0) goto Lbd
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "under-migration:"
            r2.<init>(r3)
            java.lang.String r1 = r1.getDescription()
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.add(r1)
        Lbd:
            java.util.Map<dj.c, Ni.F> r5 = r5.f13555c
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        Lc7:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto Lfb
            java.lang.Object r1 = r5.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "@"
            r2.<init>(r3)
            java.lang.Object r3 = r1.getKey()
            r2.append(r3)
            r3 = 58
            r2.append(r3)
            java.lang.Object r1 = r1.getValue()
            Ni.F r1 = (Ni.F) r1
            java.lang.String r1 = r1.getDescription()
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.add(r1)
            goto Lc7
        Lfb:
            ci.b r5 = Bd.c.d(r0)
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.Object[] r5 = r5.toArray(r0)
            java.lang.String[] r5 = (java.lang.String[]) r5
            return r5
    }
}
