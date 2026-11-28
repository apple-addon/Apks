package T0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20700a = null;

        static {
                T0.H[] r0 = T0.H.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                T0.H r1 = T0.H.ActiveParent     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                T0.H r1 = T0.H.Active     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                T0.H r1 = T0.H.Captured     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                T0.H r1 = T0.H.Inactive     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                T0.N.a.f20700a = r0
                return
        }
    }

    public static final boolean a(T0.J r9, T0.C2350s.b r10) {
            T0.H r0 = r9.w2()
            int[] r1 = T0.N.a.f20700a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r2 = 4
            r3 = 3
            r4 = 0
            r5 = 2
            r6 = 1
            if (r0 == r6) goto L41
            if (r0 == r5) goto L3c
            if (r0 == r3) goto L3c
            if (r0 != r2) goto L36
            boolean r0 = d(r9, r10)
            if (r0 != 0) goto L8e
            T0.y r0 = r9.t2()
            boolean r0 = r0.f20746a
            if (r0 == 0) goto L32
            java.lang.Object r9 = r10.invoke(r9)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            goto L33
        L32:
            r9 = r4
        L33:
            if (r9 == 0) goto L8d
            goto L8e
        L36:
            ai.n r9 = new ai.n
            r9.<init>()
            throw r9
        L3c:
            boolean r9 = d(r9, r10)
            return r9
        L41:
            T0.J r0 = T0.L.c(r9)
            java.lang.String r7 = "ActiveParent must have a focusedChild"
            if (r0 == 0) goto L8f
            T0.H r8 = r0.w2()
            int r8 = r8.ordinal()
            r1 = r1[r8]
            if (r1 == r6) goto L6c
            if (r1 == r5) goto L67
            if (r1 == r3) goto L67
            if (r1 == r2) goto L61
            ai.n r9 = new ai.n
            r9.<init>()
            throw r9
        L61:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r7)
            throw r9
        L67:
            boolean r9 = c(r9, r0, r5, r10)
            return r9
        L6c:
            boolean r1 = a(r0, r10)
            if (r1 != 0) goto L8e
            boolean r9 = c(r9, r0, r5, r10)
            if (r9 != 0) goto L8e
            T0.y r9 = r0.t2()
            boolean r9 = r9.f20746a
            if (r9 == 0) goto L8d
            java.lang.Object r9 = r10.invoke(r0)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L8d
            goto L8e
        L8d:
            return r4
        L8e:
            return r6
        L8f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r7)
            throw r9
    }

    public static final boolean b(T0.J r3, T0.C2350s.b r4) {
            T0.H r0 = r3.w2()
            int[] r1 = T0.N.a.f20700a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L3b
            r1 = 2
            if (r0 == r1) goto L36
            r1 = 3
            if (r0 == r1) goto L36
            r1 = 4
            if (r0 != r1) goto L30
            T0.y r0 = r3.t2()
            boolean r0 = r0.f20746a
            if (r0 == 0) goto L2b
            java.lang.Object r3 = r4.invoke(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            return r3
        L2b:
            boolean r3 = e(r3, r4)
            return r3
        L30:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L36:
            boolean r3 = e(r3, r4)
            return r3
        L3b:
            T0.J r0 = T0.L.c(r3)
            if (r0 == 0) goto L51
            boolean r2 = b(r0, r4)
            if (r2 != 0) goto L50
            boolean r3 = c(r3, r0, r1, r4)
            if (r3 == 0) goto L4e
            goto L50
        L4e:
            r3 = 0
            return r3
        L50:
            return r1
        L51:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "ActiveParent must have a focusedChild"
            r3.<init>(r4)
            throw r3
    }

    public static final boolean c(T0.J r7, T0.J r8, int r9, T0.C2350s.b r10) {
            boolean r0 = f(r7, r8, r9, r10)
            if (r0 == 0) goto L8
            r7 = 1
            return r7
        L8:
            o1.q0 r0 = p291o1.C5571k.h(r7)
            T0.r r0 = r0.getFocusOwner()
            T0.J r2 = r0.f()
            T0.O r1 = new T0.O
            r3 = r7
            r4 = r8
            r5 = r9
            r6 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.Object r7 = T0.C2333a.a(r3, r5, r1)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            if (r7 == 0) goto L2a
            boolean r7 = r7.booleanValue()
            return r7
        L2a:
            r7 = 0
            return r7
    }

    public static final boolean d(T0.J r11, T0.C2350s.b r12) {
            r0 = 16
            T0.J[] r1 = new T0.J[r0]
            O0.i$c r2 = r11.f14367a
            boolean r2 = r2.f14366H
            if (r2 != 0) goto Lf
            java.lang.String r2 = "visitChildren called on an unattached node"
            p234l1.a.b(r2)
        Lf:
            B0.c r2 = new B0.c
            O0.i$c[] r3 = new O0.i.c[r0]
            r4 = 0
            r2.<init>(r4, r3)
            O0.i$c r11 = r11.f14367a
            O0.i$c r3 = r11.f14372f
            if (r3 != 0) goto L22
            p291o1.C5571k.a(r2, r11)
        L20:
            r11 = r4
            goto L26
        L22:
            r2.e(r3)
            goto L20
        L26:
            int r3 = r2.f757c
            r5 = 1
            if (r3 == 0) goto La3
            int r3 = r3 + (-1)
            java.lang.Object r3 = r2.t(r3)
            O0.i$c r3 = (O0.i.c) r3
            int r6 = r3.f14370d
            r6 = r6 & 1024(0x400, float:1.435E-42)
            if (r6 != 0) goto L3d
            p291o1.C5571k.a(r2, r3)
            goto L26
        L3d:
            if (r3 == 0) goto L26
            int r6 = r3.f14369c
            r6 = r6 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto La0
            r6 = 0
            r7 = r6
        L47:
            if (r3 == 0) goto L26
            boolean r8 = r3 instanceof T0.J
            if (r8 == 0) goto L65
            T0.J r3 = (T0.J) r3
            int r8 = r11 + 1
            int r9 = r1.length
            if (r9 >= r8) goto L61
            int r9 = r1.length
            int r10 = r9 * 2
            int r10 = java.lang.Math.max(r8, r10)
            java.lang.Object[] r10 = new java.lang.Object[r10]
            java.lang.System.arraycopy(r1, r4, r10, r4, r9)
            r1 = r10
        L61:
            r1[r11] = r3
            r11 = r8
            goto L9b
        L65:
            int r8 = r3.f14369c
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto L9b
            boolean r8 = r3 instanceof p291o1.AbstractC5575m
            if (r8 == 0) goto L9b
            r8 = r3
            o1.m r8 = (p291o1.AbstractC5575m) r8
            O0.i$c r8 = r8.f66782M
            r9 = r4
        L75:
            if (r8 == 0) goto L98
            int r10 = r8.f14369c
            r10 = r10 & 1024(0x400, float:1.435E-42)
            if (r10 == 0) goto L95
            int r9 = r9 + 1
            if (r9 != r5) goto L83
            r3 = r8
            goto L95
        L83:
            if (r7 != 0) goto L8c
            B0.c r7 = new B0.c
            O0.i$c[] r10 = new O0.i.c[r0]
            r7.<init>(r4, r10)
        L8c:
            if (r3 == 0) goto L92
            r7.e(r3)
            r3 = r6
        L92:
            r7.e(r8)
        L95:
            O0.i$c r8 = r8.f14372f
            goto L75
        L98:
            if (r9 != r5) goto L9b
            goto L47
        L9b:
            O0.i$c r3 = p291o1.C5571k.b(r7)
            goto L47
        La0:
            O0.i$c r3 = r3.f14372f
            goto L3d
        La3:
            T0.M r0 = T0.M.f20699a
            p242la.C5335f0.I(r1, r0, r4, r11)
            int r11 = r11 - r5
            int r0 = r1.length
            if (r11 >= r0) goto Lc2
        Lac:
            if (r11 < 0) goto Lc2
            r0 = r1[r11]
            T0.J r0 = (T0.J) r0
            boolean r2 = T0.L.d(r0)
            if (r2 == 0) goto Lbf
            boolean r0 = a(r0, r12)
            if (r0 == 0) goto Lbf
            return r5
        Lbf:
            int r11 = r11 + (-1)
            goto Lac
        Lc2:
            return r4
    }

    public static final boolean e(T0.J r11, T0.C2350s.b r12) {
            r0 = 16
            T0.J[] r1 = new T0.J[r0]
            O0.i$c r2 = r11.f14367a
            boolean r2 = r2.f14366H
            if (r2 != 0) goto Lf
            java.lang.String r2 = "visitChildren called on an unattached node"
            p234l1.a.b(r2)
        Lf:
            B0.c r2 = new B0.c
            O0.i$c[] r3 = new O0.i.c[r0]
            r4 = 0
            r2.<init>(r4, r3)
            O0.i$c r11 = r11.f14367a
            O0.i$c r3 = r11.f14372f
            if (r3 != 0) goto L22
            p291o1.C5571k.a(r2, r11)
        L20:
            r11 = r4
            goto L26
        L22:
            r2.e(r3)
            goto L20
        L26:
            int r3 = r2.f757c
            r5 = 1
            if (r3 == 0) goto La3
            int r3 = r3 + (-1)
            java.lang.Object r3 = r2.t(r3)
            O0.i$c r3 = (O0.i.c) r3
            int r6 = r3.f14370d
            r6 = r6 & 1024(0x400, float:1.435E-42)
            if (r6 != 0) goto L3d
            p291o1.C5571k.a(r2, r3)
            goto L26
        L3d:
            if (r3 == 0) goto L26
            int r6 = r3.f14369c
            r6 = r6 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto La0
            r6 = 0
            r7 = r6
        L47:
            if (r3 == 0) goto L26
            boolean r8 = r3 instanceof T0.J
            if (r8 == 0) goto L65
            T0.J r3 = (T0.J) r3
            int r8 = r11 + 1
            int r9 = r1.length
            if (r9 >= r8) goto L61
            int r9 = r1.length
            int r10 = r9 * 2
            int r10 = java.lang.Math.max(r8, r10)
            java.lang.Object[] r10 = new java.lang.Object[r10]
            java.lang.System.arraycopy(r1, r4, r10, r4, r9)
            r1 = r10
        L61:
            r1[r11] = r3
            r11 = r8
            goto L9b
        L65:
            int r8 = r3.f14369c
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto L9b
            boolean r8 = r3 instanceof p291o1.AbstractC5575m
            if (r8 == 0) goto L9b
            r8 = r3
            o1.m r8 = (p291o1.AbstractC5575m) r8
            O0.i$c r8 = r8.f66782M
            r9 = r4
        L75:
            if (r8 == 0) goto L98
            int r10 = r8.f14369c
            r10 = r10 & 1024(0x400, float:1.435E-42)
            if (r10 == 0) goto L95
            int r9 = r9 + 1
            if (r9 != r5) goto L83
            r3 = r8
            goto L95
        L83:
            if (r7 != 0) goto L8c
            B0.c r7 = new B0.c
            O0.i$c[] r10 = new O0.i.c[r0]
            r7.<init>(r4, r10)
        L8c:
            if (r3 == 0) goto L92
            r7.e(r3)
            r3 = r6
        L92:
            r7.e(r8)
        L95:
            O0.i$c r8 = r8.f14372f
            goto L75
        L98:
            if (r9 != r5) goto L9b
            goto L47
        L9b:
            O0.i$c r3 = p291o1.C5571k.b(r7)
            goto L47
        La0:
            O0.i$c r3 = r3.f14372f
            goto L3d
        La3:
            T0.M r0 = T0.M.f20699a
            p242la.C5335f0.I(r1, r0, r4, r11)
            r0 = r4
        La9:
            if (r0 >= r11) goto Lbf
            r2 = r1[r0]
            T0.J r2 = (T0.J) r2
            boolean r3 = T0.L.d(r2)
            if (r3 == 0) goto Lbc
            boolean r2 = b(r2, r12)
            if (r2 == 0) goto Lbc
            return r5
        Lbc:
            int r0 = r0 + 1
            goto La9
        Lbf:
            return r4
    }

    public static final boolean f(T0.J r12, T0.J r13, int r14, T0.C2350s.b r15) {
            T0.H r0 = r12.w2()
            T0.H r1 = T0.H.ActiveParent
            if (r0 != r1) goto L1ae
            r0 = 16
            T0.J[] r1 = new T0.J[r0]
            O0.i$c r2 = r12.f14367a
            boolean r2 = r2.f14366H
            if (r2 != 0) goto L17
            java.lang.String r2 = "visitChildren called on an unattached node"
            p234l1.a.b(r2)
        L17:
            B0.c r2 = new B0.c
            O0.i$c[] r3 = new O0.i.c[r0]
            r4 = 0
            r2.<init>(r4, r3)
            O0.i$c r3 = r12.f14367a
            O0.i$c r5 = r3.f14372f
            if (r5 != 0) goto L2a
            p291o1.C5571k.a(r2, r3)
        L28:
            r3 = r4
            goto L2e
        L2a:
            r2.e(r5)
            goto L28
        L2e:
            int r5 = r2.f757c
            r6 = 1
            r7 = 0
            if (r5 == 0) goto Lab
            int r5 = r5 + (-1)
            java.lang.Object r5 = r2.t(r5)
            O0.i$c r5 = (O0.i.c) r5
            int r8 = r5.f14370d
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 != 0) goto L46
            p291o1.C5571k.a(r2, r5)
            goto L2e
        L46:
            if (r5 == 0) goto L2e
            int r8 = r5.f14369c
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto La8
            r8 = r7
        L4f:
            if (r5 == 0) goto L2e
            boolean r9 = r5 instanceof T0.J
            if (r9 == 0) goto L6d
            T0.J r5 = (T0.J) r5
            int r9 = r3 + 1
            int r10 = r1.length
            if (r10 >= r9) goto L69
            int r10 = r1.length
            int r11 = r10 * 2
            int r11 = java.lang.Math.max(r9, r11)
            java.lang.Object[] r11 = new java.lang.Object[r11]
            java.lang.System.arraycopy(r1, r4, r11, r4, r10)
            r1 = r11
        L69:
            r1[r3] = r5
            r3 = r9
            goto La3
        L6d:
            int r9 = r5.f14369c
            r9 = r9 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto La3
            boolean r9 = r5 instanceof p291o1.AbstractC5575m
            if (r9 == 0) goto La3
            r9 = r5
            o1.m r9 = (p291o1.AbstractC5575m) r9
            O0.i$c r9 = r9.f66782M
            r10 = r4
        L7d:
            if (r9 == 0) goto La0
            int r11 = r9.f14369c
            r11 = r11 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L9d
            int r10 = r10 + 1
            if (r10 != r6) goto L8b
            r5 = r9
            goto L9d
        L8b:
            if (r8 != 0) goto L94
            B0.c r8 = new B0.c
            O0.i$c[] r11 = new O0.i.c[r0]
            r8.<init>(r4, r11)
        L94:
            if (r5 == 0) goto L9a
            r8.e(r5)
            r5 = r7
        L9a:
            r8.e(r9)
        L9d:
            O0.i$c r9 = r9.f14372f
            goto L7d
        La0:
            if (r10 != r6) goto La3
            goto L4f
        La3:
            O0.i$c r5 = p291o1.C5571k.b(r8)
            goto L4f
        La8:
            O0.i$c r5 = r5.f14372f
            goto L46
        Lab:
            T0.M r2 = T0.M.f20699a
            p242la.C5335f0.I(r1, r2, r4, r3)
            if (r14 != r6) goto Lde
            ui.f r2 = p425ui.j.n(r4, r3)
            int r3 = r2.f76976a
            int r2 = r2.f76977b
            if (r3 > r2) goto L10d
            r5 = r4
        Lbd:
            if (r5 == 0) goto Ld0
            r8 = r1[r3]
            T0.J r8 = (T0.J) r8
            boolean r9 = T0.L.d(r8)
            if (r9 == 0) goto Ld0
            boolean r8 = b(r8, r15)
            if (r8 == 0) goto Ld0
            goto Lfe
        Ld0:
            r8 = r1[r3]
            boolean r8 = kotlin.jvm.internal.l.c(r8, r13)
            if (r8 == 0) goto Ld9
            r5 = r6
        Ld9:
            if (r3 == r2) goto L10d
            int r3 = r3 + 1
            goto Lbd
        Lde:
            r2 = 2
            if (r14 != r2) goto L1a6
            ui.f r2 = p425ui.j.n(r4, r3)
            int r3 = r2.f76976a
            int r2 = r2.f76977b
            if (r3 > r2) goto L10d
            r5 = r4
        Lec:
            if (r5 == 0) goto Lff
            r8 = r1[r2]
            T0.J r8 = (T0.J) r8
            boolean r9 = T0.L.d(r8)
            if (r9 == 0) goto Lff
            boolean r8 = a(r8, r15)
            if (r8 == 0) goto Lff
        Lfe:
            return r6
        Lff:
            r8 = r1[r2]
            boolean r8 = kotlin.jvm.internal.l.c(r8, r13)
            if (r8 == 0) goto L108
            r5 = r6
        L108:
            if (r2 == r3) goto L10d
            int r2 = r2 + (-1)
            goto Lec
        L10d:
            if (r14 != r6) goto L111
            goto L1a5
        L111:
            T0.y r13 = r12.t2()
            boolean r13 = r13.f20746a
            if (r13 == 0) goto L1a5
            O0.i$c r13 = r12.f14367a
            boolean r13 = r13.f14366H
            if (r13 != 0) goto L124
            java.lang.String r13 = "visitAncestors called on an unattached node"
            p234l1.a.b(r13)
        L124:
            O0.i$c r13 = r12.f14367a
            O0.i$c r13 = r13.f14371e
            o1.E r14 = p291o1.C5571k.g(r12)
        L12c:
            if (r14 == 0) goto L197
            o1.b0 r1 = r14.f66494i0
            O0.i$c r1 = r1.f66680f
            int r1 = r1.f14370d
            r1 = r1 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L188
        L138:
            if (r13 == 0) goto L188
            int r1 = r13.f14369c
            r1 = r1 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L185
            r1 = r13
            r2 = r7
        L142:
            if (r1 == 0) goto L185
            boolean r3 = r1 instanceof T0.J
            if (r3 == 0) goto L14a
            r7 = r1
            goto L197
        L14a:
            int r3 = r1.f14369c
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L180
            boolean r3 = r1 instanceof p291o1.AbstractC5575m
            if (r3 == 0) goto L180
            r3 = r1
            o1.m r3 = (p291o1.AbstractC5575m) r3
            O0.i$c r3 = r3.f66782M
            r5 = r4
        L15a:
            if (r3 == 0) goto L17d
            int r8 = r3.f14369c
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto L17a
            int r5 = r5 + 1
            if (r5 != r6) goto L168
            r1 = r3
            goto L17a
        L168:
            if (r2 != 0) goto L171
            B0.c r2 = new B0.c
            O0.i$c[] r8 = new O0.i.c[r0]
            r2.<init>(r4, r8)
        L171:
            if (r1 == 0) goto L177
            r2.e(r1)
            r1 = r7
        L177:
            r2.e(r3)
        L17a:
            O0.i$c r3 = r3.f14372f
            goto L15a
        L17d:
            if (r5 != r6) goto L180
            goto L142
        L180:
            O0.i$c r1 = p291o1.C5571k.b(r2)
            goto L142
        L185:
            O0.i$c r13 = r13.f14371e
            goto L138
        L188:
            o1.E r14 = r14.H()
            if (r14 == 0) goto L195
            o1.b0 r13 = r14.f66494i0
            if (r13 == 0) goto L195
            o1.I0 r13 = r13.f66679e
            goto L12c
        L195:
            r13 = r7
            goto L12c
        L197:
            if (r7 != 0) goto L19a
            goto L1a5
        L19a:
            java.lang.Object r12 = r15.invoke(r12)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            return r12
        L1a5:
            return r4
        L1a6:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "This function should only be used for 1-D focus search"
            r12.<init>(r13)
            throw r12
        L1ae:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "This function should only be used within a parent that has focus."
            r12.<init>(r13)
            throw r12
    }
}
