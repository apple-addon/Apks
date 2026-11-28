package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y9 extends p338q8.V9 implements U8.c.a, U8.b.a {

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71636E0 = null;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final U8.b f71637A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final U8.b f71638B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public final U8.b f71639C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public long f71640D0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final U8.c f71641v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final U8.b f71642w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final U8.b f71643x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final U8.b f71644y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final U8.b f71645z0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Y9.f71636E0 = r0
            r1 = 2131362226(0x7f0a01b2, float:1.8344227E38)
            r2 = 12
            r0.put(r1, r2)
            r1 = 2131364683(0x7f0a0b4b, float:1.834921E38)
            r2 = 13
            r0.put(r1, r2)
            r1 = 2131363735(0x7f0a0797, float:1.8347287E38)
            r2 = 14
            r0.put(r1, r2)
            return
    }

    public Y9(androidx.databinding.f r26, android.view.View r27) {
            r25 = this;
            r2 = r27
            android.util.SparseIntArray r0 = p338q8.Y9.f71636E0
            r1 = 15
            r3 = 0
            r4 = r26
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r4, r2, r1, r3, r0)
            r1 = 6
            r5 = r0[r1]
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r6 = 2
            r7 = r0[r6]
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r8 = 12
            r8 = r0[r8]
            androidx.constraintlayout.widget.ConstraintLayout r8 = (androidx.constraintlayout.widget.ConstraintLayout) r8
            r8 = 10
            r8 = r0[r8]
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r9 = 3
            r10 = r0[r9]
            android.widget.ImageView r10 = (android.widget.ImageView) r10
            r11 = 1
            r12 = r0[r11]
            androidx.constraintlayout.widget.ConstraintLayout r12 = (androidx.constraintlayout.widget.ConstraintLayout) r12
            r13 = 5
            r14 = r0[r13]
            android.view.View r14 = (android.view.View) r14
            r15 = 4
            r16 = r0[r15]
            android.view.View r16 = (android.view.View) r16
            r17 = 9
            r17 = r0[r17]
            com.apple.android.music.common.views.CustomTextView r17 = (com.apple.android.music.common.views.CustomTextView) r17
            r18 = 0
            r18 = r0[r18]
            android.widget.FrameLayout r18 = (android.widget.FrameLayout) r18
            r19 = r5
            r5 = 8
            r20 = r0[r5]
            com.apple.android.music.common.views.CustomTextView r20 = (com.apple.android.music.common.views.CustomTextView) r20
            r21 = 14
            r21 = r0[r21]
            com.apple.android.music.common.views.MaxFontScaleLinearLayout r21 = (com.apple.android.music.common.views.MaxFontScaleLinearLayout) r21
            r21 = 11
            r21 = r0[r21]
            android.widget.ImageView r21 = (android.widget.ImageView) r21
            r5 = 7
            r22 = r0[r5]
            com.apple.android.music.player.NowPlayingContentView r22 = (com.apple.android.music.player.NowPlayingContentView) r22
            r23 = 13
            r0 = r0[r23]
            androidx.cardview.widget.CardView r0 = (androidx.cardview.widget.CardView) r0
            r23 = r5
            r5 = 0
            r24 = r15
            r15 = 0
            r1 = r4
            r4 = r7
            r6 = r8
            r7 = r10
            r8 = r12
            r9 = r14
            r10 = r16
            r11 = r17
            r12 = r18
            r3 = r19
            r13 = r20
            r14 = r21
            r16 = r22
            r17 = r0
            r0 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r3 = -1
            r0.f71640D0 = r3
            java.lang.Class<q8.kb> r1 = p338q8.InterfaceC5979kb.class
            r0.k(r1)
            android.widget.ImageView r1 = r0.f71354X
            r3 = 0
            r1.setTag(r3)
            android.widget.ImageView r1 = r0.f71355Y
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f71357a0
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
            r0.f71641v0 = r1
            U8.b r1 = new U8.b
            r2 = 6
            r1.<init>(r0, r2)
            r0.f71642w0 = r1
            U8.b r1 = new U8.b
            r2 = 3
            r1.<init>(r0, r2)
            r0.f71643x0 = r1
            U8.b r1 = new U8.b
            r2 = 7
            r1.<init>(r0, r2)
            r0.f71644y0 = r1
            U8.b r1 = new U8.b
            r2 = 4
            r1.<init>(r0, r2)
            r0.f71645z0 = r1
            U8.b r1 = new U8.b
            r2 = 8
            r1.<init>(r0, r2)
            r0.f71637A0 = r1
            U8.b r1 = new U8.b
            r2 = 5
            r1.<init>(r0, r2)
            r0.f71638B0 = r1
            U8.b r1 = new U8.b
            r2 = 1
            r1.<init>(r0, r2)
            r0.f71639C0 = r1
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
            long r4 = r3.f71640D0     // Catch: java.lang.Throwable -> L18
            r1 = 4
            long r4 = r4 | r1
            r3.f71640D0 = r4     // Catch: java.lang.Throwable -> L18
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
            long r4 = r3.f71640D0     // Catch: java.lang.Throwable -> L29
            r1 = 2
            long r4 = r4 | r1
            r3.f71640D0 = r4     // Catch: java.lang.Throwable -> L29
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
            long r4 = r3.f71640D0     // Catch: java.lang.Throwable -> L3a
            r1 = 2048(0x800, double:1.012E-320)
            long r4 = r4 | r1
            r3.f71640D0 = r4     // Catch: java.lang.Throwable -> L3a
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
            long r4 = r3.f71640D0     // Catch: java.lang.Throwable -> L4b
            r1 = 4096(0x1000, double:2.0237E-320)
            long r4 = r4 | r1
            r3.f71640D0 = r4     // Catch: java.lang.Throwable -> L4b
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
            long r4 = r3.f71640D0     // Catch: java.lang.Throwable -> L5c
            r1 = 8192(0x2000, double:4.0474E-320)
            long r4 = r4 | r1
            r3.f71640D0 = r4     // Catch: java.lang.Throwable -> L5c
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
            long r4 = r3.f71640D0     // Catch: java.lang.Throwable -> L6d
            r1 = 1
            long r4 = r4 | r1
            r3.f71640D0 = r4     // Catch: java.lang.Throwable -> L6d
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
            long r4 = r3.f71640D0     // Catch: java.lang.Throwable -> L7e
            r1 = 512(0x200, double:2.53E-321)
            long r4 = r4 | r1
            r3.f71640D0 = r4     // Catch: java.lang.Throwable -> L7e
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
            long r4 = r3.f71640D0     // Catch: java.lang.Throwable -> L8f
            r1 = 1024(0x400, double:5.06E-321)
            long r4 = r4 | r1
            r3.f71640D0 = r4     // Catch: java.lang.Throwable -> L8f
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
            switch(r3) {
                case 1: goto L44;
                case 2: goto L3;
                case 3: goto L3c;
                case 4: goto L32;
                case 5: goto L28;
                case 6: goto L1e;
                case 7: goto L16;
                case 8: goto L4;
                default: goto L3;
            }
        L3:
            goto L4b
        L4:
            com.apple.android.music.player.e1 r2 = r1.f71369m0
            com.apple.android.music.model.CollectionItemView r3 = r1.f71371o0
            com.apple.android.music.model.PlaybackItem r0 = r1.f71370n0
            if (r2 == 0) goto L4b
            android.view.View r1 = r1.f30564d
            android.content.Context r1 = r1.getContext()
            r2.B0(r1, r0, r3)
            return
        L16:
            com.apple.android.music.player.e1 r1 = r1.f71369m0
            if (r1 == 0) goto L4b
            r1.h(r2)
            return
        L1e:
            com.apple.android.music.player.e1 r2 = r1.f71369m0
            com.apple.android.music.model.PlaybackItem r1 = r1.f71370n0
            if (r2 == 0) goto L4b
            r2.C0(r1)
            return
        L28:
            com.apple.android.music.player.e1 r2 = r1.f71369m0
            com.apple.android.music.model.PlaybackItem r1 = r1.f71370n0
            if (r2 == 0) goto L4b
            r2.D0(r1)
            return
        L32:
            com.apple.android.music.player.e1 r2 = r1.f71369m0
            com.apple.android.music.model.PlaybackItem r1 = r1.f71370n0
            if (r2 == 0) goto L4b
            r2.E0(r1)
            return
        L3c:
            com.apple.android.music.player.e1 r1 = r1.f71369m0
            if (r1 == 0) goto L4b
            r1.h(r2)
            return
        L44:
            com.apple.android.music.player.e1 r1 = r1.f71369m0
            if (r1 == 0) goto L4b
            r1.z0()
        L4b:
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
            r67 = this;
            r1 = r67
            monitor-enter(r67)
            long r2 = r1.f71640D0     // Catch: java.lang.Throwable -> L476
            r4 = 0
            r1.f71640D0 = r4     // Catch: java.lang.Throwable -> L476
            monitor-exit(r67)     // Catch: java.lang.Throwable -> L476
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
            r23 = 1378689810432(0x14100510000, double:6.81163271606E-312)
        L53:
            long r2 = r2 | r23
            goto L5e
        L56:
            r23 = 689344905216(0xa080288000, double:3.40581635803E-312)
            goto L53
        L5c:
            r22 = r16
        L5e:
            r23 = 30759(0x7827, double:1.5197E-319)
            long r23 = r2 & r23
            int r5 = (r23 > r17 ? 1 : (r23 == r17 ? 0 : -1))
            r23 = 33554432(0x2000000, double:1.6578092E-316)
            r25 = 18434(0x4802, double:9.1076E-320)
            r27 = 28674(0x7002, double:1.4167E-319)
            r29 = 68719476736(0x1000000000, double:3.39519326554E-313)
            r31 = 16418(0x4022, double:8.1116E-320)
            r33 = 16386(0x4002, double:8.096E-320)
            r35 = 0
            if (r5 == 0) goto L122
            long r36 = r2 & r31
            int r5 = (r36 > r17 ? 1 : (r36 == r17 ? 0 : -1))
            if (r5 == 0) goto L9c
            if (r10 == 0) goto L85
            java.lang.String r36 = r10.getArtistName()
            goto L87
        L85:
            r36 = r35
        L87:
            boolean r37 = android.text.TextUtils.isEmpty(r36)
            r38 = r37 ^ 1
            if (r5 == 0) goto La0
            if (r37 != 0) goto L94
            long r2 = r2 | r29
            goto La0
        L94:
            r39 = 34359738368(0x800000000, double:1.69759663277E-313)
            long r2 = r2 | r39
            goto La0
        L9c:
            r38 = r16
            r36 = r35
        La0:
            long r39 = r2 & r27
            int r5 = (r39 > r17 ? 1 : (r39 == r17 ? 0 : -1))
            if (r5 == 0) goto Lb1
            if (r10 == 0) goto Lb1
            boolean r5 = r10.isExplicit()
            java.lang.String r37 = r10.getTitle()
            goto Lb5
        Lb1:
            r5 = r16
            r37 = r35
        Lb5:
            long r39 = r2 & r25
            int r39 = (r39 > r17 ? 1 : (r39 == r17 ? 0 : -1))
            if (r39 == 0) goto Lc2
            if (r10 == 0) goto Lc2
            java.lang.String r39 = r10.getImageUrl()
            goto Lc4
        Lc2:
            r39 = r35
        Lc4:
            long r40 = r2 & r33
            int r40 = (r40 > r17 ? 1 : (r40 == r17 ? 0 : -1))
            if (r40 == 0) goto L119
            if (r10 == 0) goto Ld5
            java.lang.String r41 = r10.getId()
            java.lang.String r42 = r10.getArtworkBGColor()
            goto Ld9
        Ld5:
            r41 = r35
            r42 = r41
        Ld9:
            if (r41 == 0) goto Le0
            r41 = r21
        Ldd:
            r43 = r14
            goto Le3
        Le0:
            r41 = r16
            goto Ldd
        Le3:
            int r14 = com.apple.android.music.utils.F.o(r42)
            if (r40 == 0) goto Lf3
            if (r41 == 0) goto Lf1
            r45 = 67108864(0x4000000, double:3.3156184E-316)
            long r2 = r2 | r45
            goto Lf3
        Lf1:
            long r2 = r2 | r23
        Lf3:
            r15 = -1
            if (r14 == r15) goto Lf9
            r14 = r21
            goto Lfb
        Lf9:
            r14 = r16
        Lfb:
            long r45 = r2 & r33
            int r15 = (r45 > r17 ? 1 : (r45 == r17 ? 0 : -1))
            if (r15 == 0) goto L10a
            if (r14 == 0) goto L113
            r45 = 17179869184(0x400000000, double:8.487983164E-314)
        L108:
            long r2 = r2 | r45
        L10a:
            r15 = r36
            r65 = r2
            r2 = r37
            r36 = r65
            goto L134
        L113:
            r45 = 8589934592(0x200000000, double:4.243991582E-314)
            goto L108
        L119:
            r43 = r14
            r14 = r16
            r41 = r14
            r42 = r35
            goto L10a
        L122:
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
        L134:
            r45 = 16400(0x4010, double:8.1027E-320)
            long r47 = r36 & r45
            int r3 = (r47 > r17 ? 1 : (r47 == r17 ? 0 : -1))
            if (r3 == 0) goto L151
            if (r7 != 0) goto L141
            r40 = r21
            goto L143
        L141:
            r40 = r16
        L143:
            if (r3 == 0) goto L153
            if (r40 == 0) goto L14d
            r47 = 1073741824(0x40000000, double:5.304989477E-315)
        L14a:
            long r36 = r36 | r47
            goto L153
        L14d:
            r47 = 536870912(0x20000000, double:2.65249474E-315)
            goto L14a
        L151:
            r40 = r16
        L153:
            r47 = 16416(0x4020, double:8.1106E-320)
            long r49 = r36 & r47
            int r3 = (r49 > r17 ? 1 : (r49 == r17 ? 0 : -1))
            r49 = 8
            r50 = 8388608(0x800000, double:4.144523E-317)
            r52 = 16777216(0x1000000, double:8.289046E-317)
            if (r3 == 0) goto L178
            boolean r54 = android.text.TextUtils.isEmpty(r8)
            if (r3 == 0) goto L170
            if (r54 == 0) goto L16e
            long r36 = r36 | r52
            goto L170
        L16e:
            long r36 = r36 | r50
        L170:
            if (r54 == 0) goto L175
            r3 = r49
            goto L17c
        L175:
            r3 = r16
            goto L17c
        L178:
            r3 = r16
            r54 = r3
        L17c:
            r55 = 16640(0x4100, double:8.2213E-320)
            long r57 = r36 & r55
            int r57 = (r57 > r17 ? 1 : (r57 == r17 ? 0 : -1))
            if (r57 == 0) goto L199
            if (r12 != 0) goto L189
            r58 = r21
            goto L18b
        L189:
            r58 = r16
        L18b:
            if (r57 == 0) goto L19b
            if (r58 == 0) goto L195
            r59 = 262144(0x40000, double:1.295163E-318)
        L192:
            long r36 = r36 | r59
            goto L19b
        L195:
            r59 = 131072(0x20000, double:6.4758E-319)
            goto L192
        L199:
            r58 = r16
        L19b:
            long r59 = r36 & r19
            int r57 = (r59 > r17 ? 1 : (r59 == r17 ? 0 : -1))
            if (r57 == 0) goto L242
            r57 = r6
            if (r22 == 0) goto L1b5
            android.widget.ImageView r6 = r1.f71365i0
            android.content.Context r6 = r6.getContext()
            r60 = r7
            r7 = 2131100610(0x7f0603c2, float:1.7813606E38)
            android.content.res.ColorStateList r6 = p235l2.a.b(r6, r7)
            goto L1bc
        L1b5:
            r60 = r7
            r7 = 2131100610(0x7f0603c2, float:1.7813606E38)
            r6 = r57
        L1bc:
            if (r22 == 0) goto L1ce
            android.widget.ImageView r7 = r1.f71358b0
            android.content.Context r7 = r7.getContext()
            r61 = r6
            r6 = 2131100610(0x7f0603c2, float:1.7813606E38)
            android.content.res.ColorStateList r7 = p235l2.a.b(r7, r6)
            goto L1d3
        L1ce:
            r61 = r6
            r6 = r7
            r7 = r57
        L1d3:
            if (r22 == 0) goto L1e5
            android.widget.ImageView r6 = r1.f71354X
            android.content.Context r6 = r6.getContext()
            r62 = r7
            r7 = 2131100610(0x7f0603c2, float:1.7813606E38)
            android.content.res.ColorStateList r6 = p235l2.a.b(r6, r7)
            goto L1ea
        L1e5:
            r62 = r7
            r7 = r6
            r6 = r57
        L1ea:
            if (r22 == 0) goto L1fc
            android.widget.ImageView r7 = r1.f71355Y
            android.content.Context r7 = r7.getContext()
            r63 = r6
            r6 = 2131100610(0x7f0603c2, float:1.7813606E38)
            android.content.res.ColorStateList r7 = p235l2.a.b(r7, r6)
            goto L201
        L1fc:
            r63 = r6
            r6 = r7
            r7 = r57
        L201:
            if (r22 == 0) goto L213
            android.view.View r6 = r1.f71360d0
            android.content.Context r6 = r6.getContext()
            r64 = r7
            r7 = 2131100610(0x7f0603c2, float:1.7813606E38)
            android.content.res.ColorStateList r6 = p235l2.a.b(r6, r7)
            goto L218
        L213:
            r64 = r7
            r7 = r6
            r6 = r57
        L218:
            if (r22 == 0) goto L22a
            android.view.View r7 = r1.f71361e0
            android.content.Context r7 = r7.getContext()
            r22 = r6
            r6 = 2131100610(0x7f0603c2, float:1.7813606E38)
            android.content.res.ColorStateList r6 = p235l2.a.b(r7, r6)
            goto L22e
        L22a:
            r22 = r6
            r6 = r57
        L22e:
            r57 = r12
            r59 = r14
            r7 = r22
            r12 = r63
            r14 = r64
            r22 = r8
            r8 = r6
            r6 = r61
            r61 = r3
            r3 = r62
            goto L253
        L242:
            r60 = r7
            r61 = r3
            r22 = r8
            r57 = r12
            r59 = r14
            r3 = r35
            r6 = r3
            r7 = r6
            r8 = r7
            r12 = r8
            r14 = r12
        L253:
            long r23 = r36 & r23
            int r23 = (r23 > r17 ? 1 : (r23 == r17 ? 0 : -1))
            if (r23 == 0) goto L269
            if (r10 == 0) goto L260
            long r23 = r10.getPersistentId()
            goto L262
        L260:
            r23 = r17
        L262:
            int r23 = (r23 > r17 ? 1 : (r23 == r17 ? 0 : -1))
            if (r23 == 0) goto L269
            r23 = r21
            goto L26b
        L269:
            r23 = r16
        L26b:
            long r62 = r36 & r55
            int r24 = (r62 > r17 ? 1 : (r62 == r17 ? 0 : -1))
            if (r24 == 0) goto L28a
            if (r58 == 0) goto L281
            r24 = r11
            com.apple.android.music.common.views.CustomTextView r11 = r1.f71362f0
            r58 = r5
            r5 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r5 = androidx.databinding.ViewDataBinding.p(r11, r5)
            goto L290
        L281:
            r58 = r5
            r24 = r11
            int r5 = r57.intValue()
            goto L290
        L28a:
            r58 = r5
            r24 = r11
            r5 = r16
        L290:
            long r29 = r36 & r29
            int r11 = (r29 > r17 ? 1 : (r29 == r17 ? 0 : -1))
            if (r11 == 0) goto L2a7
            boolean r54 = android.text.TextUtils.isEmpty(r22)
            long r29 = r36 & r47
            int r11 = (r29 > r17 ? 1 : (r29 == r17 ? 0 : -1))
            if (r11 == 0) goto L2a7
            if (r54 == 0) goto L2a5
            long r36 = r36 | r52
            goto L2a7
        L2a5:
            long r36 = r36 | r50
        L2a7:
            long r29 = r36 & r45
            int r11 = (r29 > r17 ? 1 : (r29 == r17 ? 0 : -1))
            if (r11 == 0) goto L2c2
            if (r40 == 0) goto L2bb
            com.apple.android.music.common.views.CustomTextView r11 = r1.f71357a0
            r22 = r2
            r2 = 2131100658(0x7f0603f2, float:1.7813704E38)
            int r2 = androidx.databinding.ViewDataBinding.p(r11, r2)
            goto L2c6
        L2bb:
            r22 = r2
            int r2 = r60.intValue()
            goto L2c6
        L2c2:
            r22 = r2
            r2 = r16
        L2c6:
            long r29 = r36 & r33
            int r11 = (r29 > r17 ? 1 : (r29 == r17 ? 0 : -1))
            if (r11 == 0) goto L2ed
            if (r59 == 0) goto L2d5
            r30 = r5
            r29 = r11
            r35 = r42
            goto L2f1
        L2d5:
            r29 = r11
            com.apple.android.music.player.NowPlayingContentView r11 = r1.f71367k0
            r30 = r5
            r5 = 2131099694(0x7f06002e, float:1.7811748E38)
            int r5 = androidx.databinding.ViewDataBinding.p(r11, r5)
            r11 = r4
            long r4 = (long) r5
            java.lang.String r4 = com.apple.android.music.utils.F.j(r4)
            r35 = r4
        L2ea:
            r4 = r35
            goto L2f3
        L2ed:
            r30 = r5
            r29 = r11
        L2f1:
            r11 = r4
            goto L2ea
        L2f3:
            if (r29 == 0) goto L2fd
            if (r41 == 0) goto L2f8
            goto L2fa
        L2f8:
            r21 = r23
        L2fa:
            r5 = r21
            goto L2ff
        L2fd:
            r5 = r16
        L2ff:
            long r40 = r36 & r31
            int r21 = (r40 > r17 ? 1 : (r40 == r17 ? 0 : -1))
            if (r21 == 0) goto L31d
            if (r38 == 0) goto L308
            goto L30a
        L308:
            r54 = r16
        L30a:
            if (r21 == 0) goto L318
            if (r54 == 0) goto L314
            r40 = 268435456(0x10000000, double:1.32624737E-315)
        L311:
            long r36 = r36 | r40
            goto L318
        L314:
            r40 = 134217728(0x8000000, double:6.63123685E-316)
            goto L311
        L318:
            if (r54 == 0) goto L31b
            goto L31d
        L31b:
            r16 = r49
        L31d:
            r21 = r11
            r11 = r16
            r40 = 16384(0x4000, double:8.095E-320)
            long r40 = r36 & r40
            int r16 = (r40 > r17 ? 1 : (r40 == r17 ? 0 : -1))
            if (r16 == 0) goto L36a
            r16 = r13
            android.widget.ImageView r13 = r1.f71354X
            r23 = r9
            U8.b r9 = r1.f71644y0
            r13.setOnClickListener(r9)
            android.widget.ImageView r9 = r1.f71355Y
            U8.b r13 = r1.f71643x0
            r9.setOnClickListener(r13)
            android.widget.ImageView r9 = r1.f71358b0
            U8.b r13 = r1.f71645z0
            r9.setOnClickListener(r13)
            androidx.constraintlayout.widget.ConstraintLayout r9 = r1.f71359c0
            U8.b r13 = r1.f71639C0
            r9.setOnClickListener(r13)
            androidx.constraintlayout.widget.ConstraintLayout r9 = r1.f71359c0
            U8.c r13 = r1.f71641v0
            r9.setOnLongClickListener(r13)
            android.view.View r9 = r1.f71360d0
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            U8.b r13 = r1.f71642w0
            r9.setOnClickListener(r13)
            android.view.View r9 = r1.f71361e0
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            U8.b r13 = r1.f71638B0
            r9.setOnClickListener(r13)
            android.widget.ImageView r9 = r1.f71365i0
            U8.b r13 = r1.f71637A0
            r9.setOnClickListener(r13)
            goto L36e
        L36a:
            r23 = r9
            r16 = r13
        L36e:
            long r19 = r36 & r19
            int r9 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
            if (r9 == 0) goto L39c
            int r9 = androidx.databinding.ViewDataBinding.f30553L
            r13 = 21
            if (r9 < r13) goto L39c
            android.widget.ImageView r9 = r1.f71354X
            r9.setImageTintList(r12)
            android.widget.ImageView r9 = r1.f71355Y
            r9.setImageTintList(r14)
            android.widget.ImageView r9 = r1.f71358b0
            r9.setImageTintList(r3)
            android.view.View r3 = r1.f71360d0
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            r3.setImageTintList(r7)
            android.view.View r3 = r1.f71361e0
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            r3.setImageTintList(r8)
            android.widget.ImageView r3 = r1.f71365i0
            r3.setImageTintList(r6)
        L39c:
            r6 = 16385(0x4001, double:8.0953E-320)
            long r6 = r36 & r6
            int r3 = (r6 > r17 ? 1 : (r6 == r17 ? 0 : -1))
            if (r3 == 0) goto L3ae
            android.widget.ImageView r3 = r1.f71354X
            com.apple.android.music.player.e1.I0(r3, r0)
            android.widget.ImageView r3 = r1.f71355Y
            com.apple.android.music.player.e1.J0(r3, r0)
        L3ae:
            long r6 = r36 & r45
            int r3 = (r6 > r17 ? 1 : (r6 == r17 ? 0 : -1))
            if (r3 == 0) goto L3b9
            com.apple.android.music.common.views.CustomTextView r3 = r1.f71357a0
            r3.setTextColor(r2)
        L3b9:
            long r2 = r36 & r33
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r2 == 0) goto L3d0
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71357a0
            I2.e.a(r2, r15)
            android.view.View r2 = r1.f71361e0
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r2.setEnabled(r5)
            com.apple.android.music.player.NowPlayingContentView r2 = r1.f71367k0
            r2.setBackgroundColor(r4)
        L3d0:
            long r2 = r36 & r31
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r2 == 0) goto L3db
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71357a0
            r2.setVisibility(r11)
        L3db:
            r2 = 16391(0x4007, double:8.098E-320)
            long r2 = r36 & r2
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r2 == 0) goto L401
            androidx.databinding.f r2 = r1.f30570k
            q8.kb r2 = r2.o()
            android.widget.ImageView r3 = r1.f71358b0
            com.apple.android.music.player.E0 r2 = (com.apple.android.music.player.E0) r2
            r4 = r23
            r2.Q(r3, r0, r10, r4)
            androidx.databinding.f r2 = r1.f30570k
            q8.kb r2 = r2.o()
            android.view.View r3 = r1.f71360d0
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            com.apple.android.music.player.E0 r2 = (com.apple.android.music.player.E0) r2
            r2.Q(r3, r0, r10, r4)
        L401:
            long r2 = r36 & r43
            int r0 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r0 == 0) goto L412
            android.view.View r0 = r1.f71361e0
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r13 = r16
            r11 = r21
            com.apple.android.music.player.e1.w0(r0, r11, r13)
        L412:
            long r2 = r36 & r55
            int r0 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r0 == 0) goto L41f
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71362f0
            r5 = r30
            r0.setTextColor(r5)
        L41f:
            r2 = 20482(0x5002, double:1.01195E-319)
            long r2 = r36 & r2
            int r0 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r0 == 0) goto L42f
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71362f0
            r2 = r22
            I2.e.a(r0, r2)
            goto L431
        L42f:
            r2 = r22
        L431:
            long r3 = r36 & r27
            int r0 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            if (r0 == 0) goto L43e
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71362f0
            r5 = r58
            p338q8.T1.b(r0, r5, r2)
        L43e:
            r2 = 16448(0x4040, double:8.1264E-320)
            long r2 = r36 & r2
            int r0 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r0 == 0) goto L44d
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71364h0
            r2 = r24
            I2.e.a(r0, r2)
        L44d:
            long r2 = r36 & r47
            int r0 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r0 == 0) goto L45a
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71364h0
            r3 = r61
            r0.setVisibility(r3)
        L45a:
            long r2 = r36 & r25
            int r0 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r0 == 0) goto L475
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
        L475:
            return
        L476:
            r0 = move-exception
            monitor-exit(r67)     // Catch: java.lang.Throwable -> L476
            throw r0
    }

    @Override // p338q8.V9
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 2
            r4.n0(r0, r5)
            r4.f71371o0 = r5
            monitor-enter(r4)
            long r0 = r4.f71640D0     // Catch: java.lang.Throwable -> L18
            r2 = 4
            long r0 = r0 | r2
            r4.f71640D0 = r0     // Catch: java.lang.Throwable -> L18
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
            long r0 = r4.f71640D0     // Catch: java.lang.Throwable -> L18
            r2 = 2
            long r0 = r0 | r2
            r4.f71640D0 = r0     // Catch: java.lang.Throwable -> L18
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
            long r0 = r4.f71640D0     // Catch: java.lang.Throwable -> L14
            r2 = 128(0x80, double:6.3E-322)
            long r0 = r0 | r2
            r4.f71640D0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f71640D0     // Catch: java.lang.Throwable -> L14
            r2 = 256(0x100, double:1.265E-321)
            long r0 = r0 | r2
            r4.f71640D0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f71640D0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f71640D0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f71640D0     // Catch: java.lang.Throwable -> L14
            r2 = 64
            long r0 = r0 | r2
            r4.f71640D0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f71640D0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f71640D0 = r0     // Catch: java.lang.Throwable -> L18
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
            long r0 = r4.f71640D0     // Catch: java.lang.Throwable -> Lc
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
            long r0 = r4.f71640D0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f71640D0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f71640D0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f71640D0 = r0     // Catch: java.lang.Throwable -> L14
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
            r2.f71640D0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
