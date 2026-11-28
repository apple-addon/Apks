package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9440b;

    public /* synthetic */ F(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f9439a = r2
            r0.f9440b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r47) {
            r46 = this;
            r0 = r46
            r1 = 1
            java.lang.String r2 = "it"
            r3 = 0
            java.lang.Object r4 = r0.f9440b
            int r0 = r0.f9439a
            switch(r0) {
                case 0: goto Le4;
                case 1: goto Ld5;
                case 2: goto Lae;
                case 3: goto L95;
                case 4: goto L8e;
                case 5: goto L82;
                case 6: goto L74;
                case 7: goto L55;
                case 8: goto L28;
                default: goto Ld;
            }
        Ld:
            r0 = r47
            X0.c r0 = (X0.c) r0
            java.lang.String r1 = "$this$drawWithContent"
            kotlin.jvm.internal.l.g(r0, r1)
            M0.s r1 = new M0.s
            r2 = 12
            r1.<init>(r0, r2)
            Y0.e r4 = (Y0.e) r4
            X0.e.t0(r0, r4, r1)
            Y0.g.a(r0, r4)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L28:
            r0 = r47
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            int r1 = com.apple.android.music.profiles2.ArtistFragment.f47871f
            java.lang.String r1 = "entity"
            kotlin.jvm.internal.l.g(r0, r1)
            com.apple.android.music.profiles2.ArtistFragment r4 = (com.apple.android.music.profiles2.ArtistFragment) r4
            boolean r1 = r4.isFragmentFinishing()
            if (r1 == 0) goto L3e
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L54
        L3e:
            com.apple.android.music.common.t0 r1 = r4.x1()
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            com.apple.android.music.model.CollectionItemView r0 = r0.toCollectionItemView(r2)
            android.view.View r2 = r4.v1()
            r1.t(r2, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L54:
            return r0
        L55:
            r0 = r47
            com.apple.android.music.library.model.LibrarySections r0 = (com.apple.android.music.library.model.LibrarySections) r0
            kotlin.jvm.internal.l.g(r0, r2)
            ja.Y r0 = p202ja.Y.f60604a
            r0.getClass()
            ja.E0 r0 = p202ja.Y.j()
            com.apple.android.music.library.model.LibrarySections r4 = (com.apple.android.music.library.model.LibrarySections) r4
            O2.e$a r1 = p202ja.Y.c(r4)
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r0.d(r1, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            return r0
        L74:
            r0 = r47
            gk.l r0 = (gk.l) r0
            kotlin.jvm.internal.l.g(r0, r2)
            kotlin.jvm.internal.F r4 = (kotlin.jvm.internal.F) r4
            r4.f62969a = r0
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L82:
            r0 = r47
            oi.l r0 = (p308oi.l) r0
            d0.a r4 = (p068d0.a) r4
            r0.invoke(r4)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L8e:
            r0 = r47
            android.content.Intent r0 = (android.content.Intent) r0
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L95:
            r0 = r47
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r0 = r4.get(r0)
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r0 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r0
            int r0 = r0.getId()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        Lae:
            r0 = r47
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            int r2 = com.apple.android.music.common.views.VocalAttenuationControl.f42483T
            java.util.Objects.toString(r0)
            com.apple.android.music.common.views.VocalAttenuationControl r4 = (com.apple.android.music.common.views.VocalAttenuationControl) r4
            q8.eg r0 = r4.f42506e
            com.apple.android.music.common.views.MaskingView r0 = r0.f72273a0
            r0.setActivated(r1)
            q8.eg r0 = r4.f42506e
            android.widget.ImageView r0 = r0.f72272Z
            r0.setActivated(r1)
            com.apple.android.music.common.views.VocalAttenuationControl$b r0 = r4.f42503b
            if (r0 == 0) goto Ld2
            com.apple.android.music.common.views.VocalAttenuationControl$d r1 = com.apple.android.music.common.views.VocalAttenuationControl.d.OFF
            com.apple.android.music.player.fragment.V r0 = (com.apple.android.music.player.fragment.V) r0
            r0.a(r1)
        Ld2:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Ld5:
            r0 = r47
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r0.booleanValue()
            oi.l r4 = (p308oi.l) r4
            r4.invoke(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Le4:
            r0 = r47
            S0.f r0 = (S0.f) r0
            K.K r4 = (K.K) r4
            float r2 = r4.f9473T
            float r5 = r0.getDensity()
            float r5 = r5 * r2
            r2 = 0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 < 0) goto L496
            S0.b r5 = r0.f18920a
            long r5 = r5.c()
            float r5 = U0.f.c(r5)
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 <= 0) goto L496
            float r5 = r4.f9473T
            boolean r2 = O1.f.e(r5, r2)
            r5 = 1065353216(0x3f800000, float:1.0)
            if (r2 == 0) goto L110
            r2 = r5
            goto L11d
        L110:
            float r2 = r4.f9473T
            float r6 = r0.getDensity()
            float r6 = r6 * r2
            double r6 = (double) r6
            double r6 = java.lang.Math.ceil(r6)
            float r2 = (float) r6
        L11d:
            S0.b r6 = r0.f18920a
            long r6 = r6.c()
            float r6 = U0.f.c(r6)
            r7 = 2
            float r7 = (float) r7
            float r6 = r6 / r7
            double r8 = (double) r6
            double r8 = java.lang.Math.ceil(r8)
            float r6 = (float) r8
            float r11 = java.lang.Math.min(r2, r6)
            float r2 = r11 / r7
            int r6 = java.lang.Float.floatToRawIntBits(r2)
            long r8 = (long) r6
            int r6 = java.lang.Float.floatToRawIntBits(r2)
            long r12 = (long) r6
            r6 = 32
            long r8 = r8 << r6
            r14 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r12 = r12 & r14
            long r16 = r8 | r12
            S0.b r8 = r0.f18920a
            long r8 = r8.c()
            long r8 = r8 >> r6
            int r8 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r8)
            float r8 = r8 - r11
            S0.b r9 = r0.f18920a
            long r9 = r9.c()
            long r9 = r9 & r14
            int r9 = (int) r9
            float r9 = java.lang.Float.intBitsToFloat(r9)
            float r9 = r9 - r11
            int r8 = java.lang.Float.floatToRawIntBits(r8)
            long r12 = (long) r8
            int r8 = java.lang.Float.floatToRawIntBits(r9)
            long r8 = (long) r8
            long r12 = r12 << r6
            long r8 = r8 & r14
            long r18 = r12 | r8
            float r23 = r11 * r7
            S0.b r7 = r0.f18920a
            long r7 = r7.c()
            float r7 = U0.f.c(r7)
            int r7 = (r23 > r7 ? 1 : (r23 == r7 ? 0 : -1))
            if (r7 <= 0) goto L185
            r7 = r1
            goto L186
        L185:
            r7 = r3
        L186:
            V0.f0 r8 = r4.f9475V
            S0.b r9 = r0.f18920a
            long r9 = r9.c()
            S0.b r12 = r0.f18920a
            O1.n r12 = r12.getLayoutDirection()
            V0.U r8 = r8.a(r9, r12, r0)
            boolean r9 = r8 instanceof V0.U.a
            if (r9 == 0) goto L3b3
            V0.i0 r2 = r4.f9474U
            V0.U$a r8 = (V0.U.a) r8
            if (r7 == 0) goto L1ad
            K.I r1 = new K.I
            r1.<init>(r8, r3, r2)
            lh.f r0 = r0.d(r1)
            goto L4a0
        L1ad:
            if (r2 == 0) goto L1bd
            long r9 = r2.f23277a
            long r9 = V0.C2558y.b(r9, r5)
            V0.r r5 = new V0.r
            r11 = 5
            r5.<init>(r9, r11)
            r9 = r1
            goto L1bf
        L1bd:
            r9 = r3
            r5 = 0
        L1bf:
            V0.k r10 = r8.f23205a
            U0.d r10 = r10.a()
            K.B r11 = r4.f9472Q
            if (r11 != 0) goto L1d0
            K.B r11 = new K.B
            r11.<init>(r3)
            r4.f9472Q = r11
        L1d0:
            K.B r11 = r4.f9472Q
            kotlin.jvm.internal.l.d(r11)
            V0.k r12 = r11.f9429d
            if (r12 != 0) goto L1df
            V0.k r12 = V0.C2547m.a()
            r11.f9429d = r12
        L1df:
            r12.reset()
            V0.X.H(r12, r10)
            V0.k r11 = r8.f23205a
            r12.b(r12, r11, r3)
            kotlin.jvm.internal.F r11 = new kotlin.jvm.internal.F
            r11.<init>()
            float r13 = r10.f21747c
            r46 = r6
            float r6 = r10.f21745a
            float r13 = r13 - r6
            r32 = r14
            double r14 = (double) r13
            double r13 = java.lang.Math.ceil(r14)
            float r13 = (float) r13
            int r13 = (int) r13
            float r14 = r10.f21748d
            float r15 = r10.f21746b
            float r14 = r14 - r15
            r26 = r2
            double r1 = (double) r14
            double r1 = java.lang.Math.ceil(r1)
            float r1 = (float) r1
            int r1 = (int) r1
            long r13 = (long) r13
            long r13 = r13 << r46
            long r1 = (long) r1
            long r1 = r1 & r32
            long r1 = r1 | r13
            K.B r4 = r4.f9472Q
            kotlin.jvm.internal.l.d(r4)
            V0.g r13 = r4.f9426a
            V0.b r14 = r4.f9427b
            if (r13 == 0) goto L229
            int r7 = r13.a()
            V0.P r3 = new V0.P
            r3.<init>(r7)
            goto L22a
        L229:
            r3 = 0
        L22a:
            if (r3 != 0) goto L22d
            goto L232
        L22d:
            int r3 = r3.f23198a
            if (r3 != 0) goto L232
            goto L248
        L232:
            if (r13 == 0) goto L23e
            int r3 = r13.a()
            V0.P r7 = new V0.P
            r7.<init>(r3)
            goto L23f
        L23e:
            r7 = 0
        L23f:
            if (r7 != 0) goto L242
            goto L246
        L242:
            int r3 = r7.f23198a
            if (r9 == r3) goto L248
        L246:
            r3 = 0
            goto L249
        L248:
            r3 = 1
        L249:
            if (r13 == 0) goto L281
            if (r14 == 0) goto L281
            S0.b r7 = r0.f18920a
            long r16 = r7.c()
            r34 = r1
            long r1 = r16 >> r46
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            android.graphics.Bitmap r2 = r13.f23254a
            int r7 = r2.getWidth()
            float r7 = (float) r7
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 > 0) goto L283
            S0.b r1 = r0.f18920a
            long r16 = r1.c()
            r7 = r2
            long r1 = r16 & r32
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            int r2 = r7.getHeight()
            float r2 = (float) r2
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 > 0) goto L283
            if (r3 != 0) goto L295
            goto L283
        L281:
            r34 = r1
        L283:
            long r1 = r34 >> r46
            int r1 = (int) r1
            long r2 = r34 & r32
            int r2 = (int) r2
            V0.g r13 = com.apple.android.music.library3.librarypin.o.b(r1, r2, r9)
            r4.f9426a = r13
            V0.b r14 = p242la.C5335f0.b(r13)
            r4.f9427b = r14
        L295:
            X0.a r1 = r4.f9428c
            if (r1 != 0) goto L2a0
            X0.a r1 = new X0.a
            r1.<init>()
            r4.f9428c = r1
        L2a0:
            long r2 = O1.m.c(r34)
            S0.b r4 = r0.f18920a
            O1.n r4 = r4.getLayoutDirection()
            X0.a$a r7 = r1.f25366a
            O1.c r9 = r7.f25370a
            r36 = r1
            O1.n r1 = r7.f25371b
            r47 = r5
            V0.x r5 = r7.f25372c
            r17 = r10
            r18 = r11
            long r10 = r7.f25373d
            r7.f25370a = r0
            r7.f25371b = r4
            r7.f25372c = r14
            r7.f25373d = r2
            r14.save()
            long r37 = V0.C2558y.f23304b
            r43 = 0
            r45 = 58
            r39 = 0
            r44 = 0
            r41 = r2
            X0.e.u1(r36, r37, r39, r41, r43, r44, r45)
            r2 = r36
            float r3 = -r6
            float r4 = -r15
            X0.a$b r6 = r2.f25367b
            X0.b r15 = r6.f25374a
            r15.a(r3, r4)
            V0.k r8 = r8.f23205a     // Catch: java.lang.Throwable -> L39d
            X0.j r20 = new X0.j     // Catch: java.lang.Throwable -> L39d
            r21 = 0
            r22 = 0
            r25 = 30
            r24 = 0
            r20.<init>(r21, r22, r23, r24, r25)     // Catch: java.lang.Throwable -> L39d
            r27 = 0
            r29 = 0
            r30 = 0
            r31 = 52
            r24 = r2
            r25 = r8
            r28 = r20
            X0.e.A(r24, r25, r26, r27, r28, r29, r30, r31)     // Catch: java.lang.Throwable -> L39d
            r36 = r24
            long r15 = r36.c()     // Catch: java.lang.Throwable -> L39d
            r2 = r14
            long r14 = r15 >> r46
            int r8 = (int) r14     // Catch: java.lang.Throwable -> L39d
            float r8 = java.lang.Float.intBitsToFloat(r8)     // Catch: java.lang.Throwable -> L39d
            r14 = 1
            float r14 = (float) r14     // Catch: java.lang.Throwable -> L39d
            float r8 = r8 + r14
            long r15 = r36.c()     // Catch: java.lang.Throwable -> L39d
            r19 = r14
            long r14 = r15 >> r46
            int r14 = (int) r14     // Catch: java.lang.Throwable -> L39d
            float r14 = java.lang.Float.intBitsToFloat(r14)     // Catch: java.lang.Throwable -> L39d
            float r8 = r8 / r14
            long r14 = r36.c()     // Catch: java.lang.Throwable -> L39d
            long r14 = r14 & r32
            int r14 = (int) r14     // Catch: java.lang.Throwable -> L39d
            float r14 = java.lang.Float.intBitsToFloat(r14)     // Catch: java.lang.Throwable -> L39d
            float r14 = r14 + r19
            long r15 = r36.c()     // Catch: java.lang.Throwable -> L39d
            r46 = r14
            long r14 = r15 & r32
            int r14 = (int) r14     // Catch: java.lang.Throwable -> L39d
            float r14 = java.lang.Float.intBitsToFloat(r14)     // Catch: java.lang.Throwable -> L39d
            float r14 = r46 / r14
            r25 = r12
            r46 = r13
            long r12 = r36.t()     // Catch: java.lang.Throwable -> L39d
            r15 = r10
            long r10 = r6.d()     // Catch: java.lang.Throwable -> L39d
            V0.x r19 = r6.a()     // Catch: java.lang.Throwable -> L39d
            r19.save()     // Catch: java.lang.Throwable -> L39d
            r19 = r2
            X0.b r2 = r6.f25374a     // Catch: java.lang.Throwable -> L39f
            r2.b(r8, r14, r12)     // Catch: java.lang.Throwable -> L39f
            r29 = 0
            r30 = 0
            r31 = 28
            r27 = 0
            r28 = 0
            r24 = r36
            X0.e.A(r24, r25, r26, r27, r28, r29, r30, r31)     // Catch: java.lang.Throwable -> L39f
            V0.x r2 = r6.a()     // Catch: java.lang.Throwable -> L39d
            r2.g()     // Catch: java.lang.Throwable -> L39d
            r6.h(r10)     // Catch: java.lang.Throwable -> L39d
            X0.b r2 = r6.f25374a
            float r3 = -r3
            float r4 = -r4
            r2.a(r3, r4)
            r19.g()
            r7.f25370a = r9
            r7.f25371b = r1
            r7.f25372c = r5
            r1 = r15
            r7.f25373d = r1
            r46.b()
            r13 = r46
            r1 = r18
            r1.f62969a = r13
            K.J r16 = new K.J
            r21 = r47
            r19 = r34
            r16.<init>(r17, r18, r19, r21)
            r1 = r16
            lh.f r0 = r0.d(r1)
            goto L4a0
        L39d:
            r0 = move-exception
            goto L3ab
        L39f:
            r0 = move-exception
            V0.x r1 = r6.a()     // Catch: java.lang.Throwable -> L39d
            r1.g()     // Catch: java.lang.Throwable -> L39d
            r6.h(r10)     // Catch: java.lang.Throwable -> L39d
            throw r0     // Catch: java.lang.Throwable -> L39d
        L3ab:
            X0.b r1 = r6.f25374a
            float r2 = -r3
            float r3 = -r4
            r1.a(r2, r3)
            throw r0
        L3b3:
            boolean r1 = r8 instanceof V0.U.c
            if (r1 == 0) goto L44e
            V0.i0 r1 = r4.f9474U
            V0.U$c r8 = (V0.U.c) r8
            U0.e r3 = r8.f23207a
            boolean r3 = Ei.N.f(r3)
            U0.e r5 = r8.f23207a
            if (r3 == 0) goto L3e8
            long r3 = r5.f21753e
            X0.j r8 = new X0.j
            r9 = 0
            r13 = 30
            r12 = 0
            r10 = 0
            r8.<init>(r9, r10, r11, r12, r13)
            K.G r5 = new K.G
            r10 = r1
            r13 = r2
            r9 = r7
            r14 = r11
            r15 = r16
            r17 = r18
            r11 = r3
            r19 = r8
            r8 = r5
            r8.<init>(r9, r10, r11, r13, r14, r15, r17, r19)
            lh.f r0 = r0.d(r8)
            goto L4a0
        L3e8:
            r9 = r7
            K.B r2 = r4.f9472Q
            if (r2 != 0) goto L3f5
            K.B r2 = new K.B
            r3 = 0
            r2.<init>(r3)
            r4.f9472Q = r2
        L3f5:
            K.B r2 = r4.f9472Q
            kotlin.jvm.internal.l.d(r2)
            V0.k r3 = r2.f9429d
            if (r3 != 0) goto L404
            V0.k r3 = V0.C2547m.a()
            r2.f9429d = r3
        L404:
            r3.reset()
            V0.X.F(r3, r5)
            if (r9 != 0) goto L443
            V0.k r2 = V0.C2547m.a()
            float r4 = r5.b()
            float r4 = r4 - r11
            float r6 = r5.a()
            float r12 = r6 - r11
            long r6 = r5.f21753e
            long r13 = K.E.b(r6, r11)
            long r6 = r5.f21754f
            long r15 = K.E.b(r6, r11)
            long r6 = r5.f21756h
            long r19 = K.E.b(r6, r11)
            long r5 = r5.f21755g
            long r17 = K.E.b(r5, r11)
            U0.e r8 = new U0.e
            r10 = r11
            r9 = r11
            r11 = r4
            r8.<init>(r9, r10, r11, r12, r13, r15, r17, r19)
            V0.X.F(r2, r8)
            r4 = 0
            r3.b(r3, r2, r4)
            goto L444
        L443:
            r4 = 0
        L444:
            K.H r2 = new K.H
            r2.<init>(r3, r4, r1)
            lh.f r0 = r0.d(r2)
            goto L4a0
        L44e:
            r9 = r7
            r15 = r16
            r17 = r18
            boolean r1 = r8 instanceof V0.U.b
            if (r1 == 0) goto L490
            V0.i0 r1 = r4.f9474U
            if (r9 == 0) goto L460
            r2 = 0
            r21 = r2
            goto L462
        L460:
            r21 = r15
        L462:
            if (r9 == 0) goto L46d
            S0.b r2 = r0.f18920a
            long r18 = r2.c()
            r23 = r18
            goto L46f
        L46d:
            r23 = r17
        L46f:
            if (r9 == 0) goto L476
            X0.i r2 = X0.i.f25382a
            r25 = r2
            goto L482
        L476:
            X0.j r8 = new X0.j
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 30
            r8.<init>(r9, r10, r11, r12, r13)
            r25 = r8
        L482:
            K.C r19 = new K.C
            r20 = r1
            r19.<init>(r20, r21, r23, r25)
            r1 = r19
            lh.f r0 = r0.d(r1)
            goto L4a0
        L490:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L496:
            K.D r1 = new K.D
            r3 = 0
            r1.<init>(r3)
            lh.f r0 = r0.d(r1)
        L4a0:
            return r0
    }
}
