package p338q8;

/* JADX INFO: renamed from: q8.c5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5838c5 extends p338q8.AbstractC5821b5 implements U8.b.a {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f71988q0 = null;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71989r0 = null;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final U8.b f71990m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final U8.b f71991n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final U8.b f71992o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f71993p0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 17
            r0.<init>(r1)
            p338q8.C5838c5.f71988q0 = r0
            java.lang.String r1 = "layout_player_buttons"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 8
            int[] r2 = new int[]{r2}
            r3 = 2131559407(0x7f0d03ef, float:1.8744157E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            java.lang.String r1 = "constraint_player_media_controls"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 9
            int[] r2 = new int[]{r2}
            r3 = 2131558881(0x7f0d01e1, float:1.874309E38)
            int[] r3 = new int[]{r3}
            r4 = 7
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5838c5.f71989r0 = r0
            r1 = 2131362510(0x7f0a02ce, float:1.8344803E38)
            r2 = 10
            r0.put(r1, r2)
            r1 = 2131364682(0x7f0a0b4a, float:1.8349208E38)
            r2 = 11
            r0.put(r1, r2)
            r1 = 2131364551(0x7f0a0ac7, float:1.8348942E38)
            r2 = 12
            r0.put(r1, r2)
            r1 = 2131364439(0x7f0a0a57, float:1.8348715E38)
            r2 = 13
            r0.put(r1, r2)
            r1 = 2131364440(0x7f0a0a58, float:1.8348717E38)
            r2 = 14
            r0.put(r1, r2)
            r1 = 2131364152(0x7f0a0938, float:1.8348133E38)
            r2 = 15
            r0.put(r1, r2)
            r1 = 2131364121(0x7f0a0919, float:1.834807E38)
            r2 = 16
            r0.put(r1, r2)
            return
    }

    public C5838c5(androidx.databinding.f r18, android.view.View r19) {
            r17 = this;
            r2 = r19
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5838c5.f71988q0
            android.util.SparseIntArray r1 = p338q8.C5838c5.f71989r0
            r3 = 17
            r4 = r18
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r4, r2, r3, r0, r1)
            r1 = 0
            r1 = r0[r1]
            r3 = r1
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r1 = 7
            r1 = r0[r1]
            android.widget.FrameLayout r1 = (android.widget.FrameLayout) r1
            r5 = 10
            r5 = r0[r5]
            android.widget.LinearLayout r5 = (android.widget.LinearLayout) r5
            r5 = 5
            r5 = r0[r5]
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r6 = 6
            r6 = r0[r6]
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r7 = 4
            r7 = r0[r7]
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r13 = 3
            r8 = r0[r13]
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r9 = 8
            r9 = r0[r9]
            q8.h8 r9 = (p338q8.AbstractC5926h8) r9
            r10 = 9
            r10 = r0[r10]
            q8.t2 r10 = (p338q8.AbstractC6122t2) r10
            r11 = 16
            r11 = r0[r11]
            androidx.recyclerview.widget.RecyclerView r11 = (androidx.recyclerview.widget.RecyclerView) r11
            r14 = 1
            r11 = r0[r14]
            com.google.android.material.card.MaterialCardView r11 = (com.google.android.material.card.MaterialCardView) r11
            r12 = 15
            r12 = r0[r12]
            com.apple.android.music.common.views.AlphaGradientFrameLayout r12 = (com.apple.android.music.common.views.AlphaGradientFrameLayout) r12
            r12 = 13
            r12 = r0[r12]
            android.widget.FrameLayout r12 = (android.widget.FrameLayout) r12
            r12 = 14
            r12 = r0[r12]
            android.widget.FrameLayout r12 = (android.widget.FrameLayout) r12
            r12 = 12
            r12 = r0[r12]
            android.widget.LinearLayout r12 = (android.widget.LinearLayout) r12
            r15 = 2
            r12 = r0[r15]
            com.apple.android.music.player.PlayerTransitionImageView r12 = (com.apple.android.music.player.PlayerTransitionImageView) r12
            r16 = 11
            r0 = r0[r16]
            android.view.TextureView r0 = (android.view.TextureView) r0
            r0 = r4
            r4 = r1
            r1 = r0
            r0 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r3 = -1
            r0.f71993p0 = r3
            androidx.constraintlayout.widget.ConstraintLayout r1 = r0.f71902X
            r3 = 0
            r1.setTag(r3)
            android.widget.FrameLayout r1 = r0.f71903Y
            r1.setTag(r3)
            android.widget.ImageView r1 = r0.f71904Z
            r1.setTag(r3)
            android.widget.ImageView r1 = r0.f71905a0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f71906b0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f71907c0
            r1.setTag(r3)
            q8.h8 r1 = r0.f71908d0
            if (r1 == 0) goto L9e
            r1.l = r0
        L9e:
            q8.t2 r1 = r0.f71909e0
            if (r1 == 0) goto La4
            r1.l = r0
        La4:
            com.google.android.material.card.MaterialCardView r1 = r0.f71910f0
            r1.setTag(r3)
            com.apple.android.music.player.PlayerTransitionImageView r1 = r0.f71911g0
            r1.setTag(r3)
            r1 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r1, r0)
            U8.b r1 = new U8.b
            r1.<init>(r0, r14)
            r0.f71990m0 = r1
            U8.b r1 = new U8.b
            r1.<init>(r0, r15)
            r0.f71991n0 = r1
            U8.b r1 = new U8.b
            r1.<init>(r0, r13)
            r0.f71992o0 = r1
            r0.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L87
            if (r4 == r0) goto L76
            r1 = 2
            if (r4 == r1) goto L32
            r1 = 3
            if (r4 == r1) goto L21
            r1 = 4
            if (r4 == r1) goto L10
            goto L98
        L10:
            q8.t2 r6 = (p338q8.AbstractC6122t2) r6
            if (r5 != 0) goto L98
            monitor-enter(r3)
            long r4 = r3.f71993p0     // Catch: java.lang.Throwable -> L1e
            r1 = 16
            long r4 = r4 | r1
            r3.f71993p0 = r4     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1e
            return r0
        L1e:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1e
            throw r4
        L21:
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            if (r5 != 0) goto L98
            monitor-enter(r3)
            long r4 = r3.f71993p0     // Catch: java.lang.Throwable -> L2f
            r1 = 8
            long r4 = r4 | r1
            r3.f71993p0 = r4     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2f
            return r0
        L2f:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2f
            throw r4
        L32:
            com.apple.android.music.model.PlaybackItem r6 = (com.apple.android.music.model.PlaybackItem) r6
            if (r5 != 0) goto L43
            monitor-enter(r3)
            long r4 = r3.f71993p0     // Catch: java.lang.Throwable -> L40
            r1 = 4
            long r4 = r4 | r1
            r3.f71993p0 = r4     // Catch: java.lang.Throwable -> L40
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L40
            return r0
        L40:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L40
            throw r4
        L43:
            r4 = 441(0x1b9, float:6.18E-43)
            if (r5 != r4) goto L54
            monitor-enter(r3)
            long r4 = r3.f71993p0     // Catch: java.lang.Throwable -> L51
            r1 = 128(0x80, double:6.3E-322)
            long r4 = r4 | r1
            r3.f71993p0 = r4     // Catch: java.lang.Throwable -> L51
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L51
            return r0
        L51:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L51
            throw r4
        L54:
            r4 = 137(0x89, float:1.92E-43)
            if (r5 != r4) goto L65
            monitor-enter(r3)
            long r4 = r3.f71993p0     // Catch: java.lang.Throwable -> L62
            r1 = 256(0x100, double:1.265E-321)
            long r4 = r4 | r1
            r3.f71993p0 = r4     // Catch: java.lang.Throwable -> L62
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L62
            return r0
        L62:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L62
            throw r4
        L65:
            r4 = 271(0x10f, float:3.8E-43)
            if (r5 != r4) goto L98
            monitor-enter(r3)
            long r4 = r3.f71993p0     // Catch: java.lang.Throwable -> L73
            r1 = 512(0x200, double:2.53E-321)
            long r4 = r4 | r1
            r3.f71993p0 = r4     // Catch: java.lang.Throwable -> L73
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L73
            return r0
        L73:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L73
            throw r4
        L76:
            q8.h8 r6 = (p338q8.AbstractC5926h8) r6
            if (r5 != 0) goto L98
            monitor-enter(r3)
            long r4 = r3.f71993p0     // Catch: java.lang.Throwable -> L84
            r1 = 2
            long r4 = r4 | r1
            r3.f71993p0 = r4     // Catch: java.lang.Throwable -> L84
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L84
            return r0
        L84:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L84
            throw r4
        L87:
            com.apple.android.music.player.Y0 r6 = (com.apple.android.music.player.Y0) r6
            if (r5 != 0) goto L98
            monitor-enter(r3)
            long r4 = r3.f71993p0     // Catch: java.lang.Throwable -> L95
            r1 = 1
            long r4 = r4 | r1
            r3.f71993p0 = r4     // Catch: java.lang.Throwable -> L95
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L95
            return r0
        L95:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L95
            throw r4
        L98:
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
            com.apple.android.music.player.e1 r7 = r6.f71912h0
            com.apple.android.music.model.CollectionItemView r8 = r6.f71914j0
            com.apple.android.music.model.PlaybackItem r6 = r6.f71913i0
            if (r7 == 0) goto L3d
            android.content.Context r0 = r1.getContext()
            r7.B0(r0, r6, r8)
            return
        L1c:
            com.apple.android.music.player.e1 r7 = r6.f71912h0
            com.apple.android.music.model.PlaybackItem r6 = r6.f71913i0
            if (r7 == 0) goto L3d
            android.content.Context r8 = r1.getContext()
            r7.A0(r8, r6)
            return
        L2a:
            com.apple.android.music.player.e1 r0 = r6.f71912h0
            com.apple.android.music.model.CollectionItemView r2 = r6.f71914j0
            r8 = r1
            com.apple.android.music.model.PlaybackItem r1 = r6.f71913i0
            java.lang.String r3 = r6.f71916l0
            if (r0 == 0) goto L3d
            android.content.Context r4 = r8.getContext()
            r5 = r7
            r0.G0(r1, r2, r3, r4, r5)
        L3d:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 0
            r1 = 1
            r2 = 330(0x14a, float:4.62E-43)
            if (r2 != r6) goto L20
            com.apple.android.music.player.Y0 r7 = (com.apple.android.music.player.Y0) r7
            r5.n0(r0, r7)
            r5.f71915k0 = r7
            monitor-enter(r5)
            long r6 = r5.f71993p0     // Catch: java.lang.Throwable -> L1d
            r3 = 1
            long r6 = r6 | r3
            r5.f71993p0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r2 = 92
            if (r2 != r6) goto L3f
            com.apple.android.music.model.PlaybackItem r7 = (com.apple.android.music.model.PlaybackItem) r7
            r6 = 2
            r5.n0(r6, r7)
            r5.f71913i0 = r7
            monitor-enter(r5)
            long r6 = r5.f71993p0     // Catch: java.lang.Throwable -> L3c
            r3 = 4
            long r6 = r6 | r3
            r5.f71993p0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r2 = 91
            if (r2 != r6) goto L5e
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r6 = 3
            r5.n0(r6, r7)
            r5.f71914j0 = r7
            monitor-enter(r5)
            long r6 = r5.f71993p0     // Catch: java.lang.Throwable -> L5b
            r3 = 8
            long r6 = r6 | r3
            r5.f71993p0 = r6     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L5b:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            throw r6
        L5e:
            r2 = 95
            if (r2 != r6) goto L79
            com.apple.android.music.player.e1 r7 = (com.apple.android.music.player.e1) r7
            r5.f71912h0 = r7
            monitor-enter(r5)
            long r6 = r5.f71993p0     // Catch: java.lang.Throwable -> L76
            r3 = 32
            long r6 = r6 | r3
            r5.f71993p0 = r6     // Catch: java.lang.Throwable -> L76
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L76:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            throw r6
        L79:
            r2 = 21
            if (r2 != r6) goto L94
            java.lang.String r7 = (java.lang.String) r7
            r5.f71916l0 = r7
            monitor-enter(r5)
            long r6 = r5.f71993p0     // Catch: java.lang.Throwable -> L91
            r3 = 64
            long r6 = r6 | r3
            r5.f71993p0 = r6     // Catch: java.lang.Throwable -> L91
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L91
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L91:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L91
            throw r6
        L94:
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r30 = this;
            r1 = r30
            monitor-enter(r30)
            long r2 = r1.f71993p0     // Catch: java.lang.Throwable -> L20f
            r4 = 0
            r1.f71993p0 = r4     // Catch: java.lang.Throwable -> L20f
            monitor-exit(r30)     // Catch: java.lang.Throwable -> L20f
            com.apple.android.music.player.Y0 r0 = r1.f71915k0
            com.apple.android.music.model.PlaybackItem r6 = r1.f71913i0
            com.apple.android.music.model.CollectionItemView r7 = r1.f71914j0
            com.apple.android.music.player.e1 r8 = r1.f71912h0
            r9 = 1956(0x7a4, double:9.664E-321)
            long r9 = r9 & r2
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            r10 = 1540(0x604, double:7.61E-321)
            r12 = 1412(0x584, double:6.976E-321)
            r14 = 1028(0x404, double:5.08E-321)
            r16 = 0
            r17 = r4
            if (r9 == 0) goto L117
            long r19 = r2 & r12
            int r9 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
            if (r9 == 0) goto L34
            if (r6 == 0) goto L34
            boolean r9 = r6.isExplicit()
            java.lang.String r19 = r6.getTitle()
            goto L37
        L34:
            r19 = r16
            r9 = 0
        L37:
            long r20 = r2 & r10
            int r20 = (r20 > r17 ? 1 : (r20 == r17 ? 0 : -1))
            r21 = 1
            if (r20 == 0) goto L8e
            if (r6 == 0) goto L4a
            int r22 = r6.getLikeState()
            r5 = r22
        L47:
            r23 = r10
            goto L4c
        L4a:
            r5 = 0
            goto L47
        L4c:
            r10 = 2
            if (r5 != r10) goto L52
            r5 = r21
            goto L53
        L52:
            r5 = 0
        L53:
            if (r20 == 0) goto L60
            if (r5 == 0) goto L5c
            r10 = 1310720(0x140000, double:6.475817E-318)
        L5a:
            long r2 = r2 | r10
            goto L60
        L5c:
            r10 = 655360(0xa0000, double:3.23791E-318)
            goto L5a
        L60:
            android.widget.ImageView r10 = r1.f71904Z
            android.content.Context r10 = r10.getContext()
            if (r5 == 0) goto L70
            r11 = 2131232248(0x7f0805f8, float:1.80806E38)
        L6b:
            android.graphics.drawable.Drawable r10 = Bj.a.f(r10, r11)
            goto L74
        L70:
            r11 = 2131232247(0x7f0805f7, float:1.8080598E38)
            goto L6b
        L74:
            if (r5 == 0) goto L84
            android.widget.ImageView r5 = r1.f71904Z
            android.content.res.Resources r5 = r5.getResources()
            r11 = 2132020078(0x7f140b6e, float:1.9678509E38)
        L7f:
            java.lang.String r5 = r5.getString(r11)
            goto L93
        L84:
            android.widget.ImageView r5 = r1.f71904Z
            android.content.res.Resources r5 = r5.getResources()
            r11 = 2132018520(0x7f140558, float:1.9675349E38)
            goto L7f
        L8e:
            r23 = r10
            r5 = r16
            r10 = r5
        L93:
            long r25 = r2 & r14
            int r11 = (r25 > r17 ? 1 : (r25 == r17 ? 0 : -1))
            if (r11 == 0) goto L108
            if (r6 == 0) goto La4
            int r20 = r6.getContentType()
            java.lang.String r22 = r6.getArtworkBGColor()
            goto La8
        La4:
            r22 = r16
            r20 = 0
        La8:
            java.lang.Integer r20 = java.lang.Integer.valueOf(r20)
            boolean r20 = com.apple.android.music.collection.mediaapi.controller.b.c.a(r20)
            r25 = r12
            int r12 = com.apple.android.music.utils.F.o(r22)
            if (r11 == 0) goto Lc4
            if (r20 == 0) goto Lc0
            r27 = 4198400(0x401000, double:2.074285E-317)
        Lbd:
            long r2 = r2 | r27
            goto Lc4
        Lc0:
            r27 = 2099200(0x200800, double:1.0371426E-317)
            goto Lbd
        Lc4:
            if (r20 == 0) goto Lc8
            r11 = 0
            goto Lca
        Lc8:
            r11 = 8
        Lca:
            if (r20 == 0) goto Ldc
            android.widget.ImageView r13 = r1.f71905a0
            android.content.res.Resources r13 = r13.getResources()
            r27 = r14
            r14 = 2131166742(0x7f070616, float:1.7947738E38)
        Ld7:
            float r13 = r13.getDimension(r14)
            goto Le8
        Ldc:
            r27 = r14
            android.widget.ImageView r13 = r1.f71905a0
            android.content.res.Resources r13 = r13.getResources()
            r14 = 2131165414(0x7f0700e6, float:1.7945044E38)
            goto Ld7
        Le8:
            r14 = -1
            if (r12 == r14) goto Lec
            goto Lee
        Lec:
            r21 = 0
        Lee:
            long r14 = r2 & r27
            int r14 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            if (r14 == 0) goto Lfa
            if (r21 == 0) goto L104
            r14 = 81920(0x14000, double:4.0474E-319)
        Lf9:
            long r2 = r2 | r14
        Lfa:
            r14 = r9
            r9 = r5
            r5 = r13
            r13 = r12
            r12 = r11
            r11 = r10
            r10 = r14
            r14 = r19
            goto L127
        L104:
            r14 = 40960(0xa000, double:2.0237E-319)
            goto Lf9
        L108:
            r25 = r12
            r27 = r14
            r11 = r10
            r14 = r19
            r12 = 0
            r13 = 0
            r21 = 0
            r10 = r9
            r9 = r5
            r5 = 0
            goto L127
        L117:
            r23 = r10
            r25 = r12
            r27 = r14
            r9 = r16
            r11 = r9
            r14 = r11
            r5 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r21 = 0
        L127:
            r19 = 1032(0x408, double:5.1E-321)
            long r19 = r2 & r19
            int r15 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
            r19 = 1060(0x424, double:5.237E-321)
            long r19 = r2 & r19
            int r19 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
            if (r19 == 0) goto L13b
            if (r8 == 0) goto L13b
            java.lang.String r16 = com.apple.android.music.player.e1.y0(r6)
        L13b:
            r29 = r16
            long r27 = r2 & r27
            int r16 = (r27 > r17 ? 1 : (r27 == r17 ? 0 : -1))
            if (r16 == 0) goto L15c
            r4 = 2131099694(0x7f06002e, float:1.7811748E38)
            r27 = r2
            if (r21 == 0) goto L14c
            r2 = r13
            goto L152
        L14c:
            com.google.android.material.card.MaterialCardView r2 = r1.f71910f0
            int r2 = androidx.databinding.ViewDataBinding.p(r2, r4)
        L152:
            if (r21 == 0) goto L155
            goto L160
        L155:
            com.apple.android.music.player.PlayerTransitionImageView r3 = r1.f71911g0
            int r13 = androidx.databinding.ViewDataBinding.p(r3, r4)
            goto L160
        L15c:
            r27 = r2
            r2 = 0
            r13 = 0
        L160:
            long r3 = r27 & r23
            int r3 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            if (r3 == 0) goto L175
            int r3 = androidx.databinding.ViewDataBinding.f30553L
            r4 = 4
            if (r3 < r4) goto L170
            android.widget.ImageView r3 = r1.f71904Z
            r3.setContentDescription(r9)
        L170:
            android.widget.ImageView r3 = r1.f71904Z
            r3.setImageDrawable(r11)
        L175:
            r3 = 1024(0x400, double:5.06E-321)
            long r3 = r27 & r3
            int r3 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            if (r3 == 0) goto L198
            android.widget.ImageView r3 = r1.f71904Z
            U8.b r4 = r1.f71991n0
            r3.setOnClickListener(r4)
            android.widget.ImageView r3 = r1.f71905a0
            U8.b r4 = r1.f71992o0
            r3.setOnClickListener(r4)
            com.apple.android.music.common.views.CustomTextView r3 = r1.f71906b0
            U8.b r4 = r1.f71990m0
            r3.setOnClickListener(r4)
            com.apple.android.music.player.PlayerTransitionImageView r3 = r1.f71911g0
            r4 = 0
            r3.setDefaultBackgroundVisible(r4)
        L198:
            if (r16 == 0) goto L1b8
            android.widget.ImageView r3 = r1.f71904Z
            r3.setVisibility(r12)
            android.widget.ImageView r3 = r1.f71905a0
            I2.f.e(r3, r5)
            q8.t2 r3 = r1.f71909e0
            r3.p0(r6)
            com.google.android.material.card.MaterialCardView r3 = r1.f71910f0
            r3.setCardBackgroundColor(r2)
            com.apple.android.music.player.PlayerTransitionImageView r2 = r1.f71911g0
            android.graphics.drawable.ColorDrawable r3 = new android.graphics.drawable.ColorDrawable
            r3.<init>(r13)
            r2.setBackground(r3)
        L1b8:
            if (r19 == 0) goto L1c1
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71906b0
            r3 = r29
            I2.e.a(r2, r3)
        L1c1:
            r2 = 1156(0x484, double:5.71E-321)
            long r2 = r27 & r2
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r2 == 0) goto L1ce
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71907c0
            I2.e.a(r2, r14)
        L1ce:
            long r2 = r27 & r25
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r2 == 0) goto L1d9
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71907c0
            p338q8.T1.b(r2, r10, r14)
        L1d9:
            r2 = 1056(0x420, double:5.217E-321)
            long r2 = r27 & r2
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r2 == 0) goto L1eb
            q8.h8 r2 = r1.f71908d0
            r2.o0(r8)
            q8.t2 r2 = r1.f71909e0
            r2.q0(r8)
        L1eb:
            r2 = 1025(0x401, double:5.064E-321)
            long r2 = r27 & r2
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r2 == 0) goto L1fd
            q8.h8 r2 = r1.f71908d0
            r2.p0(r0)
            q8.t2 r2 = r1.f71909e0
            r2.w0(r0)
        L1fd:
            if (r15 == 0) goto L204
            q8.t2 r0 = r1.f71909e0
            r0.o0(r7)
        L204:
            q8.h8 r0 = r1.f71908d0
            r0.m()
            q8.t2 r0 = r1.f71909e0
            r0.m()
            return
        L20f:
            r0 = move-exception
            monitor-exit(r30)     // Catch: java.lang.Throwable -> L20f
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71993p0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L23
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.h8 r0 = r4.f71908d0
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.t2 r4 = r4.f71909e0
            boolean r4 = r4.v()
            if (r4 == 0) goto L21
            return r1
        L21:
            r4 = 0
            return r4
        L23:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 1024(0x400, double:5.06E-321)
            r2.f71993p0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            q8.h8 r0 = r2.f71908d0
            r0.x()
            q8.t2 r0 = r2.f71909e0
            r0.x()
            r2.b0()
            return
        L14:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r0
    }
}
