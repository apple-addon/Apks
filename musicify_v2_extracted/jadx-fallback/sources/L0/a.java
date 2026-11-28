package L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Re.Q {
    public static /* synthetic */ void b(int r7) {
            r0 = 18
            if (r7 == r0) goto L7
            java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L9
        L7:
            java.lang.String r1 = "@NotNull method %s.%s must not return null"
        L9:
            r2 = 2
            if (r7 == r0) goto Le
            r3 = 3
            goto Lf
        Le:
            r3 = r2
        Lf:
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.String r4 = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils"
            r5 = 0
            switch(r7) {
                case 1: goto L38;
                case 2: goto L33;
                case 3: goto L2e;
                case 4: goto L29;
                case 5: goto L24;
                case 6: goto L17;
                case 7: goto L38;
                case 8: goto L33;
                case 9: goto L2e;
                case 10: goto L29;
                case 11: goto L24;
                case 12: goto L17;
                case 13: goto L38;
                case 14: goto L33;
                case 15: goto L2e;
                case 16: goto L29;
                case 17: goto L24;
                case 18: goto L21;
                case 19: goto L17;
                case 20: goto L1c;
                default: goto L17;
            }
        L17:
            java.lang.String r6 = "name"
            r3[r5] = r6
            goto L3c
        L1c:
            java.lang.String r6 = "annotationClass"
            r3[r5] = r6
            goto L3c
        L21:
            r3[r5] = r4
            goto L3c
        L24:
            java.lang.String r6 = "overridingUtil"
            r3[r5] = r6
            goto L3c
        L29:
            java.lang.String r6 = "errorReporter"
            r3[r5] = r6
            goto L3c
        L2e:
            java.lang.String r6 = "classDescriptor"
            r3[r5] = r6
            goto L3c
        L33:
            java.lang.String r6 = "membersFromCurrent"
            r3[r5] = r6
            goto L3c
        L38:
            java.lang.String r6 = "membersFromSupertypes"
            r3[r5] = r6
        L3c:
            java.lang.String r5 = "resolveOverrides"
            r6 = 1
            if (r7 == r0) goto L44
            r3[r6] = r4
            goto L46
        L44:
            r3[r6] = r5
        L46:
            switch(r7) {
                case 6: goto L56;
                case 7: goto L56;
                case 8: goto L56;
                case 9: goto L56;
                case 10: goto L56;
                case 11: goto L56;
                case 12: goto L53;
                case 13: goto L53;
                case 14: goto L53;
                case 15: goto L53;
                case 16: goto L53;
                case 17: goto L53;
                case 18: goto L5a;
                case 19: goto L4e;
                case 20: goto L4e;
                default: goto L49;
            }
        L49:
            java.lang.String r4 = "resolveOverridesForNonStaticMembers"
            r3[r2] = r4
            goto L5a
        L4e:
            java.lang.String r4 = "getAnnotationParameterByName"
            r3[r2] = r4
            goto L5a
        L53:
            r3[r2] = r5
            goto L5a
        L56:
            java.lang.String r4 = "resolveOverridesForStaticMembers"
            r3[r2] = r4
        L5a:
            java.lang.String r1 = java.lang.String.format(r1, r3)
            if (r7 == r0) goto L66
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            r7.<init>(r1)
            goto L6b
        L66:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r1)
        L6b:
            throw r7
    }

    public static final java.util.concurrent.CancellationException c(java.lang.String r1, java.lang.Throwable r2) {
            java.util.concurrent.CancellationException r0 = new java.util.concurrent.CancellationException
            r0.<init>(r1)
            r0.initCause(r2)
            return r0
    }

    public static final U0.d d(long r7, long r9) {
            U0.d r0 = new U0.d
            r1 = 32
            long r2 = r7 >> r1
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r3
            int r7 = (int) r7
            float r7 = java.lang.Float.intBitsToFloat(r7)
            long r5 = r9 >> r1
            int r8 = (int) r5
            float r8 = java.lang.Float.intBitsToFloat(r8)
            long r9 = r9 & r3
            int r9 = (int) r9
            float r9 = java.lang.Float.intBitsToFloat(r9)
            r0.<init>(r2, r7, r8, r9)
            return r0
    }

    public static final U0.d e(long r8, long r10) {
            U0.d r0 = new U0.d
            r1 = 32
            long r2 = r8 >> r1
            int r2 = (int) r2
            float r3 = java.lang.Float.intBitsToFloat(r2)
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r8 = r8 & r4
            int r8 = (int) r8
            float r9 = java.lang.Float.intBitsToFloat(r8)
            float r2 = java.lang.Float.intBitsToFloat(r2)
            long r6 = r10 >> r1
            int r1 = (int) r6
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r1 = r1 + r2
            float r8 = java.lang.Float.intBitsToFloat(r8)
            long r10 = r10 & r4
            int r10 = (int) r10
            float r10 = java.lang.Float.intBitsToFloat(r10)
            float r10 = r10 + r8
            r0.<init>(r3, r9, r1, r10)
            return r0
    }

    public static void f(p089e.y r1, androidx.lifecycle.C r2, p308oi.l r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            e.B r0 = new e.B
            r0.<init>(r3)
            if (r2 == 0) goto L10
            r1.a(r2, r0)
            return
        L10:
            r1.b(r0)
            return
    }

    public static void g(java.lang.Throwable r1, java.lang.Throwable r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "exception"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r1 == r2) goto L11
            ki.a r0 = p189ii.b.f59901a
            r0.a(r1, r2)
        L11:
            return
    }

    public static final java.util.ArrayList h(Ta.AbstractC2377b r4, java.lang.Float r5, java.lang.Float r6, I.InterfaceC1249l r7, I.InterfaceC1249l r8, Nj.G r9) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r9, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            boolean r1 = r4 instanceof Ta.AbstractC2377b.C0220b
            if (r1 != 0) goto L4d
            boolean r1 = r4 instanceof Ta.AbstractC2377b.a
            if (r1 != 0) goto L4d
            boolean r1 = r4 instanceof Ta.AbstractC2377b.c
            r2 = 3
            r3 = 0
            if (r1 == 0) goto L36
            Ta.H r1 = new Ta.H
            r1.<init>(r5, r7, r4, r3)
            Nj.J0 r5 = Nj.C1699g.c(r9, r3, r3, r1, r2)
            r0.add(r5)
            Ta.I r5 = new Ta.I
            r5.<init>(r6, r8, r4, r3)
            Nj.J0 r4 = Nj.C1699g.c(r9, r3, r3, r5, r2)
            r0.add(r4)
            return r0
        L36:
            boolean r6 = r4 instanceof Ta.AbstractC2377b.d
            if (r6 == 0) goto L47
            Ta.J r6 = new Ta.J
            r6.<init>(r5, r7, r4, r3)
            Nj.J0 r4 = Nj.C1699g.c(r9, r3, r3, r6, r2)
            r0.add(r4)
            return r0
        L47:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        L4d:
            return r0
    }

    public static int i(android.content.Context r6, java.lang.String r7) {
            int r0 = android.os.Process.myPid()
            int r1 = android.os.Process.myUid()
            java.lang.String r2 = r6.getPackageName()
            int r0 = r6.checkPermission(r7, r0, r1)
            r3 = -1
            if (r0 != r3) goto L14
            goto L2f
        L14:
            java.lang.String r7 = android.app.AppOpsManager.permissionToOp(r7)
            r0 = 0
            if (r7 != 0) goto L1c
            goto L71
        L1c:
            if (r2 != 0) goto L30
            android.content.pm.PackageManager r2 = r6.getPackageManager()
            java.lang.String[] r2 = r2.getPackagesForUid(r1)
            if (r2 == 0) goto L2f
            int r4 = r2.length
            if (r4 > 0) goto L2c
            goto L2f
        L2c:
            r2 = r2[r0]
            goto L30
        L2f:
            return r3
        L30:
            int r3 = android.os.Process.myUid()
            java.lang.String r4 = r6.getPackageName()
            java.lang.Class<android.app.AppOpsManager> r5 = android.app.AppOpsManager.class
            if (r3 != r1) goto L65
            boolean r3 = java.util.Objects.equals(r4, r2)
            if (r3 == 0) goto L65
            java.lang.Object r3 = r6.getSystemService(r5)
            android.app.AppOpsManager r3 = (android.app.AppOpsManager) r3
            int r4 = android.os.Binder.getCallingUid()
            r5 = 1
            if (r3 != 0) goto L51
            r2 = r5
            goto L55
        L51:
            int r2 = r3.checkOpNoThrow(r7, r4, r2)
        L55:
            if (r2 == 0) goto L58
            goto L6f
        L58:
            java.lang.String r6 = r6.getOpPackageName()
            if (r3 != 0) goto L5f
            goto L63
        L5f:
            int r5 = r3.checkOpNoThrow(r7, r1, r6)
        L63:
            r2 = r5
            goto L6f
        L65:
            java.lang.Object r6 = r6.getSystemService(r5)
            android.app.AppOpsManager r6 = (android.app.AppOpsManager) r6
            int r2 = r6.noteProxyOpNoThrow(r7, r2)
        L6f:
            if (r2 != 0) goto L72
        L71:
            return r0
        L72:
            r6 = -2
            return r6
    }

    public static final fk.C4981y j(java.lang.String r9, java.lang.Enum[] r10, java.lang.String[] r11, java.lang.annotation.Annotation[][] r12) {
            java.lang.String r0 = "values"
            kotlin.jvm.internal.l.g(r10, r0)
            fk.x r0 = new fk.x
            int r1 = r10.length
            r0.<init>(r9, r1)
            int r1 = r10.length
            r2 = 0
            r3 = r2
            r4 = r3
        Lf:
            if (r3 >= r1) goto L3c
            r5 = r10[r3]
            int r6 = r4 + 1
            java.lang.Object r7 = p042bi.n.W(r4, r11)
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto L21
            java.lang.String r7 = r5.name()
        L21:
            r0.j(r7, r2)
            java.lang.Object r4 = p042bi.n.W(r4, r12)
            java.lang.annotation.Annotation[] r4 = (java.lang.annotation.Annotation[]) r4
            if (r4 == 0) goto L38
            int r5 = r4.length
            r7 = r2
        L2e:
            if (r7 >= r5) goto L38
            r8 = r4[r7]
            r0.k(r8)
            int r7 = r7 + 1
            goto L2e
        L38:
            int r3 = r3 + 1
            r4 = r6
            goto Lf
        L3c:
            fk.y r11 = new fk.y
            r11.<init>(r9, r10)
            r11.f58376b = r0
            return r11
    }

    public static final fk.C4981y k(java.lang.String r1, java.lang.Enum[] r2) {
            java.lang.String r0 = "values"
            kotlin.jvm.internal.l.g(r2, r0)
            fk.y r0 = new fk.y
            r0.<init>(r1, r2)
            return r0
    }

    public static Ei.n0 l(p087dj.f r3, Ei.InterfaceC1072e r4) {
            r0 = 0
            if (r3 == 0) goto L41
            if (r4 == 0) goto L3b
            java.util.Collection r4 = r4.f()
            int r1 = r4.size()
            r2 = 1
            if (r1 == r2) goto L11
            return r0
        L11:
            java.util.Iterator r4 = r4.iterator()
            java.lang.Object r4 = r4.next()
            Ei.d r4 = (Ei.InterfaceC1071d) r4
            java.util.List r4 = r4.g()
            java.util.Iterator r4 = r4.iterator()
        L23:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L3a
            java.lang.Object r1 = r4.next()
            Ei.n0 r1 = (Ei.n0) r1
            dj.f r2 = r1.getName()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L23
            return r1
        L3a:
            return r0
        L3b:
            r3 = 20
            b(r3)
            throw r0
        L41:
            r3 = 19
            b(r3)
            throw r0
    }

    public static final float m(float r3, java.util.List r4, float r5) {
            java.lang.String r0 = "keyframes"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto Lc
            return r5
        Lc:
            int r5 = r4.size()
            r0 = 0
            r1 = 1
            if (r5 != r1) goto L1f
            java.lang.Object r3 = r4.get(r0)
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            return r3
        L1f:
            r5 = 0
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 > 0) goto L2f
            java.lang.Object r3 = p042bi.v.b0(r4)
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            return r3
        L2f:
            r5 = 1065353216(0x3f800000, float:1.0)
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 < 0) goto L40
            java.lang.Object r3 = p042bi.v.l0(r4)
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            return r3
        L40:
            int r5 = r4.size()
            int r2 = r5 + (-1)
            float r2 = (float) r2
            float r3 = r3 * r2
            int r2 = (int) r3
            int r5 = r5 + (-2)
            int r5 = p425ui.j.h(r2, r0, r5)
            float r0 = (float) r5
            float r3 = r3 - r0
            java.lang.Object r0 = r4.get(r5)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r5 = r5 + r1
            java.lang.Object r4 = r4.get(r5)
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            float r4 = r4 - r0
            float r4 = r4 * r3
            float r4 = r4 + r0
            return r4
    }

    public static final boolean n(p426uj.AbstractC6333z r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            uj.o0 r1 = r1.K0()
            boolean r1 = r1 instanceof p426uj.AbstractC6327t
            return r1
    }

    public static final Nj.J0 o(I.C1231c r2, float r3, I.InterfaceC1249l r4, Nj.G r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "animationSpec"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r5, r0)
            Ta.K r0 = new Ta.K
            r1 = 0
            r0.<init>(r2, r3, r4, r1)
            r2 = 3
            Nj.J0 r2 = Nj.C1699g.c(r5, r1, r1, r0, r2)
            return r2
    }

    public static final void p(I.C1231c r2, float r3, Nj.G r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r4, r0)
            Ta.L r0 = new Ta.L
            r1 = 0
            r0.<init>(r2, r3, r1)
            r2 = 3
            Nj.C1699g.c(r4, r1, r1, r0, r2)
            return
    }

    public static final L0.u q(p308oi.l r2, p308oi.p r3) {
            F7.w r0 = new F7.w
            r1 = 1
            r0.<init>(r3, r1)
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, Original of androidx.compose.runtime.saveable.ListSaverKt.listSaver?>"
            kotlin.jvm.internal.l.e(r2, r3)
            r3 = 1
            kotlin.jvm.internal.J.d(r3, r2)
            L0.u r3 = new L0.u
            r3.<init>(r0, r2)
            return r3
    }

    public static final p426uj.H r(p426uj.AbstractC6333z r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            uj.o0 r1 = r1.K0()
            boolean r0 = r1 instanceof p426uj.AbstractC6327t
            if (r0 == 0) goto L12
            uj.t r1 = (p426uj.AbstractC6327t) r1
            uj.H r1 = r1.f77077b
            return r1
        L12:
            boolean r0 = r1 instanceof p426uj.H
            if (r0 == 0) goto L19
            uj.H r1 = (p426uj.H) r1
            return r1
        L19:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
    }

    public static java.util.LinkedHashSet s(p087dj.f r2, java.util.Collection r3, java.util.Collection r4, Ei.InterfaceC1072e r5, p348qj.r r6, p151gj.l r7, boolean r8) {
            r0 = 0
            if (r2 == 0) goto L37
            if (r3 == 0) goto L31
            if (r5 == 0) goto L2b
            if (r6 == 0) goto L25
            if (r7 == 0) goto L1f
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r1 = r6
            r6 = r5
            r5 = r4
            r4 = r3
            r3 = r2
            r2 = r7
            Oi.a r7 = new Oi.a
            r7.<init>(r1, r0, r8)
            r2.h(r3, r4, r5, r6, r7)
            return r0
        L1f:
            r2 = 17
            b(r2)
            throw r0
        L25:
            r2 = 16
            b(r2)
            throw r0
        L2b:
            r2 = 15
            b(r2)
            throw r0
        L31:
            r2 = 13
            b(r2)
            throw r0
        L37:
            r2 = 12
            b(r2)
            throw r0
    }

    public static java.util.LinkedHashSet t(p087dj.f r8, java.util.AbstractCollection r9, java.util.Collection r10, Ei.InterfaceC1072e r11, p348qj.r r12, p151gj.l r13) {
            r0 = 0
            if (r8 == 0) goto L24
            if (r11 == 0) goto L1f
            if (r12 == 0) goto L1a
            if (r13 == 0) goto L15
            r7 = 0
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            java.util.LinkedHashSet r8 = s(r1, r2, r3, r4, r5, r6, r7)
            return r8
        L15:
            r8 = 5
            b(r8)
            throw r0
        L1a:
            r8 = 4
            b(r8)
            throw r0
        L1f:
            r8 = 3
            b(r8)
            throw r0
        L24:
            r8 = 0
            b(r8)
            throw r0
    }

    public static java.util.LinkedHashSet u(p087dj.f r8, java.util.Collection r9, java.util.AbstractCollection r10, Ri.C2035n r11, Ji.i r12, p151gj.l r13) {
            r0 = 0
            if (r8 == 0) goto L2e
            if (r9 == 0) goto L29
            if (r11 == 0) goto L23
            if (r12 == 0) goto L1d
            if (r13 == 0) goto L17
            r7 = 1
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            java.util.LinkedHashSet r8 = s(r1, r2, r3, r4, r5, r6, r7)
            return r8
        L17:
            r8 = 11
            b(r8)
            throw r0
        L1d:
            r8 = 10
            b(r8)
            throw r0
        L23:
            r8 = 9
            b(r8)
            throw r0
        L29:
            r8 = 7
            b(r8)
            throw r0
        L2e:
            r8 = 6
            b(r8)
            throw r0
    }

    public static void v(Ta.AbstractC2377b r8, java.lang.Float r9, Nj.G r10) {
            Ta.M r4 = Ta.M.f21218a
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.l.g(r10, r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            boolean r0 = r8 instanceof Ta.AbstractC2377b.C0220b
            if (r0 != 0) goto L52
            boolean r0 = r8 instanceof Ta.AbstractC2377b.a
            if (r0 != 0) goto L52
            boolean r0 = r8 instanceof Ta.AbstractC2377b.c
            r6 = 3
            r7 = 0
            if (r0 == 0) goto L3b
            Ta.P r0 = new Ta.P
            r0.<init>(r9, r8, r4, r7)
            Nj.J0 r2 = Nj.C1699g.c(r10, r7, r7, r0, r6)
            Ta.Q r0 = new Ta.Q
            r0.<init>(r9, r8, r4, r7)
            Nj.J0 r3 = Nj.C1699g.c(r10, r7, r7, r0, r6)
            Ta.N r0 = new Ta.N
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            Nj.C1699g.c(r10, r7, r7, r0, r6)
            return
        L3b:
            boolean r0 = r8 instanceof Ta.AbstractC2377b.d
            if (r0 == 0) goto L4c
            Ta.O r0 = new Ta.O
            r0.<init>(r9, r8, r4, r7)
            Nj.J0 r8 = Nj.C1699g.c(r10, r7, r7, r0, r6)
            r1.add(r8)
            return
        L4c:
            ai.n r8 = new ai.n
            r8.<init>()
            throw r8
        L52:
            return
    }

    public static java.lang.String w(java.lang.Throwable r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.io.StringWriter r0 = new java.io.StringWriter
            r0.<init>()
            java.io.PrintWriter r1 = new java.io.PrintWriter
            r1.<init>(r0)
            r2.printStackTrace(r1)
            r1.flush()
            java.lang.String r2 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
    }

    public static final p426uj.H x(p426uj.AbstractC6333z r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            uj.o0 r1 = r1.K0()
            boolean r0 = r1 instanceof p426uj.AbstractC6327t
            if (r0 == 0) goto L12
            uj.t r1 = (p426uj.AbstractC6327t) r1
            uj.H r1 = r1.f77078c
            return r1
        L12:
            boolean r0 = r1 instanceof p426uj.H
            if (r0 == 0) goto L19
            uj.H r1 = (p426uj.H) r1
            return r1
        L19:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.i0()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
    }
}
