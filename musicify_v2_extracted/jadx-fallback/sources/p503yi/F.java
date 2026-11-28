package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p503yi.H f85652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f85653b;

    public F(p503yi.H r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f85652a = r1
            r0.f85653b = r2
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r12 = this;
            yi.H r0 = r12.f85652a
            yi.E r1 = r0.f85656g
            r1.getClass()
            java.lang.String r12 = r12.f85653b
            java.lang.String r0 = r0.f85657h
            java.lang.String r2 = "signature"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r2 = "<init>"
            boolean r2 = r12.equals(r2)
            if (r2 == 0) goto Lca
            java.util.Collection r2 = r1.n()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.List r2 = p042bi.v.M0(r2)
            java.util.Collection r2 = (java.util.Collection) r2
            r3 = r2
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r3.iterator()
        L30:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto Lfd
            java.lang.Object r5 = r3.next()
            r6 = r5
            Ei.j r6 = (Ei.InterfaceC1077j) r6
            boolean r7 = r6.a0()
            if (r7 == 0) goto Lb7
            Ei.i r7 = r6.d()
            java.lang.String r8 = "getContainingDeclaration(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            boolean r7 = p151gj.j.d(r7)
            if (r7 == 0) goto Lb7
            yi.j r7 = p503yi.n0.c(r6)
            java.lang.String r7 = r7.a()
            java.lang.String r9 = "constructor-impl"
            r10 = 0
            boolean r9 = Gj.w.E(r7, r9, r10)
            if (r9 == 0) goto L97
            java.lang.String r9 = ")V"
            boolean r9 = Gj.w.x(r7, r9, r10)
            if (r9 == 0) goto L97
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "V"
            java.lang.String r7 = Gj.A.W(r7, r10)
            r9.append(r7)
            Ei.i r6 = r6.d()
            kotlin.jvm.internal.l.f(r6, r8)
            dj.b r6 = p232kj.d.f(r6)
            kotlin.jvm.internal.l.d(r6)
            java.lang.String r6 = r6.b()
            java.lang.String r6 = p065cj.b.b(r6)
            r9.append(r6)
            java.lang.String r6 = r9.toString()
            goto Lbf
        L97:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "Invalid signature of "
            r12.<init>(r0)
            r12.append(r6)
            java.lang.String r0 = ": "
            r12.append(r0)
            r12.append(r7)
            java.lang.String r12 = r12.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r12 = r12.toString()
            r0.<init>(r12)
            throw r0
        Lb7:
            yi.j r6 = p503yi.n0.c(r6)
            java.lang.String r6 = r6.a()
        Lbf:
            boolean r6 = kotlin.jvm.internal.l.c(r6, r0)
            if (r6 == 0) goto L30
            r4.add(r5)
            goto L30
        Lca:
            dj.f r2 = p087dj.f.o(r12)
            java.util.Collection r2 = r1.o(r2)
            r3 = r2
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r3.iterator()
        Lde:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto Lfd
            java.lang.Object r5 = r3.next()
            r6 = r5
            Ei.v r6 = (Ei.InterfaceC1088v) r6
            yi.j r6 = p503yi.n0.c(r6)
            java.lang.String r6 = r6.a()
            boolean r6 = kotlin.jvm.internal.l.c(r6, r0)
            if (r6 == 0) goto Lde
            r4.add(r5)
            goto Lde
        Lfd:
            int r3 = r4.size()
            r5 = 1
            if (r3 == r5) goto L141
            r6 = r2
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            yi.D r10 = p503yi.D.f85646a
            r9 = 0
            r11 = 30
            java.lang.String r7 = "\n"
            r8 = 0
            java.lang.String r2 = p042bi.v.j0(r6, r7, r8, r9, r10, r11)
            yi.h0 r3 = new yi.h0
            java.lang.String r4 = "Function '"
            java.lang.String r5 = "' (JVM signature: "
            java.lang.String r6 = ") not resolved in "
            java.lang.StringBuilder r12 = A6.m.b(r4, r12, r5, r0, r6)
            r12.append(r1)
            r0 = 58
            r12.append(r0)
            int r0 = r2.length()
            if (r0 != 0) goto L130
            java.lang.String r0 = " no members found"
            goto L136
        L130:
            java.lang.String r0 = "\n"
            java.lang.String r0 = r0.concat(r2)
        L136:
            r12.append(r0)
            java.lang.String r12 = r12.toString()
            r3.<init>(r12)
            throw r3
        L141:
            java.lang.Object r12 = p042bi.v.z0(r4)
            Ei.v r12 = (Ei.InterfaceC1088v) r12
            return r12
    }
}
