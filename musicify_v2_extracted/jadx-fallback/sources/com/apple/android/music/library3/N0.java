package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N0 implements Mc.a, Re.Q {
    public static /* synthetic */ void d(int r7) {
            r0 = 4
            if (r7 == r0) goto L6
            java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L8
        L6:
            java.lang.String r1 = "@NotNull method %s.%s must not return null"
        L8:
            r2 = 2
            if (r7 == r0) goto Ld
            r3 = 3
            goto Le
        Ld:
            r3 = r2
        Le:
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.String r4 = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor"
            r5 = 0
            switch(r7) {
                case 1: goto L28;
                case 2: goto L23;
                case 3: goto L1e;
                case 4: goto L1b;
                case 5: goto L16;
                case 6: goto L28;
                case 7: goto L23;
                case 8: goto L1e;
                default: goto L16;
            }
        L16:
            java.lang.String r6 = "typeParameters"
            r3[r5] = r6
            goto L2c
        L1b:
            r3[r5] = r4
            goto L2c
        L1e:
            java.lang.String r6 = "result"
            r3[r5] = r6
            goto L2c
        L23:
            java.lang.String r6 = "newContainingDeclaration"
            r3[r5] = r6
            goto L2c
        L28:
            java.lang.String r6 = "originalSubstitution"
            r3[r5] = r6
        L2c:
            java.lang.String r5 = "substituteTypeParameters"
            r6 = 1
            if (r7 == r0) goto L34
            r3[r6] = r4
            goto L36
        L34:
            r3[r6] = r5
        L36:
            if (r7 == r0) goto L3a
            r3[r2] = r5
        L3a:
            java.lang.String r1 = java.lang.String.format(r1, r3)
            if (r7 == r0) goto L46
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            r7.<init>(r1)
            goto L4b
        L46:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r1)
        L4b:
            throw r7
    }

    public static final long e(long r5, U0.d r7) {
            r0 = 32
            long r1 = r5 >> r0
            int r1 = (int) r1
            float r2 = java.lang.Float.intBitsToFloat(r1)
            float r3 = r7.f21745a
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 >= 0) goto L10
            goto L1f
        L10:
            float r2 = java.lang.Float.intBitsToFloat(r1)
            float r3 = r7.f21747c
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L1b
            goto L1f
        L1b:
            float r3 = java.lang.Float.intBitsToFloat(r1)
        L1f:
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r1
            int r5 = (int) r5
            float r6 = java.lang.Float.intBitsToFloat(r5)
            float r4 = r7.f21746b
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 >= 0) goto L31
            goto L40
        L31:
            float r6 = java.lang.Float.intBitsToFloat(r5)
            float r4 = r7.f21748d
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 <= 0) goto L3c
            goto L40
        L3c:
            float r4 = java.lang.Float.intBitsToFloat(r5)
        L40:
            int r5 = java.lang.Float.floatToRawIntBits(r3)
            long r5 = (long) r5
            int r7 = java.lang.Float.floatToRawIntBits(r4)
            long r3 = (long) r7
            long r5 = r5 << r0
            long r0 = r3 & r1
            long r5 = r5 | r0
            return r5
    }

    public static final long f(p233l0.l1 r2, long r3) {
            m1.A r0 = r2.e()
            if (r0 == 0) goto L2a
            m1.A r2 = r2.b()
            if (r2 == 0) goto L24
            boolean r1 = r0.b()
            if (r1 == 0) goto L1d
            boolean r1 = r2.b()
            if (r1 == 0) goto L1d
            long r0 = r0.q(r2, r3)
            goto L1e
        L1d:
            r0 = r3
        L1e:
            U0.c r2 = new U0.c
            r2.<init>(r0)
            goto L25
        L24:
            r2 = 0
        L25:
            if (r2 == 0) goto L2a
            long r2 = r2.f21743a
            return r2
        L2a:
            return r3
    }

    public static final int g(X.B r4) {
            O.D0 r0 = r4.a()
            O.D0 r1 = O.D0.Vertical
            if (r0 != r1) goto L14
            long r0 = r4.c()
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
        L12:
            int r4 = (int) r0
            return r4
        L14:
            long r0 = r4.c()
            r4 = 32
            long r0 = r0 >> r4
            goto L12
    }

    public static final long h(p507z1.Q r5, int r6, boolean r7, boolean r8) {
            z1.s r0 = r5.f86314b
            int r1 = r0.d(r6)
            int r2 = r0.f86402f
            if (r1 < r2) goto L10
            r5 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            return r5
        L10:
            r2 = 0
            if (r7 == 0) goto L15
            if (r8 == 0) goto L19
        L15:
            if (r7 != 0) goto L1b
            if (r8 == 0) goto L1b
        L19:
            r7 = r6
            goto L21
        L1b:
            int r7 = r6 + (-1)
            int r7 = java.lang.Math.max(r7, r2)
        L21:
            K1.g r7 = r5.a(r7)
            K1.g r8 = r5.i(r6)
            if (r7 != r8) goto L2c
            r2 = 1
        L2c:
            float r6 = r5.e(r6, r2)
            long r7 = r5.f86315c
            r5 = 32
            long r2 = r7 >> r5
            int r2 = (int) r2
            float r2 = (float) r2
            r3 = 0
            float r6 = p425ui.j.g(r6, r3, r2)
            float r0 = r0.b(r1)
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r1
            int r7 = (int) r7
            float r7 = (float) r7
            float r7 = p425ui.j.g(r0, r3, r7)
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r3 = (long) r6
            int r6 = java.lang.Float.floatToRawIntBits(r7)
            long r6 = (long) r6
            long r3 = r3 << r5
            long r5 = r6 & r1
            long r5 = r5 | r3
            return r5
    }

    public static p426uj.k0 i(java.util.List r1, p426uj.g0 r2, Ei.InterfaceC1078k r3, java.util.ArrayList r4) {
            r0 = 0
            if (r2 == 0) goto L20
            if (r3 == 0) goto L1b
            if (r4 == 0) goto L16
            uj.k0 r1 = j(r1, r2, r3, r4, r0)
            if (r1 == 0) goto Le
            return r1
        Le:
            java.lang.AssertionError r1 = new java.lang.AssertionError
            java.lang.String r2 = "Substitution failed"
            r1.<init>(r2)
            throw r1
        L16:
            r1 = 3
            d(r1)
            throw r0
        L1b:
            r1 = 2
            d(r1)
            throw r0
        L20:
            r1 = 1
            d(r1)
            throw r0
    }

    public static p426uj.k0 j(java.util.List r18, p426uj.g0 r19, Ei.InterfaceC1078k r20, java.util.ArrayList r21, boolean[] r22) {
            r0 = r19
            r1 = r21
            r2 = 1
            r3 = 0
            r4 = 6
            if (r0 == 0) goto L11e
            if (r20 == 0) goto L119
            if (r1 == 0) goto L113
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            java.util.Iterator r7 = r18.iterator()
            r8 = 0
            r14 = r8
        L1d:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L62
            java.lang.Object r9 = r7.next()
            Ei.g0 r9 = (Ei.g0) r9
            Fi.g r10 = r9.getAnnotations()
            boolean r11 = r9.x()
            uj.p0 r12 = r9.B()
            dj.f r13 = r9.getName()
            int r16 = r14 + 1
            tj.l r15 = r9.M()
            r17 = r9
            r9 = r20
            Hi.c0 r10 = Hi.c0.P0(r9, r10, r11, r12, r13, r14, r15)
            uj.Y r9 = r17.i()
            uj.f0 r11 = new uj.f0
            uj.H r12 = r10.m()
            r11.<init>(r12)
            r5.put(r9, r11)
            r9 = r17
            r6.put(r9, r10)
            r1.add(r10)
            r14 = r16
            goto L1d
        L62:
            uj.a0$a r1 = p426uj.a0.f77035b
            uj.Z r1 = new uj.Z
            r1.<init>(r5)
            uj.k0 r5 = p426uj.k0.f(r0, r1)
            uj.h0 r7 = new uj.h0
            r7.<init>(r0)
            uj.k0 r0 = p426uj.k0.f(r7, r1)
            java.util.Iterator r1 = r18.iterator()
        L7a:
            boolean r7 = r1.hasNext()
            if (r7 == 0) goto L112
            java.lang.Object r7 = r1.next()
            Ei.g0 r7 = (Ei.g0) r7
            java.lang.Object r9 = r6.get(r7)
            Hi.c0 r9 = (Hi.c0) r9
            java.util.List r7 = r7.getUpperBounds()
            java.util.Iterator r7 = r7.iterator()
        L94:
            boolean r10 = r7.hasNext()
            java.lang.String r11 = "Type parameter descriptor is already initialized: "
            if (r10 == 0) goto Lf4
            java.lang.Object r10 = r7.next()
            uj.z r10 = (p426uj.AbstractC6333z) r10
            uj.Y r12 = r10.n0()
            Ei.h r12 = r12.d()
            boolean r13 = r12 instanceof Ei.g0
            if (r13 == 0) goto Lbd
            Ei.g0 r12 = (Ei.g0) r12
            java.lang.String r13 = "typeParameter"
            kotlin.jvm.internal.l.g(r12, r13)
            boolean r12 = D1.c.q(r12, r3, r4)
            if (r12 == 0) goto Lbd
            r12 = r5
            goto Lbe
        Lbd:
            r12 = r0
        Lbe:
            uj.p0 r13 = p426uj.p0.OUT_VARIANCE
            uj.z r12 = r12.j(r10, r13)
            if (r12 != 0) goto Lc7
            return r3
        Lc7:
            if (r12 == r10) goto Lcd
            if (r22 == 0) goto Lcd
            r22[r8] = r2
        Lcd:
            boolean r10 = r9.f6482x
            if (r10 != 0) goto Lde
            boolean r10 = p133g1.c.l(r12)
            if (r10 == 0) goto Ld8
            goto L94
        Ld8:
            java.util.ArrayList r10 = r9.l
            r10.add(r12)
            goto L94
        Lde:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r11)
            java.lang.String r2 = r9.R0()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Lf4:
            boolean r7 = r9.f6482x
            if (r7 != 0) goto Lfc
            r9.f6482x = r2
            goto L7a
        Lfc:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r11)
            java.lang.String r2 = r9.R0()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L112:
            return r5
        L113:
            r0 = 8
            d(r0)
            throw r3
        L119:
            r0 = 7
            d(r0)
            throw r3
        L11e:
            d(r4)
            throw r3
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.C()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
    }

    @Override // Mc.a
    public java.io.File b(Ic.f r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Mc.a
    public void c(Ic.f r1, Kc.g r2) {
            r0 = this;
            return
    }
}
