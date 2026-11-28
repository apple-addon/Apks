package R6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Re.Q, com.airbnb.epoxy.k0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static W6.a f16945b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static java.lang.String f16946c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f16947d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16948a;

    public /* synthetic */ b(int r1) {
            r0 = this;
            r0.f16948a = r1
            r0.<init>()
            return
    }

    public static final hk.T c(gk.r r1, Hi.K r2, char[] r3) {
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r1, r0)
            hk.T r1 = new hk.T
            r1.<init>(r2, r3)
            return r1
    }

    public static final O0.i d(O0.i r9, float r10) {
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r0 != 0) goto L7
            return r9
        L7:
            r6 = 0
            r7 = 1
            r2 = 0
            r3 = 0
            r5 = 0
            r8 = 520187(0x7effb, float:7.28937E-40)
            r1 = r9
            r4 = r10
            O0.i r9 = V0.L.c(r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
    }

    public static final float e(I.InterfaceC1274y r1, float r2, float r3) {
            I.q1 r1 = r1.a()
            I.o r0 = new I.o
            r0.<init>(r2)
            I.o r2 = new I.o
            r2.<init>(r3)
            I.s r1 = r1.b(r0, r2)
            I.o r1 = (I.C1255o) r1
            float r1 = r1.f6810a
            return r1
    }

    public static int f(java.lang.String r6, java.lang.String r7, boolean r8) {
            W6.a r0 = R6.b.f16945b
            if (r0 != 0) goto L6
            r6 = 0
            return r6
        L6:
            r1 = 3
            r4 = 0
            r2 = r6
            r3 = r7
            r5 = r8
            int r6 = r0.a(r1, r2, r3, r4, r5)
            return r6
    }

    public static synchronized void g() {
            java.lang.Class<R6.b> r1 = R6.b.class
            monitor-enter(r1)
            W6.a r0 = R6.b.f16945b     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L1e
            r0.getClass()     // Catch: java.lang.Throwable -> L20
            V6.a r2 = new V6.a     // Catch: java.lang.Throwable -> L20
            java.lang.String r6 = "clear"
            java.lang.String r7 = ""
            r4 = 0
            r5 = 0
            r8 = 0
            r3 = -2
            r2.<init>(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L20
            java.lang.Object r0 = r0.f24791a     // Catch: java.lang.Throwable -> L20
            Xh.a r0 = (Xh.a) r0     // Catch: java.lang.Throwable -> L20
            r0.c(r2)     // Catch: java.lang.Throwable -> L20
        L1e:
            monitor-exit(r1)
            return
        L20:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L20
            throw r0
    }

    public static final p291o1.L0 h(O0.i.c r10, java.lang.Object r11) {
            O0.i$c r0 = r10.f14367a
            boolean r0 = r0.f14366H
            if (r0 != 0) goto Lb
            java.lang.String r0 = "visitAncestors called on an unattached node"
            p234l1.a.b(r0)
        Lb:
            O0.i$c r0 = r10.f14367a
            O0.i$c r0 = r0.f14371e
            o1.E r10 = p291o1.C5571k.g(r10)
        L13:
            r1 = 0
            if (r10 == 0) goto L8c
            o1.b0 r2 = r10.f66494i0
            O0.i$c r2 = r2.f66680f
            int r2 = r2.f14370d
            r3 = 262144(0x40000, float:3.67342E-40)
            r2 = r2 & r3
            if (r2 == 0) goto L7d
        L21:
            if (r0 == 0) goto L7d
            int r2 = r0.f14369c
            r2 = r2 & r3
            if (r2 == 0) goto L7a
            r2 = r0
            r4 = r1
        L2a:
            if (r2 == 0) goto L7a
            boolean r5 = r2 instanceof p291o1.L0
            if (r5 == 0) goto L3d
            o1.L0 r2 = (p291o1.L0) r2
            java.lang.Object r5 = r2.x()
            boolean r5 = kotlin.jvm.internal.l.c(r11, r5)
            if (r5 == 0) goto L75
            return r2
        L3d:
            int r5 = r2.f14369c
            r5 = r5 & r3
            if (r5 == 0) goto L75
            boolean r5 = r2 instanceof p291o1.AbstractC5575m
            if (r5 == 0) goto L75
            r5 = r2
            o1.m r5 = (p291o1.AbstractC5575m) r5
            O0.i$c r5 = r5.f66782M
            r6 = 0
            r7 = r6
        L4d:
            r8 = 1
            if (r5 == 0) goto L72
            int r9 = r5.f14369c
            r9 = r9 & r3
            if (r9 == 0) goto L6f
            int r7 = r7 + 1
            if (r7 != r8) goto L5b
            r2 = r5
            goto L6f
        L5b:
            if (r4 != 0) goto L66
            B0.c r4 = new B0.c
            r8 = 16
            O0.i$c[] r8 = new O0.i.c[r8]
            r4.<init>(r6, r8)
        L66:
            if (r2 == 0) goto L6c
            r4.e(r2)
            r2 = r1
        L6c:
            r4.e(r5)
        L6f:
            O0.i$c r5 = r5.f14372f
            goto L4d
        L72:
            if (r7 != r8) goto L75
            goto L2a
        L75:
            O0.i$c r2 = p291o1.C5571k.b(r4)
            goto L2a
        L7a:
            O0.i$c r0 = r0.f14371e
            goto L21
        L7d:
            o1.E r10 = r10.H()
            if (r10 == 0) goto L8a
            o1.b0 r0 = r10.f66494i0
            if (r0 == 0) goto L8a
            o1.I0 r0 = r0.f66679e
            goto L13
        L8a:
            r0 = r1
            goto L13
        L8c:
            return r1
    }

    public static final void i(p291o1.InterfaceC5569j r10, java.lang.Object r11, p308oi.l r12) {
            O0.i$c r0 = r10.g()
            boolean r0 = r0.f14366H
            if (r0 != 0) goto Ld
            java.lang.String r0 = "visitAncestors called on an unattached node"
            p234l1.a.b(r0)
        Ld:
            O0.i$c r0 = r10.g()
            O0.i$c r0 = r0.f14371e
            o1.E r10 = p291o1.C5571k.g(r10)
        L17:
            if (r10 == 0) goto La9
            o1.b0 r1 = r10.f66494i0
            O0.i$c r1 = r1.f66680f
            int r1 = r1.f14370d
            r2 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r2
            r3 = 0
            if (r1 == 0) goto L98
        L25:
            if (r0 == 0) goto L98
            int r1 = r0.f14369c
            r1 = r1 & r2
            if (r1 == 0) goto L95
            r1 = r0
            r4 = r3
        L2e:
            if (r1 == 0) goto L95
            boolean r5 = r1 instanceof p291o1.L0
            r6 = 1
            if (r5 == 0) goto L4f
            o1.L0 r1 = (p291o1.L0) r1
            java.lang.Object r5 = r1.x()
            boolean r5 = kotlin.jvm.internal.l.c(r11, r5)
            if (r5 == 0) goto L4b
            java.lang.Object r1 = r12.invoke(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r6 = r1.booleanValue()
        L4b:
            if (r6 != 0) goto L90
            goto La9
        L4f:
            int r5 = r1.f14369c
            r5 = r5 & r2
            r7 = 0
            if (r5 == 0) goto L57
            r5 = r6
            goto L58
        L57:
            r5 = r7
        L58:
            if (r5 == 0) goto L90
            boolean r5 = r1 instanceof p291o1.AbstractC5575m
            if (r5 == 0) goto L90
            r5 = r1
            o1.m r5 = (p291o1.AbstractC5575m) r5
            O0.i$c r5 = r5.f66782M
            r8 = r7
        L64:
            if (r5 == 0) goto L8d
            int r9 = r5.f14369c
            r9 = r9 & r2
            if (r9 == 0) goto L6d
            r9 = r6
            goto L6e
        L6d:
            r9 = r7
        L6e:
            if (r9 == 0) goto L8a
            int r8 = r8 + 1
            if (r8 != r6) goto L76
            r1 = r5
            goto L8a
        L76:
            if (r4 != 0) goto L81
            B0.c r4 = new B0.c
            r9 = 16
            O0.i$c[] r9 = new O0.i.c[r9]
            r4.<init>(r7, r9)
        L81:
            if (r1 == 0) goto L87
            r4.e(r1)
            r1 = r3
        L87:
            r4.e(r5)
        L8a:
            O0.i$c r5 = r5.f14372f
            goto L64
        L8d:
            if (r8 != r6) goto L90
            goto L2e
        L90:
            O0.i$c r1 = p291o1.C5571k.b(r4)
            goto L2e
        L95:
            O0.i$c r0 = r0.f14371e
            goto L25
        L98:
            o1.E r10 = r10.H()
            if (r10 == 0) goto La6
            o1.b0 r0 = r10.f66494i0
            if (r0 == 0) goto La6
            o1.I0 r0 = r0.f66679e
            goto L17
        La6:
            r0 = r3
            goto L17
        La9:
            return
    }

    public static final void j(p291o1.L0 r11, p308oi.l r12) {
            r0 = r11
            O0.i$c r0 = (O0.i.c) r0
            O0.i$c r1 = r0.f14367a
            boolean r1 = r1.f14366H
            if (r1 != 0) goto Le
            java.lang.String r1 = "visitAncestors called on an unattached node"
            p234l1.a.b(r1)
        Le:
            O0.i$c r0 = r0.f14367a
            O0.i$c r0 = r0.f14371e
            o1.E r1 = p291o1.C5571k.g(r11)
        L16:
            if (r1 == 0) goto Lb7
            o1.b0 r2 = r1.f66494i0
            O0.i$c r2 = r2.f66680f
            int r2 = r2.f14370d
            r3 = 262144(0x40000, float:3.67342E-40)
            r2 = r2 & r3
            r4 = 0
            if (r2 == 0) goto La6
        L24:
            if (r0 == 0) goto La6
            int r2 = r0.f14369c
            r2 = r2 & r3
            if (r2 == 0) goto La2
            r2 = r0
            r5 = r4
        L2d:
            if (r2 == 0) goto La2
            boolean r6 = r2 instanceof p291o1.L0
            r7 = 1
            if (r6 == 0) goto L5c
            o1.L0 r2 = (p291o1.L0) r2
            java.lang.Object r6 = r11.x()
            java.lang.Object r8 = r2.x()
            boolean r6 = kotlin.jvm.internal.l.c(r6, r8)
            if (r6 == 0) goto L58
            java.lang.Class r6 = r11.getClass()
            java.lang.Class r8 = r2.getClass()
            if (r6 != r8) goto L58
            java.lang.Object r2 = r12.invoke(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r7 = r2.booleanValue()
        L58:
            if (r7 != 0) goto L9d
            goto Lb7
        L5c:
            int r6 = r2.f14369c
            r6 = r6 & r3
            r8 = 0
            if (r6 == 0) goto L64
            r6 = r7
            goto L65
        L64:
            r6 = r8
        L65:
            if (r6 == 0) goto L9d
            boolean r6 = r2 instanceof p291o1.AbstractC5575m
            if (r6 == 0) goto L9d
            r6 = r2
            o1.m r6 = (p291o1.AbstractC5575m) r6
            O0.i$c r6 = r6.f66782M
            r9 = r8
        L71:
            if (r6 == 0) goto L9a
            int r10 = r6.f14369c
            r10 = r10 & r3
            if (r10 == 0) goto L7a
            r10 = r7
            goto L7b
        L7a:
            r10 = r8
        L7b:
            if (r10 == 0) goto L97
            int r9 = r9 + 1
            if (r9 != r7) goto L83
            r2 = r6
            goto L97
        L83:
            if (r5 != 0) goto L8e
            B0.c r5 = new B0.c
            r10 = 16
            O0.i$c[] r10 = new O0.i.c[r10]
            r5.<init>(r8, r10)
        L8e:
            if (r2 == 0) goto L94
            r5.e(r2)
            r2 = r4
        L94:
            r5.e(r6)
        L97:
            O0.i$c r6 = r6.f14372f
            goto L71
        L9a:
            if (r9 != r7) goto L9d
            goto L2d
        L9d:
            O0.i$c r2 = p291o1.C5571k.b(r5)
            goto L2d
        La2:
            O0.i$c r0 = r0.f14371e
            goto L24
        La6:
            o1.E r1 = r1.H()
            if (r1 == 0) goto Lb4
            o1.b0 r0 = r1.f66494i0
            if (r0 == 0) goto Lb4
            o1.I0 r0 = r0.f66679e
            goto L16
        Lb4:
            r0 = r4
            goto L16
        Lb7:
            return
    }

    public static final void k(p291o1.InterfaceC5569j r12, java.lang.String r13, p308oi.l r14) {
            O0.i$c r0 = r12.g()
            boolean r0 = r0.f14366H
            if (r0 != 0) goto Ld
            java.lang.String r0 = "visitSubtreeIf called on an unattached node"
            p234l1.a.b(r0)
        Ld:
            B0.c r0 = new B0.c
            r1 = 16
            O0.i$c[] r2 = new O0.i.c[r1]
            r3 = 0
            r0.<init>(r3, r2)
            O0.i$c r2 = r12.g()
            O0.i$c r2 = r2.f14372f
            if (r2 != 0) goto L27
            O0.i$c r12 = r12.g()
            p291o1.C5571k.a(r0, r12)
            goto L2a
        L27:
            r0.e(r2)
        L2a:
            int r12 = r0.f757c
            if (r12 == 0) goto Lb3
            int r12 = r12 + (-1)
            java.lang.Object r12 = r0.t(r12)
            O0.i$c r12 = (O0.i.c) r12
            int r2 = r12.f14370d
            r4 = 262144(0x40000, float:3.67342E-40)
            r2 = r2 & r4
            if (r2 == 0) goto Lae
            r2 = r12
        L3e:
            if (r2 == 0) goto Lae
            boolean r5 = r2.f14366H
            if (r5 == 0) goto Lae
            int r5 = r2.f14369c
            r5 = r5 & r4
            if (r5 == 0) goto Lab
            r5 = 0
            r6 = r2
            r7 = r5
        L4c:
            if (r6 == 0) goto Lab
            boolean r8 = r6 instanceof p291o1.L0
            if (r8 == 0) goto L71
            o1.L0 r6 = (p291o1.L0) r6
            java.lang.Object r8 = r6.x()
            boolean r8 = r13.equals(r8)
            if (r8 == 0) goto L65
            java.lang.Object r6 = r14.invoke(r6)
            o1.K0 r6 = (p291o1.K0) r6
            goto L67
        L65:
            o1.K0 r6 = p291o1.K0.ContinueTraversal
        L67:
            o1.K0 r8 = p291o1.K0.CancelTraversal
            if (r6 != r8) goto L6c
            goto Lb3
        L6c:
            o1.K0 r8 = p291o1.K0.SkipSubtreeAndContinueTraversal
            if (r6 == r8) goto L2a
            goto La6
        L71:
            int r8 = r6.f14369c
            r8 = r8 & r4
            if (r8 == 0) goto La6
            boolean r8 = r6 instanceof p291o1.AbstractC5575m
            if (r8 == 0) goto La6
            r8 = r6
            o1.m r8 = (p291o1.AbstractC5575m) r8
            O0.i$c r8 = r8.f66782M
            r9 = r3
        L80:
            r10 = 1
            if (r8 == 0) goto La3
            int r11 = r8.f14369c
            r11 = r11 & r4
            if (r11 == 0) goto La0
            int r9 = r9 + 1
            if (r9 != r10) goto L8e
            r6 = r8
            goto La0
        L8e:
            if (r7 != 0) goto L97
            B0.c r7 = new B0.c
            O0.i$c[] r10 = new O0.i.c[r1]
            r7.<init>(r3, r10)
        L97:
            if (r6 == 0) goto L9d
            r7.e(r6)
            r6 = r5
        L9d:
            r7.e(r8)
        La0:
            O0.i$c r8 = r8.f14372f
            goto L80
        La3:
            if (r9 != r10) goto La6
            goto L4c
        La6:
            O0.i$c r6 = p291o1.C5571k.b(r7)
            goto L4c
        Lab:
            O0.i$c r2 = r2.f14372f
            goto L3e
        Lae:
            p291o1.C5571k.a(r0, r12)
            goto L2a
        Lb3:
            return
    }

    public static final void l(p291o1.L0 r13, p308oi.l r14) {
            O0.i$c r0 = r13.g()
            boolean r0 = r0.f14366H
            if (r0 != 0) goto Ld
            java.lang.String r0 = "visitSubtreeIf called on an unattached node"
            p234l1.a.b(r0)
        Ld:
            B0.c r0 = new B0.c
            r1 = 16
            O0.i$c[] r2 = new O0.i.c[r1]
            r3 = 0
            r0.<init>(r3, r2)
            O0.i$c r2 = r13.g()
            O0.i$c r2 = r2.f14372f
            if (r2 != 0) goto L27
            O0.i$c r2 = r13.g()
            p291o1.C5571k.a(r0, r2)
            goto L2a
        L27:
            r0.e(r2)
        L2a:
            int r2 = r0.f757c
            if (r2 == 0) goto Lc1
            int r2 = r2 + (-1)
            java.lang.Object r2 = r0.t(r2)
            O0.i$c r2 = (O0.i.c) r2
            int r4 = r2.f14370d
            r5 = 262144(0x40000, float:3.67342E-40)
            r4 = r4 & r5
            if (r4 == 0) goto Lbc
            r4 = r2
        L3e:
            if (r4 == 0) goto Lbc
            boolean r6 = r4.f14366H
            if (r6 == 0) goto Lbc
            int r6 = r4.f14369c
            r6 = r6 & r5
            if (r6 == 0) goto Lb9
            r6 = 0
            r7 = r4
            r8 = r6
        L4c:
            if (r7 == 0) goto Lb9
            boolean r9 = r7 instanceof p291o1.L0
            if (r9 == 0) goto L7f
            o1.L0 r7 = (p291o1.L0) r7
            java.lang.Object r9 = r13.x()
            java.lang.Object r10 = r7.x()
            boolean r9 = kotlin.jvm.internal.l.c(r9, r10)
            if (r9 == 0) goto L73
            java.lang.Class r9 = r13.getClass()
            java.lang.Class r10 = r7.getClass()
            if (r9 != r10) goto L73
            java.lang.Object r7 = r14.invoke(r7)
            o1.K0 r7 = (p291o1.K0) r7
            goto L75
        L73:
            o1.K0 r7 = p291o1.K0.ContinueTraversal
        L75:
            o1.K0 r9 = p291o1.K0.CancelTraversal
            if (r7 != r9) goto L7a
            goto Lc1
        L7a:
            o1.K0 r9 = p291o1.K0.SkipSubtreeAndContinueTraversal
            if (r7 == r9) goto L2a
            goto Lb4
        L7f:
            int r9 = r7.f14369c
            r9 = r9 & r5
            if (r9 == 0) goto Lb4
            boolean r9 = r7 instanceof p291o1.AbstractC5575m
            if (r9 == 0) goto Lb4
            r9 = r7
            o1.m r9 = (p291o1.AbstractC5575m) r9
            O0.i$c r9 = r9.f66782M
            r10 = r3
        L8e:
            r11 = 1
            if (r9 == 0) goto Lb1
            int r12 = r9.f14369c
            r12 = r12 & r5
            if (r12 == 0) goto Lae
            int r10 = r10 + 1
            if (r10 != r11) goto L9c
            r7 = r9
            goto Lae
        L9c:
            if (r8 != 0) goto La5
            B0.c r8 = new B0.c
            O0.i$c[] r11 = new O0.i.c[r1]
            r8.<init>(r3, r11)
        La5:
            if (r7 == 0) goto Lab
            r8.e(r7)
            r7 = r6
        Lab:
            r8.e(r9)
        Lae:
            O0.i$c r9 = r9.f14372f
            goto L8e
        Lb1:
            if (r10 != r11) goto Lb4
            goto L4c
        Lb4:
            O0.i$c r7 = p291o1.C5571k.b(r8)
            goto L4c
        Lb9:
            O0.i$c r4 = r4.f14372f
            goto L3e
        Lbc:
            p291o1.C5571k.a(r0, r2)
            goto L2a
        Lc1:
            return
    }

    public static void m(java.lang.String r6, java.lang.String r7) {
            W6.a r0 = R6.b.f16945b
            if (r0 != 0) goto L5
            return
        L5:
            r4 = 0
            r5 = 0
            r1 = 5
            r2 = r6
            r3 = r7
            r0.a(r1, r2, r3, r4, r5)
            return
    }

    public static boolean n(byte r1) {
            r0 = -65
            if (r1 <= r0) goto L6
            r1 = 1
            return r1
        L6:
            r1 = 0
            return r1
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f16948a
            switch(r2) {
                case 2: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.s5 r2 = com.google.android.gms.internal.measurement.C4690s5.f53879b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.r5 r2 = (com.google.android.gms.internal.measurement.InterfaceC4683r5) r2
            long r0 = r2.f()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
        L16:
            com.google.android.gms.internal.measurement.L5 r2 = com.google.android.gms.internal.measurement.L5.f53551b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.P5 r2 = (com.google.android.gms.internal.measurement.P5) r2
            boolean r2 = r2.a()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }

    @Override // com.airbnb.epoxy.k0
    public void b(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.airbnb.epoxy.k0
    public void stop() {
            r0 = this;
            return
    }
}
