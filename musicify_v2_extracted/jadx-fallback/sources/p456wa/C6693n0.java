package p456wa;

/* JADX INFO: renamed from: wa.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6693n0 {

    /* JADX INFO: renamed from: wa.n0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayLegacyBackgroundShaderKt$LegacyBottomBackgroundShader$2$1", f = "ReplayLegacyBackgroundShader.kt", l = {207}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f82119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ U.L f82120b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f82121c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC6995q0 f82122d;

        /* JADX INFO: renamed from: wa.n0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0869a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p506z0.InterfaceC6995q0 f82123a;

            public C0869a(p506z0.InterfaceC6995q0 r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f82123a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    java.lang.Number r1 = (java.lang.Number) r1
                    float r1 = r1.floatValue()
                    z0.q0 r0 = r0.f82123a
                    r0.o(r1)
                    float r0 = r0.a()
                    java.io.PrintStream r1 = java.lang.System.out
                    r1.println(r0)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public a(U.L r1, int r2, p506z0.InterfaceC6995q0 r3, kotlin.coroutines.Continuation<? super p456wa.C6693n0.a> r4) {
                r0 = this;
                r0.f82120b = r1
                r0.f82121c = r2
                r0.f82122d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                wa.n0$a r3 = new wa.n0$a
                int r0 = r2.f82121c
                z0.q0 r1 = r2.f82122d
                U.L r2 = r2.f82120b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                wa.n0$a r0 = (p456wa.C6693n0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f82119a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L35
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                wa.m0 r5 = new wa.m0
                U.L r1 = r4.f82120b
                int r3 = r4.f82121c
                r5.<init>(r1, r3)
                Qj.m0 r5 = C4.f.l(r5)
                wa.n0$a$a r1 = new wa.n0$a$a
                z0.q0 r3 = r4.f82122d
                r1.<init>(r3)
                r4.f82119a = r2
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L35
                return r0
            L35:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public static final void a(int r36, int r37, U.L r38, p506z0.InterfaceC6988n r39) {
            r0 = r36
            r1 = r37
            r2 = r38
            r3 = -1227598184(0xffffffffb6d45698, float:-6.328173E-6)
            r4 = r39
            z0.q r8 = r4.i(r3)
            boolean r3 = r8.e(r0)
            r4 = 2
            if (r3 == 0) goto L18
            r3 = 4
            goto L19
        L18:
            r3 = r4
        L19:
            r3 = r3 | r1
            boolean r5 = r8.O(r2)
            r6 = 32
            if (r5 == 0) goto L24
            r5 = r6
            goto L26
        L24:
            r5 = 16
        L26:
            r3 = r3 | r5
            r5 = r3 & 19
            r7 = 18
            if (r5 != r7) goto L39
            boolean r5 = r8.j()
            if (r5 != 0) goto L34
            goto L39
        L34:
            r8.I()
            goto L1e3
        L39:
            z0.T r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r7 = r8.y(r5)
            android.content.res.Configuration r7 = (android.content.res.Configuration) r7
            int r7 = r7.screenWidthDp
            float r7 = (float) r7
            int r7 = com.apple.android.music.utils.ExtensionsKt.f(r7, r8)
            java.lang.Object r5 = r8.y(r5)
            android.content.res.Configuration r5 = (android.content.res.Configuration) r5
            int r5 = r5.screenHeightDp
            float r5 = (float) r5
            int r5 = com.apple.android.music.utils.ExtensionsKt.f(r5, r8)
            float r9 = (float) r7
            r10 = 1073741824(0x40000000, float:2.0)
            float r11 = r9 / r10
            r12 = 1098907648(0x41800000, float:16.0)
            float r11 = r11 / r12
            float r13 = (float) r5
            r14 = 1077936128(0x40400000, float:3.0)
            float r14 = r13 / r14
            float r14 = r14 / r12
            int r11 = java.lang.Float.floatToRawIntBits(r11)
            r39 = r10
            long r10 = (long) r11
            int r15 = java.lang.Float.floatToRawIntBits(r14)
            r16 = r12
            r17 = r13
            long r12 = (long) r15
            long r10 = r10 << r6
            r18 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r12 = r12 & r18
            long r23 = r10 | r12
            r10 = 1069547520(0x3fc00000, float:1.5)
            float r11 = r9 / r10
            float r11 = r11 / r16
            float r12 = p456wa.C6684j.f82091e
            int r12 = com.apple.android.music.utils.ExtensionsKt.f(r12, r8)
            float r12 = (float) r12
            float r12 = r12 / r16
            int r11 = java.lang.Float.floatToRawIntBits(r11)
            r13 = r10
            long r10 = (long) r11
            int r12 = java.lang.Float.floatToRawIntBits(r12)
            r20 = r13
            r15 = r14
            long r13 = (long) r12
            long r10 = r10 << r6
            long r12 = r13 & r18
            long r28 = r10 | r12
            int r10 = java.lang.Float.floatToRawIntBits(r15)
            long r10 = (long) r10
            int r12 = java.lang.Float.floatToRawIntBits(r15)
            long r12 = (long) r12
            long r10 = r10 << r6
            long r12 = r12 & r18
            long r33 = r10 | r12
            java.util.List r10 = p456wa.P0.a(r8, r0)
            r11 = r10
            java.util.Collection r11 = (java.util.Collection) r11
            if (r11 == 0) goto L1f1
            boolean r11 = r11.isEmpty()
            if (r11 == 0) goto Lbf
            goto L1f1
        Lbf:
            float r11 = r9 / r16
            int r11 = (int) r11
            float r13 = r17 / r16
            int r12 = (int) r13
            android.graphics.Bitmap$Config r13 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r11 = android.graphics.Bitmap.createBitmap(r11, r12, r13)
            android.graphics.Canvas r12 = new android.graphics.Canvas
            r12.<init>(r11)
            r13 = 0
            java.lang.Object r14 = r10.get(r13)
            V0.y r14 = (V0.C2558y) r14
            long r14 = r14.f23313a
            int r25 = F3.m.L(r14)
            long r14 = r28 >> r6
            int r14 = (int) r14
            float r14 = java.lang.Float.intBitsToFloat(r14)
            float r9 = r9 - r14
            float r26 = r9 / r16
            r9 = 1
            float r14 = (float) r9
            r21 = r14
            long r13 = r28 & r18
            int r13 = (int) r13
            float r13 = java.lang.Float.intBitsToFloat(r13)
            float r13 = r13 / r39
            float r13 = r13 * r21
            float r13 = r17 - r13
            float r27 = r13 / r16
            r30 = r12
            c(r25, r26, r27, r28, r30)
            java.lang.Object r4 = r10.get(r4)
            V0.y r4 = (V0.C2558y) r4
            long r12 = r4.f23313a
            int r4 = F3.m.L(r12)
            long r12 = r33 >> r6
            int r12 = (int) r12
            float r12 = java.lang.Float.intBitsToFloat(r12)
            float r12 = r12 / r20
            r13 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r12 = r12 * r13
            float r31 = r12 / r16
            long r12 = r33 & r18
            int r12 = (int) r12
            float r12 = java.lang.Float.intBitsToFloat(r12)
            float r13 = r17 - r12
            float r32 = r13 / r16
            r35 = r30
            r30 = r4
            c(r30, r31, r32, r33, r35)
            r30 = r35
            java.lang.Object r4 = r10.get(r9)
            V0.y r4 = (V0.C2558y) r4
            long r12 = r4.f23313a
            int r20 = F3.m.L(r12)
            long r12 = r23 & r18
            int r4 = (int) r12
            float r4 = java.lang.Float.intBitsToFloat(r4)
            float r4 = r4 / r39
            float r13 = r17 - r4
            float r22 = r13 / r16
            r21 = 0
            r25 = r30
            c(r20, r21, r22, r23, r25)
            com.google.android.renderscript.Toolkit r4 = com.google.android.renderscript.Toolkit.f55374a
            r10 = 25
            android.graphics.Bitmap r4 = com.google.android.renderscript.Toolkit.a(r4, r11, r10)
            android.graphics.Bitmap r4 = com.google.android.renderscript.Toolkit.b(r4, r7, r5)
            r7 = -1882350257(0xffffffff8fcd9d4f, float:-2.0275154E-29)
            r8.P(r7)
            java.lang.Object r7 = r8.A()
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r10) goto L171
            z0.z0 r7 = new z0.z0
            r11 = r17
            r7.<init>(r11)
            r8.t(r7)
        L171:
            z0.q0 r7 = (p506z0.InterfaceC6995q0) r7
            r15 = 0
            r8.Y(r15)
            r11 = -1882345756(0xffffffff8fcdaee4, float:-2.0281926E-29)
            r8.P(r11)
            r3 = r3 & 112(0x70, float:1.57E-43)
            if (r3 != r6) goto L182
            goto L183
        L182:
            r9 = 0
        L183:
            boolean r3 = r8.e(r5)
            r3 = r3 | r9
            java.lang.Object r6 = r8.A()
            if (r3 != 0) goto L190
            if (r6 != r10) goto L199
        L190:
            wa.n0$a r6 = new wa.n0$a
            r3 = 0
            r6.<init>(r2, r5, r7, r3)
            r8.t(r6)
        L199:
            oi.p r6 = (p308oi.p) r6
            r15 = 0
            r8.Y(r15)
            p506z0.V.g(r2, r6, r8)
            z0.E1 r3 = Rb.n.f17007b
            java.lang.Object r3 = r8.y(r3)
            mh.w r3 = (p268mh.C5525w) r3
            O0.i$a r5 = O0.i.a.f14365a
            if (r3 == 0) goto L1b4
            r6 = 6
            r9 = 0
            O0.i r5 = Gj.f.k(r5, r3, r9, r6)
        L1b4:
            r3 = -1882305283(0xffffffff8fce4cfd, float:-2.0342823E-29)
            r8.P(r3)
            java.lang.Object r3 = r8.A()
            if (r3 != r10) goto L1c9
            Vb.A0 r3 = new Vb.A0
            r6 = 7
            r3.<init>(r7, r6)
            r8.t(r3)
        L1c9:
            oi.l r3 = (p308oi.l) r3
            r15 = 0
            r8.Y(r15)
            O0.i r6 = V0.L.a(r5, r3)
            V0.g r3 = new V0.g
            r3.<init>(r4)
            m1.k$a$b r7 = p252m1.InterfaceC5453k.a.f64985g
            r10 = 232(0xe8, float:3.25E-43)
            r5 = 0
            r9 = 24624(0x6030, float:3.4506E-41)
            r4 = r3
            K.A0.c(r4, r5, r6, r7, r8, r9, r10)
        L1e3:
            z0.S0 r3 = r8.a0()
            if (r3 == 0) goto L1fe
            wa.k0 r4 = new wa.k0
            r4.<init>(r0, r2, r1)
            r3.f85921d = r4
            return
        L1f1:
            z0.S0 r3 = r8.a0()
            if (r3 == 0) goto L1fe
            wa.j0 r4 = new wa.j0
            r4.<init>(r0, r2, r1)
            r3.f85921d = r4
        L1fe:
            return
    }

    public static final void b(int r35, p308oi.a<java.lang.Float> r36, p308oi.a<java.lang.Float> r37, p506z0.InterfaceC6988n r38, int r39) {
            r0 = r35
            r1 = r36
            r2 = r37
            r3 = r39
            java.lang.String r4 = "alpha"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r4 = "translateY"
            kotlin.jvm.internal.l.g(r2, r4)
            r4 = 1235828121(0x49a93d99, float:1386419.1)
            r5 = r38
            z0.q r9 = r5.i(r4)
            boolean r4 = r9.e(r0)
            r5 = 2
            if (r4 == 0) goto L24
            r4 = 4
            goto L25
        L24:
            r4 = r5
        L25:
            r4 = r4 | r3
            r4 = r4 & 147(0x93, float:2.06E-43)
            r6 = 146(0x92, float:2.05E-43)
            if (r4 != r6) goto L38
            boolean r4 = r9.j()
            if (r4 != 0) goto L33
            goto L38
        L33:
            r9.I()
            goto L1a4
        L38:
            z0.T r4 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r6 = r9.y(r4)
            android.content.res.Configuration r6 = (android.content.res.Configuration) r6
            int r6 = r6.screenWidthDp
            float r6 = (float) r6
            int r6 = com.apple.android.music.utils.ExtensionsKt.f(r6, r9)
            java.lang.Object r4 = r9.y(r4)
            android.content.res.Configuration r4 = (android.content.res.Configuration) r4
            int r4 = r4.screenHeightDp
            float r4 = (float) r4
            int r4 = com.apple.android.music.utils.ExtensionsKt.f(r4, r9)
            float r7 = (float) r6
            r8 = 1073741824(0x40000000, float:2.0)
            float r10 = r7 / r8
            r11 = 1098907648(0x41800000, float:16.0)
            float r10 = r10 / r11
            float r12 = p456wa.C6684j.f82087a
            int r12 = com.apple.android.music.utils.ExtensionsKt.f(r12, r9)
            float r12 = (float) r12
            float r12 = r12 / r11
            int r10 = java.lang.Float.floatToRawIntBits(r10)
            long r13 = (long) r10
            int r10 = java.lang.Float.floatToRawIntBits(r12)
            r38 = r11
            long r11 = (long) r10
            r10 = 32
            long r13 = r13 << r10
            r15 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r11 = r11 & r15
            long r20 = r13 | r11
            float r11 = p456wa.C6684j.f82089c
            int r12 = com.apple.android.music.utils.ExtensionsKt.f(r11, r9)
            float r12 = (float) r12
            float r12 = r12 / r38
            float r13 = (float) r4
            r14 = 1075838976(0x40200000, float:2.5)
            float r17 = r13 / r14
            float r17 = r17 / r38
            int r12 = java.lang.Float.floatToRawIntBits(r12)
            r18 = r10
            r19 = r11
            long r10 = (long) r12
            int r12 = java.lang.Float.floatToRawIntBits(r17)
            r22 = r15
            r16 = r14
            long r14 = (long) r12
            long r10 = r10 << r18
            long r14 = r14 & r22
            long r27 = r10 | r14
            r10 = 1069547520(0x3fc00000, float:1.5)
            float r11 = r7 / r10
            float r11 = r11 / r38
            float r12 = p456wa.C6684j.f82090d
            int r12 = com.apple.android.music.utils.ExtensionsKt.f(r12, r9)
            float r12 = (float) r12
            float r12 = r12 / r38
            int r11 = java.lang.Float.floatToRawIntBits(r11)
            long r14 = (long) r11
            int r11 = java.lang.Float.floatToRawIntBits(r12)
            long r11 = (long) r11
            long r14 = r14 << r18
            long r11 = r11 & r22
            long r32 = r14 | r11
            java.util.List r11 = p456wa.P0.a(r9, r0)
            r12 = r11
            java.util.Collection r12 = (java.util.Collection) r12
            if (r12 == 0) goto L1b2
            boolean r12 = r12.isEmpty()
            if (r12 == 0) goto Ld3
            goto L1b2
        Ld3:
            float r12 = r7 / r38
            int r12 = (int) r12
            float r13 = r13 / r38
            int r13 = (int) r13
            android.graphics.Bitmap$Config r14 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r12 = android.graphics.Bitmap.createBitmap(r12, r13, r14)
            android.graphics.Canvas r13 = new android.graphics.Canvas
            r13.<init>(r12)
            r14 = 0
            java.lang.Object r15 = r11.get(r14)
            V0.y r15 = (V0.C2558y) r15
            long r14 = r15.f23313a
            int r24 = F3.m.L(r14)
            float r14 = r19 / r16
            int r14 = com.apple.android.music.utils.ExtensionsKt.f(r14, r9)
            int r14 = r6 - r14
            float r14 = (float) r14
            float r25 = r14 / r38
            r26 = 0
            r29 = r13
            c(r24, r25, r26, r27, r29)
            java.lang.Object r5 = r11.get(r5)
            V0.y r5 = (V0.C2558y) r5
            long r13 = r5.f23313a
            int r5 = F3.m.L(r13)
            long r13 = r32 >> r18
            int r13 = (int) r13
            float r13 = java.lang.Float.intBitsToFloat(r13)
            float r13 = r7 - r13
            float r30 = r13 / r38
            r13 = -1
            float r13 = (float) r13
            long r14 = r32 & r22
            int r14 = (int) r14
            float r14 = java.lang.Float.intBitsToFloat(r14)
            float r14 = r14 / r8
            float r14 = r14 * r13
            float r31 = r14 / r38
            r34 = r29
            r29 = r5
            c(r29, r30, r31, r32, r34)
            r29 = r34
            r5 = 1
            java.lang.Object r5 = r11.get(r5)
            V0.y r5 = (V0.C2558y) r5
            long r13 = r5.f23313a
            int r17 = F3.m.L(r13)
            long r13 = r20 >> r18
            int r5 = (int) r13
            float r5 = java.lang.Float.intBitsToFloat(r5)
            float r5 = r5 / r10
            float r7 = r7 - r5
            float r18 = r7 / r38
            float r5 = p456wa.C6684j.f82088b
            int r5 = com.apple.android.music.utils.ExtensionsKt.f(r5, r9)
            float r5 = (float) r5
            float r19 = r5 / r38
            r22 = r29
            c(r17, r18, r19, r20, r22)
            com.google.android.renderscript.Toolkit r5 = com.google.android.renderscript.Toolkit.f55374a
            r7 = 25
            android.graphics.Bitmap r5 = com.google.android.renderscript.Toolkit.a(r5, r12, r7)
            android.graphics.Bitmap r4 = com.google.android.renderscript.Toolkit.b(r5, r6, r4)
            z0.E1 r5 = Rb.n.f17007b
            java.lang.Object r5 = r9.y(r5)
            mh.w r5 = (p268mh.C5525w) r5
            O0.i$a r6 = O0.i.a.f14365a
            if (r5 == 0) goto L174
            r7 = 6
            r8 = 0
            O0.i r6 = Gj.f.k(r6, r5, r8, r7)
        L174:
            r5 = 1524507074(0x5ade21c2, float:3.126228E16)
            r9.P(r5)
            java.lang.Object r5 = r9.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r7) goto L18b
            Sa.P r5 = new Sa.P
            r7 = 5
            r5.<init>(r1, r7, r2)
            r9.t(r5)
        L18b:
            oi.l r5 = (p308oi.l) r5
            r7 = 0
            r9.Y(r7)
            O0.i r7 = V0.L.a(r6, r5)
            V0.g r5 = new V0.g
            r5.<init>(r4)
            m1.k$a$b r8 = p252m1.InterfaceC5453k.a.f64985g
            r11 = 232(0xe8, float:3.25E-43)
            r6 = 0
            r10 = 24624(0x6030, float:3.4506E-41)
            K.A0.c(r5, r6, r7, r8, r9, r10, r11)
        L1a4:
            z0.S0 r4 = r9.a0()
            if (r4 == 0) goto L1bf
            com.apple.mediaservices.amsuikit.modalbottomsheet.d r5 = new com.apple.mediaservices.amsuikit.modalbottomsheet.d
            r5.<init>(r0, r1, r2, r3)
            r4.f85921d = r5
            return
        L1b2:
            z0.S0 r4 = r9.a0()
            if (r4 == 0) goto L1bf
            wa.l0 r5 = new wa.l0
            r5.<init>(r0, r1, r2, r3)
            r4.f85921d = r5
        L1bf:
            return
    }

    public static final void c(int r4, float r5, float r6, long r7, android.graphics.Canvas r9) {
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            android.graphics.Paint$Style r1 = android.graphics.Paint.Style.FILL
            r0.setStyle(r1)
            r0.setColor(r4)
            android.graphics.RectF r4 = new android.graphics.RectF
            r1 = 32
            long r1 = r7 >> r1
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r1 = r1 + r5
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r2
            int r7 = (int) r7
            float r7 = java.lang.Float.intBitsToFloat(r7)
            float r7 = r7 + r6
            r4.<init>(r5, r6, r1, r7)
            r9.drawOval(r4, r0)
            return
    }
}
