package Ni;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J {
    public static final java.lang.String a(Ei.InterfaceC1088v r2) {
            boolean r0 = Bi.m.A(r2)
            r1 = 0
            if (r0 == 0) goto Lc
            Ei.b r2 = b(r2)
            goto Ld
        Lc:
            r2 = r1
        Ld:
            if (r2 == 0) goto L59
            Ei.b r2 = p232kj.d.k(r2)
            boolean r0 = r2 instanceof Ei.U
            if (r0 == 0) goto L3a
            Bi.m.A(r2)
            Ei.b r2 = p232kj.d.k(r2)
            Ni.i r0 = Ni.C1683i.f13518a
            Ei.b r2 = p232kj.d.b(r2, r0)
            if (r2 != 0) goto L27
            goto L59
        L27:
            java.lang.Object r0 = Ni.C1682h.f13514a
            dj.c r2 = p232kj.d.g(r2)
            java.lang.Object r2 = r0.get(r2)
            dj.f r2 = (p087dj.f) r2
            if (r2 == 0) goto L59
            java.lang.String r2 = r2.e()
            return r2
        L3a:
            boolean r0 = r2 instanceof Ei.a0
            if (r0 == 0) goto L59
            int r0 = Ni.C1678d.l
            Ei.a0 r2 = (Ei.a0) r2
            java.util.LinkedHashMap r0 = Ni.K.f13501i
            java.lang.String r2 = Wi.y.b(r2)
            if (r2 != 0) goto L4c
            r2 = r1
            goto L52
        L4c:
            java.lang.Object r2 = r0.get(r2)
            dj.f r2 = (p087dj.f) r2
        L52:
            if (r2 == 0) goto L59
            java.lang.String r2 = r2.e()
            return r2
        L59:
            return r1
    }

    public static final <T extends Ei.InterfaceC1069b> T b(T r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.HashSet r0 = Ni.K.f13502j
            dj.f r1 = r2.getName()
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L22
            java.util.Set<dj.f> r0 = Ni.C1682h.f13517d
            Ei.b r1 = p232kj.d.k(r2)
            dj.f r1 = r1.getName()
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L22
            goto L36
        L22:
            boolean r0 = r2 instanceof Ei.U
            if (r0 != 0) goto L38
            boolean r0 = r2 instanceof Ei.T
            if (r0 == 0) goto L2b
            goto L38
        L2b:
            boolean r0 = r2 instanceof Ei.a0
            if (r0 == 0) goto L36
            Ni.H r0 = Ni.H.f13491a
            Ei.b r2 = p232kj.d.b(r2, r0)
            return r2
        L36:
            r2 = 0
            return r2
        L38:
            Ni.G r0 = Ni.G.f13490a
            Ei.b r2 = p232kj.d.b(r2, r0)
            return r2
    }

    public static final <T extends Ei.InterfaceC1069b> T c(T r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            Ei.b r0 = b(r2)
            if (r0 == 0) goto Lc
            return r0
        Lc:
            int r0 = Ni.C1681g.l
            dj.f r0 = r2.getName()
            java.lang.String r1 = "getName(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            boolean r0 = Ni.C1681g.b(r0)
            if (r0 != 0) goto L1f
            r2 = 0
            return r2
        L1f:
            Ni.I r0 = Ni.I.f13492a
            Ei.b r2 = p232kj.d.b(r2, r0)
            return r2
    }

    public static final boolean d(Ei.InterfaceC1072e r13, Ei.InterfaceC1069b r14) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "specialCallableDescriptor"
            kotlin.jvm.internal.l.g(r14, r0)
            Ei.k r14 = r14.d()
            java.lang.String r0 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            kotlin.jvm.internal.l.e(r14, r0)
            Ei.e r14 = (Ei.InterfaceC1072e) r14
            uj.H r14 = r14.m()
            java.lang.String r0 = "getDefaultType(...)"
            kotlin.jvm.internal.l.f(r14, r0)
            Ei.e r13 = p151gj.h.j(r13)
        L22:
            r0 = 0
            if (r13 == 0) goto L176
            boolean r1 = r13 instanceof Pi.c
            if (r1 != 0) goto L170
            uj.H r1 = r13.m()
            r2 = 3
            r3 = 1
            if (r1 == 0) goto L155
            java.util.ArrayDeque r4 = new java.util.ArrayDeque
            r4.<init>()
            vj.s r5 = new vj.s
            r6 = 0
            r5.<init>(r1, r6)
            r4.add(r5)
            uj.Y r1 = r14.n0()
        L43:
            boolean r5 = r4.isEmpty()
            if (r5 != 0) goto L14d
            java.lang.Object r5 = r4.poll()
            vj.s r5 = (vj.s) r5
            uj.z r7 = r5.f77929a
            uj.Y r8 = r7.n0()
            if (r8 == 0) goto L149
            if (r1 == 0) goto L144
            boolean r9 = r8.equals(r1)
            if (r9 == 0) goto L124
            boolean r4 = r7.I0()
            vj.s r5 = r5.f77930b
        L65:
            if (r5 == 0) goto Ldf
            uj.z r8 = r5.f77929a
            java.util.List r9 = r8.y()
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            boolean r10 = r9 instanceof java.util.Collection
            if (r10 == 0) goto L7d
            r10 = r9
            java.util.Collection r10 = (java.util.Collection) r10
            boolean r10 = r10.isEmpty()
            if (r10 == 0) goto L7d
            goto Lb8
        L7d:
            java.util.Iterator r9 = r9.iterator()
        L81:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto Lb8
            java.lang.Object r10 = r9.next()
            uj.d0 r10 = (p426uj.d0) r10
            uj.p0 r10 = r10.c()
            uj.p0 r11 = p426uj.p0.INVARIANT
            if (r10 == r11) goto L81
            uj.a0$a r9 = p426uj.a0.f77035b
            uj.Y r10 = r8.n0()
            java.util.List r12 = r8.y()
            uj.g0 r9 = r9.a(r10, r12)
            uj.g0 r9 = Ij.b.j(r9)
            uj.k0 r9 = p426uj.k0.e(r9)
            uj.z r7 = r9.h(r7, r11)
            zj.a r7 = p524zj.c.a(r7)
            T r7 = r7.f87582b
            uj.z r7 = (p426uj.AbstractC6333z) r7
            goto Ld0
        Lb8:
            uj.a0$a r9 = p426uj.a0.f77035b
            uj.Y r10 = r8.n0()
            java.util.List r11 = r8.y()
            uj.g0 r9 = r9.a(r10, r11)
            uj.k0 r9 = p426uj.k0.e(r9)
            uj.p0 r10 = p426uj.p0.INVARIANT
            uj.z r7 = r9.h(r7, r10)
        Ld0:
            if (r4 != 0) goto Ldb
            boolean r4 = r8.I0()
            if (r4 == 0) goto Ld9
            goto Ldb
        Ld9:
            r4 = r0
            goto Ldc
        Ldb:
            r4 = r3
        Ldc:
            vj.s r5 = r5.f77930b
            goto L65
        Ldf:
            uj.Y r0 = r7.n0()
            if (r0 == 0) goto L120
            boolean r2 = r0.equals(r1)
            if (r2 == 0) goto Lf0
            uj.o0 r6 = p426uj.m0.g(r7, r4)
            goto L14d
        Lf0:
            java.lang.AssertionError r13 = new java.lang.AssertionError
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r2 = "Type constructors should be equals!\nsubstitutedSuperType: "
            r14.<init>(r2)
            java.lang.String r2 = vj.w.a(r0)
            r14.append(r2)
            java.lang.String r2 = ", \n\nsupertype: "
            r14.append(r2)
            java.lang.String r2 = vj.w.a(r1)
            r14.append(r2)
            java.lang.String r2 = " \n"
            r14.append(r2)
            boolean r0 = r0.equals(r1)
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            throw r13
        L120:
            Fd.d.b(r2)
            throw r6
        L124:
            java.util.Collection r7 = r8.b()
            java.util.Iterator r7 = r7.iterator()
        L12c:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L43
            java.lang.Object r8 = r7.next()
            uj.z r8 = (p426uj.AbstractC6333z) r8
            vj.s r9 = new vj.s
            kotlin.jvm.internal.l.d(r8)
            r9.<init>(r8, r5)
            r4.add(r9)
            goto L12c
        L144:
            r13 = 4
            Fd.d.b(r13)
            throw r6
        L149:
            Fd.d.b(r2)
            throw r6
        L14d:
            if (r6 == 0) goto L170
            boolean r13 = Bi.m.A(r13)
            r13 = r13 ^ r3
            return r13
        L155:
            java.lang.Object[] r13 = new java.lang.Object[r2]
            java.lang.String r14 = "subtype"
            r13[r0] = r14
            java.lang.String r14 = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure"
            r13[r3] = r14
            java.lang.String r14 = "findCorrespondingSupertype"
            r0 = 2
            r13[r0] = r14
            java.lang.String r14 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            java.lang.String r13 = java.lang.String.format(r14, r13)
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            r14.<init>(r13)
            throw r14
        L170:
            Ei.e r13 = p151gj.h.j(r13)
            goto L22
        L176:
            return r0
    }
}
