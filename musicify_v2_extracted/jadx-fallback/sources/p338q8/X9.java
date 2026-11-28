package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X9 extends p338q8.V9 implements U8.c.a, U8.b.a {

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71545C0 = null;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final U8.b f71546A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public long f71547B0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final U8.c f71548v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final U8.b f71549w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final U8.b f71550x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final U8.b f71551y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final U8.b f71552z0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.X9.f71545C0 = r0
            r1 = 2131362226(0x7f0a01b2, float:1.8344227E38)
            r2 = 10
            r0.put(r1, r2)
            r1 = 2131364683(0x7f0a0b4b, float:1.834921E38)
            r2 = 11
            r0.put(r1, r2)
            r1 = 2131363735(0x7f0a0797, float:1.8347287E38)
            r2 = 12
            r0.put(r1, r2)
            return
    }

    public X9(androidx.databinding.f r23, android.view.View r24) {
            r22 = this;
            r2 = r24
            android.util.SparseIntArray r0 = p338q8.X9.f71545C0
            r1 = 13
            r3 = 0
            r4 = r23
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r4, r2, r1, r3, r0)
            r1 = 10
            r1 = r0[r1]
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            r1 = 8
            r1 = r0[r1]
            r6 = r1
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r1 = 2
            r5 = r0[r1]
            r7 = r5
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r5 = 1
            r8 = r0[r5]
            androidx.constraintlayout.widget.ConstraintLayout r8 = (androidx.constraintlayout.widget.ConstraintLayout) r8
            r9 = 4
            r10 = r0[r9]
            android.view.View r10 = (android.view.View) r10
            r11 = 3
            r12 = r0[r11]
            android.view.View r12 = (android.view.View) r12
            r13 = 7
            r13 = r0[r13]
            com.apple.android.music.common.views.CustomTextView r13 = (com.apple.android.music.common.views.CustomTextView) r13
            r14 = 0
            r14 = r0[r14]
            android.widget.FrameLayout r14 = (android.widget.FrameLayout) r14
            r15 = 6
            r16 = r0[r15]
            com.apple.android.music.common.views.CustomTextView r16 = (com.apple.android.music.common.views.CustomTextView) r16
            r17 = 12
            r17 = r0[r17]
            com.apple.android.music.common.views.MaxFontScaleLinearLayout r17 = (com.apple.android.music.common.views.MaxFontScaleLinearLayout) r17
            r17 = 9
            r17 = r0[r17]
            android.widget.ImageView r17 = (android.widget.ImageView) r17
            r3 = 5
            r18 = r0[r3]
            com.apple.android.music.player.NowPlayingContentView r18 = (com.apple.android.music.player.NowPlayingContentView) r18
            r19 = 11
            r0 = r0[r19]
            androidx.cardview.widget.CardView r0 = (androidx.cardview.widget.CardView) r0
            r19 = r3
            r3 = 0
            r4 = 0
            r20 = r5
            r5 = 0
            r21 = r15
            r15 = 0
            r1 = r23
            r9 = r10
            r10 = r12
            r11 = r13
            r12 = r14
            r13 = r16
            r14 = r17
            r16 = r18
            r17 = r0
            r0 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r3 = -1
            r0.f71547B0 = r3
            java.lang.Class<q8.kb> r1 = p338q8.InterfaceC5979kb.class
            r0.k(r1)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f71357a0
            r3 = 0
            r1.setTag(r3)
            android.widget.ImageView r1 = r0.f71358b0
            r1.setTag(r3)
            androidx.constraintlayout.widget.ConstraintLayout r1 = r0.f71359c0
            r1.setTag(r3)
            android.view.View r1 = r0.f71360d0
            r1.setTag(r3)
            android.view.View r1 = r0.f71361e0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f71362f0
            r1.setTag(r3)
            android.widget.FrameLayout r1 = r0.f71363g0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f71364h0
            r1.setTag(r3)
            android.widget.ImageView r1 = r0.f71365i0
            r1.setTag(r3)
            com.apple.android.music.player.NowPlayingContentView r1 = r0.f71367k0
            r1.setTag(r3)
            r1 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r1, r0)
            U8.c r1 = new U8.c
            r2 = 2
            r1.<init>(r0, r2)
            r0.f71548v0 = r1
            U8.b r1 = new U8.b
            r2 = 5
            r1.<init>(r0, r2)
            r0.f71549w0 = r1
            U8.b r1 = new U8.b
            r2 = 1
            r1.<init>(r0, r2)
            r0.f71550x0 = r1
            U8.b r1 = new U8.b
            r2 = 4
            r1.<init>(r0, r2)
            r0.f71551y0 = r1
            U8.b r1 = new U8.b
            r2 = 6
            r1.<init>(r0, r2)
            r0.f71552z0 = r1
            U8.b r1 = new U8.b
            r2 = 3
            r1.<init>(r0, r2)
            r0.f71546A0 = r1
            r0.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L5f
            if (r4 == r0) goto L1b
            r1 = 2
            if (r4 == r1) goto La
            goto L92
        La:
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            if (r5 != 0) goto L92
            monitor-enter(r3)
            long r4 = r3.f71547B0     // Catch: java.lang.Throwable -> L18
            r1 = 4
            long r4 = r4 | r1
            r3.f71547B0 = r4     // Catch: java.lang.Throwable -> L18
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L18
            return r0
        L18:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L18
            throw r4
        L1b:
            com.apple.android.music.model.PlaybackItem r6 = (com.apple.android.music.model.PlaybackItem) r6
            if (r5 != 0) goto L2c
            monitor-enter(r3)
            long r4 = r3.f71547B0     // Catch: java.lang.Throwable -> L29
            r1 = 2
            long r4 = r4 | r1
            r3.f71547B0 = r4     // Catch: java.lang.Throwable -> L29
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L29
            return r0
        L29:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L29
            throw r4
        L2c:
            r4 = 190(0xbe, float:2.66E-43)
            if (r5 != r4) goto L3d
            monitor-enter(r3)
            long r4 = r3.f71547B0     // Catch: java.lang.Throwable -> L3a
            r1 = 2048(0x800, double:1.012E-320)
            long r4 = r4 | r1
            r3.f71547B0 = r4     // Catch: java.lang.Throwable -> L3a
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3a
            return r0
        L3a:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3a
            throw r4
        L3d:
            r4 = 441(0x1b9, float:6.18E-43)
            if (r5 != r4) goto L4e
            monitor-enter(r3)
            long r4 = r3.f71547B0     // Catch: java.lang.Throwable -> L4b
            r1 = 4096(0x1000, double:2.0237E-320)
            long r4 = r4 | r1
            r3.f71547B0 = r4     // Catch: java.lang.Throwable -> L4b
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4b
            return r0
        L4b:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4b
            throw r4
        L4e:
            r4 = 137(0x89, float:1.92E-43)
            if (r5 != r4) goto L92
            monitor-enter(r3)
            long r4 = r3.f71547B0     // Catch: java.lang.Throwable -> L5c
            r1 = 8192(0x2000, double:4.0474E-320)
            long r4 = r4 | r1
            r3.f71547B0 = r4     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L5c
            return r0
        L5c:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L5c
            throw r4
        L5f:
            com.apple.android.music.player.Y0 r6 = (com.apple.android.music.player.Y0) r6
            if (r5 != 0) goto L70
            monitor-enter(r3)
            long r4 = r3.f71547B0     // Catch: java.lang.Throwable -> L6d
            r1 = 1
            long r4 = r4 | r1
            r3.f71547B0 = r4     // Catch: java.lang.Throwable -> L6d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L6d
            return r0
        L6d:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L6d
            throw r4
        L70:
            r4 = 275(0x113, float:3.85E-43)
            if (r5 != r4) goto L81
            monitor-enter(r3)
            long r4 = r3.f71547B0     // Catch: java.lang.Throwable -> L7e
            r1 = 512(0x200, double:2.53E-321)
            long r4 = r4 | r1
            r3.f71547B0 = r4     // Catch: java.lang.Throwable -> L7e
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L7e
            return r0
        L7e:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L7e
            throw r4
        L81:
            r4 = 326(0x146, float:4.57E-43)
            if (r5 != r4) goto L92
            monitor-enter(r3)
            long r4 = r3.f71547B0     // Catch: java.lang.Throwable -> L8f
            r1 = 1024(0x400, double:5.06E-321)
            long r4 = r4 | r1
            r3.f71547B0 = r4     // Catch: java.lang.Throwable -> L8f
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L8f
            return r0
        L8f:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L8f
            throw r4
        L92:
            r3 = 0
            return r3
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            r0 = 1
            if (r3 == r0) goto L39
            r0 = 3
            if (r3 == r0) goto L2f
            r0 = 4
            if (r3 == r0) goto L25
            r0 = 5
            if (r3 == r0) goto L1b
            r0 = 6
            if (r3 == r0) goto L10
            goto L40
        L10:
            com.apple.android.music.player.e1 r3 = r1.f71369m0
            com.apple.android.music.model.PlaybackItem r1 = r1.f71370n0
            if (r3 == 0) goto L40
            r0 = 0
            r3.s(r0, r2, r1)
            return
        L1b:
            com.apple.android.music.player.e1 r2 = r1.f71369m0
            com.apple.android.music.model.PlaybackItem r1 = r1.f71370n0
            if (r2 == 0) goto L40
            r2.C0(r1)
            return
        L25:
            com.apple.android.music.player.e1 r2 = r1.f71369m0
            com.apple.android.music.model.PlaybackItem r1 = r1.f71370n0
            if (r2 == 0) goto L40
            r2.D0(r1)
            return
        L2f:
            com.apple.android.music.player.e1 r2 = r1.f71369m0
            com.apple.android.music.model.PlaybackItem r1 = r1.f71370n0
            if (r2 == 0) goto L40
            r2.E0(r1)
            return
        L39:
            com.apple.android.music.player.e1 r1 = r1.f71369m0
            if (r1 == 0) goto L40
            r1.z0()
        L40:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.player.e1 r0 = r2.f71369m0
            com.apple.android.music.model.PlaybackItem r2 = r2.f71370n0
            r1 = 0
            if (r0 == 0) goto Lc
            boolean r2 = r0.s(r1, r3, r2)
            return r2
        Lc:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 330(0x14a, float:4.62E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            com.apple.android.music.player.Y0 r4 = (com.apple.android.music.player.Y0) r4
            r2.u0(r4)
            return r1
        Lb:
            r0 = 453(0x1c5, float:6.35E-43)
            if (r0 != r3) goto L15
            android.content.res.ColorStateList r4 = (android.content.res.ColorStateList) r4
            r2.w0(r4)
            return r1
        L15:
            r0 = 92
            if (r0 != r3) goto L1f
            com.apple.android.music.model.PlaybackItem r4 = (com.apple.android.music.model.PlaybackItem) r4
            r2.p0(r4)
            return r1
        L1f:
            r0 = 369(0x171, float:5.17E-43)
            if (r0 != r3) goto L29
            java.lang.Integer r4 = (java.lang.Integer) r4
            r2.v0(r4)
            return r1
        L29:
            r0 = 306(0x132, float:4.29E-43)
            if (r0 != r3) goto L33
            java.lang.String r4 = (java.lang.String) r4
            r2.s0(r4)
            return r1
        L33:
            r0 = 91
            if (r0 != r3) goto L3d
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r2.o0(r4)
            return r1
        L3d:
            r0 = 307(0x133, float:4.3E-43)
            if (r0 != r3) goto L47
            java.lang.String r4 = (java.lang.String) r4
            r2.t0(r4)
            return r1
        L47:
            r0 = 95
            if (r0 != r3) goto L51
            com.apple.android.music.player.e1 r4 = (com.apple.android.music.player.e1) r4
            r2.q0(r4)
            return r1
        L51:
            r0 = 267(0x10b, float:3.74E-43)
            if (r0 != r3) goto L5b
            java.lang.Integer r4 = (java.lang.Integer) r4
            r2.r0(r4)
            return r1
        L5b:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r60 = this;
            r1 = r60
            monitor-enter(r60)
            long r2 = r1.f71547B0     // Catch: java.lang.Throwable -> L39e
            r4 = 0
            r1.f71547B0 = r4     // Catch: java.lang.Throwable -> L39e
            monitor-exit(r60)     // Catch: java.lang.Throwable -> L39e
            com.apple.android.music.player.Y0 r0 = r1.f71372p0
            android.content.res.ColorStateList r6 = r1.f71377u0
            com.apple.android.music.model.PlaybackItem r10 = r1.f71370n0
            java.lang.Integer r7 = r1.f71376t0
            java.lang.String r8 = r1.f71373q0
            com.apple.android.music.model.CollectionItemView r9 = r1.f71371o0
            java.lang.String r11 = r1.f71374r0
            java.lang.Integer r12 = r1.f71375s0
            r13 = 17927(0x4607, double:8.857E-320)
            long r13 = r13 & r2
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r14 = 17921(0x4601, double:8.854E-320)
            r16 = 0
            if (r13 == 0) goto L34
            long r17 = r2 & r14
            int r13 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r13 == 0) goto L34
            if (r0 == 0) goto L34
            int r13 = r0.f46307d
            r17 = r4
            boolean r4 = r0.f46304a
            goto L39
        L34:
            r17 = r4
            r4 = r16
            r13 = r4
        L39:
            r19 = 16392(0x4008, double:8.0987E-320)
            long r21 = r2 & r19
            int r5 = (r21 > r17 ? 1 : (r21 == r17 ? 0 : -1))
            r21 = 1
            if (r5 == 0) goto L5c
            if (r6 != 0) goto L48
            r22 = r21
            goto L4a
        L48:
            r22 = r16
        L4a:
            if (r5 == 0) goto L5e
            if (r22 == 0) goto L56
            r23 = 17180983296(0x400110000, double:8.4885336083E-314)
        L53:
            long r2 = r2 | r23
            goto L5e
        L56:
            r23 = 8590491648(0x200088000, double:4.244266804E-314)
            goto L53
        L5c:
            r22 = r16
        L5e:
            r23 = 30759(0x7827, double:1.5197E-319)
            long r23 = r2 & r23
            int r5 = (r23 > r17 ? 1 : (r23 == r17 ? 0 : -1))
            r23 = 18434(0x4802, double:9.1076E-320)
            r25 = 28674(0x7002, double:1.4167E-319)
            r27 = 4294967296(0x100000000, double:2.121995791E-314)
            r29 = 16386(0x4002, double:8.096E-320)
            r31 = 16418(0x4022, double:8.1116E-320)
            r33 = 0
            if (r5 == 0) goto Lfc
            long r34 = r2 & r31
            int r5 = (r34 > r17 ? 1 : (r34 == r17 ? 0 : -1))
            if (r5 == 0) goto L99
            if (r10 == 0) goto L82
            java.lang.String r34 = r10.getArtistName()
            goto L84
        L82:
            r34 = r33
        L84:
            boolean r35 = android.text.TextUtils.isEmpty(r34)
            r36 = r35 ^ 1
            if (r5 == 0) goto L9d
            if (r35 != 0) goto L91
            long r2 = r2 | r27
            goto L9d
        L91:
            r37 = 2147483648(0x80000000, double:1.0609978955E-314)
            long r2 = r2 | r37
            goto L9d
        L99:
            r36 = r16
            r34 = r33
        L9d:
            long r37 = r2 & r25
            int r5 = (r37 > r17 ? 1 : (r37 == r17 ? 0 : -1))
            if (r5 == 0) goto Lae
            if (r10 == 0) goto Lae
            boolean r5 = r10.isExplicit()
            java.lang.String r35 = r10.getTitle()
            goto Lb2
        Lae:
            r5 = r16
            r35 = r33
        Lb2:
            long r37 = r2 & r23
            int r37 = (r37 > r17 ? 1 : (r37 == r17 ? 0 : -1))
            if (r37 == 0) goto Lbf
            if (r10 == 0) goto Lbf
            java.lang.String r37 = r10.getImageUrl()
            goto Lc1
        Lbf:
            r37 = r33
        Lc1:
            long r38 = r2 & r29
            int r38 = (r38 > r17 ? 1 : (r38 == r17 ? 0 : -1))
            if (r38 == 0) goto Lf5
            if (r10 == 0) goto Ld0
            java.lang.String r39 = r10.getArtworkBGColor()
        Lcd:
            r40 = r14
            goto Ld3
        Ld0:
            r39 = r33
            goto Lcd
        Ld3:
            int r14 = com.apple.android.music.utils.F.o(r39)
            r15 = -1
            if (r14 == r15) goto Ldd
            r14 = r21
            goto Ldf
        Ldd:
            r14 = r16
        Ldf:
            if (r38 == 0) goto Le8
            if (r14 == 0) goto Lf1
            r42 = 268435456(0x10000000, double:1.32624737E-315)
        Le6:
            long r2 = r2 | r42
        Le8:
            r15 = r34
            r58 = r2
            r2 = r35
            r34 = r58
            goto L10c
        Lf1:
            r42 = 134217728(0x8000000, double:6.63123685E-316)
            goto Le6
        Lf5:
            r40 = r14
            r14 = r16
            r39 = r33
            goto Le8
        Lfc:
            r40 = r14
            r34 = r2
            r5 = r16
            r14 = r5
            r36 = r14
            r2 = r33
            r15 = r2
            r37 = r15
            r39 = r37
        L10c:
            r42 = 16400(0x4010, double:8.1027E-320)
            long r44 = r34 & r42
            int r3 = (r44 > r17 ? 1 : (r44 == r17 ? 0 : -1))
            if (r3 == 0) goto L129
            if (r7 != 0) goto L119
            r38 = r21
            goto L11b
        L119:
            r38 = r16
        L11b:
            if (r3 == 0) goto L12b
            if (r38 == 0) goto L125
            r44 = 67108864(0x4000000, double:3.3156184E-316)
        L122:
            long r34 = r34 | r44
            goto L12b
        L125:
            r44 = 33554432(0x2000000, double:1.6578092E-316)
            goto L122
        L129:
            r38 = r16
        L12b:
            r44 = 16416(0x4020, double:8.1106E-320)
            long r46 = r34 & r44
            int r3 = (r46 > r17 ? 1 : (r46 == r17 ? 0 : -1))
            r46 = 8
            r47 = 2097152(0x200000, double:1.036131E-317)
            r49 = 4194304(0x400000, double:2.0722615E-317)
            if (r3 == 0) goto L150
            boolean r51 = android.text.TextUtils.isEmpty(r8)
            if (r3 == 0) goto L148
            if (r51 == 0) goto L146
            long r34 = r34 | r49
            goto L148
        L146:
            long r34 = r34 | r47
        L148:
            if (r51 == 0) goto L14d
            r3 = r46
            goto L154
        L14d:
            r3 = r16
            goto L154
        L150:
            r3 = r16
            r51 = r3
        L154:
            r52 = 16640(0x4100, double:8.2213E-320)
            long r54 = r34 & r52
            int r54 = (r54 > r17 ? 1 : (r54 == r17 ? 0 : -1))
            if (r54 == 0) goto L16f
            if (r12 != 0) goto L15f
            goto L161
        L15f:
            r21 = r16
        L161:
            if (r54 == 0) goto L171
            if (r21 == 0) goto L16b
            r54 = 1074003968(0x40040000, double:5.30628464E-315)
        L168:
            long r34 = r34 | r54
            goto L171
        L16b:
            r54 = 537001984(0x20020000, double:2.65314232E-315)
            goto L168
        L16f:
            r21 = r16
        L171:
            long r54 = r34 & r19
            int r54 = (r54 > r17 ? 1 : (r54 == r17 ? 0 : -1))
            if (r54 == 0) goto L1c7
            r54 = r6
            if (r22 == 0) goto L18b
            android.widget.ImageView r6 = r1.f71365i0
            android.content.Context r6 = r6.getContext()
            r56 = r7
            r7 = 2131100610(0x7f0603c2, float:1.7813606E38)
            android.content.res.ColorStateList r6 = p235l2.a.b(r6, r7)
            goto L192
        L18b:
            r56 = r7
            r7 = 2131100610(0x7f0603c2, float:1.7813606E38)
            r6 = r54
        L192:
            if (r22 == 0) goto L1a4
            android.widget.ImageView r7 = r1.f71358b0
            android.content.Context r7 = r7.getContext()
            r57 = r6
            r6 = 2131100610(0x7f0603c2, float:1.7813606E38)
            android.content.res.ColorStateList r7 = p235l2.a.b(r7, r6)
            goto L1a9
        L1a4:
            r57 = r6
            r6 = r7
            r7 = r54
        L1a9:
            if (r22 == 0) goto L1bb
            android.view.View r6 = r1.f71360d0
            android.content.Context r6 = r6.getContext()
            r22 = r7
            r7 = 2131100610(0x7f0603c2, float:1.7813606E38)
            android.content.res.ColorStateList r6 = p235l2.a.b(r6, r7)
            goto L1bf
        L1bb:
            r22 = r7
            r6 = r54
        L1bf:
            r7 = r22
            r22 = r8
            r8 = r7
            r7 = r57
            goto L1cf
        L1c7:
            r56 = r7
            r22 = r8
            r6 = r33
            r7 = r6
            r8 = r7
        L1cf:
            long r54 = r34 & r52
            int r54 = (r54 > r17 ? 1 : (r54 == r17 ? 0 : -1))
            if (r54 == 0) goto L1fd
            r54 = r12
            r12 = 2131099919(0x7f06010f, float:1.7812205E38)
            r55 = r14
            if (r21 == 0) goto L1e5
            com.apple.android.music.common.views.CustomTextView r14 = r1.f71362f0
            int r14 = androidx.databinding.ViewDataBinding.p(r14, r12)
            goto L1e9
        L1e5:
            int r14 = r54.intValue()
        L1e9:
            if (r21 == 0) goto L1f4
            r21 = r14
            android.view.View r14 = r1.f71361e0
            int r12 = androidx.databinding.ViewDataBinding.p(r14, r12)
            goto L1fa
        L1f4:
            r21 = r14
            int r12 = r54.intValue()
        L1fa:
            r14 = r21
            goto L202
        L1fd:
            r55 = r14
            r12 = r16
            r14 = r12
        L202:
            long r27 = r34 & r27
            int r21 = (r27 > r17 ? 1 : (r27 == r17 ? 0 : -1))
            if (r21 == 0) goto L219
            boolean r51 = android.text.TextUtils.isEmpty(r22)
            long r21 = r34 & r44
            int r21 = (r21 > r17 ? 1 : (r21 == r17 ? 0 : -1))
            if (r21 == 0) goto L219
            if (r51 == 0) goto L217
            long r34 = r34 | r49
            goto L219
        L217:
            long r34 = r34 | r47
        L219:
            long r21 = r34 & r42
            int r21 = (r21 > r17 ? 1 : (r21 == r17 ? 0 : -1))
            if (r21 == 0) goto L238
            if (r38 == 0) goto L22f
            r21 = r12
            com.apple.android.music.common.views.CustomTextView r12 = r1.f71357a0
            r22 = r3
            r3 = 2131100658(0x7f0603f2, float:1.7813704E38)
            int r3 = androidx.databinding.ViewDataBinding.p(r12, r3)
            goto L23e
        L22f:
            r22 = r3
            r21 = r12
            int r3 = r56.intValue()
            goto L23e
        L238:
            r22 = r3
            r21 = r12
            r3 = r16
        L23e:
            long r27 = r34 & r29
            int r12 = (r27 > r17 ? 1 : (r27 == r17 ? 0 : -1))
            if (r12 == 0) goto L260
            if (r55 == 0) goto L24b
            r27 = r11
            r33 = r39
            goto L25d
        L24b:
            com.apple.android.music.player.NowPlayingContentView r12 = r1.f71367k0
            r27 = r11
            r11 = 2131099694(0x7f06002e, float:1.7811748E38)
            int r11 = androidx.databinding.ViewDataBinding.p(r12, r11)
            long r11 = (long) r11
            java.lang.String r11 = com.apple.android.music.utils.F.j(r11)
            r33 = r11
        L25d:
            r11 = r33
            goto L263
        L260:
            r27 = r11
            goto L25d
        L263:
            long r38 = r34 & r31
            int r12 = (r38 > r17 ? 1 : (r38 == r17 ? 0 : -1))
            if (r12 == 0) goto L281
            if (r36 == 0) goto L26c
            goto L26e
        L26c:
            r51 = r16
        L26e:
            if (r12 == 0) goto L27c
            if (r51 == 0) goto L278
            r38 = 16777216(0x1000000, double:8.289046E-317)
        L275:
            long r34 = r34 | r38
            goto L27c
        L278:
            r38 = 8388608(0x800000, double:4.144523E-317)
            goto L275
        L27c:
            if (r51 == 0) goto L27f
            goto L281
        L27f:
            r16 = r46
        L281:
            r12 = r16
            long r38 = r34 & r42
            int r16 = (r38 > r17 ? 1 : (r38 == r17 ? 0 : -1))
            if (r16 == 0) goto L291
            r16 = r5
            com.apple.android.music.common.views.CustomTextView r5 = r1.f71357a0
            r5.setTextColor(r3)
            goto L293
        L291:
            r16 = r5
        L293:
            long r28 = r34 & r29
            int r3 = (r28 > r17 ? 1 : (r28 == r17 ? 0 : -1))
            if (r3 == 0) goto L2a3
            com.apple.android.music.common.views.CustomTextView r3 = r1.f71357a0
            I2.e.a(r3, r15)
            com.apple.android.music.player.NowPlayingContentView r3 = r1.f71367k0
            r3.setBackgroundColor(r11)
        L2a3:
            long r28 = r34 & r31
            int r3 = (r28 > r17 ? 1 : (r28 == r17 ? 0 : -1))
            if (r3 == 0) goto L2ae
            com.apple.android.music.common.views.CustomTextView r3 = r1.f71357a0
            r3.setVisibility(r12)
        L2ae:
            r11 = 16384(0x4000, double:8.095E-320)
            long r11 = r34 & r11
            int r3 = (r11 > r17 ? 1 : (r11 == r17 ? 0 : -1))
            if (r3 == 0) goto L2e4
            android.widget.ImageView r3 = r1.f71358b0
            U8.b r5 = r1.f71546A0
            r3.setOnClickListener(r5)
            androidx.constraintlayout.widget.ConstraintLayout r3 = r1.f71359c0
            U8.b r5 = r1.f71550x0
            r3.setOnClickListener(r5)
            androidx.constraintlayout.widget.ConstraintLayout r3 = r1.f71359c0
            U8.c r5 = r1.f71548v0
            r3.setOnLongClickListener(r5)
            android.view.View r3 = r1.f71360d0
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            U8.b r5 = r1.f71549w0
            r3.setOnClickListener(r5)
            android.view.View r3 = r1.f71361e0
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            U8.b r5 = r1.f71551y0
            r3.setOnClickListener(r5)
            android.widget.ImageView r3 = r1.f71365i0
            U8.b r5 = r1.f71552z0
            r3.setOnClickListener(r5)
        L2e4:
            long r11 = r34 & r19
            int r3 = (r11 > r17 ? 1 : (r11 == r17 ? 0 : -1))
            r5 = 21
            if (r3 == 0) goto L301
            int r3 = androidx.databinding.ViewDataBinding.f30553L
            if (r3 < r5) goto L301
            android.widget.ImageView r3 = r1.f71358b0
            r3.setImageTintList(r8)
            android.view.View r3 = r1.f71360d0
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            r3.setImageTintList(r6)
            android.widget.ImageView r3 = r1.f71365i0
            r3.setImageTintList(r7)
        L301:
            r6 = 16391(0x4007, double:8.098E-320)
            long r6 = r34 & r6
            int r3 = (r6 > r17 ? 1 : (r6 == r17 ? 0 : -1))
            if (r3 == 0) goto L325
            androidx.databinding.f r3 = r1.f30570k
            q8.kb r3 = r3.o()
            android.widget.ImageView r6 = r1.f71358b0
            com.apple.android.music.player.E0 r3 = (com.apple.android.music.player.E0) r3
            r3.Q(r6, r0, r10, r9)
            androidx.databinding.f r3 = r1.f30570k
            q8.kb r3 = r3.o()
            android.view.View r6 = r1.f71360d0
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            com.apple.android.music.player.E0 r3 = (com.apple.android.music.player.E0) r3
            r3.Q(r6, r0, r10, r9)
        L325:
            long r6 = r34 & r52
            int r0 = (r6 > r17 ? 1 : (r6 == r17 ? 0 : -1))
            if (r0 == 0) goto L33f
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            if (r0 < r5) goto L33a
            android.view.View r0 = r1.f71361e0
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            android.content.res.ColorStateList r3 = android.content.res.ColorStateList.valueOf(r21)
            r0.setImageTintList(r3)
        L33a:
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71362f0
            r0.setTextColor(r14)
        L33f:
            long r5 = r34 & r40
            int r0 = (r5 > r17 ? 1 : (r5 == r17 ? 0 : -1))
            if (r0 == 0) goto L34c
            android.view.View r0 = r1.f71361e0
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            com.apple.android.music.player.e1.w0(r0, r4, r13)
        L34c:
            r3 = 20482(0x5002, double:1.01195E-319)
            long r3 = r34 & r3
            int r0 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            if (r0 == 0) goto L359
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71362f0
            I2.e.a(r0, r2)
        L359:
            long r3 = r34 & r25
            int r0 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            if (r0 == 0) goto L366
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71362f0
            r5 = r16
            p338q8.T1.b(r0, r5, r2)
        L366:
            r2 = 16448(0x4040, double:8.1264E-320)
            long r2 = r34 & r2
            int r0 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r0 == 0) goto L375
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71364h0
            r2 = r27
            I2.e.a(r0, r2)
        L375:
            long r2 = r34 & r44
            int r0 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r0 == 0) goto L382
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71364h0
            r3 = r22
            r0.setVisibility(r3)
        L382:
            long r2 = r34 & r23
            int r0 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r0 == 0) goto L39d
            androidx.databinding.f r0 = r1.f30570k
            r7 = r0
            q8.w0 r7 = (p338q8.InterfaceC6171w0) r7
            com.apple.android.music.player.NowPlayingContentView r8 = r1.f71367k0
            r14 = 0
            r15 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r16 = 0
            r17 = 0
            r9 = r37
            p338q8.G0.m(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
        L39d:
            return
        L39e:
            r0 = move-exception
            monitor-exit(r60)     // Catch: java.lang.Throwable -> L39e
            throw r0
    }

    @Override // p338q8.V9
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 2
            r4.n0(r0, r5)
            r4.f71371o0 = r5
            monitor-enter(r4)
            long r0 = r4.f71547B0     // Catch: java.lang.Throwable -> L18
            r2 = 4
            long r0 = r0 | r2
            r4.f71547B0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 91
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // p338q8.V9
    public final void p0(com.apple.android.music.model.PlaybackItem r5) {
            r4 = this;
            r0 = 1
            r4.n0(r0, r5)
            r4.f71370n0 = r5
            monitor-enter(r4)
            long r0 = r4.f71547B0     // Catch: java.lang.Throwable -> L18
            r2 = 2
            long r0 = r0 | r2
            r4.f71547B0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 92
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // p338q8.V9
    public final void q0(com.apple.android.music.player.e1 r5) {
            r4 = this;
            r4.f71369m0 = r5
            monitor-enter(r4)
            long r0 = r4.f71547B0     // Catch: java.lang.Throwable -> L14
            r2 = 128(0x80, double:6.3E-322)
            long r0 = r0 | r2
            r4.f71547B0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 95
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.V9
    public final void r0(java.lang.Integer r5) {
            r4 = this;
            r4.f71375s0 = r5
            monitor-enter(r4)
            long r0 = r4.f71547B0     // Catch: java.lang.Throwable -> L14
            r2 = 256(0x100, double:1.265E-321)
            long r0 = r0 | r2
            r4.f71547B0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 267(0x10b, float:3.74E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.V9
    public final void s0(java.lang.String r5) {
            r4 = this;
            r4.f71373q0 = r5
            monitor-enter(r4)
            long r0 = r4.f71547B0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f71547B0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 306(0x132, float:4.29E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.V9
    public final void t0(java.lang.String r5) {
            r4 = this;
            r4.f71374r0 = r5
            monitor-enter(r4)
            long r0 = r4.f71547B0     // Catch: java.lang.Throwable -> L14
            r2 = 64
            long r0 = r0 | r2
            r4.f71547B0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 307(0x133, float:4.3E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.V9
    public final void u0(com.apple.android.music.player.Y0 r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f71372p0 = r5
            monitor-enter(r4)
            long r0 = r4.f71547B0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f71547B0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 330(0x14a, float:4.62E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71547B0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Le
            r0 = 1
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r0
        Lc:
            r0 = move-exception
            goto L11
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            r4 = 0
            return r4
        L11:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // p338q8.V9
    public final void v0(java.lang.Integer r5) {
            r4 = this;
            r4.f71376t0 = r5
            monitor-enter(r4)
            long r0 = r4.f71547B0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f71547B0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 369(0x171, float:5.17E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.V9
    public final void w0(android.content.res.ColorStateList r5) {
            r4 = this;
            r4.f71377u0 = r5
            monitor-enter(r4)
            long r0 = r4.f71547B0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f71547B0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 453(0x1c5, float:6.35E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 16384(0x4000, double:8.095E-320)
            r2.f71547B0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
