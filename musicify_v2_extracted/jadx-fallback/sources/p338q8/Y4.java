package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y4 extends p338q8.X4 implements U8.b.a {

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f71613C0 = null;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71614D0 = null;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final U8.b f71615A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public long f71616B0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final U8.b f71617y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final U8.b f71618z0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 23
            r0.<init>(r1)
            p338q8.Y4.f71613C0 = r0
            java.lang.String r1 = "bubble_tip_standard"
            java.lang.String[] r1 = new java.lang.String[]{r1, r1}
            r2 = 9
            r3 = 10
            int[] r2 = new int[]{r2, r3}
            r3 = 2131558738(0x7f0d0152, float:1.87428E38)
            int[] r3 = new int[]{r3, r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            java.lang.String r1 = "constraint_player_media_controls"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 8
            int[] r2 = new int[]{r2}
            r3 = 2131558881(0x7f0d01e1, float:1.874309E38)
            int[] r3 = new int[]{r3}
            r4 = 7
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Y4.f71614D0 = r0
            r1 = 2131362510(0x7f0a02ce, float:1.8344803E38)
            r2 = 11
            r0.put(r1, r2)
            r1 = 2131364682(0x7f0a0b4a, float:1.8349208E38)
            r2 = 12
            r0.put(r1, r2)
            r1 = 2131364551(0x7f0a0ac7, float:1.8348942E38)
            r2 = 13
            r0.put(r1, r2)
            r1 = 2131364152(0x7f0a0938, float:1.8348133E38)
            r2 = 14
            r0.put(r1, r2)
            r1 = 2131363638(0x7f0a0736, float:1.834709E38)
            r2 = 15
            r0.put(r1, r2)
            r1 = 2131364526(0x7f0a0aae, float:1.8348892E38)
            r2 = 16
            r0.put(r1, r2)
            r1 = 2131362491(0x7f0a02bb, float:1.8344764E38)
            r2 = 17
            r0.put(r1, r2)
            r1 = 2131364642(0x7f0a0b22, float:1.8349127E38)
            r2 = 18
            r0.put(r1, r2)
            r1 = 2131364710(0x7f0a0b66, float:1.8349265E38)
            r2 = 19
            r0.put(r1, r2)
            r1 = 2131364711(0x7f0a0b67, float:1.8349267E38)
            r2 = 20
            r0.put(r1, r2)
            r1 = 2131363907(0x7f0a0843, float:1.8347636E38)
            r2 = 21
            r0.put(r1, r2)
            r1 = 2131363625(0x7f0a0729, float:1.8347064E38)
            r2 = 22
            r0.put(r1, r2)
            return
    }

    public Y4(androidx.databinding.f r29, android.view.View r30) {
            r28 = this;
            r2 = r30
            androidx.databinding.ViewDataBinding$f r0 = p338q8.Y4.f71613C0
            android.util.SparseIntArray r1 = p338q8.Y4.f71614D0
            r3 = 23
            r4 = r29
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r4, r2, r3, r0, r1)
            r1 = 0
            r1 = r0[r1]
            r3 = r1
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r1 = 7
            r1 = r0[r1]
            android.widget.FrameLayout r1 = (android.widget.FrameLayout) r1
            r5 = 17
            r5 = r0[r5]
            android.view.View r5 = (android.view.View) r5
            r6 = 11
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r6 = 5
            r6 = r0[r6]
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r7 = 6
            r7 = r0[r7]
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r8 = 22
            r8 = r0[r8]
            android.widget.FrameLayout r8 = (android.widget.FrameLayout) r8
            r9 = 15
            r9 = r0[r9]
            androidx.recyclerview.widget.RecyclerView r9 = (androidx.recyclerview.widget.RecyclerView) r9
            r10 = 1
            r11 = r0[r10]
            com.google.android.material.card.MaterialCardView r11 = (com.google.android.material.card.MaterialCardView) r11
            r12 = 4
            r12 = r0[r12]
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r13 = 3
            r14 = r0[r13]
            com.apple.android.music.common.views.CustomTextView r14 = (com.apple.android.music.common.views.CustomTextView) r14
            r15 = 21
            r15 = r0[r15]
            com.apple.android.music.common.views.CustomTextView r15 = (com.apple.android.music.common.views.CustomTextView) r15
            r16 = 8
            r16 = r0[r16]
            q8.t2 r16 = (p338q8.AbstractC6122t2) r16
            r17 = 14
            r17 = r0[r17]
            com.apple.android.music.common.views.AlphaGradientFrameLayout r17 = (com.apple.android.music.common.views.AlphaGradientFrameLayout) r17
            r18 = 16
            r18 = r0[r18]
            androidx.constraintlayout.widget.Guideline r18 = (androidx.constraintlayout.widget.Guideline) r18
            r19 = 13
            r19 = r0[r19]
            android.widget.LinearLayout r19 = (android.widget.LinearLayout) r19
            r20 = r0
            r0 = 2
            r21 = r20[r0]
            com.apple.android.music.player.PlayerTransitionImageView r21 = (com.apple.android.music.player.PlayerTransitionImageView) r21
            r22 = 10
            r22 = r20[r22]
            q8.T0 r22 = (p338q8.T0) r22
            r23 = 18
            r23 = r20[r23]
            android.widget.ImageView r23 = (android.widget.ImageView) r23
            r24 = 9
            r24 = r20[r24]
            q8.T0 r24 = (p338q8.T0) r24
            r25 = 12
            r25 = r20[r25]
            android.view.TextureView r25 = (android.view.TextureView) r25
            r26 = 19
            r26 = r20[r26]
            com.apple.android.music.common.views.VocalAttenuationControl r26 = (com.apple.android.music.common.views.VocalAttenuationControl) r26
            r27 = 20
            r20 = r20[r27]
            android.view.View r20 = (android.view.View) r20
            r0 = r4
            r4 = r1
            r1 = r0
            r0 = r28
            r10 = r11
            r11 = r12
            r12 = r14
            r13 = r15
            r14 = r16
            r15 = r17
            r16 = r18
            r17 = r19
            r18 = r21
            r19 = r22
            r21 = r24
            r22 = r25
            r24 = r20
            r20 = r23
            r23 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r3 = -1
            r0.f71616B0 = r3
            androidx.constraintlayout.widget.ConstraintLayout r1 = r0.f71498X
            r3 = 0
            r1.setTag(r3)
            android.widget.FrameLayout r1 = r0.f71499Y
            r1.setTag(r3)
            android.widget.ImageView r1 = r0.f71501a0
            r1.setTag(r3)
            android.widget.ImageView r1 = r0.f71502b0
            r1.setTag(r3)
            com.google.android.material.card.MaterialCardView r1 = r0.f71505e0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f71506f0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f71507g0
            r1.setTag(r3)
            q8.t2 r1 = r0.f71509i0
            if (r1 == 0) goto Le3
            r1.l = r0
        Le3:
            com.apple.android.music.player.PlayerTransitionImageView r1 = r0.f71513m0
            r1.setTag(r3)
            q8.T0 r1 = r0.f71514n0
            if (r1 == 0) goto Lee
            r1.l = r0
        Lee:
            q8.T0 r1 = r0.f71516p0
            if (r1 == 0) goto Lf4
            r1.l = r0
        Lf4:
            r1 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r1, r0)
            U8.b r1 = new U8.b
            r2 = 2
            r1.<init>(r0, r2)
            r0.f71617y0 = r1
            U8.b r1 = new U8.b
            r2 = 3
            r1.<init>(r0, r2)
            r0.f71618z0 = r1
            U8.b r1 = new U8.b
            r2 = 1
            r1.<init>(r0, r2)
            r0.f71615A0 = r1
            r0.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L9b
            if (r4 == r0) goto L8a
            r1 = 2
            if (r4 == r1) goto L46
            r1 = 3
            if (r4 == r1) goto L35
            r1 = 4
            if (r4 == r1) goto L24
            r1 = 5
            if (r4 == r1) goto L13
            goto Lac
        L13:
            q8.t2 r6 = (p338q8.AbstractC6122t2) r6
            if (r5 != 0) goto Lac
            monitor-enter(r3)
            long r4 = r3.f71616B0     // Catch: java.lang.Throwable -> L21
            r1 = 32
            long r4 = r4 | r1
            r3.f71616B0 = r4     // Catch: java.lang.Throwable -> L21
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L21
            return r0
        L21:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L21
            throw r4
        L24:
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            if (r5 != 0) goto Lac
            monitor-enter(r3)
            long r4 = r3.f71616B0     // Catch: java.lang.Throwable -> L32
            r1 = 16
            long r4 = r4 | r1
            r3.f71616B0 = r4     // Catch: java.lang.Throwable -> L32
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L32
            return r0
        L32:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L32
            throw r4
        L35:
            q8.T0 r6 = (p338q8.T0) r6
            if (r5 != 0) goto Lac
            monitor-enter(r3)
            long r4 = r3.f71616B0     // Catch: java.lang.Throwable -> L43
            r1 = 8
            long r4 = r4 | r1
            r3.f71616B0 = r4     // Catch: java.lang.Throwable -> L43
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L43
            return r0
        L43:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L43
            throw r4
        L46:
            com.apple.android.music.model.PlaybackItem r6 = (com.apple.android.music.model.PlaybackItem) r6
            if (r5 != 0) goto L57
            monitor-enter(r3)
            long r4 = r3.f71616B0     // Catch: java.lang.Throwable -> L54
            r1 = 4
            long r4 = r4 | r1
            r3.f71616B0 = r4     // Catch: java.lang.Throwable -> L54
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L54
            return r0
        L54:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L54
            throw r4
        L57:
            r4 = 441(0x1b9, float:6.18E-43)
            if (r5 != r4) goto L68
            monitor-enter(r3)
            long r4 = r3.f71616B0     // Catch: java.lang.Throwable -> L65
            r1 = 256(0x100, double:1.265E-321)
            long r4 = r4 | r1
            r3.f71616B0 = r4     // Catch: java.lang.Throwable -> L65
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L65
            return r0
        L65:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L65
            throw r4
        L68:
            r4 = 137(0x89, float:1.92E-43)
            if (r5 != r4) goto L79
            monitor-enter(r3)
            long r4 = r3.f71616B0     // Catch: java.lang.Throwable -> L76
            r1 = 512(0x200, double:2.53E-321)
            long r4 = r4 | r1
            r3.f71616B0 = r4     // Catch: java.lang.Throwable -> L76
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L76
            return r0
        L76:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L76
            throw r4
        L79:
            r4 = 271(0x10f, float:3.8E-43)
            if (r5 != r4) goto Lac
            monitor-enter(r3)
            long r4 = r3.f71616B0     // Catch: java.lang.Throwable -> L87
            r1 = 1024(0x400, double:5.06E-321)
            long r4 = r4 | r1
            r3.f71616B0 = r4     // Catch: java.lang.Throwable -> L87
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L87
            return r0
        L87:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L87
            throw r4
        L8a:
            q8.T0 r6 = (p338q8.T0) r6
            if (r5 != 0) goto Lac
            monitor-enter(r3)
            long r4 = r3.f71616B0     // Catch: java.lang.Throwable -> L98
            r1 = 2
            long r4 = r4 | r1
            r3.f71616B0 = r4     // Catch: java.lang.Throwable -> L98
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L98
            return r0
        L98:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L98
            throw r4
        L9b:
            com.apple.android.music.player.Y0 r6 = (com.apple.android.music.player.Y0) r6
            if (r5 != 0) goto Lac
            monitor-enter(r3)
            long r4 = r3.f71616B0     // Catch: java.lang.Throwable -> La9
            r1 = 1
            long r4 = r4 | r1
            r3.f71616B0 = r4     // Catch: java.lang.Throwable -> La9
            monitor-exit(r3)     // Catch: java.lang.Throwable -> La9
            return r0
        La9:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> La9
            throw r4
        Lac:
            r3 = 0
            return r3
    }

    @Override // U8.b.a
    public final void a(android.view.View r7, int r8) {
            r6 = this;
            r0 = 1
            android.view.View r1 = r6.f30564d
            if (r8 == r0) goto L2a
            r7 = 2
            if (r8 == r7) goto L1c
            r7 = 3
            if (r8 == r7) goto Lc
            goto L3d
        Lc:
            com.apple.android.music.player.e1 r7 = r6.f71520t0
            com.apple.android.music.model.CollectionItemView r8 = r6.f71522v0
            com.apple.android.music.model.PlaybackItem r6 = r6.f71521u0
            if (r7 == 0) goto L3d
            android.content.Context r0 = r1.getContext()
            r7.B0(r0, r6, r8)
            return
        L1c:
            com.apple.android.music.player.e1 r7 = r6.f71520t0
            com.apple.android.music.model.PlaybackItem r6 = r6.f71521u0
            if (r7 == 0) goto L3d
            android.content.Context r8 = r1.getContext()
            r7.A0(r8, r6)
            return
        L2a:
            com.apple.android.music.player.e1 r0 = r6.f71520t0
            com.apple.android.music.model.CollectionItemView r2 = r6.f71522v0
            r8 = r1
            com.apple.android.music.model.PlaybackItem r1 = r6.f71521u0
            java.lang.String r3 = r6.f71524x0
            if (r0 == 0) goto L3d
            android.content.Context r4 = r8.getContext()
            r5 = r7
            r0.G0(r1, r2, r3, r4, r5)
        L3d:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 330(0x14a, float:4.62E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            com.apple.android.music.player.Y0 r4 = (com.apple.android.music.player.Y0) r4
            r2.r0(r4)
            return r1
        Lb:
            r0 = 92
            if (r0 != r3) goto L15
            com.apple.android.music.model.PlaybackItem r4 = (com.apple.android.music.model.PlaybackItem) r4
            r2.p0(r4)
            return r1
        L15:
            r0 = 91
            if (r0 != r3) goto L1f
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r2.o0(r4)
            return r1
        L1f:
            r0 = 95
            if (r0 != r3) goto L29
            com.apple.android.music.player.e1 r4 = (com.apple.android.music.player.e1) r4
            r2.q0(r4)
            return r1
        L29:
            r0 = 21
            if (r0 != r3) goto L33
            java.lang.String r4 = (java.lang.String) r4
            r2.setArtistId(r4)
            return r1
        L33:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r32 = this;
            r1 = r32
            monitor-enter(r32)
            long r2 = r1.f71616B0     // Catch: java.lang.Throwable -> L2ea
            r4 = 0
            r1.f71616B0 = r4     // Catch: java.lang.Throwable -> L2ea
            monitor-exit(r32)     // Catch: java.lang.Throwable -> L2ea
            com.apple.android.music.player.Y0 r0 = r1.f71523w0
            com.apple.android.music.model.PlaybackItem r6 = r1.f71521u0
            com.apple.android.music.model.CollectionItemView r7 = r1.f71522v0
            com.apple.android.music.player.e1 r8 = r1.f71520t0
            r9 = 3844(0xf04, double:1.899E-320)
            long r9 = r9 & r2
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            r14 = 2131165414(0x7f0700e6, float:1.7945044E38)
            r15 = 2052(0x804, double:1.014E-320)
            r17 = r4
            r20 = 0
            if (r9 == 0) goto L12e
            long r21 = r2 & r15
            int r9 = (r21 > r17 ? 1 : (r21 == r17 ? 0 : -1))
            if (r9 == 0) goto L95
            if (r6 == 0) goto L37
            java.lang.String r20 = r6.getArtistName()
            int r21 = r6.getContentType()
            java.lang.String r22 = r6.getArtworkBGColor()
            goto L3d
        L37:
            r20 = 0
            r21 = 0
            r22 = 0
        L3d:
            java.lang.Integer r21 = java.lang.Integer.valueOf(r21)
            boolean r21 = com.apple.android.music.collection.mediaapi.controller.b.c.a(r21)
            r23 = 3076(0xc04, double:1.5197E-320)
            int r10 = com.apple.android.music.utils.F.o(r22)
            if (r9 == 0) goto L59
            if (r21 == 0) goto L55
            r25 = 8396800(0x802000, double:4.1485704E-317)
        L52:
            long r2 = r2 | r25
            goto L59
        L55:
            r25 = 4198400(0x401000, double:2.074285E-317)
            goto L52
        L59:
            if (r21 == 0) goto L5d
            r9 = 0
            goto L5f
        L5d:
            r9 = 8
        L5f:
            if (r21 == 0) goto L71
            android.widget.ImageView r11 = r1.f71502b0
            android.content.res.Resources r11 = r11.getResources()
            r21 = 2820(0xb04, double:1.3933E-320)
            r12 = 2131166742(0x7f070616, float:1.7947738E38)
            float r11 = r11.getDimension(r12)
            goto L7d
        L71:
            r21 = 2820(0xb04, double:1.3933E-320)
            android.widget.ImageView r11 = r1.f71502b0
            android.content.res.Resources r11 = r11.getResources()
            float r11 = r11.getDimension(r14)
        L7d:
            r12 = -1
            if (r10 == r12) goto L82
            r12 = 1
            goto L83
        L82:
            r12 = 0
        L83:
            long r25 = r2 & r15
            int r13 = (r25 > r17 ? 1 : (r25 == r17 ? 0 : -1))
            if (r13 == 0) goto La0
            if (r12 == 0) goto L91
            r25 = 2129920(0x208000, double:1.0523203E-317)
        L8e:
            long r2 = r2 | r25
            goto La0
        L91:
            r25 = 1064960(0x104000, double:5.2616E-318)
            goto L8e
        L95:
            r21 = 2820(0xb04, double:1.3933E-320)
            r23 = 3076(0xc04, double:1.5197E-320)
            r11 = r20
            r9 = 0
            r10 = 0
            r12 = 0
            r20 = 0
        La0:
            long r25 = r2 & r21
            int r13 = (r25 > r17 ? 1 : (r25 == r17 ? 0 : -1))
            if (r13 == 0) goto Lb1
            if (r6 == 0) goto Lb1
            boolean r13 = r6.isExplicit()
            java.lang.String r25 = r6.getTitle()
            goto Lb4
        Lb1:
            r13 = 0
            r25 = 0
        Lb4:
            long r26 = r2 & r23
            int r26 = (r26 > r17 ? 1 : (r26 == r17 ? 0 : -1))
            if (r26 == 0) goto L11f
            if (r6 == 0) goto Lc5
            int r19 = r6.getLikeState()
            r27 = r15
            r15 = r19
            goto Lc8
        Lc5:
            r27 = r15
            r15 = 0
        Lc8:
            r4 = 2
            if (r15 != r4) goto Lcd
            r4 = 1
            goto Lce
        Lcd:
            r4 = 0
        Lce:
            if (r26 == 0) goto Ldc
            if (r4 == 0) goto Ld8
            r29 = 655360(0xa0000, double:3.23791E-318)
        Ld5:
            long r2 = r2 | r29
            goto Ldc
        Ld8:
            r29 = 327680(0x50000, double:1.618954E-318)
            goto Ld5
        Ldc:
            if (r4 == 0) goto Lec
            android.widget.ImageView r15 = r1.f71501a0
            android.content.Context r15 = r15.getContext()
            r14 = 2131232248(0x7f0805f8, float:1.80806E38)
            android.graphics.drawable.Drawable r14 = Bj.a.f(r15, r14)
            goto Lf9
        Lec:
            android.widget.ImageView r14 = r1.f71501a0
            android.content.Context r14 = r14.getContext()
            r15 = 2131232247(0x7f0805f7, float:1.8080598E38)
            android.graphics.drawable.Drawable r14 = Bj.a.f(r14, r15)
        Lf9:
            if (r4 == 0) goto L109
            android.widget.ImageView r4 = r1.f71501a0
            android.content.res.Resources r4 = r4.getResources()
            r15 = 2132020078(0x7f140b6e, float:1.9678509E38)
        L104:
            java.lang.String r4 = r4.getString(r15)
            goto L113
        L109:
            android.widget.ImageView r4 = r1.f71501a0
            android.content.res.Resources r4 = r4.getResources()
            r15 = 2132018520(0x7f140558, float:1.9675349E38)
            goto L104
        L113:
            r31 = r11
            r15 = r13
            r11 = r9
            r13 = r12
            r9 = r25
            r12 = r10
            r10 = r4
            r4 = r20
            goto L13e
        L11f:
            r27 = r15
            r31 = r11
            r15 = r13
            r4 = r20
            r14 = 0
            r11 = r9
            r13 = r12
            r9 = r25
            r12 = r10
            r10 = 0
            goto L13e
        L12e:
            r27 = r15
            r21 = 2820(0xb04, double:1.3933E-320)
            r23 = 3076(0xc04, double:1.5197E-320)
            r31 = r20
            r4 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
        L13e:
            r19 = 2064(0x810, double:1.0198E-320)
            long r19 = r2 & r19
            int r19 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
            r29 = 2112(0x840, double:1.0435E-320)
            long r29 = r2 & r29
            int r20 = (r29 > r17 ? 1 : (r29 == r17 ? 0 : -1))
            long r27 = r2 & r27
            int r25 = (r27 > r17 ? 1 : (r27 == r17 ? 0 : -1))
            if (r25 == 0) goto L169
            r5 = 2131099694(0x7f06002e, float:1.7811748E38)
            r28 = r2
            if (r13 == 0) goto L159
            r2 = r12
            goto L15f
        L159:
            com.apple.android.music.player.PlayerTransitionImageView r2 = r1.f71513m0
            int r2 = androidx.databinding.ViewDataBinding.p(r2, r5)
        L15f:
            if (r13 == 0) goto L162
            goto L16d
        L162:
            com.google.android.material.card.MaterialCardView r3 = r1.f71505e0
            int r12 = androidx.databinding.ViewDataBinding.p(r3, r5)
            goto L16d
        L169:
            r28 = r2
            r2 = 0
            r12 = 0
        L16d:
            long r23 = r28 & r23
            int r3 = (r23 > r17 ? 1 : (r23 == r17 ? 0 : -1))
            if (r3 == 0) goto L182
            int r3 = androidx.databinding.ViewDataBinding.f30553L
            r5 = 4
            if (r3 < r5) goto L17d
            android.widget.ImageView r3 = r1.f71501a0
            r3.setContentDescription(r10)
        L17d:
            android.widget.ImageView r3 = r1.f71501a0
            r3.setImageDrawable(r14)
        L182:
            r13 = 2048(0x800, double:1.012E-320)
            long r13 = r28 & r13
            int r3 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
            if (r3 == 0) goto L280
            android.widget.ImageView r3 = r1.f71501a0
            U8.b r5 = r1.f71617y0
            r3.setOnClickListener(r5)
            android.widget.ImageView r3 = r1.f71502b0
            U8.b r5 = r1.f71618z0
            r3.setOnClickListener(r5)
            com.apple.android.music.common.views.CustomTextView r3 = r1.f71506f0
            U8.b r5 = r1.f71615A0
            r3.setOnClickListener(r5)
            com.apple.android.music.player.PlayerTransitionImageView r3 = r1.f71513m0
            r5 = 0
            r3.setDefaultBackgroundVisible(r5)
            q8.T0 r3 = r1.f71514n0
            android.view.View r5 = r1.f30564d
            android.content.res.Resources r5 = r5.getResources()
            r10 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r5 = r5.getDimension(r10)
            r3.o0(r5)
            q8.T0 r3 = r1.f71514n0
            android.view.View r5 = r1.f30564d
            android.content.res.Resources r5 = r5.getResources()
            r10 = 2131166696(0x7f0705e8, float:1.7947645E38)
            float r5 = r5.getDimension(r10)
            r3.v0(r5)
            q8.T0 r3 = r1.f71514n0
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            r3.u0(r5)
            q8.T0 r3 = r1.f71514n0
            r13 = 1
            r3.A0(r13)
            q8.T0 r3 = r1.f71514n0
            android.view.View r13 = r1.f30564d
            android.content.res.Resources r13 = r13.getResources()
            r14 = 2132017790(0x7f14027e, float:1.9673868E38)
            java.lang.String r13 = r13.getString(r14)
            r3.setTitle(r13)
            q8.T0 r3 = r1.f71514n0
            android.view.View r13 = r1.f30564d
            android.content.res.Resources r13 = r13.getResources()
            r14 = 2132017789(0x7f14027d, float:1.9673866E38)
            java.lang.String r13 = r13.getString(r14)
            r3.w0(r13)
            q8.T0 r3 = r1.f71516p0
            android.view.View r13 = r1.f30564d
            android.content.res.Resources r13 = r13.getResources()
            r14 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r13 = r13.getDimension(r14)
            r3.o0(r13)
            q8.T0 r3 = r1.f71516p0
            android.view.View r13 = r1.f30564d
            android.content.res.Resources r13 = r13.getResources()
            float r10 = r13.getDimension(r10)
            r3.v0(r10)
            q8.T0 r3 = r1.f71516p0
            r3.u0(r5)
            q8.T0 r3 = r1.f71516p0
            r13 = 1
            r3.A0(r13)
            q8.T0 r3 = r1.f71516p0
            android.view.View r5 = r1.f30564d
            android.content.res.Resources r5 = r5.getResources()
            r10 = 2131166713(0x7f0705f9, float:1.794768E38)
            float r5 = r5.getDimension(r10)
            r3.s0(r5)
            q8.T0 r3 = r1.f71516p0
            android.view.View r5 = r1.f30564d
            android.content.res.Resources r5 = r5.getResources()
            r10 = 2131166712(0x7f0705f8, float:1.7947677E38)
            float r5 = r5.getDimension(r10)
            r3.p0(r5)
            q8.T0 r3 = r1.f71516p0
            android.view.View r5 = r1.f30564d
            android.content.Context r5 = r5.getContext()
            r10 = 2131231974(0x7f0804e6, float:1.8080044E38)
            android.graphics.drawable.Drawable r5 = Bj.a.f(r5, r10)
            r3.q0(r5)
            q8.T0 r3 = r1.f71516p0
            android.view.View r5 = r1.f30564d
            android.content.res.Resources r5 = r5.getResources()
            r10 = 2132017794(0x7f140282, float:1.9673876E38)
            java.lang.String r5 = r5.getString(r10)
            r3.setTitle(r5)
            q8.T0 r3 = r1.f71516p0
            android.view.View r5 = r1.f30564d
            android.content.res.Resources r5 = r5.getResources()
            r10 = 2132017793(0x7f140281, float:1.9673874E38)
            java.lang.String r5 = r5.getString(r10)
            r3.w0(r5)
        L280:
            if (r25 == 0) goto L2a7
            android.widget.ImageView r3 = r1.f71501a0
            r3.setVisibility(r11)
            android.widget.ImageView r3 = r1.f71502b0
            r11 = r31
            I2.f.e(r3, r11)
            com.google.android.material.card.MaterialCardView r3 = r1.f71505e0
            r3.setCardBackgroundColor(r12)
            com.apple.android.music.common.views.CustomTextView r3 = r1.f71506f0
            I2.e.a(r3, r4)
            q8.t2 r3 = r1.f71509i0
            r3.p0(r6)
            com.apple.android.music.player.PlayerTransitionImageView r3 = r1.f71513m0
            android.graphics.drawable.ColorDrawable r4 = new android.graphics.drawable.ColorDrawable
            r4.<init>(r2)
            r3.setBackground(r4)
        L2a7:
            r2 = 2308(0x904, double:1.1403E-320)
            long r2 = r28 & r2
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r2 == 0) goto L2b4
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71507g0
            I2.e.a(r2, r9)
        L2b4:
            long r2 = r28 & r21
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r2 == 0) goto L2bf
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71507g0
            p338q8.T1.b(r2, r15, r9)
        L2bf:
            if (r19 == 0) goto L2c6
            q8.t2 r2 = r1.f71509i0
            r2.o0(r7)
        L2c6:
            if (r20 == 0) goto L2cd
            q8.t2 r2 = r1.f71509i0
            r2.q0(r8)
        L2cd:
            r2 = 2049(0x801, double:1.0123E-320)
            long r2 = r28 & r2
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r2 == 0) goto L2da
            q8.t2 r2 = r1.f71509i0
            r2.w0(r0)
        L2da:
            q8.t2 r0 = r1.f71509i0
            r0.m()
            q8.T0 r0 = r1.f71516p0
            r0.m()
            q8.T0 r0 = r1.f71514n0
            r0.m()
            return
        L2ea:
            r0 = move-exception
            monitor-exit(r32)     // Catch: java.lang.Throwable -> L2ea
            throw r0
    }

    @Override // p338q8.X4
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 4
            r4.n0(r0, r5)
            r4.f71522v0 = r5
            monitor-enter(r4)
            long r0 = r4.f71616B0     // Catch: java.lang.Throwable -> L18
            r2 = 16
            long r0 = r0 | r2
            r4.f71616B0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.X4
    public final void p0(com.apple.android.music.model.PlaybackItem r5) {
            r4 = this;
            r0 = 2
            r4.n0(r0, r5)
            r4.f71521u0 = r5
            monitor-enter(r4)
            long r0 = r4.f71616B0     // Catch: java.lang.Throwable -> L18
            r2 = 4
            long r0 = r0 | r2
            r4.f71616B0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.X4
    public final void q0(com.apple.android.music.player.e1 r5) {
            r4 = this;
            r4.f71520t0 = r5
            monitor-enter(r4)
            long r0 = r4.f71616B0     // Catch: java.lang.Throwable -> L14
            r2 = 64
            long r0 = r0 | r2
            r4.f71616B0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.X4
    public final void r0(com.apple.android.music.player.Y0 r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f71523w0 = r5
            monitor-enter(r4)
            long r0 = r4.f71616B0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f71616B0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.X4
    public final void setArtistId(java.lang.String r5) {
            r4 = this;
            r4.f71524x0 = r5
            monitor-enter(r4)
            long r0 = r4.f71616B0     // Catch: java.lang.Throwable -> L14
            r2 = 128(0x80, double:6.3E-322)
            long r0 = r0 | r2
            r4.f71616B0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 21
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71616B0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L2c
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.t2 r0 = r4.f71509i0
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.T0 r0 = r4.f71516p0
            boolean r0 = r0.v()
            if (r0 == 0) goto L21
            return r1
        L21:
            q8.T0 r4 = r4.f71514n0
            boolean r4 = r4.v()
            if (r4 == 0) goto L2a
            return r1
        L2a:
            r4 = 0
            return r4
        L2c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 2048(0x800, double:1.012E-320)
            r2.f71616B0 = r0     // Catch: java.lang.Throwable -> L19
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            q8.t2 r0 = r2.f71509i0
            r0.x()
            q8.T0 r0 = r2.f71516p0
            r0.x()
            q8.T0 r0 = r2.f71514n0
            r0.x()
            r2.b0()
            return
        L19:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            throw r0
    }
}
