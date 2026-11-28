package T0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20706a = null;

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
                T0.Q.a.f20706a = r0
                return
        }
    }

    public static final boolean a(U0.d r19, U0.d r20, U0.d r21, int r22) {
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = r22
            boolean r4 = b(r3, r2, r0)
            r5 = 0
            if (r4 != 0) goto La3
            boolean r4 = b(r3, r1, r0)
            if (r4 != 0) goto L17
            goto La3
        L17:
            java.lang.String r6 = "This function should only be used for 2-D focus search"
            r7 = 6
            r8 = 5
            r9 = 4
            r10 = 3
            float r11 = r2.f21746b
            float r12 = r2.f21748d
            float r13 = r2.f21745a
            float r2 = r2.f21747c
            float r14 = r0.f21748d
            float r15 = r0.f21746b
            r16 = 1
            float r4 = r0.f21747c
            float r0 = r0.f21745a
            if (r3 != r10) goto L36
            int r17 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r17 < 0) goto L9c
            goto L4a
        L36:
            if (r3 != r9) goto L3d
            int r17 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r17 > 0) goto L9c
            goto L4a
        L3d:
            if (r3 != r8) goto L44
            int r17 = (r15 > r12 ? 1 : (r15 == r12 ? 0 : -1))
            if (r17 < 0) goto L9c
            goto L4a
        L44:
            if (r3 != r7) goto L9d
            int r17 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1))
            if (r17 > 0) goto L9c
        L4a:
            if (r3 != r10) goto L4d
            goto L4f
        L4d:
            if (r3 != r9) goto L50
        L4f:
            return r16
        L50:
            if (r3 != r10) goto L57
            float r1 = r1.f21747c
            float r1 = r0 - r1
            goto L69
        L57:
            if (r3 != r9) goto L5d
            float r1 = r1.f21745a
            float r1 = r1 - r4
            goto L69
        L5d:
            if (r3 != r8) goto L64
            float r1 = r1.f21748d
            float r1 = r15 - r1
            goto L69
        L64:
            if (r3 != r7) goto L96
            float r1 = r1.f21746b
            float r1 = r1 - r14
        L69:
            r17 = 0
            int r18 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
            if (r18 >= 0) goto L71
            r1 = r17
        L71:
            if (r3 != r10) goto L75
            float r0 = r0 - r13
            goto L83
        L75:
            if (r3 != r9) goto L7a
            float r0 = r2 - r4
            goto L83
        L7a:
            if (r3 != r8) goto L7f
            float r0 = r15 - r11
            goto L83
        L7f:
            if (r3 != r7) goto L90
            float r0 = r12 - r14
        L83:
            r2 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 >= 0) goto L8a
            r0 = r2
        L8a:
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L8f
            return r16
        L8f:
            return r5
        L90:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r6)
            throw r0
        L96:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r6)
            throw r0
        L9c:
            return r16
        L9d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r6)
            throw r0
        La3:
            return r5
    }

    public static final boolean b(int r3, U0.d r4, U0.d r5) {
            r0 = 0
            r1 = 1
            r2 = 3
            if (r3 != r2) goto L6
            goto L9
        L6:
            r2 = 4
            if (r3 != r2) goto L1b
        L9:
            float r3 = r4.f21748d
            float r2 = r5.f21746b
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r3 <= 0) goto L1a
            float r3 = r4.f21746b
            float r4 = r5.f21748d
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L1a
            return r1
        L1a:
            return r0
        L1b:
            r2 = 5
            if (r3 != r2) goto L1f
            goto L22
        L1f:
            r2 = 6
            if (r3 != r2) goto L34
        L22:
            float r3 = r4.f21747c
            float r2 = r5.f21745a
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r3 <= 0) goto L33
            float r3 = r4.f21745a
            float r4 = r5.f21747c
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L33
            return r1
        L33:
            return r0
        L34:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "This function should only be used for 2-D focus search"
            r3.<init>(r4)
            throw r3
    }

    public static final void c(T0.J r9, B0.c r10) {
            O0.i$c r0 = r9.f14367a
            boolean r0 = r0.f14366H
            if (r0 != 0) goto Lb
            java.lang.String r0 = "visitChildren called on an unattached node"
            p234l1.a.b(r0)
        Lb:
            B0.c r0 = new B0.c
            r1 = 16
            O0.i$c[] r2 = new O0.i.c[r1]
            r3 = 0
            r0.<init>(r3, r2)
            O0.i$c r9 = r9.f14367a
            O0.i$c r2 = r9.f14372f
            if (r2 != 0) goto L1f
            p291o1.C5571k.a(r0, r9)
            goto L22
        L1f:
            r0.e(r2)
        L22:
            int r9 = r0.f757c
            if (r9 == 0) goto La6
            int r9 = r9 + (-1)
            java.lang.Object r9 = r0.t(r9)
            O0.i$c r9 = (O0.i.c) r9
            int r2 = r9.f14370d
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 != 0) goto L38
            p291o1.C5571k.a(r0, r9)
            goto L22
        L38:
            if (r9 == 0) goto L22
            int r2 = r9.f14369c
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto La3
            r2 = 0
            r4 = r2
        L42:
            if (r9 == 0) goto L22
            boolean r5 = r9 instanceof T0.J
            if (r5 == 0) goto L67
            T0.J r9 = (T0.J) r9
            boolean r5 = r9.f14366H
            if (r5 == 0) goto L9e
            o1.E r5 = p291o1.C5571k.g(r9)
            boolean r5 = r5.f66507t0
            if (r5 == 0) goto L57
            goto L9e
        L57:
            T0.y r5 = r9.t2()
            boolean r5 = r5.f20746a
            if (r5 == 0) goto L63
            r10.e(r9)
            goto L9e
        L63:
            c(r9, r10)
            goto L9e
        L67:
            int r5 = r9.f14369c
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L9e
            boolean r5 = r9 instanceof p291o1.AbstractC5575m
            if (r5 == 0) goto L9e
            r5 = r9
            o1.m r5 = (p291o1.AbstractC5575m) r5
            O0.i$c r5 = r5.f66782M
            r6 = r3
        L77:
            r7 = 1
            if (r5 == 0) goto L9b
            int r8 = r5.f14369c
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto L98
            int r6 = r6 + 1
            if (r6 != r7) goto L86
            r9 = r5
            goto L98
        L86:
            if (r4 != 0) goto L8f
            B0.c r4 = new B0.c
            O0.i$c[] r7 = new O0.i.c[r1]
            r4.<init>(r3, r7)
        L8f:
            if (r9 == 0) goto L95
            r4.e(r9)
            r9 = r2
        L95:
            r4.e(r5)
        L98:
            O0.i$c r5 = r5.f14372f
            goto L77
        L9b:
            if (r6 != r7) goto L9e
            goto L42
        L9e:
            O0.i$c r9 = p291o1.C5571k.b(r4)
            goto L42
        La3:
            O0.i$c r9 = r9.f14372f
            goto L38
        La6:
            return
    }

    public static final T0.J d(B0.c<T0.J> r7, U0.d r8, int r9) {
            r0 = 3
            r1 = 1
            r2 = 0
            if (r9 != r0) goto L11
            float r0 = r8.f21747c
            float r3 = r8.f21745a
            float r0 = r0 - r3
            float r1 = (float) r1
            float r0 = r0 + r1
            U0.d r0 = r8.j(r0, r2)
            goto L3f
        L11:
            r0 = 4
            if (r9 != r0) goto L21
            float r0 = r8.f21747c
            float r3 = r8.f21745a
            float r0 = r0 - r3
            float r1 = (float) r1
            float r0 = r0 + r1
            float r0 = -r0
            U0.d r0 = r8.j(r0, r2)
            goto L3f
        L21:
            r0 = 5
            if (r9 != r0) goto L30
            float r0 = r8.f21748d
            float r3 = r8.f21746b
            float r0 = r0 - r3
            float r1 = (float) r1
            float r0 = r0 + r1
            U0.d r0 = r8.j(r2, r0)
            goto L3f
        L30:
            r0 = 6
            if (r9 != r0) goto L61
            float r0 = r8.f21748d
            float r3 = r8.f21746b
            float r0 = r0 - r3
            float r1 = (float) r1
            float r0 = r0 + r1
            float r0 = -r0
            U0.d r0 = r8.j(r2, r0)
        L3f:
            T[] r1 = r7.f755a
            int r7 = r7.f757c
            r2 = 0
            r3 = 0
        L45:
            if (r3 >= r7) goto L60
            r4 = r1[r3]
            T0.J r4 = (T0.J) r4
            boolean r5 = T0.L.d(r4)
            if (r5 == 0) goto L5d
            U0.d r5 = T0.L.b(r4)
            boolean r6 = g(r5, r0, r8, r9)
            if (r6 == 0) goto L5d
            r2 = r4
            r0 = r5
        L5d:
            int r3 = r3 + 1
            goto L45
        L60:
            return r2
        L61:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "This function should only be used for 2-D focus search"
            r7.<init>(r8)
            throw r7
    }

    public static final boolean e(T0.J r4, int r5, p308oi.l<? super T0.J, java.lang.Boolean> r6) {
            B0.c r0 = new B0.c
            r1 = 16
            T0.J[] r1 = new T0.J[r1]
            r2 = 0
            r0.<init>(r2, r1)
            c(r4, r0)
            int r1 = r0.f757c
            r3 = 1
            if (r1 > r3) goto L29
            if (r1 != 0) goto L16
            r4 = 0
            goto L1a
        L16:
            T[] r4 = r0.f755a
            r4 = r4[r2]
        L1a:
            T0.J r4 = (T0.J) r4
            if (r4 == 0) goto L67
            java.lang.Object r4 = r6.invoke(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            return r4
        L29:
            r1 = 7
            r3 = 4
            if (r5 != r1) goto L2e
            r5 = r3
        L2e:
            if (r5 != r3) goto L31
            goto L34
        L31:
            r1 = 6
            if (r5 != r1) goto L42
        L34:
            U0.d r4 = T0.L.b(r4)
            U0.d r1 = new U0.d
            float r3 = r4.f21745a
            float r4 = r4.f21746b
            r1.<init>(r3, r4, r3, r4)
            goto L56
        L42:
            r1 = 3
            if (r5 != r1) goto L46
            goto L49
        L46:
            r1 = 5
            if (r5 != r1) goto L68
        L49:
            U0.d r4 = T0.L.b(r4)
            U0.d r1 = new U0.d
            float r3 = r4.f21747c
            float r4 = r4.f21748d
            r1.<init>(r3, r4, r3, r4)
        L56:
            T0.J r4 = d(r0, r1, r5)
            if (r4 == 0) goto L67
            java.lang.Object r4 = r6.invoke(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            return r4
        L67:
            return r2
        L68:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "This function should only be used for 2-D focus search"
            r4.<init>(r5)
            throw r4
    }

    public static final boolean f(int r7, T0.C2350s.b r8, T0.J r9, U0.d r10) {
            boolean r0 = j(r7, r8, r9, r10)
            if (r0 == 0) goto L8
            r7 = 1
            return r7
        L8:
            o1.q0 r0 = p291o1.C5571k.h(r9)
            T0.r r0 = r0.getFocusOwner()
            T0.J r2 = r0.f()
            T0.S r1 = new T0.S
            r5 = r7
            r6 = r8
            r3 = r9
            r4 = r10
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

    public static final boolean g(U0.d r2, U0.d r3, U0.d r4, int r5) {
            boolean r0 = h(r5, r2, r4)
            if (r0 != 0) goto L7
            goto L2a
        L7:
            boolean r0 = h(r5, r3, r4)
            if (r0 != 0) goto Le
            goto L28
        Le:
            boolean r0 = a(r4, r2, r3, r5)
            if (r0 == 0) goto L15
            goto L28
        L15:
            boolean r0 = a(r4, r3, r2, r5)
            if (r0 == 0) goto L1c
            goto L2a
        L1c:
            long r0 = i(r5, r4, r2)
            long r2 = i(r5, r4, r3)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 >= 0) goto L2a
        L28:
            r2 = 1
            return r2
        L2a:
            r2 = 0
            return r2
    }

    public static final boolean h(int r3, U0.d r4, U0.d r5) {
            r0 = 0
            r1 = 1
            r2 = 3
            if (r3 != r2) goto L1b
            float r3 = r5.f21747c
            float r2 = r4.f21747c
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            float r5 = r5.f21745a
            if (r3 > 0) goto L13
            int r3 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r3 < 0) goto L1a
        L13:
            float r3 = r4.f21745a
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 <= 0) goto L1a
            return r1
        L1a:
            return r0
        L1b:
            r2 = 4
            if (r3 != r2) goto L34
            float r3 = r5.f21745a
            float r2 = r4.f21745a
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            float r5 = r5.f21747c
            if (r3 < 0) goto L2c
            int r3 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r3 > 0) goto L33
        L2c:
            float r3 = r4.f21747c
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 >= 0) goto L33
            return r1
        L33:
            return r0
        L34:
            r2 = 5
            if (r3 != r2) goto L4d
            float r3 = r5.f21748d
            float r2 = r4.f21748d
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            float r5 = r5.f21746b
            if (r3 > 0) goto L45
            int r3 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r3 < 0) goto L4c
        L45:
            float r3 = r4.f21746b
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 <= 0) goto L4c
            return r1
        L4c:
            return r0
        L4d:
            r2 = 6
            if (r3 != r2) goto L66
            float r3 = r5.f21746b
            float r2 = r4.f21746b
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            float r5 = r5.f21748d
            if (r3 < 0) goto L5e
            int r3 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r3 > 0) goto L65
        L5e:
            float r3 = r4.f21748d
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 >= 0) goto L65
            return r1
        L65:
            return r0
        L66:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "This function should only be used for 2-D focus search"
            r3.<init>(r4)
            throw r3
    }

    public static final long i(int r8, U0.d r9, U0.d r10) {
            java.lang.String r0 = "This function should only be used for 2-D focus search"
            r1 = 6
            r2 = 5
            r3 = 4
            r4 = 3
            if (r8 != r4) goto Le
            float r5 = r9.f21745a
            float r6 = r10.f21747c
        Lc:
            float r5 = r5 - r6
            goto L23
        Le:
            if (r8 != r3) goto L15
            float r5 = r10.f21745a
            float r6 = r9.f21747c
            goto Lc
        L15:
            if (r8 != r2) goto L1c
            float r5 = r9.f21746b
            float r6 = r10.f21748d
            goto Lc
        L1c:
            if (r8 != r1) goto L62
            float r5 = r10.f21746b
            float r6 = r9.f21748d
            goto Lc
        L23:
            r6 = 0
            int r7 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r7 >= 0) goto L29
            r5 = r6
        L29:
            long r5 = (long) r5
            r7 = 2
            if (r8 != r4) goto L2e
            goto L30
        L2e:
            if (r8 != r3) goto L41
        L30:
            float r8 = r9.f21748d
            float r9 = r9.f21746b
            float r8 = r8 - r9
            float r0 = (float) r7
            float r8 = r8 / r0
            float r8 = r8 + r9
            float r9 = r10.f21748d
            float r10 = r10.f21746b
        L3c:
            float r9 = r9 - r10
            float r9 = r9 / r0
            float r9 = r9 + r10
            float r8 = r8 - r9
            goto L53
        L41:
            if (r8 != r2) goto L44
            goto L46
        L44:
            if (r8 != r1) goto L5c
        L46:
            float r8 = r9.f21747c
            float r9 = r9.f21745a
            float r8 = r8 - r9
            float r0 = (float) r7
            float r8 = r8 / r0
            float r8 = r8 + r9
            float r9 = r10.f21747c
            float r10 = r10.f21745a
            goto L3c
        L53:
            long r8 = (long) r8
            r10 = 13
            long r0 = (long) r10
            long r0 = r0 * r5
            long r0 = r0 * r5
            long r8 = r8 * r8
            long r8 = r8 + r0
            return r8
        L5c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r0)
            throw r8
        L62:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r0)
            throw r8
    }

    public static final boolean j(int r10, T0.C2350s.b r11, T0.J r12, U0.d r13) {
            B0.c r0 = new B0.c
            r1 = 16
            T0.J[] r2 = new T0.J[r1]
            r3 = 0
            r0.<init>(r3, r2)
            O0.i$c r2 = r12.f14367a
            boolean r2 = r2.f14366H
            if (r2 != 0) goto L15
            java.lang.String r2 = "visitChildren called on an unattached node"
            p234l1.a.b(r2)
        L15:
            B0.c r2 = new B0.c
            O0.i$c[] r4 = new O0.i.c[r1]
            r2.<init>(r3, r4)
            O0.i$c r12 = r12.f14367a
            O0.i$c r4 = r12.f14372f
            if (r4 != 0) goto L26
            p291o1.C5571k.a(r2, r12)
            goto L29
        L26:
            r2.e(r4)
        L29:
            int r12 = r2.f757c
            r4 = 1
            if (r12 == 0) goto L98
            int r12 = r12 + (-1)
            java.lang.Object r12 = r2.t(r12)
            O0.i$c r12 = (O0.i.c) r12
            int r5 = r12.f14370d
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 != 0) goto L40
            p291o1.C5571k.a(r2, r12)
            goto L29
        L40:
            if (r12 == 0) goto L29
            int r5 = r12.f14369c
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L95
            r5 = 0
            r6 = r5
        L4a:
            if (r12 == 0) goto L29
            boolean r7 = r12 instanceof T0.J
            if (r7 == 0) goto L5a
            T0.J r12 = (T0.J) r12
            boolean r7 = r12.f14366H
            if (r7 == 0) goto L90
            r0.e(r12)
            goto L90
        L5a:
            int r7 = r12.f14369c
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L90
            boolean r7 = r12 instanceof p291o1.AbstractC5575m
            if (r7 == 0) goto L90
            r7 = r12
            o1.m r7 = (p291o1.AbstractC5575m) r7
            O0.i$c r7 = r7.f66782M
            r8 = r3
        L6a:
            if (r7 == 0) goto L8d
            int r9 = r7.f14369c
            r9 = r9 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto L8a
            int r8 = r8 + 1
            if (r8 != r4) goto L78
            r12 = r7
            goto L8a
        L78:
            if (r6 != 0) goto L81
            B0.c r6 = new B0.c
            O0.i$c[] r9 = new O0.i.c[r1]
            r6.<init>(r3, r9)
        L81:
            if (r12 == 0) goto L87
            r6.e(r12)
            r12 = r5
        L87:
            r6.e(r7)
        L8a:
            O0.i$c r7 = r7.f14372f
            goto L6a
        L8d:
            if (r8 != r4) goto L90
            goto L4a
        L90:
            O0.i$c r12 = p291o1.C5571k.b(r6)
            goto L4a
        L95:
            O0.i$c r12 = r12.f14372f
            goto L40
        L98:
            int r12 = r0.f757c
            if (r12 == 0) goto Lc1
            T0.J r12 = d(r0, r13, r10)
            if (r12 != 0) goto La3
            goto Lc1
        La3:
            T0.y r1 = r12.t2()
            boolean r1 = r1.f20746a
            if (r1 == 0) goto Lb6
            java.lang.Object r10 = r11.invoke(r12)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            return r10
        Lb6:
            boolean r1 = f(r10, r11, r12, r13)
            if (r1 == 0) goto Lbd
            return r4
        Lbd:
            r0.s(r12)
            goto L98
        Lc1:
            return r3
    }

    public static final java.lang.Boolean k(int r8, T0.C2350s.b r9, T0.J r10, U0.d r11) {
            T0.H r0 = r10.w2()
            int[] r1 = T0.Q.a.f20706a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r0 == r5) goto L4a
            if (r0 == r4) goto L41
            if (r0 == r3) goto L41
            if (r0 != r2) goto L3b
            T0.y r0 = r10.t2()
            boolean r0 = r0.f20746a
            if (r0 == 0) goto L27
            java.lang.Object r8 = r9.invoke(r10)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            return r8
        L27:
            if (r11 != 0) goto L32
            boolean r8 = e(r10, r8, r9)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            return r8
        L32:
            boolean r8 = j(r8, r9, r10, r11)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            return r8
        L3b:
            ai.n r8 = new ai.n
            r8.<init>()
            throw r8
        L41:
            boolean r8 = e(r10, r8, r9)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            return r8
        L4a:
            T0.J r0 = T0.L.c(r10)
            java.lang.String r6 = "ActiveParent must have a focusedChild"
            if (r0 == 0) goto Lb8
            T0.H r7 = r0.w2()
            int r7 = r7.ordinal()
            r1 = r1[r7]
            if (r1 == r5) goto L7f
            if (r1 == r4) goto L70
            if (r1 == r3) goto L70
            if (r1 == r2) goto L6a
            ai.n r8 = new ai.n
            r8.<init>()
            throw r8
        L6a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r6)
            throw r8
        L70:
            if (r11 != 0) goto L76
            U0.d r11 = T0.L.b(r0)
        L76:
            boolean r8 = f(r8, r9, r10, r11)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            return r8
        L7f:
            java.lang.Boolean r1 = k(r8, r9, r0, r11)
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
            if (r2 != 0) goto L8c
            return r1
        L8c:
            if (r11 != 0) goto Laf
            T0.H r11 = r0.w2()
            T0.H r1 = T0.H.ActiveParent
            if (r11 != r1) goto La7
            T0.J r11 = T0.L.a(r0)
            if (r11 == 0) goto La1
            U0.d r11 = T0.L.b(r11)
            goto Laf
        La1:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r6)
            throw r8
        La7:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Searching for active node in inactive hierarchy"
            r8.<init>(r9)
            throw r8
        Laf:
            boolean r8 = f(r8, r9, r10, r11)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            return r8
        Lb8:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r6)
            throw r8
    }
}
