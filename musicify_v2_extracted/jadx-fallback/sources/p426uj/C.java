package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C {
    public static final p426uj.o0 a(p426uj.H r1, p426uj.H r2) {
            java.lang.String r0 = "lowerBound"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "upperBound"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1.equals(r2)
            if (r0 == 0) goto L11
            return r1
        L11:
            uj.u r0 = new uj.u
            r0.<init>(r1, r2)
            return r0
    }

    public static final p426uj.H b(p426uj.W r2, Ei.InterfaceC1072e r3, java.util.List<? extends p426uj.d0> r4) {
            java.lang.String r0 = "attributes"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "arguments"
            kotlin.jvm.internal.l.g(r4, r0)
            uj.Y r3 = r3.i()
            java.lang.String r0 = "getTypeConstructor(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            r0 = 0
            r1 = 0
            uj.H r2 = c(r2, r3, r4, r1, r0)
            return r2
    }

    public static final p426uj.H c(p426uj.W r6, p426uj.Y r7, java.util.List<? extends p426uj.d0> r8, boolean r9, vj.g r10) {
            java.lang.String r0 = "attributes"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "constructor"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "arguments"
            kotlin.jvm.internal.l.g(r8, r0)
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L34
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L34
            if (r9 != 0) goto L34
            Ei.h r0 = r7.d()
            if (r0 == 0) goto L34
            Ei.h r6 = r7.d()
            kotlin.jvm.internal.l.d(r6)
            uj.H r6 = r6.m()
            java.lang.String r7 = "getDefaultType(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            return r6
        L34:
            Ei.h r0 = r7.d()
            boolean r1 = r0 instanceof Ei.g0
            if (r1 == 0) goto L49
            Ei.g0 r0 = (Ei.g0) r0
            uj.H r10 = r0.m()
            nj.l r10 = r10.l()
        L46:
            r4 = r10
            goto Ld3
        L49:
            boolean r1 = r0 instanceof Ei.InterfaceC1072e
            if (r1 == 0) goto Laa
            if (r10 != 0) goto L57
            Ei.D r10 = p232kj.d.j(r0)
            vj.g$a r10 = p232kj.d.i(r10)
        L57:
            boolean r1 = r8.isEmpty()
            r2 = 0
            java.lang.String r3 = "kotlinTypeRefiner"
            java.lang.String r4 = "<this>"
            if (r1 == 0) goto L83
            Ei.e r0 = (Ei.InterfaceC1072e) r0
            kotlin.jvm.internal.l.g(r0, r4)
            kotlin.jvm.internal.l.g(r10, r3)
            boolean r1 = r0 instanceof Hi.J
            if (r1 == 0) goto L71
            r2 = r0
            Hi.J r2 = (Hi.J) r2
        L71:
            if (r2 == 0) goto L79
            nj.l r10 = r2.t(r10)
            if (r10 != 0) goto L46
        L79:
            nj.l r10 = r0.W()
            java.lang.String r0 = "getUnsubstitutedMemberScope(...)"
            kotlin.jvm.internal.l.f(r10, r0)
            goto L46
        L83:
            Ei.e r0 = (Ei.InterfaceC1072e) r0
            uj.a0$a r1 = p426uj.a0.f77035b
            uj.g0 r1 = r1.a(r7, r8)
            kotlin.jvm.internal.l.g(r0, r4)
            kotlin.jvm.internal.l.g(r10, r3)
            boolean r3 = r0 instanceof Hi.J
            if (r3 == 0) goto L98
            r2 = r0
            Hi.J r2 = (Hi.J) r2
        L98:
            if (r2 == 0) goto La0
            nj.l r10 = r2.o(r1, r10)
            if (r10 != 0) goto L46
        La0:
            nj.l r10 = r0.K(r1)
            java.lang.String r0 = "getMemberScope(...)"
            kotlin.jvm.internal.l.f(r10, r0)
            goto L46
        Laa:
            boolean r10 = r0 instanceof Ei.f0
            if (r10 == 0) goto Lc2
            wj.h r10 = wj.h.SCOPE_FOR_ABBREVIATION_TYPE
            Ei.f0 r0 = (Ei.f0) r0
            dj.f r0 = r0.getName()
            java.lang.String r0 = r0.f56905a
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1 = 1
            wj.g r10 = wj.l.a(r10, r1, r0)
            goto L46
        Lc2:
            boolean r10 = r7 instanceof p426uj.C6332y
            if (r10 == 0) goto Le1
            r10 = r7
            uj.y r10 = (p426uj.C6332y) r10
            java.util.LinkedHashSet<uj.z> r10 = r10.f77086b
            java.lang.String r0 = "member scope for intersection type"
            nj.l r10 = nj.w.a.a(r0, r10)
            goto L46
        Ld3:
            uj.A r5 = new uj.A
            r5.<init>(r7, r8, r6, r9)
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            uj.H r6 = e(r0, r1, r2, r3, r4, r5)
            return r6
        Le1:
            r1 = r7
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Unsupported classifier: "
            r7.<init>(r8)
            r7.append(r0)
            java.lang.String r8 = " for constructor: "
            r7.append(r8)
            r7.append(r1)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
    }

    public static final p426uj.H d(java.util.List r8, p288nj.l r9, p426uj.W r10, p426uj.Y r11, boolean r12) {
            java.lang.String r0 = "attributes"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "constructor"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "arguments"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "memberScope"
            kotlin.jvm.internal.l.g(r9, r0)
            uj.I r1 = new uj.I
            uj.B r2 = new uj.B
            r3 = r8
            r4 = r9
            r5 = r10
            r6 = r11
            r7 = r12
            r2.<init>(r3, r4, r5, r6, r7)
            r8 = r6
            r6 = r2
            r2 = r8
            r8 = r5
            r5 = r4
            r4 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            boolean r9 = r8.isEmpty()
            if (r9 == 0) goto L30
            return r1
        L30:
            uj.J r9 = new uj.J
            r9.<init>(r1, r8)
            return r9
    }

    public static final p426uj.H e(p426uj.W r7, p426uj.Y r8, java.util.List<? extends p426uj.d0> r9, boolean r10, p288nj.l r11, p308oi.l<? super vj.g, ? extends p426uj.H> r12) {
            java.lang.String r0 = "attributes"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "constructor"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "arguments"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "memberScope"
            kotlin.jvm.internal.l.g(r11, r0)
            uj.I r1 = new uj.I
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            boolean r8 = r7.isEmpty()
            if (r8 == 0) goto L25
            return r1
        L25:
            uj.J r8 = new uj.J
            r8.<init>(r1, r7)
            return r8
    }
}
