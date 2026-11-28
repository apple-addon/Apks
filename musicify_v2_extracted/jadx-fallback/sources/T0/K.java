package T0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20696a = null;

        static {
                T0.H[] r0 = T0.H.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                T0.H r1 = T0.H.Active     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                T0.H r1 = T0.H.Captured     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                T0.H r1 = T0.H.ActiveParent     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                T0.H r1 = T0.H.Inactive     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                T0.K.a.f20696a = r0
                return
        }
    }

    public static final boolean a(T0.J r3, boolean r4) {
            T0.H r0 = r3.w2()
            int[] r1 = T0.K.a.f20696a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L38
            r2 = 2
            if (r0 == r2) goto L37
            r2 = 3
            if (r0 == r2) goto L1f
            r3 = 4
            if (r0 != r3) goto L19
            goto L38
        L19:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L1f:
            T0.J r0 = T0.L.c(r3)
            if (r0 == 0) goto L2a
            boolean r4 = a(r0, r4)
            goto L2b
        L2a:
            r4 = r1
        L2b:
            if (r4 == 0) goto L35
            T0.H r4 = T0.H.ActiveParent
            T0.H r0 = T0.H.Inactive
            r3.s2(r4, r0)
            return r1
        L35:
            r3 = 0
            return r3
        L37:
            return r4
        L38:
            return r1
    }

    public static final T0.EnumC2335c b(T0.J r5, int r6) {
            T0.H r0 = r5.w2()
            int[] r1 = T0.K.a.f20696a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L89
            r2 = 2
            if (r0 == r2) goto L86
            r2 = 3
            if (r0 == r2) goto L1f
            r5 = 4
            if (r0 != r5) goto L19
            goto L89
        L19:
            ai.n r5 = new ai.n
            r5.<init>()
            throw r5
        L1f:
            T0.J r0 = T0.L.c(r5)
            if (r0 == 0) goto L7e
            T0.c r0 = b(r0, r6)
            T0.c r2 = T0.EnumC2335c.None
            if (r0 != r2) goto L2e
            r0 = 0
        L2e:
            if (r0 != 0) goto L7d
            boolean r0 = r5.f20687Q
            if (r0 != 0) goto L7c
            r5.f20687Q = r1
            r0 = 0
            T0.y r1 = r5.t2()     // Catch: java.lang.Throwable -> L60
            T0.b r3 = new T0.b     // Catch: java.lang.Throwable -> L60
            r3.<init>(r6)     // Catch: java.lang.Throwable -> L60
            o1.q0 r6 = p291o1.C5571k.h(r5)     // Catch: java.lang.Throwable -> L60
            T0.r r6 = r6.getFocusOwner()     // Catch: java.lang.Throwable -> L60
            T0.J r4 = r6.f()     // Catch: java.lang.Throwable -> L60
            kotlin.jvm.internal.n r1 = r1.f20756k     // Catch: java.lang.Throwable -> L60
            r1.invoke(r3)     // Catch: java.lang.Throwable -> L60
            T0.J r6 = r6.f()     // Catch: java.lang.Throwable -> L60
            boolean r1 = r3.f20713b     // Catch: java.lang.Throwable -> L60
            if (r1 == 0) goto L62
            T0.A r6 = T0.A.f20678b     // Catch: java.lang.Throwable -> L60
            T0.c r6 = T0.EnumC2335c.Cancelled     // Catch: java.lang.Throwable -> L60
            r5.f20687Q = r0
            return r6
        L60:
            r6 = move-exception
            goto L79
        L62:
            if (r4 == r6) goto L76
            if (r6 == 0) goto L76
            T0.A r6 = T0.A.f20680d     // Catch: java.lang.Throwable -> L60
            T0.A r1 = T0.A.f20679c     // Catch: java.lang.Throwable -> L60
            if (r6 != r1) goto L71
            T0.c r6 = T0.EnumC2335c.Cancelled     // Catch: java.lang.Throwable -> L60
            r5.f20687Q = r0
            return r6
        L71:
            T0.c r6 = T0.EnumC2335c.Redirected     // Catch: java.lang.Throwable -> L60
            r5.f20687Q = r0
            return r6
        L76:
            r5.f20687Q = r0
            return r2
        L79:
            r5.f20687Q = r0
            throw r6
        L7c:
            return r2
        L7d:
            return r0
        L7e:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "ActiveParent with no focused child"
            r5.<init>(r6)
            throw r5
        L86:
            T0.c r5 = T0.EnumC2335c.Cancelled
            return r5
        L89:
            T0.c r5 = T0.EnumC2335c.None
            return r5
    }

    public static final T0.EnumC2335c c(T0.J r4, int r5) {
            boolean r0 = r4.f20688T
            if (r0 != 0) goto L4d
            r0 = 1
            r4.f20688T = r0
            r0 = 0
            T0.y r1 = r4.t2()     // Catch: java.lang.Throwable -> L31
            T0.b r2 = new T0.b     // Catch: java.lang.Throwable -> L31
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L31
            o1.q0 r5 = p291o1.C5571k.h(r4)     // Catch: java.lang.Throwable -> L31
            T0.r r5 = r5.getFocusOwner()     // Catch: java.lang.Throwable -> L31
            T0.J r3 = r5.f()     // Catch: java.lang.Throwable -> L31
            kotlin.jvm.internal.n r1 = r1.f20755j     // Catch: java.lang.Throwable -> L31
            r1.invoke(r2)     // Catch: java.lang.Throwable -> L31
            T0.J r5 = r5.f()     // Catch: java.lang.Throwable -> L31
            boolean r1 = r2.f20713b     // Catch: java.lang.Throwable -> L31
            if (r1 == 0) goto L33
            T0.A r5 = T0.A.f20678b     // Catch: java.lang.Throwable -> L31
            T0.c r5 = T0.EnumC2335c.Cancelled     // Catch: java.lang.Throwable -> L31
            r4.f20688T = r0
            return r5
        L31:
            r5 = move-exception
            goto L4a
        L33:
            if (r3 == r5) goto L47
            if (r5 == 0) goto L47
            T0.A r5 = T0.A.f20680d     // Catch: java.lang.Throwable -> L31
            T0.A r1 = T0.A.f20679c     // Catch: java.lang.Throwable -> L31
            if (r5 != r1) goto L42
            T0.c r5 = T0.EnumC2335c.Cancelled     // Catch: java.lang.Throwable -> L31
            r4.f20688T = r0
            return r5
        L42:
            T0.c r5 = T0.EnumC2335c.Redirected     // Catch: java.lang.Throwable -> L31
            r4.f20688T = r0
            return r5
        L47:
            r4.f20688T = r0
            goto L4d
        L4a:
            r4.f20688T = r0
            throw r5
        L4d:
            T0.c r4 = T0.EnumC2335c.None
            return r4
    }

    public static final T0.EnumC2335c d(T0.J r12, int r13) {
            T0.H r0 = r12.w2()
            int[] r1 = T0.K.a.f20696a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto Lf3
            r2 = 2
            if (r0 == r2) goto Lf3
            r3 = 3
            if (r0 == r3) goto Le0
            r4 = 4
            if (r0 != r4) goto Lda
            O0.i$c r0 = r12.f14367a
            boolean r0 = r0.f14366H
            if (r0 != 0) goto L23
            java.lang.String r0 = "visitAncestors called on an unattached node"
            p234l1.a.b(r0)
        L23:
            O0.i$c r0 = r12.f14367a
            O0.i$c r0 = r0.f14371e
            o1.E r12 = p291o1.C5571k.g(r12)
        L2b:
            r5 = 0
            if (r12 == 0) goto L99
            o1.b0 r6 = r12.f66494i0
            O0.i$c r6 = r6.f66680f
            int r6 = r6.f14370d
            r6 = r6 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L8a
        L38:
            if (r0 == 0) goto L8a
            int r6 = r0.f14369c
            r6 = r6 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L87
            r6 = r0
            r7 = r5
        L42:
            if (r6 == 0) goto L87
            boolean r8 = r6 instanceof T0.J
            if (r8 == 0) goto L49
            goto L9a
        L49:
            int r8 = r6.f14369c
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto L82
            boolean r8 = r6 instanceof p291o1.AbstractC5575m
            if (r8 == 0) goto L82
            r8 = r6
            o1.m r8 = (p291o1.AbstractC5575m) r8
            O0.i$c r8 = r8.f66782M
            r9 = 0
            r10 = r9
        L5a:
            if (r8 == 0) goto L7f
            int r11 = r8.f14369c
            r11 = r11 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L7c
            int r10 = r10 + 1
            if (r10 != r1) goto L68
            r6 = r8
            goto L7c
        L68:
            if (r7 != 0) goto L73
            B0.c r7 = new B0.c
            r11 = 16
            O0.i$c[] r11 = new O0.i.c[r11]
            r7.<init>(r9, r11)
        L73:
            if (r6 == 0) goto L79
            r7.e(r6)
            r6 = r5
        L79:
            r7.e(r8)
        L7c:
            O0.i$c r8 = r8.f14372f
            goto L5a
        L7f:
            if (r10 != r1) goto L82
            goto L42
        L82:
            O0.i$c r6 = p291o1.C5571k.b(r7)
            goto L42
        L87:
            O0.i$c r0 = r0.f14371e
            goto L38
        L8a:
            o1.E r12 = r12.H()
            if (r12 == 0) goto L97
            o1.b0 r0 = r12.f66494i0
            if (r0 == 0) goto L97
            o1.I0 r0 = r0.f66679e
            goto L2b
        L97:
            r0 = r5
            goto L2b
        L99:
            r6 = r5
        L9a:
            T0.J r6 = (T0.J) r6
            if (r6 != 0) goto La1
            T0.c r12 = T0.EnumC2335c.None
            return r12
        La1:
            T0.H r12 = r6.w2()
            int[] r0 = T0.K.a.f20696a
            int r12 = r12.ordinal()
            r12 = r0[r12]
            if (r12 == r1) goto Ld5
            if (r12 == r2) goto Ld2
            if (r12 == r3) goto Lcd
            if (r12 != r4) goto Lc7
            T0.c r12 = d(r6, r13)
            T0.c r0 = T0.EnumC2335c.None
            if (r12 != r0) goto Lbe
            goto Lbf
        Lbe:
            r5 = r12
        Lbf:
            if (r5 != 0) goto Lc6
            T0.c r12 = c(r6, r13)
            return r12
        Lc6:
            return r5
        Lc7:
            ai.n r12 = new ai.n
            r12.<init>()
            throw r12
        Lcd:
            T0.c r12 = d(r6, r13)
            return r12
        Ld2:
            T0.c r12 = T0.EnumC2335c.Cancelled
            return r12
        Ld5:
            T0.c r12 = c(r6, r13)
            return r12
        Lda:
            ai.n r12 = new ai.n
            r12.<init>()
            throw r12
        Le0:
            T0.J r12 = T0.L.c(r12)
            if (r12 == 0) goto Leb
            T0.c r12 = b(r12, r13)
            return r12
        Leb:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r13 = "ActiveParent with no focused child"
            r12.<init>(r13)
            throw r12
        Lf3:
            T0.c r12 = T0.EnumC2335c.None
            return r12
    }

    public static final boolean e(T0.J r18) {
            r0 = r18
            o1.q0 r1 = p291o1.C5571k.h(r0)
            T0.r r1 = r1.getFocusOwner()
            T0.J r2 = r1.f()
            T0.H r3 = r0.w2()
            r4 = 1
            if (r2 != r0) goto L19
            r0.s2(r3, r3)
            return r4
        L19:
            r5 = 0
            if (r2 == 0) goto L21
            boolean r6 = r2.f20685L
            if (r6 != 0) goto L21
            goto L35
        L21:
            boolean r6 = r0.f20685L
            if (r6 != 0) goto L35
            o1.q0 r6 = p291o1.C5571k.h(r0)
            T0.r r6 = r6.getFocusOwner()
            boolean r6 = r6.n()
            if (r6 != 0) goto L35
            goto L24e
        L35:
            java.lang.String r7 = "visitAncestors called on an unattached node"
            r8 = 16
            if (r2 == 0) goto Lc3
            B0.c r9 = new B0.c
            T0.J[] r10 = new T0.J[r8]
            r9.<init>(r5, r10)
            O0.i$c r10 = r2.f14367a
            boolean r10 = r10.f14366H
            if (r10 != 0) goto L4b
            p234l1.a.b(r7)
        L4b:
            O0.i$c r10 = r2.f14367a
            O0.i$c r10 = r10.f14371e
            o1.E r11 = p291o1.C5571k.g(r2)
        L53:
            if (r11 == 0) goto Lc4
            o1.b0 r12 = r11.f66494i0
            O0.i$c r12 = r12.f66680f
            int r12 = r12.f14370d
            r12 = r12 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto Lb3
        L5f:
            if (r10 == 0) goto Lb3
            int r12 = r10.f14369c
            r12 = r12 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto Lb0
            r12 = r10
            r13 = 0
        L69:
            if (r12 == 0) goto Lb0
            boolean r14 = r12 instanceof T0.J
            if (r14 == 0) goto L75
            T0.J r12 = (T0.J) r12
            r9.e(r12)
            goto Lab
        L75:
            int r14 = r12.f14369c
            r14 = r14 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto Lab
            boolean r14 = r12 instanceof p291o1.AbstractC5575m
            if (r14 == 0) goto Lab
            r14 = r12
            o1.m r14 = (p291o1.AbstractC5575m) r14
            O0.i$c r14 = r14.f66782M
            r15 = r5
        L85:
            if (r14 == 0) goto La8
            int r6 = r14.f14369c
            r6 = r6 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto La5
            int r15 = r15 + 1
            if (r15 != r4) goto L93
            r12 = r14
            goto La5
        L93:
            if (r13 != 0) goto L9c
            B0.c r13 = new B0.c
            O0.i$c[] r6 = new O0.i.c[r8]
            r13.<init>(r5, r6)
        L9c:
            if (r12 == 0) goto La2
            r13.e(r12)
            r12 = 0
        La2:
            r13.e(r14)
        La5:
            O0.i$c r14 = r14.f14372f
            goto L85
        La8:
            if (r15 != r4) goto Lab
            goto L69
        Lab:
            O0.i$c r12 = p291o1.C5571k.b(r13)
            goto L69
        Lb0:
            O0.i$c r10 = r10.f14371e
            goto L5f
        Lb3:
            o1.E r11 = r11.H()
            if (r11 == 0) goto Lc1
            o1.b0 r6 = r11.f66494i0
            if (r6 == 0) goto Lc1
            o1.I0 r6 = r6.f66679e
            r10 = r6
            goto L53
        Lc1:
            r10 = 0
            goto L53
        Lc3:
            r9 = 0
        Lc4:
            T0.J[] r6 = new T0.J[r8]
            O0.i$c r10 = r0.f14367a
            boolean r10 = r10.f14366H
            if (r10 != 0) goto Lcf
            p234l1.a.b(r7)
        Lcf:
            O0.i$c r7 = r0.f14367a
            O0.i$c r7 = r7.f14371e
            o1.E r10 = p291o1.C5571k.g(r0)
            r11 = r4
            r12 = r5
        Ld9:
            if (r10 == 0) goto L1a9
            o1.b0 r13 = r10.f66494i0
            O0.i$c r13 = r13.f66680f
            int r13 = r13.f14370d
            r13 = r13 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L191
        Le5:
            if (r7 == 0) goto L191
            int r13 = r7.f14369c
            r13 = r13 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L186
            r13 = r7
            r14 = 0
        Lef:
            if (r13 == 0) goto L186
            boolean r15 = r13 instanceof T0.J
            if (r15 == 0) goto L128
            T0.J r13 = (T0.J) r13
            if (r9 == 0) goto L102
            boolean r15 = r9.s(r13)
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r15)
            goto L103
        L102:
            r15 = 0
        L103:
            if (r15 == 0) goto L10b
            boolean r15 = r15.booleanValue()
            if (r15 != 0) goto L120
        L10b:
            int r15 = r12 + 1
            int r8 = r6.length
            if (r8 >= r15) goto L11d
            int r8 = r6.length
            int r4 = r8 * 2
            int r4 = java.lang.Math.max(r15, r4)
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.System.arraycopy(r6, r5, r4, r5, r8)
            r6 = r4
        L11d:
            r6[r12] = r13
            r12 = r15
        L120:
            if (r13 != r2) goto L123
            r11 = r5
        L123:
            r16 = r1
            r15 = 16
            goto L17c
        L128:
            int r4 = r13.f14369c
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L123
            boolean r4 = r13 instanceof p291o1.AbstractC5575m
            if (r4 == 0) goto L123
            r4 = r13
            o1.m r4 = (p291o1.AbstractC5575m) r4
            O0.i$c r4 = r4.f66782M
            r8 = r5
        L138:
            if (r4 == 0) goto L16f
            int r15 = r4.f14369c
            r15 = r15 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L167
            int r8 = r8 + 1
            r15 = 1
            if (r8 != r15) goto L14b
            r16 = r1
            r13 = r4
        L148:
            r15 = 16
            goto L16a
        L14b:
            if (r14 != 0) goto L159
            B0.c r14 = new B0.c
            r16 = r1
            r15 = 16
            O0.i$c[] r1 = new O0.i.c[r15]
            r14.<init>(r5, r1)
            goto L15d
        L159:
            r16 = r1
            r15 = 16
        L15d:
            if (r13 == 0) goto L163
            r14.e(r13)
            r13 = 0
        L163:
            r14.e(r4)
            goto L16a
        L167:
            r16 = r1
            goto L148
        L16a:
            O0.i$c r4 = r4.f14372f
            r1 = r16
            goto L138
        L16f:
            r16 = r1
            r1 = 1
            r15 = 16
            if (r8 != r1) goto L17c
            r4 = r1
            r8 = r15
            r1 = r16
            goto Lef
        L17c:
            O0.i$c r13 = p291o1.C5571k.b(r14)
            r8 = r15
            r1 = r16
            r4 = 1
            goto Lef
        L186:
            r16 = r1
            r15 = r8
            O0.i$c r7 = r7.f14371e
            r8 = r15
            r1 = r16
            r4 = 1
            goto Le5
        L191:
            r16 = r1
            r15 = r8
            o1.E r10 = r10.H()
            if (r10 == 0) goto L1a2
            o1.b0 r1 = r10.f66494i0
            if (r1 == 0) goto L1a2
            o1.I0 r1 = r1.f66679e
            r7 = r1
            goto L1a3
        L1a2:
            r7 = 0
        L1a3:
            r8 = r15
            r1 = r16
            r4 = 1
            goto Ld9
        L1a9:
            r16 = r1
            if (r11 == 0) goto L1b7
            if (r2 == 0) goto L1b7
            boolean r1 = a(r2, r5)
            if (r1 != 0) goto L1b7
            goto L24e
        L1b7:
            K2.O r1 = new K2.O
            r4 = 1
            r1.<init>(r0, r4)
            p291o1.C5574l0.a(r0, r1)
            T0.H r1 = r0.w2()
            int[] r4 = T0.K.a.f20696a
            int r1 = r1.ordinal()
            r1 = r4[r1]
            r15 = 1
            if (r1 == r15) goto L1ea
            r4 = 2
            if (r1 == r4) goto L1ea
            r4 = 3
            if (r1 == r4) goto L1df
            r4 = 4
            if (r1 != r4) goto L1d9
            goto L1df
        L1d9:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L1df:
            o1.q0 r1 = p291o1.C5571k.h(r0)
            T0.r r1 = r1.getFocusOwner()
            r1.s(r0)
        L1ea:
            if (r11 == 0) goto L1f5
            if (r2 == 0) goto L1f5
            T0.H r1 = T0.H.Active
            T0.H r4 = T0.H.Inactive
            r2.s2(r1, r4)
        L1f5:
            if (r9 == 0) goto L219
            int r1 = r9.f757c
            r17 = 1
            int r1 = r1 + (-1)
            T[] r4 = r9.f755a
            int r7 = r4.length
            if (r1 >= r7) goto L219
        L202:
            if (r1 < 0) goto L219
            r7 = r4[r1]
            T0.J r7 = (T0.J) r7
            T0.J r8 = r16.f()
            if (r8 == r0) goto L20f
            goto L24e
        L20f:
            T0.H r8 = T0.H.ActiveParent
            T0.H r9 = T0.H.Inactive
            r7.s2(r8, r9)
            int r1 = r1 + (-1)
            goto L202
        L219:
            r17 = 1
            int r12 = r12 + (-1)
            int r1 = r6.length
            if (r12 >= r1) goto L23c
        L220:
            if (r12 < 0) goto L23c
            r1 = r6[r12]
            T0.J r1 = (T0.J) r1
            T0.J r4 = r16.f()
            if (r4 == r0) goto L22d
            goto L24e
        L22d:
            if (r1 != r2) goto L232
            T0.H r4 = T0.H.Active
            goto L234
        L232:
            T0.H r4 = T0.H.Inactive
        L234:
            T0.H r7 = T0.H.ActiveParent
            r1.s2(r4, r7)
            int r12 = r12 + (-1)
            goto L220
        L23c:
            T0.J r1 = r16.f()
            if (r1 == r0) goto L243
            goto L24e
        L243:
            T0.H r1 = T0.H.Active
            r0.s2(r3, r1)
            T0.J r1 = r16.f()
            if (r1 == r0) goto L24f
        L24e:
            return r5
        L24f:
            r17 = 1
            return r17
    }
}
