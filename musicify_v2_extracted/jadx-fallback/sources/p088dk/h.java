package p088dk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public static final fk.g0 a(java.lang.String r3, p088dk.d r4) {
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = Gj.A.Q(r3)
            if (r0 != 0) goto L6a
            ci.c r0 = fk.h0.f58319a
            java.util.Collection r0 = r0.values()
            ci.f r0 = (p064ci.f) r0
            java.util.Iterator r0 = r0.iterator()
        L17:
            r1 = r0
            ci.c$d r1 = (ci.c.d) r1
            boolean r1 = r1.hasNext()
            if (r1 == 0) goto L64
            r1 = r0
            ci.c$f r1 = (ci.c.f) r1
            java.lang.Object r1 = r1.next()
            bk.c r1 = (p044bk.c) r1
            dk.e r2 = r1.getDescriptor()
            java.lang.String r2 = r2.h()
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L38
            goto L17
        L38:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name "
            java.lang.String r2 = " there already exists "
            java.lang.StringBuilder r3 = H.C1151a.h(r0, r3, r2)
            java.lang.Class r0 = r1.getClass()
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r1.b(r0)
            java.lang.String r0 = r0.i()
            r3.append(r0)
            java.lang.String r0 = ".\n                Please refer to SerialDescriptor documentation for additional information.\n            "
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            java.lang.String r3 = Gj.s.l(r3)
            r4.<init>(r3)
            throw r4
        L64:
            fk.g0 r0 = new fk.g0
            r0.<init>(r3, r4)
            return r0
        L6a:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Blank serial names are prohibited"
            r3.<init>(r4)
            throw r3
    }

    public static p088dk.f b(java.lang.String r7, p088dk.e[] r8) {
            boolean r0 = Gj.A.Q(r7)
            if (r0 != 0) goto L20
            dk.a r6 = new dk.a
            r6.<init>(r7)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            dk.f r1 = new dk.f
            dk.j$a r3 = dk.j.a.f56976a
            java.util.ArrayList r0 = r6.f56942c
            int r4 = r0.size()
            java.util.List r5 = p042bi.n.m0(r8)
            r2 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
        L20:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Blank serial names are prohibited"
            r7.<init>(r8)
            throw r7
    }

    public static final p088dk.f c(java.lang.String r7, p088dk.i r8, p088dk.e[] r9, p308oi.l r10) {
            java.lang.String r0 = "serialName"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.l.g(r8, r0)
            boolean r0 = Gj.A.Q(r7)
            if (r0 != 0) goto L3a
            dk.j$a r0 = dk.j.a.f56976a
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L32
            dk.a r6 = new dk.a
            r6.<init>(r7)
            r10.invoke(r6)
            dk.f r1 = new dk.f
            java.util.ArrayList r10 = r6.f56942c
            int r4 = r10.size()
            java.util.List r5 = p042bi.n.m0(r9)
            r2 = r7
            r3 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
        L32:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead"
            r7.<init>(r8)
            throw r7
        L3a:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Blank serial names are prohibited"
            r7.<init>(r8)
            throw r7
    }

    public static /* synthetic */ p088dk.f d(java.lang.String r2, p088dk.i r3, p088dk.e[] r4) {
            Vb.N r0 = new Vb.N
            r1 = 4
            r0.<init>(r1)
            dk.f r2 = c(r2, r3, r4, r0)
            return r2
    }
}
