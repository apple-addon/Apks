package Di;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f2945b;

    public /* synthetic */ o(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2944a = r2
            r0.f2945b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r14 = this;
            int r0 = r14.f2944a
            switch(r0) {
                case 0: goto L1cb;
                case 1: goto L14c;
                default: goto L5;
            }
        L5:
            java.lang.Object r14 = r14.f2945b
            yi.a0 r14 = (p503yi.a0) r14
            yi.E r0 = r14.f85705g
            r0.getClass()
            java.lang.String r1 = r14.f85706h
            java.lang.String r2 = "name"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r14 = r14.f85707j
            java.lang.String r2 = "signature"
            kotlin.jvm.internal.l.g(r14, r2)
            Gj.n r2 = p503yi.E.f85647a
            Gj.k r2 = r2.d(r14)
            r3 = 1
            if (r2 == 0) goto L56
            java.util.List r14 = r2.b()
            Gj.k$a r14 = (Gj.k.a) r14
            java.lang.Object r14 = r14.get(r3)
            java.lang.String r14 = (java.lang.String) r14
            int r1 = java.lang.Integer.parseInt(r14)
            Ei.U r1 = r0.p(r1)
            if (r1 == 0) goto L3d
            goto L13a
        L3d:
            yi.h0 r1 = new yi.h0
            java.lang.String r2 = "Local property #"
            java.lang.String r3 = " not found in "
            java.lang.StringBuilder r14 = H.C1151a.h(r2, r14, r3)
            java.lang.Class r0 = r0.g()
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            r1.<init>(r14)
            throw r1
        L56:
            dj.f r2 = p087dj.f.o(r1)
            java.util.Collection r2 = r0.t(r2)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r2 = r2.iterator()
        L69:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L88
            java.lang.Object r5 = r2.next()
            r6 = r5
            Ei.U r6 = (Ei.U) r6
            yi.l r6 = p503yi.n0.b(r6)
            java.lang.String r6 = r6.a()
            boolean r6 = kotlin.jvm.internal.l.c(r6, r14)
            if (r6 == 0) goto L69
            r4.add(r5)
            goto L69
        L88:
            boolean r2 = r4.isEmpty()
            java.lang.String r5 = ") not resolved in "
            java.lang.String r6 = "' (JVM signature: "
            java.lang.String r7 = "Property '"
            if (r2 != 0) goto L13b
            int r2 = r4.size()
            if (r2 == r3) goto L133
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.util.Iterator r4 = r4.iterator()
        La3:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto Lc8
            java.lang.Object r8 = r4.next()
            r9 = r8
            Ei.U r9 = (Ei.U) r9
            Ei.r r9 = r9.getVisibility()
            java.lang.Object r10 = r2.get(r9)
            if (r10 != 0) goto Lc2
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r2.put(r9, r10)
        Lc2:
            java.util.List r10 = (java.util.List) r10
            r10.add(r8)
            goto La3
        Lc8:
            yi.B r4 = new yi.B
            r4.<init>()
            java.util.TreeMap r8 = new java.util.TreeMap
            r8.<init>(r4)
            r8.putAll(r2)
            java.util.Collection r2 = r8.values()
            java.lang.String r4 = "<get-values>(...)"
            kotlin.jvm.internal.l.f(r2, r4)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.lang.Object r2 = p042bi.v.k0(r2)
            java.util.List r2 = (java.util.List) r2
            int r4 = r2.size()
            if (r4 != r3) goto Lf4
            java.lang.Object r14 = p042bi.v.b0(r2)
            r1 = r14
            Ei.U r1 = (Ei.U) r1
            goto L13a
        Lf4:
            dj.f r2 = p087dj.f.o(r1)
            java.util.Collection r2 = r0.t(r2)
            r8 = r2
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            yi.C r12 = p503yi.C.f85645a
            r11 = 0
            r13 = 30
            java.lang.String r9 = "\n"
            r10 = 0
            java.lang.String r2 = p042bi.v.j0(r8, r9, r10, r11, r12, r13)
            yi.h0 r3 = new yi.h0
            java.lang.StringBuilder r14 = A6.m.b(r7, r1, r6, r14, r5)
            r14.append(r0)
            r0 = 58
            r14.append(r0)
            int r0 = r2.length()
            if (r0 != 0) goto L122
            java.lang.String r0 = " no members found"
            goto L128
        L122:
            java.lang.String r0 = "\n"
            java.lang.String r0 = r0.concat(r2)
        L128:
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            r3.<init>(r14)
            throw r3
        L133:
            java.lang.Object r14 = p042bi.v.z0(r4)
            r1 = r14
            Ei.U r1 = (Ei.U) r1
        L13a:
            return r1
        L13b:
            yi.h0 r2 = new yi.h0
            java.lang.StringBuilder r14 = A6.m.b(r7, r1, r6, r14, r5)
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            r2.<init>(r14)
            throw r2
        L14c:
            java.lang.Object r14 = r14.f2945b
            sj.j r14 = (p388sj.j) r14
            Yi.b r0 = r14.f75733e
            java.util.List<Yi.c> r0 = r0.f27040M
            java.lang.String r1 = "getConstructorList(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L164:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L183
            java.lang.Object r2 = r0.next()
            r3 = r2
            Yi.c r3 = (Yi.c) r3
            aj.b$a r4 = p021aj.b.f29162n
            int r3 = r3.f27099d
            java.lang.Boolean r3 = r4.c(r3)
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L164
            r1.add(r2)
            goto L164
        L183:
            java.util.ArrayList r0 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r1, r2)
            r0.<init>(r2)
            java.util.Iterator r1 = r1.iterator()
        L192:
            boolean r2 = r1.hasNext()
            qj.n r3 = r14.f75739x
            if (r2 == 0) goto L1ae
            java.lang.Object r2 = r1.next()
            Yi.c r2 = (Yi.c) r2
            qj.E r3 = r3.f74469i
            kotlin.jvm.internal.l.d(r2)
            r4 = 0
            sj.c r2 = r3.d(r2, r4)
            r0.add(r2)
            goto L192
        L1ae:
            Ei.d r1 = r14.F()
            java.util.List r1 = p042bi.o.u(r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r0 = p042bi.v.u0(r1, r0)
            qj.l r1 = r3.f74461a
            Gi.a r1 = r1.f74453n
            java.util.Collection r14 = r1.e(r14)
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.ArrayList r14 = p042bi.v.u0(r14, r0)
            return r14
        L1cb:
            java.lang.Object r14 = r14.f2945b
            Di.t r14 = (Di.t) r14
            Hi.N r14 = r14.f2954a
            Bi.m r14 = r14.f6405d
            uj.H r14 = r14.e()
            return r14
    }
}
