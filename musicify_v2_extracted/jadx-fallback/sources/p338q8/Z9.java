package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z9 extends p338q8.V9 implements U8.b.a, U8.c.a {

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71721G0 = null;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final U8.c f71722A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final U8.b f71723B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public final U8.b f71724C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public final U8.b f71725D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public final U8.b f71726E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public long f71727F0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final U8.b f71728v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final U8.b f71729w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final U8.b f71730x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final U8.b f71731y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final U8.b f71732z0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Z9.f71721G0 = r0
            r1 = 2131362226(0x7f0a01b2, float:1.8344227E38)
            r2 = 14
            r0.put(r1, r2)
            r1 = 2131364683(0x7f0a0b4b, float:1.834921E38)
            r2 = 15
            r0.put(r1, r2)
            r1 = 2131363735(0x7f0a0797, float:1.8347287E38)
            r2 = 16
            r0.put(r1, r2)
            return
    }

    public Z9(androidx.databinding.f r27, android.view.View r28) {
            r26 = this;
            r2 = r28
            android.util.SparseIntArray r0 = p338q8.Z9.f71721G0
            r1 = 17
            r3 = 0
            r4 = r27
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r4, r2, r1, r3, r0)
            r1 = 6
            r5 = r0[r1]
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r6 = 2
            r7 = r0[r6]
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r8 = 14
            r8 = r0[r8]
            androidx.constraintlayout.widget.ConstraintLayout r8 = (androidx.constraintlayout.widget.ConstraintLayout) r8
            r8 = 12
            r8 = r0[r8]
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            r9 = 10
            r10 = r0[r9]
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r11 = 3
            r12 = r0[r11]
            android.widget.ImageView r12 = (android.widget.ImageView) r12
            r13 = 1
            r14 = r0[r13]
            androidx.constraintlayout.widget.ConstraintLayout r14 = (androidx.constraintlayout.widget.ConstraintLayout) r14
            r15 = 5
            r16 = r0[r15]
            android.view.View r16 = (android.view.View) r16
            r17 = r0
            r0 = 4
            r18 = r17[r0]
            android.view.View r18 = (android.view.View) r18
            r0 = 9
            r19 = r17[r0]
            com.apple.android.music.common.views.CustomTextView r19 = (com.apple.android.music.common.views.CustomTextView) r19
            r20 = 0
            r20 = r17[r20]
            android.widget.FrameLayout r20 = (android.widget.FrameLayout) r20
            r0 = 8
            r21 = r17[r0]
            com.apple.android.music.common.views.CustomTextView r21 = (com.apple.android.music.common.views.CustomTextView) r21
            r22 = 16
            r22 = r17[r22]
            com.apple.android.music.common.views.MaxFontScaleLinearLayout r22 = (com.apple.android.music.common.views.MaxFontScaleLinearLayout) r22
            r22 = 11
            r22 = r17[r22]
            android.widget.ImageView r22 = (android.widget.ImageView) r22
            r23 = 13
            r23 = r17[r23]
            android.widget.ImageView r23 = (android.widget.ImageView) r23
            r0 = 7
            r24 = r17[r0]
            com.apple.android.music.player.NowPlayingContentView r24 = (com.apple.android.music.player.NowPlayingContentView) r24
            r25 = 15
            r17 = r17[r25]
            androidx.cardview.widget.CardView r17 = (androidx.cardview.widget.CardView) r17
            r0 = r26
            r1 = r4
            r3 = r5
            r4 = r7
            r5 = r8
            r6 = r10
            r7 = r12
            r8 = r14
            r9 = r16
            r10 = r18
            r11 = r19
            r12 = r20
            r13 = r21
            r14 = r22
            r15 = r23
            r16 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r3 = -1
            r0.f71727F0 = r3
            java.lang.Class<q8.kb> r1 = p338q8.InterfaceC5979kb.class
            r0.k(r1)
            android.widget.ImageView r1 = r0.f71354X
            r3 = 0
            r1.setTag(r3)
            android.widget.ImageView r1 = r0.f71355Y
            r1.setTag(r3)
            android.widget.ImageView r1 = r0.f71356Z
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
            android.widget.ImageView r1 = r0.f71366j0
            r1.setTag(r3)
            com.apple.android.music.player.NowPlayingContentView r1 = r0.f71367k0
            r1.setTag(r3)
            r1 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r1, r0)
            U8.b r1 = new U8.b
            r2 = 8
            r1.<init>(r0, r2)
            r0.f71728v0 = r1
            U8.b r1 = new U8.b
            r2 = 9
            r1.<init>(r0, r2)
            r0.f71729w0 = r1
            U8.b r1 = new U8.b
            r2 = 6
            r1.<init>(r0, r2)
            r0.f71730x0 = r1
            U8.b r1 = new U8.b
            r2 = 1
            r1.<init>(r0, r2)
            r0.f71731y0 = r1
            U8.b r1 = new U8.b
            r2 = 7
            r1.<init>(r0, r2)
            r0.f71732z0 = r1
            U8.c r1 = new U8.c
            r2 = 2
            r1.<init>(r0, r2)
            r0.f71722A0 = r1
            U8.b r1 = new U8.b
            r2 = 4
            r1.<init>(r0, r2)
            r0.f71723B0 = r1
            U8.b r1 = new U8.b
            r2 = 5
            r1.<init>(r0, r2)
            r0.f71724C0 = r1
            U8.b r1 = new U8.b
            r2 = 10
            r1.<init>(r0, r2)
            r0.f71725D0 = r1
            U8.b r1 = new U8.b
            r2 = 3
            r1.<init>(r0, r2)
            r0.f71726E0 = r1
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
            long r4 = r3.f71727F0     // Catch: java.lang.Throwable -> L18
            r1 = 4
            long r4 = r4 | r1
            r3.f71727F0 = r4     // Catch: java.lang.Throwable -> L18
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
            long r4 = r3.f71727F0     // Catch: java.lang.Throwable -> L29
            r1 = 2
            long r4 = r4 | r1
            r3.f71727F0 = r4     // Catch: java.lang.Throwable -> L29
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
            long r4 = r3.f71727F0     // Catch: java.lang.Throwable -> L3a
            r1 = 2048(0x800, double:1.012E-320)
            long r4 = r4 | r1
            r3.f71727F0 = r4     // Catch: java.lang.Throwable -> L3a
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
            long r4 = r3.f71727F0     // Catch: java.lang.Throwable -> L4b
            r1 = 4096(0x1000, double:2.0237E-320)
            long r4 = r4 | r1
            r3.f71727F0 = r4     // Catch: java.lang.Throwable -> L4b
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
            long r4 = r3.f71727F0     // Catch: java.lang.Throwable -> L5c
            r1 = 8192(0x2000, double:4.0474E-320)
            long r4 = r4 | r1
            r3.f71727F0 = r4     // Catch: java.lang.Throwable -> L5c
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
            long r4 = r3.f71727F0     // Catch: java.lang.Throwable -> L6d
            r1 = 1
            long r4 = r4 | r1
            r3.f71727F0 = r4     // Catch: java.lang.Throwable -> L6d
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
            long r4 = r3.f71727F0     // Catch: java.lang.Throwable -> L7e
            r1 = 512(0x200, double:2.53E-321)
            long r4 = r4 | r1
            r3.f71727F0 = r4     // Catch: java.lang.Throwable -> L7e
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
            long r4 = r3.f71727F0     // Catch: java.lang.Throwable -> L8f
            r1 = 1024(0x400, double:5.06E-321)
            long r4 = r4 | r1
            r3.f71727F0 = r4     // Catch: java.lang.Throwable -> L8f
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
            android.view.View r0 = r1.f30564d
            switch(r3) {
                case 1: goto L68;
                case 2: goto L5;
                case 3: goto L60;
                case 4: goto L56;
                case 5: goto L4c;
                case 6: goto L42;
                case 7: goto L3a;
                case 8: goto L2a;
                case 9: goto L18;
                case 10: goto L6;
                default: goto L5;
            }
        L5:
            goto L6f
        L6:
            com.apple.android.music.player.e1 r1 = r1.f71369m0
            if (r1 == 0) goto L6f
            android.content.Context r1 = r0.getContext()
            com.apple.android.music.common.fragment.MusicContentFragment r1 = com.apple.android.music.player.e1.x0(r1)
            if (r1 == 0) goto L6f
            r1.p1()
            return
        L18:
            com.apple.android.music.player.e1 r1 = r1.f71369m0
            if (r1 == 0) goto L6f
            android.content.Context r1 = r0.getContext()
            com.apple.android.music.common.fragment.MusicContentFragment r1 = com.apple.android.music.player.e1.x0(r1)
            if (r1 == 0) goto L6f
            r1.o1()
            return
        L2a:
            com.apple.android.music.player.e1 r2 = r1.f71369m0
            com.apple.android.music.model.CollectionItemView r3 = r1.f71371o0
            com.apple.android.music.model.PlaybackItem r1 = r1.f71370n0
            if (r2 == 0) goto L6f
            android.content.Context r0 = r0.getContext()
            r2.B0(r0, r1, r3)
            return
        L3a:
            com.apple.android.music.player.e1 r1 = r1.f71369m0
            if (r1 == 0) goto L6f
            r1.h(r2)
            return
        L42:
            com.apple.android.music.player.e1 r2 = r1.f71369m0
            com.apple.android.music.model.PlaybackItem r1 = r1.f71370n0
            if (r2 == 0) goto L6f
            r2.C0(r1)
            return
        L4c:
            com.apple.android.music.player.e1 r2 = r1.f71369m0
            com.apple.android.music.model.PlaybackItem r1 = r1.f71370n0
            if (r2 == 0) goto L6f
            r2.D0(r1)
            return
        L56:
            com.apple.android.music.player.e1 r2 = r1.f71369m0
            com.apple.android.music.model.PlaybackItem r1 = r1.f71370n0
            if (r2 == 0) goto L6f
            r2.E0(r1)
            return
        L60:
            com.apple.android.music.player.e1 r1 = r1.f71369m0
            if (r1 == 0) goto L6f
            r1.h(r2)
            return
        L68:
            com.apple.android.music.player.e1 r1 = r1.f71369m0
            if (r1 == 0) goto L6f
            r1.z0()
        L6f:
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
            r0 = 369(0x171, float:5.17E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.Integer r4 = (java.lang.Integer) r4
            r2.v0(r4)
            return r1
        Lb:
            r0 = 306(0x132, float:4.29E-43)
            if (r0 != r3) goto L15
            java.lang.String r4 = (java.lang.String) r4
            r2.s0(r4)
            return r1
        L15:
            r0 = 307(0x133, float:4.3E-43)
            if (r0 != r3) goto L1f
            java.lang.String r4 = (java.lang.String) r4
            r2.t0(r4)
            return r1
        L1f:
            r0 = 267(0x10b, float:3.74E-43)
            if (r0 != r3) goto L29
            java.lang.Integer r4 = (java.lang.Integer) r4
            r2.r0(r4)
            return r1
        L29:
            r0 = 330(0x14a, float:4.62E-43)
            if (r0 != r3) goto L33
            com.apple.android.music.player.Y0 r4 = (com.apple.android.music.player.Y0) r4
            r2.u0(r4)
            return r1
        L33:
            r0 = 453(0x1c5, float:6.35E-43)
            if (r0 != r3) goto L3d
            android.content.res.ColorStateList r4 = (android.content.res.ColorStateList) r4
            r2.w0(r4)
            return r1
        L3d:
            r0 = 92
            if (r0 != r3) goto L47
            com.apple.android.music.model.PlaybackItem r4 = (com.apple.android.music.model.PlaybackItem) r4
            r2.p0(r4)
            return r1
        L47:
            r0 = 91
            if (r0 != r3) goto L51
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r2.o0(r4)
            return r1
        L51:
            r0 = 95
            if (r0 != r3) goto L5b
            com.apple.android.music.player.e1 r4 = (com.apple.android.music.player.e1) r4
            r2.q0(r4)
            return r1
        L5b:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r71 = this;
            r1 = r71
            monitor-enter(r71)
            long r2 = r1.f71727F0     // Catch: java.lang.Throwable -> L588
            r4 = 0
            r1.f71727F0 = r4     // Catch: java.lang.Throwable -> L588
            monitor-exit(r71)     // Catch: java.lang.Throwable -> L588
            java.lang.Integer r0 = r1.f71376t0
            java.lang.String r6 = r1.f71373q0
            java.lang.String r7 = r1.f71374r0
            java.lang.Integer r8 = r1.f71375s0
            com.apple.android.music.player.Y0 r9 = r1.f71372p0
            android.content.res.ColorStateList r10 = r1.f71377u0
            com.apple.android.music.model.PlaybackItem r14 = r1.f71370n0
            com.apple.android.music.model.CollectionItemView r11 = r1.f71371o0
            r12 = 16392(0x4008, double:8.0987E-320)
            long r15 = r2 & r12
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r16 = 0
            r17 = 1
            if (r15 == 0) goto L3f
            if (r0 != 0) goto L2b
            r18 = r17
            goto L2d
        L2b:
            r18 = r16
        L2d:
            if (r15 == 0) goto L41
            if (r18 == 0) goto L39
            r19 = 70368744177664(0x400000000000, double:3.4766779039175E-310)
        L36:
            long r2 = r2 | r19
            goto L41
        L39:
            r19 = 35184372088832(0x200000000000, double:1.73833895195875E-310)
            goto L36
        L3f:
            r18 = r16
        L41:
            r19 = 16400(0x4010, double:8.1027E-320)
            long r21 = r2 & r19
            int r15 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            r21 = 8
            r22 = 549755813888(0x8000000000, double:2.716154612436E-312)
            r24 = 1099511627776(0x10000000000, double:5.43230922487E-312)
            if (r15 == 0) goto L6a
            boolean r26 = android.text.TextUtils.isEmpty(r6)
            if (r15 == 0) goto L62
            if (r26 == 0) goto L60
            long r2 = r2 | r24
            goto L62
        L60:
            long r2 = r2 | r22
        L62:
            if (r26 == 0) goto L67
            r15 = r21
            goto L6e
        L67:
            r15 = r16
            goto L6e
        L6a:
            r15 = r16
            r26 = r15
        L6e:
            r27 = 16448(0x4040, double:8.1264E-320)
            long r29 = r2 & r27
            int r29 = (r29 > r4 ? 1 : (r29 == r4 ? 0 : -1))
            if (r29 == 0) goto L8f
            if (r8 != 0) goto L7b
            r30 = r17
            goto L7d
        L7b:
            r30 = r16
        L7d:
            if (r29 == 0) goto L91
            if (r30 == 0) goto L89
            r31 = 68719476736(0x1000000000, double:3.39519326554E-313)
        L86:
            long r2 = r2 | r31
            goto L91
        L89:
            r31 = 34359738368(0x800000000, double:1.69759663277E-313)
            goto L86
        L8f:
            r30 = r16
        L91:
            r31 = 17927(0x4607, double:8.857E-320)
            long r31 = r2 & r31
            int r29 = (r31 > r4 ? 1 : (r31 == r4 ? 0 : -1))
            r31 = 17921(0x4601, double:8.854E-320)
            if (r29 == 0) goto Laa
            long r33 = r2 & r31
            int r29 = (r33 > r4 ? 1 : (r33 == r4 ? 0 : -1))
            if (r29 == 0) goto Laa
            if (r9 == 0) goto Laa
            r33 = r4
            int r4 = r9.f46307d
            boolean r5 = r9.f46304a
            goto Laf
        Laa:
            r33 = r4
            r4 = r16
            r5 = r4
        Laf:
            r35 = 16512(0x4080, double:8.158E-320)
            long r37 = r2 & r35
            int r29 = (r37 > r33 ? 1 : (r37 == r33 ? 0 : -1))
            if (r29 == 0) goto Ld0
            if (r10 != 0) goto Lbc
            r37 = r17
            goto Lbe
        Lbc:
            r37 = r16
        Lbe:
            if (r29 == 0) goto Ld2
            if (r37 == 0) goto Lca
            r38 = 276242432000(0x4051550000, double:1.36481895575E-312)
        Lc7:
            long r2 = r2 | r38
            goto Ld2
        Lca:
            r38 = 138121216000(0x2028aa8000, double:6.82409477874E-313)
            goto Lc7
        Ld0:
            r37 = r16
        Ld2:
            r38 = 30743(0x7817, double:1.5189E-319)
            long r38 = r2 & r38
            int r29 = (r38 > r33 ? 1 : (r38 == r33 ? 0 : -1))
            r38 = 18434(0x4802, double:9.1076E-320)
            r40 = 28674(0x7002, double:1.4167E-319)
            r42 = 2199023255552(0x20000000000, double:1.086461844974E-311)
            r44 = 67108864(0x4000000, double:3.3156184E-316)
            r46 = 16402(0x4012, double:8.1037E-320)
            r48 = 16386(0x4002, double:8.096E-320)
            r50 = 0
            if (r29 == 0) goto L1a5
            long r51 = r2 & r46
            int r29 = (r51 > r33 ? 1 : (r51 == r33 ? 0 : -1))
            if (r29 == 0) goto L10e
            if (r14 == 0) goto Lf9
            java.lang.String r51 = r14.getArtistName()
            goto Lfb
        Lf9:
            r51 = r50
        Lfb:
            boolean r52 = android.text.TextUtils.isEmpty(r51)
            r53 = r52 ^ 1
            if (r29 == 0) goto L112
            if (r52 != 0) goto L108
            long r2 = r2 | r44
            goto L112
        L108:
            r54 = 33554432(0x2000000, double:1.6578092E-316)
            long r2 = r2 | r54
            goto L112
        L10e:
            r53 = r16
            r51 = r50
        L112:
            long r54 = r2 & r48
            int r29 = (r54 > r33 ? 1 : (r54 == r33 ? 0 : -1))
            if (r29 == 0) goto L161
            if (r14 == 0) goto L125
            java.lang.String r52 = r14.getArtworkBGColor()
            java.lang.String r54 = r14.getId()
        L122:
            r55 = r12
            goto L12a
        L125:
            r52 = r50
            r54 = r52
            goto L122
        L12a:
            int r12 = com.apple.android.music.utils.F.o(r52)
            if (r54 == 0) goto L133
            r13 = r17
            goto L135
        L133:
            r13 = r16
        L135:
            if (r29 == 0) goto L140
            if (r13 == 0) goto L143
            r57 = 4398046511104(0x40000000000, double:2.1729236899484E-311)
            long r2 = r2 | r57
        L140:
            r29 = r0
            goto L146
        L143:
            long r2 = r2 | r42
            goto L140
        L146:
            r0 = -1
            if (r12 == r0) goto L14c
            r0 = r17
            goto L14e
        L14c:
            r0 = r16
        L14e:
            long r57 = r2 & r48
            int r12 = (r57 > r33 ? 1 : (r57 == r33 ? 0 : -1))
            if (r12 == 0) goto L16a
            if (r0 == 0) goto L15b
            r57 = 281474976710656(0x1000000000000, double:1.390671161567E-309)
        L158:
            long r2 = r2 | r57
            goto L16a
        L15b:
            r57 = 140737488355328(0x800000000000, double:6.953355807835E-310)
            goto L158
        L161:
            r29 = r0
            r55 = r12
            r0 = r16
            r13 = r0
            r52 = r50
        L16a:
            long r57 = r2 & r40
            int r12 = (r57 > r33 ? 1 : (r57 == r33 ? 0 : -1))
            if (r12 == 0) goto L17b
            if (r14 == 0) goto L17b
            boolean r12 = r14.isExplicit()
            java.lang.String r54 = r14.getTitle()
            goto L17f
        L17b:
            r12 = r16
            r54 = r50
        L17f:
            long r57 = r2 & r38
            int r57 = (r57 > r33 ? 1 : (r57 == r33 ? 0 : -1))
            if (r57 == 0) goto L19a
            if (r14 == 0) goto L19a
            java.lang.String r57 = r14.getImageUrl()
            r58 = r51
            r51 = r0
            r0 = r58
            r69 = r2
            r3 = r57
            r57 = r69
        L197:
            r2 = r54
            goto L1b8
        L19a:
            r57 = r51
            r51 = r0
            r0 = r57
            r57 = r2
            r3 = r50
            goto L197
        L1a5:
            r29 = r0
            r55 = r12
            r57 = r2
            r12 = r16
            r13 = r12
            r51 = r13
            r53 = r51
            r0 = r50
            r2 = r0
            r3 = r2
            r52 = r3
        L1b8:
            long r59 = r57 & r48
            int r54 = (r59 > r33 ? 1 : (r59 == r33 ? 0 : -1))
            r59 = 1125899906842624(0x4000000000000, double:5.562684646268003E-309)
            if (r54 == 0) goto L1df
            if (r54 == 0) goto L1df
            gc.d r54 = p144gc.d.d()
            r61 = r3
            android.view.View r3 = r1.f30564d
            android.content.Context r3 = r3.getContext()
            r54.getClass()
            boolean r3 = p144gc.d.c(r3)
            if (r3 != 0) goto L1da
            long r57 = r57 | r59
            goto L1e1
        L1da:
            r62 = 562949953421312(0x2000000000000, double:2.781342323134E-309)
            long r57 = r57 | r62
            goto L1e1
        L1df:
            r61 = r3
        L1e1:
            long r62 = r57 & r35
            int r3 = (r62 > r33 ? 1 : (r62 == r33 ? 0 : -1))
            if (r3 == 0) goto L2a8
            if (r37 == 0) goto L1f9
            android.widget.ImageView r3 = r1.f71365i0
            android.content.Context r3 = r3.getContext()
            r62 = r6
            r6 = 2131100610(0x7f0603c2, float:1.7813606E38)
            android.content.res.ColorStateList r3 = p235l2.a.b(r3, r6)
            goto L1ff
        L1f9:
            r62 = r6
            r6 = 2131100610(0x7f0603c2, float:1.7813606E38)
            r3 = r10
        L1ff:
            if (r37 == 0) goto L211
            android.widget.ImageView r6 = r1.f71354X
            android.content.Context r6 = r6.getContext()
            r63 = r3
            r3 = 2131100610(0x7f0603c2, float:1.7813606E38)
            android.content.res.ColorStateList r6 = p235l2.a.b(r6, r3)
            goto L215
        L211:
            r63 = r3
            r3 = r6
            r6 = r10
        L215:
            if (r37 == 0) goto L227
            android.widget.ImageView r3 = r1.f71366j0
            android.content.Context r3 = r3.getContext()
            r64 = r6
            r6 = 2131100610(0x7f0603c2, float:1.7813606E38)
            android.content.res.ColorStateList r3 = p235l2.a.b(r3, r6)
            goto L22b
        L227:
            r64 = r6
            r6 = r3
            r3 = r10
        L22b:
            if (r37 == 0) goto L23d
            android.widget.ImageView r6 = r1.f71356Z
            android.content.Context r6 = r6.getContext()
            r65 = r3
            r3 = 2131100610(0x7f0603c2, float:1.7813606E38)
            android.content.res.ColorStateList r6 = p235l2.a.b(r6, r3)
            goto L241
        L23d:
            r65 = r3
            r3 = r6
            r6 = r10
        L241:
            if (r37 == 0) goto L253
            android.widget.ImageView r3 = r1.f71355Y
            android.content.Context r3 = r3.getContext()
            r66 = r6
            r6 = 2131100610(0x7f0603c2, float:1.7813606E38)
            android.content.res.ColorStateList r3 = p235l2.a.b(r3, r6)
            goto L257
        L253:
            r66 = r6
            r6 = r3
            r3 = r10
        L257:
            if (r37 == 0) goto L269
            android.view.View r6 = r1.f71360d0
            android.content.Context r6 = r6.getContext()
            r67 = r3
            r3 = 2131100610(0x7f0603c2, float:1.7813606E38)
            android.content.res.ColorStateList r6 = p235l2.a.b(r6, r3)
            goto L26d
        L269:
            r67 = r3
            r3 = r6
            r6 = r10
        L26d:
            if (r37 == 0) goto L27f
            android.view.View r3 = r1.f71361e0
            android.content.Context r3 = r3.getContext()
            r68 = r6
            r6 = 2131100610(0x7f0603c2, float:1.7813606E38)
            android.content.res.ColorStateList r3 = p235l2.a.b(r3, r6)
            goto L283
        L27f:
            r68 = r6
            r6 = r3
            r3 = r10
        L283:
            if (r37 == 0) goto L28f
            android.widget.ImageView r10 = r1.f71358b0
            android.content.Context r10 = r10.getContext()
            android.content.res.ColorStateList r10 = p235l2.a.b(r10, r6)
        L28f:
            r37 = r8
            r54 = r13
            r13 = r64
            r6 = r65
            r8 = r3
            r64 = r7
            r65 = r12
            r3 = r63
            r7 = r68
            r12 = r10
            r63 = r15
            r15 = r66
            r10 = r67
            goto L2bd
        L2a8:
            r62 = r6
            r64 = r7
            r37 = r8
            r65 = r12
            r54 = r13
            r63 = r15
            r3 = r50
            r6 = r3
            r7 = r6
            r8 = r7
            r10 = r8
            r12 = r10
            r13 = r12
            r15 = r13
        L2bd:
            long r59 = r57 & r59
            int r59 = (r59 > r33 ? 1 : (r59 == r33 ? 0 : -1))
            if (r59 == 0) goto L2ca
            if (r14 == 0) goto L2ca
            boolean r59 = r14.hasOfflineLyrics()
            goto L2cc
        L2ca:
            r59 = r16
        L2cc:
            long r44 = r57 & r44
            int r44 = (r44 > r33 ? 1 : (r44 == r33 ? 0 : -1))
            if (r44 == 0) goto L2e3
            boolean r26 = android.text.TextUtils.isEmpty(r62)
            long r44 = r57 & r19
            int r44 = (r44 > r33 ? 1 : (r44 == r33 ? 0 : -1))
            if (r44 == 0) goto L2e3
            if (r26 == 0) goto L2e1
            long r57 = r57 | r24
            goto L2e3
        L2e1:
            long r57 = r57 | r22
        L2e3:
            long r22 = r57 & r42
            int r22 = (r22 > r33 ? 1 : (r22 == r33 ? 0 : -1))
            if (r22 == 0) goto L2f9
            if (r14 == 0) goto L2f0
            long r22 = r14.getPersistentId()
            goto L2f2
        L2f0:
            r22 = r33
        L2f2:
            int r22 = (r22 > r33 ? 1 : (r22 == r33 ? 0 : -1))
            if (r22 == 0) goto L2f9
            r22 = r17
            goto L2fb
        L2f9:
            r22 = r16
        L2fb:
            long r23 = r57 & r27
            int r23 = (r23 > r33 ? 1 : (r23 == r33 ? 0 : -1))
            if (r23 == 0) goto L318
            r23 = r2
            if (r30 == 0) goto L311
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71362f0
            r24 = r4
            r4 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r2 = androidx.databinding.ViewDataBinding.p(r2, r4)
            goto L31e
        L311:
            r24 = r4
            int r2 = r37.intValue()
            goto L31e
        L318:
            r23 = r2
            r24 = r4
            r2 = r16
        L31e:
            long r42 = r57 & r55
            int r4 = (r42 > r33 ? 1 : (r42 == r33 ? 0 : -1))
            if (r4 == 0) goto L339
            if (r18 == 0) goto L332
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71357a0
            r18 = r2
            r2 = 2131100658(0x7f0603f2, float:1.7813704E38)
            int r2 = androidx.databinding.ViewDataBinding.p(r4, r2)
            goto L33d
        L332:
            r18 = r2
            int r2 = r29.intValue()
            goto L33d
        L339:
            r18 = r2
            r2 = r16
        L33d:
            long r29 = r57 & r48
            int r4 = (r29 > r33 ? 1 : (r29 == r33 ? 0 : -1))
            if (r4 == 0) goto L35f
            if (r51 == 0) goto L34a
            r25 = r5
            r50 = r52
            goto L35c
        L34a:
            com.apple.android.music.player.NowPlayingContentView r4 = r1.f71367k0
            r25 = r5
            r5 = 2131099694(0x7f06002e, float:1.7811748E38)
            int r4 = androidx.databinding.ViewDataBinding.p(r4, r5)
            long r4 = (long) r4
            java.lang.String r4 = com.apple.android.music.utils.F.j(r4)
            r50 = r4
        L35c:
            r4 = r50
            goto L362
        L35f:
            r25 = r5
            goto L35c
        L362:
            long r29 = r57 & r46
            int r5 = (r29 > r33 ? 1 : (r29 == r33 ? 0 : -1))
            if (r5 == 0) goto L386
            if (r53 == 0) goto L36b
            goto L36d
        L36b:
            r26 = r16
        L36d:
            if (r5 == 0) goto L37f
            if (r26 == 0) goto L379
            r29 = 17592186044416(0x100000000000, double:8.691694759794E-311)
        L376:
            long r57 = r57 | r29
            goto L37f
        L379:
            r29 = 8796093022208(0x80000000000, double:4.345847379897E-311)
            goto L376
        L37f:
            if (r26 == 0) goto L383
            r21 = r16
        L383:
            r5 = r21
            goto L388
        L386:
            r5 = r16
        L388:
            long r29 = r57 & r48
            int r21 = (r29 > r33 ? 1 : (r29 == r33 ? 0 : -1))
            r29 = 4294967296(0x100000000, double:2.121995791E-314)
            if (r21 == 0) goto L3ec
            if (r54 == 0) goto L397
            r22 = r17
        L397:
            gc.d r26 = p144gc.d.d()
            r37 = r11
            android.view.View r11 = r1.f30564d
            android.content.Context r11 = r11.getContext()
            r26.getClass()
            boolean r11 = p144gc.d.c(r11)
            if (r11 != 0) goto L3ad
            goto L3af
        L3ad:
            r59 = r16
        L3af:
            if (r21 == 0) goto L3c1
            if (r59 == 0) goto L3bb
            r42 = 17179869184(0x400000000, double:8.487983164E-314)
        L3b8:
            long r57 = r57 | r42
            goto L3c1
        L3bb:
            r42 = 8589934592(0x200000000, double:4.243991582E-314)
            goto L3b8
        L3c1:
            if (r59 == 0) goto L3c4
            goto L3d7
        L3c4:
            gc.d r11 = p144gc.d.d()
            r17 = r11
            android.view.View r11 = r1.f30564d
            android.content.Context r11 = r11.getContext()
            r17.getClass()
            boolean r17 = p144gc.d.c(r11)
        L3d7:
            long r42 = r57 & r48
            int r11 = (r42 > r33 ? 1 : (r42 == r33 ? 0 : -1))
            if (r11 == 0) goto L3e1
            if (r17 == 0) goto L3e4
            long r57 = r57 | r29
        L3e1:
            r11 = r22
            goto L3f2
        L3e4:
            r42 = 2147483648(0x80000000, double:1.0609978955E-314)
            long r57 = r57 | r42
            goto L3e1
        L3ec:
            r37 = r11
            r11 = r16
            r17 = r11
        L3f2:
            long r21 = r57 & r29
            int r21 = (r21 > r33 ? 1 : (r21 == r33 ? 0 : -1))
            if (r21 == 0) goto L3fd
            boolean r21 = com.apple.android.music.player.f1.i(r14)
            goto L3ff
        L3fd:
            r21 = r16
        L3ff:
            long r29 = r57 & r48
            int r22 = (r29 > r33 ? 1 : (r29 == r33 ? 0 : -1))
            if (r22 == 0) goto L409
            if (r17 == 0) goto L409
            r16 = r21
        L409:
            r17 = r14
            r14 = r16
            r29 = 16384(0x4000, double:8.095E-320)
            long r29 = r57 & r29
            int r16 = (r29 > r33 ? 1 : (r29 == r33 ? 0 : -1))
            if (r16 == 0) goto L464
            r16 = r5
            android.widget.ImageView r5 = r1.f71354X
            r21 = r2
            U8.b r2 = r1.f71732z0
            r5.setOnClickListener(r2)
            android.widget.ImageView r2 = r1.f71355Y
            U8.b r5 = r1.f71726E0
            r2.setOnClickListener(r5)
            android.widget.ImageView r2 = r1.f71356Z
            U8.b r5 = r1.f71729w0
            r2.setOnClickListener(r5)
            android.widget.ImageView r2 = r1.f71358b0
            U8.b r5 = r1.f71723B0
            r2.setOnClickListener(r5)
            androidx.constraintlayout.widget.ConstraintLayout r2 = r1.f71359c0
            U8.b r5 = r1.f71731y0
            r2.setOnClickListener(r5)
            androidx.constraintlayout.widget.ConstraintLayout r2 = r1.f71359c0
            U8.c r5 = r1.f71722A0
            r2.setOnLongClickListener(r5)
            android.view.View r2 = r1.f71360d0
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            U8.b r5 = r1.f71730x0
            r2.setOnClickListener(r5)
            android.view.View r2 = r1.f71361e0
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            U8.b r5 = r1.f71724C0
            r2.setOnClickListener(r5)
            android.widget.ImageView r2 = r1.f71365i0
            U8.b r5 = r1.f71728v0
            r2.setOnClickListener(r5)
            android.widget.ImageView r2 = r1.f71366j0
            U8.b r5 = r1.f71725D0
            r2.setOnClickListener(r5)
            goto L468
        L464:
            r21 = r2
            r16 = r5
        L468:
            long r29 = r57 & r35
            int r2 = (r29 > r33 ? 1 : (r29 == r33 ? 0 : -1))
            if (r2 == 0) goto L4a0
            int r2 = androidx.databinding.ViewDataBinding.f30553L
            r5 = 21
            if (r2 < r5) goto L4a0
            android.widget.ImageView r2 = r1.f71354X
            r2.setImageTintList(r13)
            android.widget.ImageView r2 = r1.f71355Y
            r2.setImageTintList(r10)
            android.widget.ImageView r2 = r1.f71356Z
            r2.setImageTintList(r15)
            android.widget.ImageView r2 = r1.f71358b0
            r2.setImageTintList(r12)
            android.view.View r2 = r1.f71360d0
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r2.setImageTintList(r7)
            android.view.View r2 = r1.f71361e0
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r2.setImageTintList(r8)
            android.widget.ImageView r2 = r1.f71365i0
            r2.setImageTintList(r3)
            android.widget.ImageView r2 = r1.f71366j0
            r2.setImageTintList(r6)
        L4a0:
            r2 = 16385(0x4001, double:8.0953E-320)
            long r2 = r57 & r2
            int r2 = (r2 > r33 ? 1 : (r2 == r33 ? 0 : -1))
            if (r2 == 0) goto L4b2
            android.widget.ImageView r2 = r1.f71354X
            com.apple.android.music.player.e1.I0(r2, r9)
            android.widget.ImageView r2 = r1.f71355Y
            com.apple.android.music.player.e1.J0(r2, r9)
        L4b2:
            if (r22 == 0) goto L4ca
            android.widget.ImageView r2 = r1.f71356Z
            r2.setEnabled(r14)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71357a0
            I2.e.a(r2, r0)
            android.view.View r0 = r1.f71361e0
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r0.setEnabled(r11)
            com.apple.android.music.player.NowPlayingContentView r0 = r1.f71367k0
            r0.setBackgroundColor(r4)
        L4ca:
            long r2 = r57 & r55
            int r0 = (r2 > r33 ? 1 : (r2 == r33 ? 0 : -1))
            if (r0 == 0) goto L4d7
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71357a0
            r2 = r21
            r0.setTextColor(r2)
        L4d7:
            long r2 = r57 & r46
            int r0 = (r2 > r33 ? 1 : (r2 == r33 ? 0 : -1))
            if (r0 == 0) goto L4e4
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71357a0
            r2 = r16
            r0.setVisibility(r2)
        L4e4:
            r2 = 16391(0x4007, double:8.098E-320)
            long r2 = r57 & r2
            int r0 = (r2 > r33 ? 1 : (r2 == r33 ? 0 : -1))
            if (r0 == 0) goto L50d
            androidx.databinding.f r0 = r1.f30570k
            q8.kb r0 = r0.o()
            android.widget.ImageView r2 = r1.f71358b0
            com.apple.android.music.player.E0 r0 = (com.apple.android.music.player.E0) r0
            r14 = r17
            r3 = r37
            r0.Q(r2, r9, r14, r3)
            androidx.databinding.f r0 = r1.f30570k
            q8.kb r0 = r0.o()
            android.view.View r2 = r1.f71360d0
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            com.apple.android.music.player.E0 r0 = (com.apple.android.music.player.E0) r0
            r0.Q(r2, r9, r14, r3)
            goto L50f
        L50d:
            r14 = r17
        L50f:
            long r2 = r57 & r31
            int r0 = (r2 > r33 ? 1 : (r2 == r33 ? 0 : -1))
            if (r0 == 0) goto L520
            android.view.View r0 = r1.f71361e0
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r4 = r24
            r5 = r25
            com.apple.android.music.player.e1.w0(r0, r5, r4)
        L520:
            long r2 = r57 & r27
            int r0 = (r2 > r33 ? 1 : (r2 == r33 ? 0 : -1))
            if (r0 == 0) goto L52d
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71362f0
            r2 = r18
            r0.setTextColor(r2)
        L52d:
            r2 = 20482(0x5002, double:1.01195E-319)
            long r2 = r57 & r2
            int r0 = (r2 > r33 ? 1 : (r2 == r33 ? 0 : -1))
            if (r0 == 0) goto L53d
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71362f0
            r2 = r23
            I2.e.a(r0, r2)
            goto L53f
        L53d:
            r2 = r23
        L53f:
            long r3 = r57 & r40
            int r0 = (r3 > r33 ? 1 : (r3 == r33 ? 0 : -1))
            if (r0 == 0) goto L54c
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71362f0
            r12 = r65
            p338q8.T1.b(r0, r12, r2)
        L54c:
            r2 = 16416(0x4020, double:8.1106E-320)
            long r2 = r57 & r2
            int r0 = (r2 > r33 ? 1 : (r2 == r33 ? 0 : -1))
            if (r0 == 0) goto L55b
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71364h0
            r2 = r64
            I2.e.a(r0, r2)
        L55b:
            long r2 = r57 & r19
            int r0 = (r2 > r33 ? 1 : (r2 == r33 ? 0 : -1))
            if (r0 == 0) goto L568
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71364h0
            r15 = r63
            r0.setVisibility(r15)
        L568:
            long r2 = r57 & r38
            int r0 = (r2 > r33 ? 1 : (r2 == r33 ? 0 : -1))
            if (r0 == 0) goto L587
            androidx.databinding.f r0 = r1.f30570k
            r11 = r0
            q8.w0 r11 = (p338q8.InterfaceC6171w0) r11
            com.apple.android.music.player.NowPlayingContentView r12 = r1.f71367k0
            r18 = 0
            r19 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r20 = 0
            r21 = 0
            r13 = r61
            p338q8.G0.m(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
        L587:
            return
        L588:
            r0 = move-exception
            monitor-exit(r71)     // Catch: java.lang.Throwable -> L588
            throw r0
    }

    @Override // p338q8.V9
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 2
            r4.n0(r0, r5)
            r4.f71371o0 = r5
            monitor-enter(r4)
            long r0 = r4.f71727F0     // Catch: java.lang.Throwable -> L18
            r2 = 4
            long r0 = r0 | r2
            r4.f71727F0 = r0     // Catch: java.lang.Throwable -> L18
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
            long r0 = r4.f71727F0     // Catch: java.lang.Throwable -> L18
            r2 = 2
            long r0 = r0 | r2
            r4.f71727F0 = r0     // Catch: java.lang.Throwable -> L18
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
            long r0 = r4.f71727F0     // Catch: java.lang.Throwable -> L14
            r2 = 256(0x100, double:1.265E-321)
            long r0 = r0 | r2
            r4.f71727F0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f71727F0     // Catch: java.lang.Throwable -> L14
            r2 = 64
            long r0 = r0 | r2
            r4.f71727F0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f71727F0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f71727F0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f71727F0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f71727F0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f71727F0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f71727F0 = r0     // Catch: java.lang.Throwable -> L18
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
            long r0 = r4.f71727F0     // Catch: java.lang.Throwable -> Lc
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
            long r0 = r4.f71727F0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f71727F0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f71727F0     // Catch: java.lang.Throwable -> L14
            r2 = 128(0x80, double:6.3E-322)
            long r0 = r0 | r2
            r4.f71727F0 = r0     // Catch: java.lang.Throwable -> L14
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
            r2.f71727F0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
