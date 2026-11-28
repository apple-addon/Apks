package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W9 extends p338q8.V9 implements U8.c.a, U8.b.a {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71440A0 = null;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final U8.c f71441v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final U8.b f71442w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final U8.b f71443x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final U8.b f71444y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public long f71445z0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.W9.f71440A0 = r0
            r1 = 2131364683(0x7f0a0b4b, float:1.834921E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131363735(0x7f0a0797, float:1.8347287E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131362226(0x7f0a01b2, float:1.8344227E38)
            r2 = 10
            r0.put(r1, r2)
            return
    }

    public W9(androidx.databinding.f r22, android.view.View r23) {
            r21 = this;
            r2 = r23
            android.util.SparseIntArray r0 = p338q8.W9.f71440A0
            r1 = 11
            r3 = 0
            r4 = r22
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r4, r2, r1, r3, r0)
            r1 = 10
            r1 = r0[r1]
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            r1 = 5
            r1 = r0[r1]
            r6 = r1
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r1 = 1
            r5 = r0[r1]
            r8 = r5
            androidx.constraintlayout.widget.ConstraintLayout r8 = (androidx.constraintlayout.widget.ConstraintLayout) r8
            r5 = 7
            r5 = r0[r5]
            r9 = r5
            android.view.View r9 = (android.view.View) r9
            r5 = 6
            r5 = r0[r5]
            r10 = r5
            android.view.View r10 = (android.view.View) r10
            r5 = 4
            r7 = r0[r5]
            r11 = r7
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            r7 = 0
            r7 = r0[r7]
            r12 = r7
            android.widget.FrameLayout r12 = (android.widget.FrameLayout) r12
            r7 = 3
            r13 = r0[r7]
            com.apple.android.music.common.views.CustomTextView r13 = (com.apple.android.music.common.views.CustomTextView) r13
            r14 = 9
            r14 = r0[r14]
            com.apple.android.music.common.views.MaxFontScaleLinearLayout r14 = (com.apple.android.music.common.views.MaxFontScaleLinearLayout) r14
            r14 = 2
            r15 = r0[r14]
            r16 = r15
            com.apple.android.music.player.NowPlayingContentView r16 = (com.apple.android.music.player.NowPlayingContentView) r16
            r15 = 8
            r0 = r0[r15]
            r17 = r0
            androidx.cardview.widget.CardView r17 = (androidx.cardview.widget.CardView) r17
            r0 = r5
            r5 = 0
            r15 = r7
            r7 = 0
            r18 = r3
            r3 = 0
            r4 = 0
            r19 = r14
            r14 = 0
            r20 = r15
            r15 = 0
            r0 = r21
            r1 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r3 = -1
            r0.f71445z0 = r3
            java.lang.Class<q8.kb> r1 = p338q8.InterfaceC5979kb.class
            r0.k(r1)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f71357a0
            r3 = 0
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
            com.apple.android.music.player.NowPlayingContentView r1 = r0.f71367k0
            r1.setTag(r3)
            r1 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r1, r0)
            U8.c r1 = new U8.c
            r2 = 2
            r1.<init>(r0, r2)
            r0.f71441v0 = r1
            U8.b r1 = new U8.b
            r15 = 3
            r1.<init>(r0, r15)
            r0.f71442w0 = r1
            U8.b r1 = new U8.b
            r2 = 4
            r1.<init>(r0, r2)
            r0.f71443x0 = r1
            U8.b r1 = new U8.b
            r2 = 1
            r1.<init>(r0, r2)
            r0.f71444y0 = r1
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
            long r4 = r3.f71445z0     // Catch: java.lang.Throwable -> L18
            r1 = 4
            long r4 = r4 | r1
            r3.f71445z0 = r4     // Catch: java.lang.Throwable -> L18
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
            long r4 = r3.f71445z0     // Catch: java.lang.Throwable -> L29
            r1 = 2
            long r4 = r4 | r1
            r3.f71445z0 = r4     // Catch: java.lang.Throwable -> L29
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
            long r4 = r3.f71445z0     // Catch: java.lang.Throwable -> L3a
            r1 = 2048(0x800, double:1.012E-320)
            long r4 = r4 | r1
            r3.f71445z0 = r4     // Catch: java.lang.Throwable -> L3a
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
            long r4 = r3.f71445z0     // Catch: java.lang.Throwable -> L4b
            r1 = 4096(0x1000, double:2.0237E-320)
            long r4 = r4 | r1
            r3.f71445z0 = r4     // Catch: java.lang.Throwable -> L4b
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
            long r4 = r3.f71445z0     // Catch: java.lang.Throwable -> L5c
            r1 = 8192(0x2000, double:4.0474E-320)
            long r4 = r4 | r1
            r3.f71445z0 = r4     // Catch: java.lang.Throwable -> L5c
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
            long r4 = r3.f71445z0     // Catch: java.lang.Throwable -> L6d
            r1 = 1
            long r4 = r4 | r1
            r3.f71445z0 = r4     // Catch: java.lang.Throwable -> L6d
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
            long r4 = r3.f71445z0     // Catch: java.lang.Throwable -> L7e
            r1 = 512(0x200, double:2.53E-321)
            long r4 = r4 | r1
            r3.f71445z0 = r4     // Catch: java.lang.Throwable -> L7e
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
            long r4 = r3.f71445z0     // Catch: java.lang.Throwable -> L8f
            r1 = 1024(0x400, double:5.06E-321)
            long r4 = r4 | r1
            r3.f71445z0 = r4     // Catch: java.lang.Throwable -> L8f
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
    public final void a(android.view.View r1, int r2) {
            r0 = this;
            r1 = 1
            if (r2 == r1) goto L1e
            r1 = 3
            if (r2 == r1) goto L14
            r1 = 4
            if (r2 == r1) goto La
            goto L25
        La:
            com.apple.android.music.player.e1 r1 = r0.f71369m0
            com.apple.android.music.model.PlaybackItem r0 = r0.f71370n0
            if (r1 == 0) goto L25
            r1.C0(r0)
            return
        L14:
            com.apple.android.music.player.e1 r1 = r0.f71369m0
            com.apple.android.music.model.PlaybackItem r0 = r0.f71370n0
            if (r1 == 0) goto L25
            r1.D0(r0)
            return
        L1e:
            com.apple.android.music.player.e1 r0 = r0.f71369m0
            if (r0 == 0) goto L25
            r0.z0()
        L25:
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
            r63 = this;
            r1 = r63
            monitor-enter(r63)
            long r2 = r1.f71445z0     // Catch: java.lang.Throwable -> L37b
            r4 = 0
            r1.f71445z0 = r4     // Catch: java.lang.Throwable -> L37b
            monitor-exit(r63)     // Catch: java.lang.Throwable -> L37b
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
            r23 = 5368709120(0x140000000, double:2.6524947387E-314)
        L53:
            long r2 = r2 | r23
            goto L5e
        L56:
            r23 = 2684354560(0xa0000000, double:1.3262473694E-314)
            goto L53
        L5c:
            r22 = r16
        L5e:
            r23 = 30759(0x7827, double:1.5197E-319)
            long r23 = r2 & r23
            int r5 = (r23 > r17 ? 1 : (r23 == r17 ? 0 : -1))
            r23 = 524288(0x80000, double:2.590327E-318)
            r25 = 18434(0x4802, double:9.1076E-320)
            r27 = 28674(0x7002, double:1.4167E-319)
            r29 = 268435456(0x10000000, double:1.32624737E-315)
            r31 = 16418(0x4022, double:8.1116E-320)
            r33 = 16386(0x4002, double:8.096E-320)
            r35 = 0
            if (r5 == 0) goto L11a
            long r36 = r2 & r31
            int r5 = (r36 > r17 ? 1 : (r36 == r17 ? 0 : -1))
            if (r5 == 0) goto L98
            if (r10 == 0) goto L83
            java.lang.String r36 = r10.getArtistName()
            goto L85
        L83:
            r36 = r35
        L85:
            boolean r37 = android.text.TextUtils.isEmpty(r36)
            r38 = r37 ^ 1
            if (r5 == 0) goto L9c
            if (r37 != 0) goto L92
            long r2 = r2 | r29
            goto L9c
        L92:
            r39 = 134217728(0x8000000, double:6.63123685E-316)
            long r2 = r2 | r39
            goto L9c
        L98:
            r38 = r16
            r36 = r35
        L9c:
            long r39 = r2 & r27
            int r5 = (r39 > r17 ? 1 : (r39 == r17 ? 0 : -1))
            if (r5 == 0) goto Lad
            if (r10 == 0) goto Lad
            boolean r5 = r10.isExplicit()
            java.lang.String r37 = r10.getTitle()
            goto Lb1
        Lad:
            r5 = r16
            r37 = r35
        Lb1:
            long r39 = r2 & r25
            int r39 = (r39 > r17 ? 1 : (r39 == r17 ? 0 : -1))
            if (r39 == 0) goto Lbe
            if (r10 == 0) goto Lbe
            java.lang.String r39 = r10.getImageUrl()
            goto Lc0
        Lbe:
            r39 = r35
        Lc0:
            long r40 = r2 & r33
            int r40 = (r40 > r17 ? 1 : (r40 == r17 ? 0 : -1))
            if (r40 == 0) goto L111
            if (r10 == 0) goto Ld1
            java.lang.String r41 = r10.getId()
            java.lang.String r42 = r10.getArtworkBGColor()
            goto Ld5
        Ld1:
            r41 = r35
            r42 = r41
        Ld5:
            if (r41 == 0) goto Ldc
            r41 = r21
        Ld9:
            r43 = r14
            goto Ldf
        Ldc:
            r41 = r16
            goto Ld9
        Ldf:
            int r14 = com.apple.android.music.utils.F.o(r42)
            if (r40 == 0) goto Lef
            if (r41 == 0) goto Led
            r45 = 1048576(0x100000, double:5.180654E-318)
            long r2 = r2 | r45
            goto Lef
        Led:
            long r2 = r2 | r23
        Lef:
            r15 = -1
            if (r14 == r15) goto Lf5
            r14 = r21
            goto Lf7
        Lf5:
            r14 = r16
        Lf7:
            long r45 = r2 & r33
            int r15 = (r45 > r17 ? 1 : (r45 == r17 ? 0 : -1))
            if (r15 == 0) goto L104
            if (r14 == 0) goto L10d
            r45 = 67108864(0x4000000, double:3.3156184E-316)
        L102:
            long r2 = r2 | r45
        L104:
            r15 = r36
            r61 = r2
            r2 = r37
            r36 = r61
            goto L12c
        L10d:
            r45 = 33554432(0x2000000, double:1.6578092E-316)
            goto L102
        L111:
            r43 = r14
            r14 = r16
            r41 = r14
            r42 = r35
            goto L104
        L11a:
            r43 = r14
            r36 = r2
            r5 = r16
            r14 = r5
            r38 = r14
            r41 = r38
            r2 = r35
            r15 = r2
            r39 = r15
            r42 = r39
        L12c:
            r45 = 16400(0x4010, double:8.1027E-320)
            long r47 = r36 & r45
            int r3 = (r47 > r17 ? 1 : (r47 == r17 ? 0 : -1))
            if (r3 == 0) goto L149
            if (r7 != 0) goto L139
            r40 = r21
            goto L13b
        L139:
            r40 = r16
        L13b:
            if (r3 == 0) goto L14b
            if (r40 == 0) goto L145
            r47 = 16777216(0x1000000, double:8.289046E-317)
        L142:
            long r36 = r36 | r47
            goto L14b
        L145:
            r47 = 8388608(0x800000, double:4.144523E-317)
            goto L142
        L149:
            r40 = r16
        L14b:
            r47 = 16416(0x4020, double:8.1106E-320)
            long r49 = r36 & r47
            int r3 = (r49 > r17 ? 1 : (r49 == r17 ? 0 : -1))
            r49 = 8
            r50 = 131072(0x20000, double:6.4758E-319)
            r52 = 262144(0x40000, double:1.295163E-318)
            if (r3 == 0) goto L170
            boolean r54 = android.text.TextUtils.isEmpty(r8)
            if (r3 == 0) goto L168
            if (r54 == 0) goto L166
            long r36 = r36 | r52
            goto L168
        L166:
            long r36 = r36 | r50
        L168:
            if (r54 == 0) goto L16d
            r3 = r49
            goto L174
        L16d:
            r3 = r16
            goto L174
        L170:
            r3 = r16
            r54 = r3
        L174:
            r55 = 16640(0x4100, double:8.2213E-320)
            long r57 = r36 & r55
            int r57 = (r57 > r17 ? 1 : (r57 == r17 ? 0 : -1))
            if (r57 == 0) goto L191
            if (r12 != 0) goto L181
            r58 = r21
            goto L183
        L181:
            r58 = r16
        L183:
            if (r57 == 0) goto L193
            if (r58 == 0) goto L18d
            r59 = 65536(0x10000, double:3.2379E-319)
        L18a:
            long r36 = r36 | r59
            goto L193
        L18d:
            r59 = 32768(0x8000, double:1.61895E-319)
            goto L18a
        L191:
            r58 = r16
        L193:
            long r23 = r36 & r23
            int r23 = (r23 > r17 ? 1 : (r23 == r17 ? 0 : -1))
            if (r23 == 0) goto L1a9
            if (r10 == 0) goto L1a0
            long r23 = r10.getPersistentId()
            goto L1a2
        L1a0:
            r23 = r17
        L1a2:
            int r23 = (r23 > r17 ? 1 : (r23 == r17 ? 0 : -1))
            if (r23 == 0) goto L1a9
            r23 = r21
            goto L1ab
        L1a9:
            r23 = r16
        L1ab:
            long r59 = r36 & r55
            int r24 = (r59 > r17 ? 1 : (r59 == r17 ? 0 : -1))
            if (r24 == 0) goto L1c6
            if (r58 == 0) goto L1bf
            com.apple.android.music.common.views.CustomTextView r12 = r1.f71362f0
            r24 = r6
            r6 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r6 = androidx.databinding.ViewDataBinding.p(r12, r6)
            goto L1ca
        L1bf:
            r24 = r6
            int r6 = r12.intValue()
            goto L1ca
        L1c6:
            r24 = r6
            r6 = r16
        L1ca:
            long r29 = r36 & r29
            int r12 = (r29 > r17 ? 1 : (r29 == r17 ? 0 : -1))
            if (r12 == 0) goto L1e1
            boolean r54 = android.text.TextUtils.isEmpty(r8)
            long r29 = r36 & r47
            int r8 = (r29 > r17 ? 1 : (r29 == r17 ? 0 : -1))
            if (r8 == 0) goto L1e1
            if (r54 == 0) goto L1df
            long r36 = r36 | r52
            goto L1e1
        L1df:
            long r36 = r36 | r50
        L1e1:
            long r29 = r36 & r45
            int r8 = (r29 > r17 ? 1 : (r29 == r17 ? 0 : -1))
            if (r8 == 0) goto L1f8
            if (r40 == 0) goto L1f3
            com.apple.android.music.common.views.CustomTextView r7 = r1.f71357a0
            r8 = 2131100658(0x7f0603f2, float:1.7813704E38)
            int r7 = androidx.databinding.ViewDataBinding.p(r7, r8)
            goto L1fa
        L1f3:
            int r7 = r7.intValue()
            goto L1fa
        L1f8:
            r7 = r16
        L1fa:
            long r29 = r36 & r33
            int r8 = (r29 > r17 ? 1 : (r29 == r17 ? 0 : -1))
            if (r8 == 0) goto L216
            if (r14 == 0) goto L204
            r14 = r11
            goto L213
        L204:
            com.apple.android.music.player.NowPlayingContentView r12 = r1.f71367k0
            r14 = 2131099694(0x7f06002e, float:1.7811748E38)
            int r12 = androidx.databinding.ViewDataBinding.p(r12, r14)
            r14 = r11
            long r11 = (long) r12
            java.lang.String r42 = com.apple.android.music.utils.F.j(r11)
        L213:
            r11 = r42
            goto L219
        L216:
            r14 = r11
            r11 = r35
        L219:
            long r29 = r36 & r19
            int r12 = (r29 > r17 ? 1 : (r29 == r17 ? 0 : -1))
            if (r12 == 0) goto L24d
            if (r22 == 0) goto L233
            android.view.View r12 = r1.f71360d0
            android.content.Context r12 = r12.getContext()
            r30 = r8
            r8 = 2131100610(0x7f0603c2, float:1.7813606E38)
            android.content.res.ColorStateList r12 = p235l2.a.b(r12, r8)
            r35 = r12
            goto L23a
        L233:
            r30 = r8
            r8 = 2131100610(0x7f0603c2, float:1.7813606E38)
            r35 = r24
        L23a:
            if (r22 == 0) goto L247
            android.view.View r12 = r1.f71361e0
            android.content.Context r12 = r12.getContext()
            android.content.res.ColorStateList r8 = p235l2.a.b(r12, r8)
            goto L249
        L247:
            r8 = r24
        L249:
            r12 = r8
            r8 = r35
            goto L252
        L24d:
            r30 = r8
            r8 = r35
            r12 = r8
        L252:
            if (r30 == 0) goto L260
            if (r41 == 0) goto L257
            goto L259
        L257:
            r21 = r23
        L259:
            r61 = r21
            r21 = r14
            r14 = r61
            goto L264
        L260:
            r21 = r14
            r14 = r16
        L264:
            long r22 = r36 & r31
            int r22 = (r22 > r17 ? 1 : (r22 == r17 ? 0 : -1))
            if (r22 == 0) goto L282
            if (r38 == 0) goto L26d
            goto L26f
        L26d:
            r54 = r16
        L26f:
            if (r22 == 0) goto L27d
            if (r54 == 0) goto L279
            r22 = 4194304(0x400000, double:2.0722615E-317)
        L276:
            long r36 = r36 | r22
            goto L27d
        L279:
            r22 = 2097152(0x200000, double:1.036131E-317)
            goto L276
        L27d:
            if (r54 == 0) goto L280
            goto L282
        L280:
            r16 = r49
        L282:
            r22 = r3
            r3 = r16
            long r23 = r36 & r45
            int r16 = (r23 > r17 ? 1 : (r23 == r17 ? 0 : -1))
            if (r16 == 0) goto L294
            r16 = r5
            com.apple.android.music.common.views.CustomTextView r5 = r1.f71357a0
            r5.setTextColor(r7)
            goto L296
        L294:
            r16 = r5
        L296:
            long r23 = r36 & r33
            int r5 = (r23 > r17 ? 1 : (r23 == r17 ? 0 : -1))
            if (r5 == 0) goto L2ad
            com.apple.android.music.common.views.CustomTextView r5 = r1.f71357a0
            I2.e.a(r5, r15)
            android.view.View r5 = r1.f71361e0
            com.apple.android.music.common.views.TintableImageView r5 = (com.apple.android.music.common.views.TintableImageView) r5
            r5.setEnabled(r14)
            com.apple.android.music.player.NowPlayingContentView r5 = r1.f71367k0
            r5.setBackgroundColor(r11)
        L2ad:
            long r14 = r36 & r31
            int r5 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            if (r5 == 0) goto L2b8
            com.apple.android.music.common.views.CustomTextView r5 = r1.f71357a0
            r5.setVisibility(r3)
        L2b8:
            r14 = 16384(0x4000, double:8.095E-320)
            long r14 = r36 & r14
            int r3 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            if (r3 == 0) goto L2e0
            androidx.constraintlayout.widget.ConstraintLayout r3 = r1.f71359c0
            U8.b r5 = r1.f71444y0
            r3.setOnClickListener(r5)
            androidx.constraintlayout.widget.ConstraintLayout r3 = r1.f71359c0
            U8.c r5 = r1.f71441v0
            r3.setOnLongClickListener(r5)
            android.view.View r3 = r1.f71360d0
            com.apple.android.music.common.views.TintableImageView r3 = (com.apple.android.music.common.views.TintableImageView) r3
            U8.b r5 = r1.f71443x0
            r3.setOnClickListener(r5)
            android.view.View r3 = r1.f71361e0
            com.apple.android.music.common.views.TintableImageView r3 = (com.apple.android.music.common.views.TintableImageView) r3
            U8.b r5 = r1.f71442w0
            r3.setOnClickListener(r5)
        L2e0:
            long r14 = r36 & r19
            int r3 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            if (r3 == 0) goto L2fa
            int r3 = androidx.databinding.ViewDataBinding.f30553L
            r5 = 21
            if (r3 < r5) goto L2fa
            android.view.View r3 = r1.f71360d0
            com.apple.android.music.common.views.TintableImageView r3 = (com.apple.android.music.common.views.TintableImageView) r3
            r3.setImageTintList(r8)
            android.view.View r3 = r1.f71361e0
            com.apple.android.music.common.views.TintableImageView r3 = (com.apple.android.music.common.views.TintableImageView) r3
            r3.setImageTintList(r12)
        L2fa:
            r7 = 16391(0x4007, double:8.098E-320)
            long r7 = r36 & r7
            int r3 = (r7 > r17 ? 1 : (r7 == r17 ? 0 : -1))
            if (r3 == 0) goto L311
            androidx.databinding.f r3 = r1.f30570k
            q8.kb r3 = r3.o()
            android.view.View r5 = r1.f71360d0
            com.apple.android.music.common.views.TintableImageView r5 = (com.apple.android.music.common.views.TintableImageView) r5
            com.apple.android.music.player.E0 r3 = (com.apple.android.music.player.E0) r3
            r3.Q(r5, r0, r10, r9)
        L311:
            long r7 = r36 & r43
            int r0 = (r7 > r17 ? 1 : (r7 == r17 ? 0 : -1))
            if (r0 == 0) goto L31e
            android.view.View r0 = r1.f71361e0
            com.apple.android.music.common.views.TintableImageView r0 = (com.apple.android.music.common.views.TintableImageView) r0
            com.apple.android.music.player.e1.w0(r0, r4, r13)
        L31e:
            long r3 = r36 & r55
            int r0 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            if (r0 == 0) goto L329
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71362f0
            r0.setTextColor(r6)
        L329:
            r3 = 20482(0x5002, double:1.01195E-319)
            long r3 = r36 & r3
            int r0 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            if (r0 == 0) goto L336
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71362f0
            I2.e.a(r0, r2)
        L336:
            long r3 = r36 & r27
            int r0 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            if (r0 == 0) goto L343
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71362f0
            r5 = r16
            p338q8.T1.b(r0, r5, r2)
        L343:
            r2 = 16448(0x4040, double:8.1264E-320)
            long r2 = r36 & r2
            int r0 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r0 == 0) goto L352
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71364h0
            r14 = r21
            I2.e.a(r0, r14)
        L352:
            long r2 = r36 & r47
            int r0 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r0 == 0) goto L35f
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71364h0
            r3 = r22
            r0.setVisibility(r3)
        L35f:
            long r2 = r36 & r25
            int r0 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r0 == 0) goto L37a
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
            r9 = r39
            p338q8.G0.m(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
        L37a:
            return
        L37b:
            r0 = move-exception
            monitor-exit(r63)     // Catch: java.lang.Throwable -> L37b
            throw r0
    }

    @Override // p338q8.V9
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 2
            r4.n0(r0, r5)
            r4.f71371o0 = r5
            monitor-enter(r4)
            long r0 = r4.f71445z0     // Catch: java.lang.Throwable -> L18
            r2 = 4
            long r0 = r0 | r2
            r4.f71445z0 = r0     // Catch: java.lang.Throwable -> L18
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
            long r0 = r4.f71445z0     // Catch: java.lang.Throwable -> L18
            r2 = 2
            long r0 = r0 | r2
            r4.f71445z0 = r0     // Catch: java.lang.Throwable -> L18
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
            long r0 = r4.f71445z0     // Catch: java.lang.Throwable -> L14
            r2 = 128(0x80, double:6.3E-322)
            long r0 = r0 | r2
            r4.f71445z0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f71445z0     // Catch: java.lang.Throwable -> L14
            r2 = 256(0x100, double:1.265E-321)
            long r0 = r0 | r2
            r4.f71445z0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f71445z0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f71445z0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f71445z0     // Catch: java.lang.Throwable -> L14
            r2 = 64
            long r0 = r0 | r2
            r4.f71445z0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f71445z0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f71445z0 = r0     // Catch: java.lang.Throwable -> L18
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
            long r0 = r4.f71445z0     // Catch: java.lang.Throwable -> Lc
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
            long r0 = r4.f71445z0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f71445z0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f71445z0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f71445z0 = r0     // Catch: java.lang.Throwable -> L14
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
            r2.f71445z0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
