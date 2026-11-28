package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f13850a = 0.0f;

    static {
            r0 = 4593671619917905920(0x3fc0000000000000, double:0.125)
            float r0 = (float) r0
            r1 = 18
            float r1 = (float) r1
            float r0 = r0 / r1
            O.S.f13850a = r0
            return
    }

    public static final java.lang.Object a(p173i1.InterfaceC5046c r17, long r18, p150gi.c r20) {
            r0 = r18
            r2 = r20
            boolean r3 = r2 instanceof O.I
            if (r3 == 0) goto L17
            r3 = r2
            O.I r3 = (O.I) r3
            int r4 = r3.f13760d
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L17
            int r4 = r4 - r5
            r3.f13760d = r4
            goto L1c
        L17:
            O.I r3 = new O.I
            r3.<init>(r2)
        L1c:
            java.lang.Object r2 = r3.f13759c
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.f13760d
            r6 = 1
            r7 = 0
            if (r5 == 0) goto L3d
            if (r5 != r6) goto L35
            kotlin.jvm.internal.E r0 = r3.f13758b
            i1.c r1 = r3.f13757a
            p020ai.r.b(r2)
            r16 = r1
            r1 = r0
            r0 = r16
            goto L69
        L35:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3d:
            p020ai.r.b(r2)
            i1.o r2 = r17.R0()
            boolean r2 = h(r2, r0)
            if (r2 == 0) goto L4c
            goto Ld4
        L4c:
            kotlin.jvm.internal.E r2 = new kotlin.jvm.internal.E
            r2.<init>()
            r2.f62968a = r0
            r0 = r17
        L55:
            r3.f13757a = r0
            r3.f13758b = r2
            r3.f13760d = r6
            i1.p r1 = p173i1.EnumC5059p.Main
            java.lang.Object r1 = r0.H1(r1, r3)
            if (r1 != r4) goto L64
            return r4
        L64:
            r16 = r2
            r2 = r1
            r1 = r16
        L69:
            i1.o r2 = (p173i1.C5058o) r2
            java.lang.Object r5 = r2.f59518a
            r8 = r5
            java.util.Collection r8 = (java.util.Collection) r8
            int r8 = r8.size()
            r9 = 0
            r10 = r9
        L76:
            if (r10 >= r8) goto L8d
            java.lang.Object r11 = r5.get(r10)
            r12 = r11
            i1.x r12 = (p173i1.x) r12
            long r12 = r12.f59531a
            long r14 = r1.f62968a
            boolean r12 = p173i1.w.a(r12, r14)
            if (r12 == 0) goto L8a
            goto L8e
        L8a:
            int r10 = r10 + 1
            goto L76
        L8d:
            r11 = r7
        L8e:
            i1.x r11 = (p173i1.x) r11
            if (r11 != 0) goto L94
            r11 = r7
            goto Lcb
        L94:
            boolean r5 = Oc.c.g(r11)
            if (r5 == 0) goto Lbf
            java.lang.Object r2 = r2.f59518a
            r5 = r2
            java.util.Collection r5 = (java.util.Collection) r5
            int r5 = r5.size()
        La3:
            if (r9 >= r5) goto Lb4
            java.lang.Object r8 = r2.get(r9)
            r10 = r8
            i1.x r10 = (p173i1.x) r10
            boolean r10 = r10.f59534d
            if (r10 == 0) goto Lb1
            goto Lb5
        Lb1:
            int r9 = r9 + 1
            goto La3
        Lb4:
            r8 = r7
        Lb5:
            i1.x r8 = (p173i1.x) r8
            if (r8 != 0) goto Lba
            goto Lcb
        Lba:
            long r8 = r8.f59531a
            r1.f62968a = r8
            goto Ld5
        Lbf:
            long r8 = Oc.c.m(r11, r6)
            r12 = 0
            boolean r2 = U0.c.b(r8, r12)
            if (r2 != 0) goto Ld5
        Lcb:
            if (r11 == 0) goto Ld4
            boolean r0 = r11.b()
            if (r0 != 0) goto Ld4
            return r11
        Ld4:
            return r7
        Ld5:
            r2 = r1
            goto L55
    }

    public static final java.lang.Object b(p173i1.InterfaceC5046c r21, long r22, p308oi.p r24, p150gi.a r25) {
            r0 = r22
            r2 = r25
            boolean r3 = r2 instanceof O.J
            if (r3 == 0) goto L17
            r3 = r2
            O.J r3 = (O.J) r3
            int r4 = r3.f13771h
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L17
            int r4 = r4 - r5
            r3.f13771h = r4
            goto L1c
        L17:
            O.J r3 = new O.J
            r3.<init>(r2)
        L1c:
            java.lang.Object r2 = r3.f13770g
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.f13771h
            r6 = 0
            r8 = 1
            r9 = 2
            r10 = 0
            if (r5 == 0) goto L60
            if (r5 == r8) goto L4c
            if (r5 != r9) goto L44
            float r0 = r3.f13769f
            i1.x r1 = r3.f13768e
            O.x1 r5 = r3.f13767d
            kotlin.jvm.internal.E r11 = r3.f13766c
            i1.c r12 = r3.f13765b
            oi.p r13 = r3.f13764a
            p020ai.r.b(r2)
            r2 = r5
            r8 = r9
            r19 = r10
            r5 = r0
            r0 = r12
            goto L173
        L44:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4c:
            float r0 = r3.f13769f
            O.x1 r1 = r3.f13767d
            kotlin.jvm.internal.E r5 = r3.f13766c
            i1.c r11 = r3.f13765b
            oi.p r12 = r3.f13764a
            p020ai.r.b(r2)
            r18 = r0
            r13 = r1
            r0 = r11
            r1 = r12
            r11 = r5
            goto La8
        L60:
            p020ai.r.b(r2)
            O.D0 r2 = O.D0.Horizontal
            i1.o r5 = r21.R0()
            boolean r5 = h(r5, r0)
            if (r5 == 0) goto L73
            r19 = r10
            goto L179
        L73:
            p1.p1 r5 = r21.getViewConfiguration()
            float r5 = r5.g()
            kotlin.jvm.internal.E r11 = new kotlin.jvm.internal.E
            r11.<init>()
            r11.f62968a = r0
            O.x1 r0 = new O.x1
            r0.<init>(r6, r2)
            r1 = r24
            r2 = r0
            r0 = r21
        L8c:
            r3.f13764a = r1
            r3.f13765b = r0
            r3.f13766c = r11
            r3.f13767d = r2
            r3.f13768e = r10
            r3.f13769f = r5
            r3.f13771h = r8
            i1.p r12 = p173i1.EnumC5059p.Main
            java.lang.Object r12 = r0.H1(r12, r3)
            if (r12 != r4) goto La4
            goto L16b
        La4:
            r13 = r2
            r18 = r5
            r2 = r12
        La8:
            i1.o r2 = (p173i1.C5058o) r2
            java.lang.Object r5 = r2.f59518a
            r12 = r5
            java.util.Collection r12 = (java.util.Collection) r12
            int r12 = r12.size()
            r15 = 0
        Lb4:
            if (r15 >= r12) goto Ld4
            java.lang.Object r16 = r5.get(r15)
            r8 = r16
            i1.x r8 = (p173i1.x) r8
            r17 = r15
            long r14 = r8.f59531a
            r19 = r10
            long r9 = r11.f62968a
            boolean r9 = p173i1.w.a(r14, r9)
            if (r9 == 0) goto Lcd
            goto Ld8
        Lcd:
            int r15 = r17 + 1
            r10 = r19
            r8 = 1
            r9 = 2
            goto Lb4
        Ld4:
            r19 = r10
            r16 = r19
        Ld8:
            r5 = r16
            i1.x r5 = (p173i1.x) r5
            if (r5 != 0) goto Le0
            goto L179
        Le0:
            boolean r9 = r5.b()
            if (r9 == 0) goto Le8
            goto L179
        Le8:
            boolean r9 = Oc.c.g(r5)
            if (r9 == 0) goto L118
            java.lang.Object r2 = r2.f59518a
            r5 = r2
            java.util.Collection r5 = (java.util.Collection) r5
            int r5 = r5.size()
            r14 = 0
        Lf8:
            if (r14 >= r5) goto L109
            java.lang.Object r9 = r2.get(r14)
            r10 = r9
            i1.x r10 = (p173i1.x) r10
            boolean r10 = r10.f59534d
            if (r10 == 0) goto L106
            goto L10b
        L106:
            int r14 = r14 + 1
            goto Lf8
        L109:
            r9 = r19
        L10b:
            i1.x r9 = (p173i1.x) r9
            if (r9 != 0) goto L111
            goto L179
        L111:
            long r9 = r9.f59531a
            r11.f62968a = r9
            r2 = r18
            goto L14c
        L118:
            long r14 = r5.f59533c
            long r9 = r5.f59537g
            r16 = r9
            long r9 = r13.a(r14, r16, r18)
            r2 = r18
            r14 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r14 = r14 & r9
            r16 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r12 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r12 == 0) goto L154
            r12 = 32
            long r9 = r9 >> r12
            int r9 = (int) r9
            float r9 = java.lang.Float.intBitsToFloat(r9)
            java.lang.Float r10 = new java.lang.Float
            r10.<init>(r9)
            r1.invoke(r5, r10)
            boolean r9 = r5.b()
            if (r9 == 0) goto L14a
            return r5
        L14a:
            r13.f14314b = r6
        L14c:
            r5 = r2
            r2 = r13
            r10 = r19
            r8 = 1
            r9 = 2
            goto L8c
        L154:
            i1.p r9 = p173i1.EnumC5059p.Final
            r3.f13764a = r1
            r3.f13765b = r0
            r3.f13766c = r11
            r3.f13767d = r13
            r3.f13768e = r5
            r3.f13769f = r2
            r8 = 2
            r3.f13771h = r8
            java.lang.Object r9 = r0.H1(r9, r3)
            if (r9 != r4) goto L16c
        L16b:
            return r4
        L16c:
            r20 = r13
            r13 = r1
            r1 = r5
            r5 = r2
            r2 = r20
        L173:
            boolean r1 = r1.b()
            if (r1 == 0) goto L17a
        L179:
            return r19
        L17a:
            r9 = r8
            r1 = r13
            r10 = r19
            r8 = 1
            goto L8c
    }

    public static final java.lang.Object c(p173i1.InterfaceC5046c r9, long r10, p150gi.a r12) {
            boolean r0 = r12 instanceof O.K
            if (r0 == 0) goto L13
            r0 = r12
            O.K r0 = (O.K) r0
            int r1 = r0.f13778e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13778e = r1
            goto L18
        L13:
            O.K r0 = new O.K
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f13777d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f13778e
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.jvm.internal.B r9 = r0.f13776c
            kotlin.jvm.internal.F r10 = r0.f13775b
            i1.x r11 = r0.f13774a
            p020ai.r.b(r12)     // Catch: p173i1.C5060q -> Laa
            goto L9d
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            p020ai.r.b(r12)
            i1.o r12 = r9.R0()
            boolean r12 = h(r12, r10)
            if (r12 == 0) goto L45
            goto La9
        L45:
            i1.o r12 = r9.R0()
            java.lang.Object r12 = r12.f59518a
            r2 = r12
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r5 = 0
        L53:
            if (r5 >= r2) goto L68
            java.lang.Object r6 = r12.get(r5)
            r7 = r6
            i1.x r7 = (p173i1.x) r7
            long r7 = r7.f59531a
            boolean r7 = p173i1.w.a(r7, r10)
            if (r7 == 0) goto L65
            goto L69
        L65:
            int r5 = r5 + 1
            goto L53
        L68:
            r6 = r4
        L69:
            r11 = r6
            i1.x r11 = (p173i1.x) r11
            if (r11 != 0) goto L6f
            goto La9
        L6f:
            kotlin.jvm.internal.F r10 = new kotlin.jvm.internal.F
            r10.<init>()
            kotlin.jvm.internal.F r12 = new kotlin.jvm.internal.F
            r12.<init>()
            r12.f62969a = r11
            p1.p1 r2 = r9.getViewConfiguration()
            long r5 = r2.b()
            kotlin.jvm.internal.B r2 = new kotlin.jvm.internal.B     // Catch: p173i1.C5060q -> Laa
            r2.<init>()     // Catch: p173i1.C5060q -> Laa
            O.L r7 = new O.L     // Catch: p173i1.C5060q -> Laa
            r7.<init>(r2, r12, r10, r4)     // Catch: p173i1.C5060q -> Laa
            r0.f13774a = r11     // Catch: p173i1.C5060q -> Laa
            r0.f13775b = r10     // Catch: p173i1.C5060q -> Laa
            r0.f13776c = r2     // Catch: p173i1.C5060q -> Laa
            r0.f13778e = r3     // Catch: p173i1.C5060q -> Laa
            java.lang.Object r9 = r9.c1(r5, r7, r0)     // Catch: p173i1.C5060q -> Laa
            if (r9 != r1) goto L9c
            return r1
        L9c:
            r9 = r2
        L9d:
            boolean r9 = r9.f62965a     // Catch: p173i1.C5060q -> Laa
            if (r9 == 0) goto La9
            T r9 = r10.f62969a     // Catch: p173i1.C5060q -> Laa
            i1.x r9 = (p173i1.x) r9     // Catch: p173i1.C5060q -> Laa
            if (r9 != 0) goto La8
            return r11
        La8:
            return r9
        La9:
            return r4
        Laa:
            T r9 = r10.f62969a
            i1.x r9 = (p173i1.x) r9
            if (r9 != 0) goto Lb1
            goto Lb2
        Lb1:
            r11 = r9
        Lb2:
            return r11
    }

    public static final java.lang.Object d(p173i1.InterfaceC5046c r21, long r22, p233l0.W0 r24, p150gi.a r25) {
            r0 = r22
            r2 = r25
            boolean r3 = r2 instanceof O.M
            if (r3 == 0) goto L17
            r3 = r2
            O.M r3 = (O.M) r3
            int r4 = r3.f13801h
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L17
            int r4 = r4 - r5
            r3.f13801h = r4
            goto L1c
        L17:
            O.M r3 = new O.M
            r3.<init>(r2)
        L1c:
            java.lang.Object r2 = r3.f13800g
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.f13801h
            r6 = 0
            r8 = 1
            r9 = 2
            r10 = 0
            if (r5 == 0) goto L63
            if (r5 == r8) goto L4e
            if (r5 != r9) goto L46
            float r0 = r3.f13799f
            i1.x r1 = r3.f13798e
            O.x1 r5 = r3.f13797d
            kotlin.jvm.internal.E r11 = r3.f13796c
            i1.c r12 = r3.f13795b
            oi.p r13 = r3.f13794a
            p020ai.r.b(r2)
            r2 = r5
            r5 = r3
            r3 = r2
            r2 = r0
            r8 = r9
            r19 = r10
            r0 = r12
            goto L16b
        L46:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4e:
            float r0 = r3.f13799f
            O.x1 r1 = r3.f13797d
            kotlin.jvm.internal.E r5 = r3.f13796c
            i1.c r11 = r3.f13795b
            oi.p r12 = r3.f13794a
            p020ai.r.b(r2)
            r18 = r0
            r13 = r1
            r0 = r11
            r1 = r12
            r11 = r5
            r5 = r3
            goto Lab
        L63:
            p020ai.r.b(r2)
            i1.o r2 = r21.R0()
            boolean r2 = h(r2, r0)
            if (r2 == 0) goto L74
            r19 = r10
            goto L171
        L74:
            p1.p1 r2 = r21.getViewConfiguration()
            float r2 = r2.g()
            kotlin.jvm.internal.E r5 = new kotlin.jvm.internal.E
            r5.<init>()
            r5.f62968a = r0
            O.x1 r0 = new O.x1
            r0.<init>(r6, r10)
            r1 = r24
            r11 = r5
            r5 = r3
            r3 = r0
            r0 = r21
        L8f:
            r5.f13794a = r1
            r5.f13795b = r0
            r5.f13796c = r11
            r5.f13797d = r3
            r5.f13798e = r10
            r5.f13799f = r2
            r5.f13801h = r8
            i1.p r12 = p173i1.EnumC5059p.Main
            java.lang.Object r12 = r0.H1(r12, r5)
            if (r12 != r4) goto La7
            goto L164
        La7:
            r18 = r2
            r13 = r3
            r2 = r12
        Lab:
            i1.o r2 = (p173i1.C5058o) r2
            java.lang.Object r3 = r2.f59518a
            r12 = r3
            java.util.Collection r12 = (java.util.Collection) r12
            int r12 = r12.size()
            r15 = 0
        Lb7:
            if (r15 >= r12) goto Ld7
            java.lang.Object r16 = r3.get(r15)
            r8 = r16
            i1.x r8 = (p173i1.x) r8
            r17 = r15
            long r14 = r8.f59531a
            r19 = r10
            long r9 = r11.f62968a
            boolean r9 = p173i1.w.a(r14, r9)
            if (r9 == 0) goto Ld0
            goto Ldb
        Ld0:
            int r15 = r17 + 1
            r10 = r19
            r8 = 1
            r9 = 2
            goto Lb7
        Ld7:
            r19 = r10
            r16 = r19
        Ldb:
            r3 = r16
            i1.x r3 = (p173i1.x) r3
            if (r3 != 0) goto Le3
            goto L171
        Le3:
            boolean r9 = r3.b()
            if (r9 == 0) goto Leb
            goto L171
        Leb:
            boolean r9 = Oc.c.g(r3)
            if (r9 == 0) goto L11a
            java.lang.Object r2 = r2.f59518a
            r3 = r2
            java.util.Collection r3 = (java.util.Collection) r3
            int r3 = r3.size()
            r14 = 0
        Lfb:
            if (r14 >= r3) goto L10c
            java.lang.Object r9 = r2.get(r14)
            r10 = r9
            i1.x r10 = (p173i1.x) r10
            boolean r10 = r10.f59534d
            if (r10 == 0) goto L109
            goto L10e
        L109:
            int r14 = r14 + 1
            goto Lfb
        L10c:
            r9 = r19
        L10e:
            i1.x r9 = (p173i1.x) r9
            if (r9 != 0) goto L113
            goto L171
        L113:
            long r2 = r9.f59531a
            r11.f62968a = r2
            r2 = r18
            goto L146
        L11a:
            long r14 = r3.f59533c
            long r9 = r3.f59537g
            r16 = r9
            long r9 = r13.a(r14, r16, r18)
            r2 = r18
            r14 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r14 = r14 & r9
            r16 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r12 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r12 == 0) goto L14d
            U0.c r12 = new U0.c
            r12.<init>(r9)
            r1.invoke(r3, r12)
            boolean r9 = r3.b()
            if (r9 == 0) goto L144
            return r3
        L144:
            r13.f14314b = r6
        L146:
            r3 = r13
            r10 = r19
            r8 = 1
            r9 = 2
            goto L8f
        L14d:
            i1.p r9 = p173i1.EnumC5059p.Final
            r5.f13794a = r1
            r5.f13795b = r0
            r5.f13796c = r11
            r5.f13797d = r13
            r5.f13798e = r3
            r5.f13799f = r2
            r8 = 2
            r5.f13801h = r8
            java.lang.Object r9 = r0.H1(r9, r5)
            if (r9 != r4) goto L165
        L164:
            return r4
        L165:
            r20 = r13
            r13 = r1
            r1 = r3
            r3 = r20
        L16b:
            boolean r1 = r1.b()
            if (r1 == 0) goto L172
        L171:
            return r19
        L172:
            r9 = r8
            r1 = r13
            r10 = r19
            r8 = 1
            goto L8f
    }

    public static final java.lang.Object e(p173i1.E r9, p308oi.l<? super U0.c, kotlin.Unit> r10, p308oi.a<kotlin.Unit> r11, p308oi.a<kotlin.Unit> r12, p308oi.p<? super p173i1.x, ? super U0.c, kotlin.Unit> r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
            O.G r4 = new O.G
            r4.<init>(r10)
            K.P r7 = new K.P
            r10 = 1
            r7.<init>(r11, r10)
            O.H r1 = new O.H
            r10 = 0
            r1.<init>(r10)
            kotlin.jvm.internal.E r2 = new kotlin.jvm.internal.E
            r2.<init>()
            O.N r0 = new O.N
            r8 = 0
            r3 = 0
            r6 = r12
            r5 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            java.lang.Object r9 = O.C1755i0.b(r9, r0, r14)
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            if (r9 != r10) goto L28
            goto L2a
        L28:
            kotlin.Unit r9 = kotlin.Unit.f62964a
        L2a:
            if (r9 != r10) goto L2d
            return r9
        L2d:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }

    public static final java.lang.Object f(p173i1.InterfaceC5046c r4, long r5, p308oi.l r7, p150gi.a r8) {
            boolean r0 = r8 instanceof O.P
            if (r0 == 0) goto L13
            r0 = r8
            O.P r0 = (O.P) r0
            int r1 = r0.f13830d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13830d = r1
            goto L18
        L13:
            O.P r0 = new O.P
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f13829c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f13830d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            oi.l r4 = r0.f13828b
            i1.c r5 = r0.f13827a
            p020ai.r.b(r8)
            r7 = r4
            r4 = r5
            goto L45
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            p020ai.r.b(r8)
        L38:
            r0.f13827a = r4
            r0.f13828b = r7
            r0.f13830d = r3
            java.lang.Object r8 = a(r4, r5, r0)
            if (r8 != r1) goto L45
            return r1
        L45:
            i1.x r8 = (p173i1.x) r8
            if (r8 != 0) goto L4c
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4c:
            boolean r5 = Oc.c.g(r8)
            if (r5 == 0) goto L55
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L55:
            r7.invoke(r8)
            long r5 = r8.f59531a
            goto L38
    }

    public static final java.lang.Object g(p173i1.InterfaceC5046c r17, long r18, p308oi.l r20, p150gi.a r21) {
            r0 = r21
            boolean r1 = r0 instanceof O.Q
            if (r1 == 0) goto L15
            r1 = r0
            O.Q r1 = (O.Q) r1
            int r2 = r1.f13840g
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f13840g = r2
            goto L1a
        L15:
            O.Q r1 = new O.Q
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.f13839f
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f13840g
            r4 = 1
            if (r3 == 0) goto L40
            if (r3 != r4) goto L38
            kotlin.jvm.internal.E r3 = r1.f13838e
            i1.c r7 = r1.f13837d
            O.D0 r8 = r1.f13836c
            i1.c r9 = r1.f13835b
            oi.l r10 = r1.f13834a
            p020ai.r.b(r0)
            r16 = r10
            r10 = r1
            r1 = r16
            goto L7f
        L38:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L40:
            p020ai.r.b(r0)
            O.D0 r0 = O.D0.Horizontal
            i1.o r3 = r17.R0()
            r7 = r18
            boolean r3 = h(r3, r7)
            if (r3 == 0) goto L54
        L51:
            r6 = 0
            goto L11e
        L54:
            r3 = r0
            r9 = r1
            r1 = r20
        L58:
            r0 = r17
            kotlin.jvm.internal.E r10 = new kotlin.jvm.internal.E
            r10.<init>()
            r10.f62968a = r7
            r7 = r0
            r8 = r3
            r3 = r10
        L64:
            r9.f13834a = r1
            r9.f13835b = r0
            r9.f13836c = r8
            r9.f13837d = r7
            r9.f13838e = r3
            r9.f13840g = r4
            i1.p r10 = p173i1.EnumC5059p.Main
            java.lang.Object r10 = r7.H1(r10, r9)
            if (r10 != r2) goto L79
            return r2
        L79:
            r16 = r9
            r9 = r0
            r0 = r10
            r10 = r16
        L7f:
            i1.o r0 = (p173i1.C5058o) r0
            java.lang.Object r11 = r0.f59518a
            r12 = r11
            java.util.Collection r12 = (java.util.Collection) r12
            int r12 = r12.size()
            r13 = 0
        L8b:
            if (r13 >= r12) goto Laa
            java.lang.Object r14 = r11.get(r13)
            r15 = r14
            i1.x r15 = (p173i1.x) r15
            long r5 = r15.f59531a
            r17 = r9
            r18 = r10
            long r9 = r3.f62968a
            boolean r5 = p173i1.w.a(r5, r9)
            if (r5 == 0) goto La3
            goto Laf
        La3:
            int r13 = r13 + 1
            r9 = r17
            r10 = r18
            goto L8b
        Laa:
            r17 = r9
            r18 = r10
            r14 = 0
        Laf:
            i1.x r14 = (p173i1.x) r14
            if (r14 != 0) goto Lb5
            r14 = 0
            goto L10b
        Lb5:
            boolean r5 = Oc.c.g(r14)
            if (r5 == 0) goto Le1
            java.lang.Object r0 = r0.f59518a
            r5 = r0
            java.util.Collection r5 = (java.util.Collection) r5
            int r5 = r5.size()
            r6 = 0
        Lc5:
            if (r6 >= r5) goto Ld6
            java.lang.Object r9 = r0.get(r6)
            r10 = r9
            i1.x r10 = (p173i1.x) r10
            boolean r10 = r10.f59534d
            if (r10 == 0) goto Ld3
            goto Ld7
        Ld3:
            int r6 = r6 + 1
            goto Lc5
        Ld6:
            r9 = 0
        Ld7:
            i1.x r9 = (p173i1.x) r9
            if (r9 != 0) goto Ldc
            goto L10b
        Ldc:
            long r5 = r9.f59531a
            r3.f62968a = r5
            goto L105
        Le1:
            long r5 = Oc.c.m(r14, r4)
            if (r8 != 0) goto Lec
            float r0 = U0.c.c(r5)
            goto L100
        Lec:
            O.D0 r0 = O.D0.Vertical
            if (r8 != r0) goto Lfc
            r9 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r9
        Lf6:
            int r0 = (int) r5
            float r0 = java.lang.Float.intBitsToFloat(r0)
            goto L100
        Lfc:
            r0 = 32
            long r5 = r5 >> r0
            goto Lf6
        L100:
            r5 = 0
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 != 0) goto L10b
        L105:
            r0 = r17
            r9 = r18
            goto L64
        L10b:
            if (r14 != 0) goto L10f
            goto L51
        L10f:
            boolean r0 = r14.b()
            if (r0 == 0) goto L117
            goto L51
        L117:
            boolean r0 = Oc.c.g(r14)
            if (r0 == 0) goto L127
            r6 = r14
        L11e:
            if (r6 == 0) goto L121
            goto L122
        L121:
            r4 = 0
        L122:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            return r0
        L127:
            r1.invoke(r14)
            long r5 = r14.f59531a
            r9 = r18
            r3 = r8
            r7 = r5
            goto L58
    }

    public static final boolean h(p173i1.C5058o r6, long r7) {
            java.lang.Object r6 = r6.f59518a
            r0 = r6
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r1 = 0
            r2 = r1
        Lb:
            if (r2 >= r0) goto L20
            java.lang.Object r3 = r6.get(r2)
            r4 = r3
            i1.x r4 = (p173i1.x) r4
            long r4 = r4.f59531a
            boolean r4 = p173i1.w.a(r4, r7)
            if (r4 == 0) goto L1d
            goto L21
        L1d:
            int r2 = r2 + 1
            goto Lb
        L20:
            r3 = 0
        L21:
            i1.x r3 = (p173i1.x) r3
            r6 = 1
            if (r3 == 0) goto L2b
            boolean r7 = r3.f59534d
            if (r7 != r6) goto L2b
            r1 = r6
        L2b:
            r6 = r6 ^ r1
            return r6
    }

    public static final float i(p312p1.p1 r1, int r2) {
            r0 = 2
            if (r2 != r0) goto Lb
            float r1 = r1.g()
            float r2 = O.S.f13850a
            float r1 = r1 * r2
            return r1
        Lb:
            float r1 = r1.g()
            return r1
    }
}
