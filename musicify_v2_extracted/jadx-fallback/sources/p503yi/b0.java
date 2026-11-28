package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 {
    public static final p523zi.h a(yi.a0.a r6, boolean r7) {
            Gj.n r0 = p503yi.E.f85647a
            yi.a0 r1 = r6.w()
            java.lang.String r1 = r1.f85707j
            boolean r0 = r0.e(r1)
            if (r0 == 0) goto L11
            zi.k r6 = p523zi.k.f87566a
            return r6
        L11:
            dj.b r0 = p503yi.n0.f85771a
            yi.a0 r0 = r6.w()
            Ei.U r0 = r0.x()
            yi.l r0 = p503yi.n0.b(r0)
            boolean r1 = r0 instanceof p503yi.AbstractC6939l.c
            r2 = 0
            if (r1 == 0) goto L162
            yi.l$c r0 = (p503yi.AbstractC6939l.c) r0
            r1 = 0
            bj.a$c r3 = r0.f85760c
            if (r7 == 0) goto L36
            int r4 = r3.f36298b
            r5 = 4
            r4 = r4 & r5
            if (r4 != r5) goto L34
            bj.a$b r3 = r3.f36301e
            goto L3f
        L34:
            r3 = r1
            goto L3f
        L36:
            int r4 = r3.f36298b
            r5 = 8
            r4 = r4 & r5
            if (r4 != r5) goto L34
            bj.a$b r3 = r3.f36302f
        L3f:
            if (r3 == 0) goto L59
            yi.a0 r1 = r6.w()
            yi.E r1 = r1.f85705g
            int r4 = r3.f36289c
            aj.c r0 = r0.f85761d
            java.lang.String r4 = r0.c(r4)
            int r3 = r3.f36290d
            java.lang.String r0 = r0.c(r3)
            java.lang.reflect.Method r1 = r1.m(r4, r0)
        L59:
            if (r1 != 0) goto L104
            yi.a0 r0 = r6.w()
            Ei.U r0 = r0.x()
            boolean r0 = p151gj.j.e(r0)
            if (r0 == 0) goto Ld8
            yi.a0 r0 = r6.w()
            Ei.U r0 = r0.x()
            Ei.r r0 = r0.getVisibility()
            Ei.q$g r1 = Ei.C1084q.f3455d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto Ld8
            yi.a0 r7 = r6.w()
            Ei.U r7 = r7.x()
            Ei.k r7 = r7.d()
            java.lang.Class r7 = Fd.d.p(r7)
            if (r7 == 0) goto Lbb
            yi.a0 r0 = r6.w()
            Ei.U r0 = r0.x()
            java.lang.reflect.Method r7 = Fd.d.h(r7, r0)
            boolean r0 = r6.u()
            if (r0 == 0) goto Lac
            zi.j$a r0 = new zi.j$a
            java.lang.Object r1 = d(r6)
            r0.<init>(r7, r1)
            goto L195
        Lac:
            zi.j$b r0 = new zi.j$b
            java.lang.Class r1 = r7.getDeclaringClass()
            java.util.List r1 = Bd.c.l(r1)
            r0.<init>(r7, r1)
            goto L195
        Lbb:
            yi.h0 r7 = new yi.h0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Underlying property of inline class "
            r0.<init>(r1)
            yi.a0 r6 = r6.w()
            r0.append(r6)
            java.lang.String r6 = " should have a field"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r7.<init>(r6)
            throw r7
        Ld8:
            yi.a0 r0 = r6.w()
            java.lang.Object r0 = r0.l
            java.lang.Object r0 = r0.getValue()
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            if (r0 == 0) goto Lec
            zi.i r0 = b(r6, r7, r0)
            goto L195
        Lec:
            yi.h0 r7 = new yi.h0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "No accessors or field is found for property "
            r0.<init>(r1)
            yi.a0 r6 = r6.w()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r7.<init>(r6)
            throw r7
        L104:
            int r7 = r1.getModifiers()
            boolean r7 = java.lang.reflect.Modifier.isStatic(r7)
            if (r7 != 0) goto L126
            boolean r7 = r6.u()
            if (r7 == 0) goto L120
            zi.i$g$a r7 = new zi.i$g$a
            java.lang.Object r0 = d(r6)
            r7.<init>(r1, r0)
        L11d:
            r0 = r7
            goto L195
        L120:
            zi.i$g$e r7 = new zi.i$g$e
            r7.<init>(r1)
            goto L11d
        L126:
            yi.a0 r7 = r6.w()
            Ei.U r7 = r7.x()
            Fi.g r7 = r7.getAnnotations()
            dj.c r0 = p503yi.p0.f85781a
            boolean r7 = r7.c0(r0)
            if (r7 == 0) goto L14c
            boolean r7 = r6.u()
            if (r7 == 0) goto L146
            zi.i$g$b r7 = new zi.i$g$b
            r7.<init>(r1)
            goto L11d
        L146:
            zi.i$g$f r7 = new zi.i$g$f
            r7.<init>(r1)
            goto L11d
        L14c:
            boolean r7 = r6.u()
            if (r7 == 0) goto L15c
            zi.i$g$c r7 = new zi.i$g$c
            java.lang.Object r0 = d(r6)
            r7.<init>(r1, r2, r0)
            goto L11d
        L15c:
            zi.i$g$g r7 = new zi.i$g$g
            r7.<init>(r1)
            goto L11d
        L162:
            boolean r1 = r0 instanceof p503yi.AbstractC6939l.a
            if (r1 == 0) goto L16f
            yi.l$a r0 = (p503yi.AbstractC6939l.a) r0
            java.lang.reflect.Field r0 = r0.f85755a
            zi.i r0 = b(r6, r7, r0)
            goto L195
        L16f:
            boolean r1 = r0 instanceof p503yi.AbstractC6939l.b
            if (r1 == 0) goto L1b4
            if (r7 == 0) goto L17a
            yi.l$b r0 = (p503yi.AbstractC6939l.b) r0
            java.lang.reflect.Method r7 = r0.f85756a
            goto L180
        L17a:
            yi.l$b r0 = (p503yi.AbstractC6939l.b) r0
            java.lang.reflect.Method r7 = r0.f85757b
            if (r7 == 0) goto L19e
        L180:
            boolean r0 = r6.u()
            if (r0 == 0) goto L190
            zi.i$g$a r0 = new zi.i$g$a
            java.lang.Object r1 = d(r6)
            r0.<init>(r7, r1)
            goto L195
        L190:
            zi.i$g$e r0 = new zi.i$g$e
            r0.<init>(r7)
        L195:
            Ei.T r6 = r6.v()
            zi.h r6 = Fd.d.d(r6, r0, r2)
            return r6
        L19e:
            yi.h0 r6 = new yi.h0
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r1 = "No source found for setter of Java method property: "
            r7.<init>(r1)
            java.lang.reflect.Method r0 = r0.f85756a
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L1b4:
            boolean r1 = r0 instanceof p503yi.AbstractC6939l.d
            if (r1 == 0) goto L224
            if (r7 == 0) goto L1bf
            yi.l$d r0 = (p503yi.AbstractC6939l.d) r0
            yi.j$e r7 = r0.f85764a
            goto L1c5
        L1bf:
            yi.l$d r0 = (p503yi.AbstractC6939l.d) r0
            yi.j$e r7 = r0.f85765b
            if (r7 == 0) goto L20c
        L1c5:
            yi.a0 r0 = r6.w()
            yi.E r0 = r0.f85705g
            cj.d$b r7 = r7.f85747a
            java.lang.String r1 = r7.f37351a
            java.lang.String r7 = r7.f37352b
            java.lang.reflect.Method r7 = r0.m(r1, r7)
            if (r7 == 0) goto L1f4
            int r0 = r7.getModifiers()
            java.lang.reflect.Modifier.isStatic(r0)
            boolean r0 = r6.u()
            if (r0 == 0) goto L1ee
            zi.i$g$a r0 = new zi.i$g$a
            java.lang.Object r6 = d(r6)
            r0.<init>(r7, r6)
            return r0
        L1ee:
            zi.i$g$e r6 = new zi.i$g$e
            r6.<init>(r7)
            return r6
        L1f4:
            yi.h0 r7 = new yi.h0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "No accessor found for property "
            r0.<init>(r1)
            yi.a0 r6 = r6.w()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r7.<init>(r6)
            throw r7
        L20c:
            yi.h0 r7 = new yi.h0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "No setter found for property "
            r0.<init>(r1)
            yi.a0 r6 = r6.w()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r7.<init>(r6)
            throw r7
        L224:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
    }

    public static final p523zi.i<java.lang.reflect.Field> b(yi.a0.a<?, ?> r4, boolean r5, java.lang.reflect.Field r6) {
            yi.a0 r0 = r4.w()
            Ei.U r0 = r0.x()
            Ei.k r1 = r0.d()
            java.lang.String r2 = "getContainingDeclaration(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            boolean r2 = p151gj.h.l(r1)
            r3 = 1
            if (r2 != 0) goto L19
            goto L3c
        L19:
            Ei.k r1 = r1.d()
            Ei.f r2 = Ei.EnumC1073f.INTERFACE
            boolean r2 = p151gj.h.n(r1, r2)
            if (r2 != 0) goto L2d
            Ei.f r2 = Ei.EnumC1073f.ANNOTATION_CLASS
            boolean r1 = p151gj.h.n(r1, r2)
            if (r1 == 0) goto L46
        L2d:
            boolean r1 = r0 instanceof p388sj.u
            if (r1 == 0) goto L3c
            sj.u r0 = (p388sj.u) r0
            Yi.m r0 = r0.f75780c0
            boolean r0 = p065cj.h.d(r0)
            if (r0 == 0) goto L3c
            goto L46
        L3c:
            int r0 = r6.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isStatic(r0)
            if (r0 != 0) goto L84
        L46:
            java.lang.String r0 = "field"
            if (r5 == 0) goto L63
            boolean r5 = r4.u()
            if (r5 == 0) goto L5a
            zi.i$e$a r5 = new zi.i$e$a
            java.lang.Object r4 = d(r4)
            r5.<init>(r6, r4)
            return r5
        L5a:
            zi.i$e$c r4 = new zi.i$e$c
            kotlin.jvm.internal.l.g(r6, r0)
            r4.<init>(r6, r3)
            return r4
        L63:
            boolean r5 = r4.u()
            if (r5 == 0) goto L77
            zi.i$f$a r5 = new zi.i$f$a
            boolean r0 = c(r4)
            java.lang.Object r4 = d(r4)
            r5.<init>(r6, r0, r4)
            return r5
        L77:
            zi.i$f$c r5 = new zi.i$f$c
            boolean r4 = c(r4)
            kotlin.jvm.internal.l.g(r6, r0)
            r5.<init>(r6, r4, r3)
            return r5
        L84:
            yi.a0 r0 = r4.w()
            Ei.U r0 = r0.x()
            Fi.g r0 = r0.getAnnotations()
            dj.c r1 = p503yi.p0.f85781a
            boolean r0 = r0.c0(r1)
            r1 = 0
            if (r0 == 0) goto Lc7
            if (r5 == 0) goto Lad
            boolean r4 = r4.u()
            if (r4 == 0) goto La7
            zi.i$e$b r4 = new zi.i$e$b
            r4.<init>(r6, r1)
            return r4
        La7:
            zi.i$e$d r4 = new zi.i$e$d
            r4.<init>(r6, r3)
            return r4
        Lad:
            boolean r5 = r4.u()
            if (r5 == 0) goto Lbd
            zi.i$f$b r5 = new zi.i$f$b
            boolean r4 = c(r4)
            r5.<init>(r6, r4, r1)
            return r5
        Lbd:
            zi.i$f$d r5 = new zi.i$f$d
            boolean r4 = c(r4)
            r5.<init>(r6, r4, r3)
            return r5
        Lc7:
            if (r5 == 0) goto Lcf
            zi.i$e$e r4 = new zi.i$e$e
            r4.<init>(r6, r1)
            return r4
        Lcf:
            zi.i$f$e r5 = new zi.i$f$e
            boolean r4 = c(r4)
            r5.<init>(r6, r4, r1)
            return r5
    }

    public static final boolean c(yi.a0.a<?, ?> r0) {
            yi.a0 r0 = r0.w()
            Ei.U r0 = r0.x()
            uj.z r0 = r0.getType()
            boolean r0 = p426uj.m0.e(r0)
            r0 = r0 ^ 1
            return r0
    }

    public static final java.lang.Object d(yi.a0.a<?, ?> r1) {
            yi.a0 r1 = r1.w()
            Ei.U r0 = r1.x()
            java.lang.Object r1 = r1.f85708k
            java.lang.Object r1 = Fd.d.c(r1, r0)
            return r1
    }
}
