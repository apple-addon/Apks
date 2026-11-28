package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f24552a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f24553b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f24554c = 0.0f;

    static {
            r0 = 2500(0x9c4, float:3.503E-42)
            float r0 = (float) r0
            W.n0.f24552a = r0
            r0 = 1500(0x5dc, float:2.102E-42)
            float r0 = (float) r0
            W.n0.f24553b = r0
            r0 = 50
            float r0 = (float) r0
            W.n0.f24554c = r0
            return
    }

    public static final java.lang.Object a(W.InterfaceC2648j0 r27, int r28, int r29, O1.c r30, p150gi.c r31) {
            r1 = r28
            r0 = r30
            r2 = r31
            boolean r3 = r2 instanceof W.C2654m0
            if (r3 == 0) goto L19
            r3 = r2
            W.m0 r3 = (W.C2654m0) r3
            int r4 = r3.f24549x
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.f24549x = r4
            goto L1e
        L19:
            W.m0 r3 = new W.m0
            r3.<init>(r2)
        L1e:
            java.lang.Object r2 = r3.l
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.f24549x
            r6 = 30
            r7 = 0
            r8 = 2
            r10 = 1
            if (r5 == 0) goto L67
            if (r5 == r10) goto L40
            if (r5 != r8) goto L38
            int r0 = r3.f24543e
            W.j0 r1 = r3.f24539a
            p020ai.r.b(r2)
            goto L1fe
        L38:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L40:
            int r0 = r3.f24545g
            float r1 = r3.f24548k
            float r5 = r3.f24547j
            float r11 = r3.f24546h
            int r12 = r3.f24544f
            int r13 = r3.f24543e
            kotlin.jvm.internal.D r14 = r3.f24542d
            kotlin.jvm.internal.F r15 = r3.f24541c
            kotlin.jvm.internal.B r9 = r3.f24540b
            W.j0 r8 = r3.f24539a
            p020ai.r.b(r2)     // Catch: W.C2643h -> L63
            r6 = r5
            r25 = r12
            r2 = r13
            r12 = r14
            r5 = r3
            r3 = r1
            r1 = r8
            r8 = r9
            r9 = r15
            goto L174
        L63:
            r0 = move-exception
            r6 = r13
            goto L1ad
        L67:
            p020ai.r.b(r2)
            float r2 = (float) r1
            int r2 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r2 < 0) goto L70
            goto L75
        L70:
            java.lang.String r2 = "Index should be non-negative"
            R.d.a(r2)
        L75:
            float r2 = W.n0.f24552a     // Catch: W.C2643h -> L19a
            float r2 = r0.A1(r2)     // Catch: W.C2643h -> L19a
            float r5 = W.n0.f24553b     // Catch: W.C2643h -> L19a
            float r5 = r0.A1(r5)     // Catch: W.C2643h -> L19a
            float r8 = W.n0.f24554c     // Catch: W.C2643h -> L19a
            float r0 = r0.A1(r8)     // Catch: W.C2643h -> L19a
            kotlin.jvm.internal.B r8 = new kotlin.jvm.internal.B     // Catch: W.C2643h -> L19a
            r8.<init>()     // Catch: W.C2643h -> L19a
            r8.f62965a = r10     // Catch: W.C2643h -> L19a
            kotlin.jvm.internal.F r9 = new kotlin.jvm.internal.F     // Catch: W.C2643h -> L19a
            r9.<init>()     // Catch: W.C2643h -> L19a
            I.n r11 = Gj.p.b(r7, r7, r6)     // Catch: W.C2643h -> L19a
            r9.f62969a = r11     // Catch: W.C2643h -> L19a
            boolean r11 = c(r27, r28)     // Catch: W.C2643h -> L19a
            if (r11 != 0) goto L19f
            int r11 = r27.u()     // Catch: W.C2643h -> L19a
            if (r1 <= r11) goto La7
            r11 = r10
            goto La8
        La7:
            r11 = 0
        La8:
            kotlin.jvm.internal.D r12 = new kotlin.jvm.internal.D     // Catch: W.C2643h -> L19a
            r12.<init>()     // Catch: W.C2643h -> L19a
            r12.f62967a = r10     // Catch: W.C2643h -> L19a
            r25 = r29
            r23 = r5
            r5 = r3
            r3 = r0
            r0 = r11
            r11 = r2
            r2 = r1
            r1 = r27
        Lba:
            r24 = r12
            boolean r12 = r8.f62965a     // Catch: W.C2643h -> L192
            if (r12 == 0) goto L201
            int r12 = r1.getItemCount()     // Catch: W.C2643h -> L192
            if (r12 <= 0) goto L201
            int r12 = r1.b(r2)     // Catch: W.C2643h -> L196
            int r13 = java.lang.Math.abs(r12)     // Catch: W.C2643h -> L192
            float r13 = (float) r13
            int r13 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r13 >= 0) goto Le7
            float r12 = (float) r12
            float r12 = java.lang.Math.abs(r12)     // Catch: W.C2643h -> Le1
            float r12 = java.lang.Math.max(r12, r3)     // Catch: W.C2643h -> Le1
            if (r0 == 0) goto Ldf
            goto Lec
        Ldf:
            float r12 = -r12
            goto Lec
        Le1:
            r0 = move-exception
            r8 = r1
            r6 = r2
            r3 = r5
            goto L1ad
        Le7:
            if (r0 == 0) goto Leb
            r12 = r11
            goto Lec
        Leb:
            float r12 = -r11
        Lec:
            T r13 = r9.f62969a     // Catch: W.C2643h -> L192
            I.n r13 = (I.C1253n) r13     // Catch: W.C2643h -> L192
            I.n r13 = Gj.p.e(r13, r7, r7, r6)     // Catch: W.C2643h -> L192
            r9.f62969a = r13     // Catch: W.C2643h -> L192
            kotlin.jvm.internal.C r20 = new kotlin.jvm.internal.C     // Catch: W.C2643h -> L192
            r20.<init>()     // Catch: W.C2643h -> L192
            T r13 = r9.f62969a     // Catch: W.C2643h -> L192
            I.n r13 = (I.C1253n) r13     // Catch: W.C2643h -> L192
            java.lang.Float r14 = new java.lang.Float     // Catch: W.C2643h -> L196
            r14.<init>(r12)     // Catch: W.C2643h -> L196
            T r15 = r9.f62969a     // Catch: W.C2643h -> L192
            I.n r15 = (I.C1253n) r15     // Catch: W.C2643h -> L192
            java.lang.Object r15 = r15.d()     // Catch: W.C2643h -> L192
            java.lang.Number r15 = (java.lang.Number) r15     // Catch: W.C2643h -> L192
            float r15 = r15.floatValue()     // Catch: W.C2643h -> L192
            int r15 = (r15 > r7 ? 1 : (r15 == r7 ? 0 : -1))
            if (r15 != 0) goto L118
            r15 = r10
            goto L119
        L118:
            r15 = 0
        L119:
            r15 = r15 ^ r10
            if (r0 == 0) goto L11f
            r22 = r10
            goto L121
        L11f:
            r22 = 0
        L121:
            W.k0 r16 = new W.k0     // Catch: W.C2643h -> L192
            r17 = r1
            r18 = r2
            r21 = r8
            r26 = r9
            r19 = r12
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)     // Catch: W.C2643h -> L18a
            r8 = r17
            r6 = r18
            r9 = r21
            r1 = r23
            r12 = r24
            r7 = r25
            r2 = r26
            r5.f24539a = r8     // Catch: W.C2643h -> L188
            r5.f24540b = r9     // Catch: W.C2643h -> L188
            r5.f24541c = r2     // Catch: W.C2643h -> L188
            r5.f24542d = r12     // Catch: W.C2643h -> L188
            r5.f24543e = r6     // Catch: W.C2643h -> L184
            r5.f24544f = r7     // Catch: W.C2643h -> L184
            r5.f24546h = r11     // Catch: W.C2643h -> L184
            r5.f24547j = r1     // Catch: W.C2643h -> L184
            r5.f24548k = r3     // Catch: W.C2643h -> L184
            r5.f24545g = r0     // Catch: W.C2643h -> L184
            r5.f24549x = r10     // Catch: W.C2643h -> L184
            r18 = 0
            r22 = 2
            r21 = r5
            r17 = r14
            r19 = r15
            r20 = r16
            r16 = r13
            java.lang.Object r5 = I.C1269v0.f(r16, r17, r18, r19, r20, r21, r22)     // Catch: W.C2643h -> L180
            if (r5 != r4) goto L16a
            goto L1fb
        L16a:
            r5 = r6
            r6 = r1
            r1 = r8
            r8 = r9
            r9 = r2
            r2 = r5
            r25 = r7
            r5 = r21
        L174:
            int r7 = r12.f62967a     // Catch: W.C2643h -> Le1
            int r7 = r7 + r10
            r12.f62967a = r7     // Catch: W.C2643h -> Le1
            r23 = r6
            r6 = 30
            r7 = 0
            goto Lba
        L180:
            r0 = move-exception
        L181:
            r3 = r21
            goto L1ad
        L184:
            r0 = move-exception
        L185:
            r21 = r5
            goto L181
        L188:
            r0 = move-exception
            goto L185
        L18a:
            r0 = move-exception
            r21 = r5
            r8 = r17
            r6 = r18
            goto L181
        L192:
            r0 = move-exception
            r8 = r1
            r6 = r2
            goto L185
        L196:
            r0 = move-exception
            r8 = r1
            r6 = r2
            goto L185
        L19a:
            r0 = move-exception
            r8 = r27
            r6 = r1
            goto L1ad
        L19f:
            int r0 = r27.b(r28)     // Catch: W.C2643h -> L19a
            W.h r2 = new W.h     // Catch: W.C2643h -> L19a
            T r5 = r9.f62969a     // Catch: W.C2643h -> L19a
            I.n r5 = (I.C1253n) r5     // Catch: W.C2643h -> L19a
            r2.<init>(r0, r5)     // Catch: W.C2643h -> L19a
            throw r2     // Catch: W.C2643h -> L19a
        L1ad:
            I.n<java.lang.Float, I.o> r1 = r0.f24508b
            r2 = 30
            r5 = 0
            I.n r16 = Gj.p.e(r1, r5, r5, r2)
            int r0 = r0.f24507a
            float r0 = (float) r0
            kotlin.jvm.internal.C r1 = new kotlin.jvm.internal.C
            r1.<init>()
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r0)
            java.lang.Object r5 = r16.d()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            r24 = 0
            int r5 = (r5 > r24 ? 1 : (r5 == r24 ? 0 : -1))
            if (r5 != 0) goto L1d5
            r9 = r10
            goto L1d6
        L1d5:
            r9 = 0
        L1d6:
            r19 = r9 ^ 1
            W.l0 r5 = new W.l0
            r5.<init>(r0, r1, r8)
            r3.f24539a = r8
            r0 = 0
            r3.f24540b = r0
            r3.f24541c = r0
            r3.f24542d = r0
            r3.f24543e = r6
            r1 = 2
            r3.f24549x = r1
            r18 = 0
            r22 = 2
            r17 = r2
            r21 = r3
            r20 = r5
            java.lang.Object r0 = I.C1269v0.f(r16, r17, r18, r19, r20, r21, r22)
            if (r0 != r4) goto L1fc
        L1fb:
            return r4
        L1fc:
            r0 = r6
            r1 = r8
        L1fe:
            r1.d(r0)
        L201:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static final boolean b(boolean r0, W.InterfaceC2648j0 r1, int r2) {
            if (r0 == 0) goto L16
            int r0 = r1.u()
            if (r0 <= r2) goto L9
            goto L29
        L9:
            int r0 = r1.u()
            if (r0 != r2) goto L2b
            int r0 = r1.t()
            if (r0 <= 0) goto L2b
            goto L29
        L16:
            int r0 = r1.u()
            if (r0 >= r2) goto L1d
            goto L29
        L1d:
            int r0 = r1.u()
            if (r0 != r2) goto L2b
            int r0 = r1.t()
            if (r0 >= 0) goto L2b
        L29:
            r0 = 1
            return r0
        L2b:
            r0 = 0
            return r0
    }

    public static final boolean c(W.InterfaceC2648j0 r2, int r3) {
            int r0 = r2.u()
            int r2 = r2.a()
            r1 = 0
            if (r3 > r2) goto Lf
            if (r0 > r3) goto Lf
            r2 = 1
            return r2
        Lf:
            return r1
    }
}
