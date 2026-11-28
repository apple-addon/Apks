package I;

/* JADX INFO: renamed from: I.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1269v0 {
    public static final java.lang.Object a(float r6, float r7, float r8, I.InterfaceC1249l r9, p308oi.p r10, p150gi.i r11) {
            I.T0 r2 = I.i1.f6768a
            java.lang.Float r3 = new java.lang.Float
            r3.<init>(r6)
            java.lang.Float r4 = new java.lang.Float
            r4.<init>(r7)
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r8)
            oi.l<T, V extends I.s> r7 = r2.f6679a
            java.lang.Object r6 = r7.invoke(r6)
            I.s r6 = (I.AbstractC1262s) r6
            if (r6 != 0) goto L25
            java.lang.Object r6 = r7.invoke(r3)
            I.s r6 = (I.AbstractC1262s) r6
            I.s r6 = r6.c()
        L25:
            r5 = r6
            I.w0 r7 = new I.w0
            r0 = r7
            r1 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            I.n r6 = new I.n
            r8 = 56
            r6.<init>(r2, r3, r5, r8)
            r8 = r10
            I.o0 r10 = new I.o0
            r9 = 0
            r10.<init>(r9, r8)
            r8 = -9223372036854775808
            java.lang.Object r6 = b(r6, r7, r8, r10, r11)
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            if (r6 != r7) goto L46
            goto L48
        L46:
            kotlin.Unit r6 = kotlin.Unit.f62964a
        L48:
            if (r6 != r7) goto L4b
            return r6
        L4b:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public static final java.lang.Object b(I.C1253n r22, I.InterfaceC1241h r23, long r24, p308oi.l r26, p150gi.c r27) {
            r3 = r23
            r0 = r27
            boolean r1 = r0 instanceof I.C1267u0
            if (r1 == 0) goto L18
            r1 = r0
            I.u0 r1 = (I.C1267u0) r1
            int r2 = r1.f6896f
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r2 & r4
            if (r5 == 0) goto L18
            int r2 = r2 - r4
            r1.f6896f = r2
        L16:
            r8 = r1
            goto L1e
        L18:
            I.u0 r1 = new I.u0
            r1.<init>(r0)
            goto L16
        L1e:
            java.lang.Object r0 = r8.f6895e
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f6896f
            r10 = 2
            r11 = 1
            if (r1 == 0) goto L4d
            if (r1 == r11) goto L44
            if (r1 != r10) goto L3c
            kotlin.jvm.internal.F r1 = r8.f6894d
            oi.l r2 = r8.f6893c
            I.h r3 = r8.f6892b
            I.n r4 = r8.f6891a
        L34:
            p020ai.r.b(r0)     // Catch: java.util.concurrent.CancellationException -> L39
            goto Lf0
        L39:
            r0 = move-exception
            goto L160
        L3c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L44:
            kotlin.jvm.internal.F r1 = r8.f6894d
            oi.l r2 = r8.f6893c
            I.h r3 = r8.f6892b
            I.n r4 = r8.f6891a
            goto L34
        L4d:
            p020ai.r.b(r0)
            r0 = 0
            java.lang.Object r13 = r3.f(r0)
            I.s r15 = r3.b(r0)
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
            r1.<init>()
            r4 = -9223372036854775808
            int r0 = (r24 > r4 ? 1 : (r24 == r4 ? 0 : -1))
            if (r0 != 0) goto Lb8
            ei.e r0 = r8.getContext()     // Catch: java.util.concurrent.CancellationException -> Lb4
            float r6 = h(r0)     // Catch: java.util.concurrent.CancellationException -> Lb4
            I.p0 r0 = new I.p0     // Catch: java.util.concurrent.CancellationException -> Lb4
            r5 = r22
            r7 = r26
            r2 = r13
            r4 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.util.concurrent.CancellationException -> Laf
            r7 = r1
            r8.f6891a = r5     // Catch: java.util.concurrent.CancellationException -> Lad
            r8.f6892b = r3     // Catch: java.util.concurrent.CancellationException -> Lad
            r6 = r26
            r8.f6893c = r6     // Catch: java.util.concurrent.CancellationException -> Lad
            r8.f6894d = r7     // Catch: java.util.concurrent.CancellationException -> Lad
            r8.f6896f = r11     // Catch: java.util.concurrent.CancellationException -> Lad
            boolean r1 = r3.a()     // Catch: java.util.concurrent.CancellationException -> Lad
            if (r1 == 0) goto L90
            java.lang.Object r0 = I.L.a(r0, r8)     // Catch: java.util.concurrent.CancellationException -> Lad
            goto La2
        L90:
            I.t0 r1 = new I.t0     // Catch: java.util.concurrent.CancellationException -> Lad
            r2 = 0
            r1.<init>(r0, r2)     // Catch: java.util.concurrent.CancellationException -> Lad
            ei.e r0 = r8.getContext()     // Catch: java.util.concurrent.CancellationException -> Lad
            z0.k0 r0 = p506z0.C6987m0.a(r0)     // Catch: java.util.concurrent.CancellationException -> Lad
            java.lang.Object r0 = r0.o(r1, r8)     // Catch: java.util.concurrent.CancellationException -> Lad
        La2:
            if (r0 != r9) goto La6
            goto L151
        La6:
            r4 = r5
            r2 = r6
            goto Lef
        La9:
            r4 = r5
        Laa:
            r1 = r7
            goto L160
        Lad:
            r0 = move-exception
            goto La9
        Laf:
            r0 = move-exception
        Lb0:
            r7 = r1
            r4 = r5
            goto L160
        Lb4:
            r0 = move-exception
            r5 = r22
            goto Lb0
        Lb8:
            r5 = r22
            r6 = r26
            r7 = r1
            I.k r12 = new I.k     // Catch: java.util.concurrent.CancellationException -> L15b
            I.S0 r14 = r3.e()     // Catch: java.util.concurrent.CancellationException -> L15b
            java.lang.Object r18 = r3.g()     // Catch: java.util.concurrent.CancellationException -> L15b
            I.q0 r0 = new I.q0     // Catch: java.util.concurrent.CancellationException -> L15b
            r1 = 0
            r0.<init>(r5, r1)     // Catch: java.util.concurrent.CancellationException -> L15b
            r19 = r24
            r16 = r24
            r21 = r0
            r12.<init>(r13, r14, r15, r16, r18, r19, r21)     // Catch: java.util.concurrent.CancellationException -> L15b
            ei.e r0 = r8.getContext()     // Catch: java.util.concurrent.CancellationException -> L15b
            float r0 = h(r0)     // Catch: java.util.concurrent.CancellationException -> L15b
            r1 = r24
            r4 = r3
            r3 = r0
            r0 = r12
            g(r0, r1, r3, r4, r5, r6)     // Catch: java.util.concurrent.CancellationException -> L15b
            r12 = r0
            r7.f62969a = r12     // Catch: java.util.concurrent.CancellationException -> L15b
            r4 = r22
            r3 = r23
            r2 = r26
        Lef:
            r1 = r7
        Lf0:
            T r0 = r1.f62969a     // Catch: java.util.concurrent.CancellationException -> L39
            kotlin.jvm.internal.l.d(r0)     // Catch: java.util.concurrent.CancellationException -> L39
            I.k r0 = (I.C1247k) r0     // Catch: java.util.concurrent.CancellationException -> L39
            z0.C0 r0 = r0.f6788i     // Catch: java.util.concurrent.CancellationException -> L39
            java.lang.Object r0 = r0.getValue()     // Catch: java.util.concurrent.CancellationException -> L39
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.util.concurrent.CancellationException -> L39
            boolean r0 = r0.booleanValue()     // Catch: java.util.concurrent.CancellationException -> L39
            if (r0 == 0) goto L158
            ei.e r0 = r8.getContext()     // Catch: java.util.concurrent.CancellationException -> L39
            float r0 = h(r0)     // Catch: java.util.concurrent.CancellationException -> L39
            I.r0 r5 = new I.r0     // Catch: java.util.concurrent.CancellationException -> L39
            r24 = r0
            r23 = r1
            r27 = r2
            r25 = r3
            r26 = r4
            r22 = r5
            r22.<init>(r23, r24, r25, r26, r27)     // Catch: java.util.concurrent.CancellationException -> L152
            r0 = r22
            r1 = r23
            r3 = r25
            r4 = r26
            r2 = r27
            r8.f6891a = r4     // Catch: java.util.concurrent.CancellationException -> L39
            r8.f6892b = r3     // Catch: java.util.concurrent.CancellationException -> L39
            r8.f6893c = r2     // Catch: java.util.concurrent.CancellationException -> L39
            r8.f6894d = r1     // Catch: java.util.concurrent.CancellationException -> L39
            r8.f6896f = r10     // Catch: java.util.concurrent.CancellationException -> L39
            boolean r5 = r3.a()     // Catch: java.util.concurrent.CancellationException -> L39
            if (r5 == 0) goto L13d
            java.lang.Object r0 = I.L.a(r0, r8)     // Catch: java.util.concurrent.CancellationException -> L39
            goto L14f
        L13d:
            I.t0 r5 = new I.t0     // Catch: java.util.concurrent.CancellationException -> L39
            r6 = 0
            r5.<init>(r0, r6)     // Catch: java.util.concurrent.CancellationException -> L39
            ei.e r0 = r8.getContext()     // Catch: java.util.concurrent.CancellationException -> L39
            z0.k0 r0 = p506z0.C6987m0.a(r0)     // Catch: java.util.concurrent.CancellationException -> L39
            java.lang.Object r0 = r0.o(r5, r8)     // Catch: java.util.concurrent.CancellationException -> L39
        L14f:
            if (r0 != r9) goto Lf0
        L151:
            return r9
        L152:
            r0 = move-exception
            r1 = r23
            r4 = r26
            goto L160
        L158:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L15b:
            r0 = move-exception
            r4 = r22
            goto Laa
        L160:
            T r2 = r1.f62969a
            I.k r2 = (I.C1247k) r2
            if (r2 == 0) goto L16d
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            z0.C0 r2 = r2.f6788i
            r2.setValue(r3)
        L16d:
            T r1 = r1.f62969a
            I.k r1 = (I.C1247k) r1
            if (r1 == 0) goto L17e
            long r1 = r1.f6786g
            long r5 = r4.f6805d
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 != 0) goto L17e
            r1 = 0
            r4.f6807f = r1
        L17e:
            throw r0
    }

    public static /* synthetic */ java.lang.Object c(float r6, float r7, I.InterfaceC1249l r8, p308oi.p r9, p150gi.i r10, int r11) {
            r11 = r11 & 8
            if (r11 == 0) goto Lb
            r8 = 7
            r11 = 0
            r0 = 0
            I.l0 r8 = I.C1251m.e(r0, r0, r11, r8)
        Lb:
            r3 = r8
            r2 = 0
            r0 = r6
            r1 = r7
            r4 = r9
            r5 = r10
            java.lang.Object r6 = a(r0, r1, r2, r3, r4, r5)
            return r6
    }

    public static final java.lang.Object d(I.C1253n r8, I.InterfaceC1274y r9, boolean r10, p308oi.l r11, p150gi.c r12) {
            z0.C0 r0 = r8.f6803b
            java.lang.Object r0 = r0.getValue()
            V extends I.s r1 = r8.f6804c
            I.x r3 = new I.x
            I.S0<T, V extends I.s> r2 = r8.f6802a
            r3.<init>(r9, r2, r0, r1)
            if (r10 == 0) goto L18
            long r9 = r8.f6805d
        L13:
            r2 = r8
            r4 = r9
            r6 = r11
            r7 = r12
            goto L1b
        L18:
            r9 = -9223372036854775808
            goto L13
        L1b:
            java.lang.Object r8 = b(r2, r3, r4, r6, r7)
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            if (r8 != r9) goto L24
            return r8
        L24:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }

    public static final java.lang.Object e(I.C1253n r7, java.lang.Float r8, I.InterfaceC1249l r9, boolean r10, p308oi.l r11, p150gi.c r12) {
            z0.C0 r0 = r7.f6803b
            java.lang.Object r4 = r0.getValue()
            V extends I.s r6 = r7.f6804c
            I.w0 r1 = new I.w0
            I.S0<T, V extends I.s> r3 = r7.f6802a
            r5 = r8
            r2 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            r8 = r1
            if (r10 == 0) goto L17
            long r9 = r7.f6805d
            goto L19
        L17:
            r9 = -9223372036854775808
        L19:
            java.lang.Object r7 = b(r7, r8, r9, r11, r12)
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            if (r7 != r8) goto L22
            return r7
        L22:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    public static /* synthetic */ java.lang.Object f(I.C1253n r6, java.lang.Float r7, I.InterfaceC1249l r8, boolean r9, p308oi.l r10, p150gi.c r11, int r12) {
            r0 = r12 & 2
            if (r0 == 0) goto Lb
            r8 = 0
            r0 = 0
            r1 = 7
            I.l0 r8 = I.C1251m.e(r8, r8, r0, r1)
        Lb:
            r2 = r8
            r8 = r12 & 4
            if (r8 == 0) goto L11
            r9 = 0
        L11:
            r3 = r9
            r8 = r12 & 8
            if (r8 == 0) goto L1c
            Fj.o r10 = new Fj.o
            r8 = 1
            r10.<init>(r8)
        L1c:
            r0 = r6
            r1 = r7
            r4 = r10
            r5 = r11
            java.lang.Object r6 = e(r0, r1, r2, r3, r4, r5)
            return r6
    }

    public static final <T, V extends I.AbstractC1262s> void g(I.C1247k<T, V> r2, long r3, float r5, I.InterfaceC1241h<T, V> r6, I.C1253n<T, V> r7, p308oi.l<? super I.C1247k<T, V>, kotlin.Unit> r8) {
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 != 0) goto La
            long r0 = r6.d()
            goto L11
        La:
            long r0 = r2.f6782c
            long r0 = r3 - r0
            float r0 = (float) r0
            float r0 = r0 / r5
            long r0 = (long) r0
        L11:
            r2.f6786g = r3
            java.lang.Object r3 = r6.f(r0)
            z0.C0 r4 = r2.f6784e
            r4.setValue(r3)
            I.s r3 = r6.b(r0)
            r2.f6785f = r3
            boolean r3 = r6.c(r0)
            if (r3 == 0) goto L33
            long r3 = r2.f6786g
            r2.f6787h = r3
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            z0.C0 r4 = r2.f6788i
            r4.setValue(r3)
        L33:
            i(r2, r7)
            r8.invoke(r2)
            return
    }

    public static final float h(p108ei.e r1) {
            O0.k$a r0 = O0.k.a.f14379a
            ei.e$a r1 = r1.get(r0)
            O0.k r1 = (O0.k) r1
            if (r1 == 0) goto Lf
            float r1 = r1.m()
            goto L11
        Lf:
            r1 = 1065353216(0x3f800000, float:1.0)
        L11:
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L17
            return r1
        L17:
            java.lang.String r0 = "negative scale factor"
            I.C1240g0.b(r0)
            return r1
    }

    public static final <T, V extends I.AbstractC1262s> void i(I.C1247k<T, V> r5, I.C1253n<T, V> r6) {
            z0.C0 r0 = r5.f6784e
            java.lang.Object r0 = r0.getValue()
            z0.C0 r1 = r6.f6803b
            r1.setValue(r0)
            V extends I.s r0 = r6.f6804c
            V extends I.s r1 = r5.f6785f
            int r2 = r0.b()
            r3 = 0
        L14:
            if (r3 >= r2) goto L20
            float r4 = r1.a(r3)
            r0.e(r4, r3)
            int r3 = r3 + 1
            goto L14
        L20:
            long r0 = r5.f6787h
            r6.f6806e = r0
            long r0 = r5.f6786g
            r6.f6805d = r0
            z0.C0 r5 = r5.f6788i
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r6.f6807f = r5
            return
    }
}
