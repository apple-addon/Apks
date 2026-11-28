package p338q8;

/* JADX INFO: renamed from: q8.e8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5875e8 extends p338q8.AbstractC5858d8 implements U8.b.a {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72236n0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final U8.b f72237j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final U8.b f72238k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final U8.b f72239l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f72240m0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5875e8.f72236n0 = r0
            r1 = 2131364682(0x7f0a0b4a, float:1.8349208E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131364551(0x7f0a0ac7, float:1.8348942E38)
            r2 = 8
            r0.put(r1, r2)
            return
    }

    public C5875e8(androidx.databinding.f r17, android.view.View r18) {
            r16 = this;
            r2 = r18
            android.util.SparseIntArray r0 = p338q8.C5875e8.f72236n0
            r1 = 9
            r11 = 0
            r3 = r17
            java.lang.Object[] r12 = androidx.databinding.ViewDataBinding.C(r3, r2, r1, r11, r0)
            r0 = 5
            r0 = r12[r0]
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r1 = 6
            r1 = r12[r1]
            r4 = r1
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r1 = 4
            r1 = r12[r1]
            r5 = r1
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            r13 = 3
            r1 = r12[r13]
            r6 = r1
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r14 = 1
            r1 = r12[r14]
            r7 = r1
            com.google.android.material.card.MaterialCardView r7 = (com.google.android.material.card.MaterialCardView) r7
            r1 = 8
            r1 = r12[r1]
            r8 = r1
            android.widget.LinearLayout r8 = (android.widget.LinearLayout) r8
            r15 = 2
            r1 = r12[r15]
            r9 = r1
            com.apple.android.music.player.PlayerTransitionImageView r9 = (com.apple.android.music.player.PlayerTransitionImageView) r9
            r1 = 7
            r1 = r12[r1]
            r10 = r1
            android.view.TextureView r10 = (android.view.TextureView) r10
            r1 = r3
            r3 = r0
            r0 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r3 = -1
            r0.f72240m0 = r3
            android.widget.ImageView r1 = r0.f72147X
            r1.setTag(r11)
            android.widget.ImageView r1 = r0.f72148Y
            r1.setTag(r11)
            r1 = 0
            r1 = r12[r1]
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
            r1.setTag(r11)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f72149Z
            r1.setTag(r11)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f72150a0
            r1.setTag(r11)
            com.google.android.material.card.MaterialCardView r1 = r0.f72151b0
            r1.setTag(r11)
            com.apple.android.music.player.PlayerTransitionImageView r1 = r0.f72153d0
            r1.setTag(r11)
            r1 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r1, r0)
            U8.b r1 = new U8.b
            r1.<init>(r0, r15)
            r0.f72237j0 = r1
            U8.b r1 = new U8.b
            r1.<init>(r0, r13)
            r0.f72238k0 = r1
            U8.b r1 = new U8.b
            r1.<init>(r0, r14)
            r0.f72239l0 = r1
            r0.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L4a
            if (r4 == r0) goto L6
            goto L5b
        L6:
            com.apple.android.music.model.PlaybackItem r6 = (com.apple.android.music.model.PlaybackItem) r6
            if (r5 != 0) goto L17
            monitor-enter(r3)
            long r4 = r3.f72240m0     // Catch: java.lang.Throwable -> L14
            r1 = 2
            long r4 = r4 | r1
            r3.f72240m0 = r4     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            return r0
        L14:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            throw r4
        L17:
            r4 = 441(0x1b9, float:6.18E-43)
            if (r5 != r4) goto L28
            monitor-enter(r3)
            long r4 = r3.f72240m0     // Catch: java.lang.Throwable -> L25
            r1 = 16
            long r4 = r4 | r1
            r3.f72240m0 = r4     // Catch: java.lang.Throwable -> L25
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            return r0
        L25:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            throw r4
        L28:
            r4 = 137(0x89, float:1.92E-43)
            if (r5 != r4) goto L39
            monitor-enter(r3)
            long r4 = r3.f72240m0     // Catch: java.lang.Throwable -> L36
            r1 = 32
            long r4 = r4 | r1
            r3.f72240m0 = r4     // Catch: java.lang.Throwable -> L36
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L36
            return r0
        L36:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L36
            throw r4
        L39:
            r4 = 271(0x10f, float:3.8E-43)
            if (r5 != r4) goto L5b
            monitor-enter(r3)
            long r4 = r3.f72240m0     // Catch: java.lang.Throwable -> L47
            r1 = 64
            long r4 = r4 | r1
            r3.f72240m0 = r4     // Catch: java.lang.Throwable -> L47
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L47
            return r0
        L47:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L47
            throw r4
        L4a:
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            if (r5 != 0) goto L5b
            monitor-enter(r3)
            long r4 = r3.f72240m0     // Catch: java.lang.Throwable -> L58
            r1 = 1
            long r4 = r4 | r1
            r3.f72240m0 = r4     // Catch: java.lang.Throwable -> L58
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L58
            return r0
        L58:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L58
            throw r4
        L5b:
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
            com.apple.android.music.player.e1 r7 = r6.f72155f0
            com.apple.android.music.model.CollectionItemView r8 = r6.f72157h0
            com.apple.android.music.model.PlaybackItem r6 = r6.f72156g0
            if (r7 == 0) goto L3d
            android.content.Context r0 = r1.getContext()
            r7.B0(r0, r6, r8)
            return
        L1c:
            com.apple.android.music.player.e1 r7 = r6.f72155f0
            com.apple.android.music.model.PlaybackItem r6 = r6.f72156g0
            if (r7 == 0) goto L3d
            android.content.Context r8 = r1.getContext()
            r7.A0(r8, r6)
            return
        L2a:
            com.apple.android.music.player.e1 r0 = r6.f72155f0
            com.apple.android.music.model.CollectionItemView r2 = r6.f72157h0
            r8 = r1
            com.apple.android.music.model.PlaybackItem r1 = r6.f72156g0
            java.lang.String r3 = r6.f72158i0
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
            r0 = 91
            r1 = 1
            if (r0 != r3) goto Lb
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r2.o0(r4)
            return r1
        Lb:
            r0 = 92
            if (r0 != r3) goto L15
            com.apple.android.music.model.PlaybackItem r4 = (com.apple.android.music.model.PlaybackItem) r4
            r2.p0(r4)
            return r1
        L15:
            r0 = 95
            if (r0 != r3) goto L1f
            com.apple.android.music.player.e1 r4 = (com.apple.android.music.player.e1) r4
            r2.q0(r4)
            return r1
        L1f:
            r0 = 21
            if (r0 != r3) goto L29
            java.lang.String r4 = (java.lang.String) r4
            r2.setArtistId(r4)
            return r1
        L29:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r28 = this;
            r1 = r28
            monitor-enter(r28)
            long r2 = r1.f72240m0     // Catch: java.lang.Throwable -> L197
            r4 = 0
            r1.f72240m0 = r4     // Catch: java.lang.Throwable -> L197
            monitor-exit(r28)     // Catch: java.lang.Throwable -> L197
            com.apple.android.music.model.PlaybackItem r0 = r1.f72156g0
            com.apple.android.music.player.e1 r6 = r1.f72155f0
            r7 = 246(0xf6, double:1.215E-321)
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r8 = 194(0xc2, double:9.6E-322)
            r10 = 178(0xb2, double:8.8E-322)
            r12 = 130(0x82, double:6.4E-322)
            r14 = 0
            r15 = 0
            r16 = 0
            if (r7 == 0) goto Lf5
            long r17 = r2 & r10
            int r7 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r7 == 0) goto L30
            if (r0 == 0) goto L30
            boolean r7 = r0.isExplicit()
            java.lang.String r17 = r0.getTitle()
            goto L33
        L30:
            r17 = r14
            r7 = r15
        L33:
            long r18 = r2 & r8
            int r18 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            r19 = 1
            if (r18 == 0) goto L79
            if (r0 == 0) goto L48
            int r20 = r0.getLikeState()
            r26 = r4
            r4 = r20
            r20 = r26
            goto L4b
        L48:
            r20 = r4
            r4 = r15
        L4b:
            r5 = 2
            if (r4 != r5) goto L51
            r4 = r19
            goto L52
        L51:
            r4 = r15
        L52:
            if (r18 == 0) goto L5f
            if (r4 == 0) goto L5c
            r22 = 32768(0x8000, double:1.61895E-319)
        L59:
            long r2 = r2 | r22
            goto L5f
        L5c:
            r22 = 16384(0x4000, double:8.095E-320)
            goto L59
        L5f:
            if (r4 == 0) goto L6f
            android.widget.ImageView r4 = r1.f72147X
            android.content.Context r4 = r4.getContext()
            r5 = 2131232248(0x7f0805f8, float:1.80806E38)
        L6a:
            android.graphics.drawable.Drawable r4 = Bj.a.f(r4, r5)
            goto L7c
        L6f:
            android.widget.ImageView r4 = r1.f72147X
            android.content.Context r4 = r4.getContext()
            r5 = 2131232247(0x7f0805f7, float:1.8080598E38)
            goto L6a
        L79:
            r20 = r4
            r4 = r14
        L7c:
            long r22 = r2 & r12
            int r5 = (r22 > r20 ? 1 : (r22 == r20 ? 0 : -1))
            if (r5 == 0) goto Lec
            if (r0 == 0) goto L8d
            int r16 = r0.getContentType()
            java.lang.String r18 = r0.getArtworkBGColor()
            goto L91
        L8d:
            r18 = r14
            r16 = r15
        L91:
            java.lang.Integer r16 = java.lang.Integer.valueOf(r16)
            boolean r16 = com.apple.android.music.collection.mediaapi.controller.b.c.a(r16)
            r22 = r8
            int r8 = com.apple.android.music.utils.F.o(r18)
            if (r5 == 0) goto Lad
            if (r16 == 0) goto La9
            r24 = 131584(0x20200, double:6.5011E-319)
        La6:
            long r2 = r2 | r24
            goto Lad
        La9:
            r24 = 65792(0x10100, double:3.25056E-319)
            goto La6
        Lad:
            if (r16 == 0) goto Lb1
            r5 = r15
            goto Lb3
        Lb1:
            r5 = 8
        Lb3:
            if (r16 == 0) goto Lc7
            android.widget.ImageView r9 = r1.f72148Y
            android.content.res.Resources r9 = r9.getResources()
            r24 = r10
            r10 = 2131166742(0x7f070616, float:1.7947738E38)
        Lc0:
            float r9 = r9.getDimension(r10)
            r16 = r9
            goto Ld3
        Lc7:
            r24 = r10
            android.widget.ImageView r9 = r1.f72148Y
            android.content.res.Resources r9 = r9.getResources()
            r10 = 2131165414(0x7f0700e6, float:1.7945044E38)
            goto Lc0
        Ld3:
            r9 = -1
            if (r8 == r9) goto Ld7
            goto Ld9
        Ld7:
            r19 = r15
        Ld9:
            long r9 = r2 & r12
            int r9 = (r9 > r20 ? 1 : (r9 == r20 ? 0 : -1))
            if (r9 == 0) goto Le4
            if (r19 == 0) goto Le9
            r9 = 10240(0x2800, double:5.059E-320)
        Le3:
            long r2 = r2 | r9
        Le4:
            r9 = r16
            r10 = r17
            goto L104
        Le9:
            r9 = 5120(0x1400, double:2.5296E-320)
            goto Le3
        Lec:
            r22 = r8
            r24 = r10
            r5 = r15
            r8 = r5
            r19 = r8
            goto Le4
        Lf5:
            r20 = r4
            r22 = r8
            r24 = r10
            r4 = r14
            r10 = r4
            r5 = r15
            r7 = r5
            r8 = r7
            r19 = r8
            r9 = r16
        L104:
            r16 = 134(0x86, double:6.6E-322)
            long r16 = r2 & r16
            int r11 = (r16 > r20 ? 1 : (r16 == r20 ? 0 : -1))
            if (r11 == 0) goto L112
            if (r6 == 0) goto L112
            java.lang.String r14 = com.apple.android.music.player.e1.y0(r0)
        L112:
            long r12 = r12 & r2
            int r0 = (r12 > r20 ? 1 : (r12 == r20 ? 0 : -1))
            if (r0 == 0) goto L12e
            r6 = 2131099694(0x7f06002e, float:1.7811748E38)
            if (r19 == 0) goto L11e
            r12 = r8
            goto L124
        L11e:
            com.google.android.material.card.MaterialCardView r12 = r1.f72151b0
            int r12 = androidx.databinding.ViewDataBinding.p(r12, r6)
        L124:
            if (r19 == 0) goto L127
            goto L130
        L127:
            com.apple.android.music.player.PlayerTransitionImageView r8 = r1.f72153d0
            int r8 = androidx.databinding.ViewDataBinding.p(r8, r6)
            goto L130
        L12e:
            r8 = r15
            r12 = r8
        L130:
            r16 = 128(0x80, double:6.3E-322)
            long r16 = r2 & r16
            int r6 = (r16 > r20 ? 1 : (r16 == r20 ? 0 : -1))
            if (r6 == 0) goto L152
            android.widget.ImageView r6 = r1.f72147X
            U8.b r13 = r1.f72237j0
            r6.setOnClickListener(r13)
            android.widget.ImageView r6 = r1.f72148Y
            U8.b r13 = r1.f72238k0
            r6.setOnClickListener(r13)
            com.apple.android.music.common.views.CustomTextView r6 = r1.f72149Z
            U8.b r13 = r1.f72239l0
            r6.setOnClickListener(r13)
            com.apple.android.music.player.PlayerTransitionImageView r6 = r1.f72153d0
            r6.setDefaultBackgroundVisible(r15)
        L152:
            if (r0 == 0) goto L16d
            android.widget.ImageView r0 = r1.f72147X
            r0.setVisibility(r5)
            android.widget.ImageView r0 = r1.f72148Y
            I2.f.e(r0, r9)
            com.google.android.material.card.MaterialCardView r0 = r1.f72151b0
            r0.setCardBackgroundColor(r12)
            com.apple.android.music.player.PlayerTransitionImageView r0 = r1.f72153d0
            android.graphics.drawable.ColorDrawable r5 = new android.graphics.drawable.ColorDrawable
            r5.<init>(r8)
            r0.setBackground(r5)
        L16d:
            long r5 = r2 & r22
            int r0 = (r5 > r20 ? 1 : (r5 == r20 ? 0 : -1))
            if (r0 == 0) goto L178
            android.widget.ImageView r0 = r1.f72147X
            r0.setImageDrawable(r4)
        L178:
            if (r11 == 0) goto L17f
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72149Z
            I2.e.a(r0, r14)
        L17f:
            r4 = 146(0x92, double:7.2E-322)
            long r4 = r4 & r2
            int r0 = (r4 > r20 ? 1 : (r4 == r20 ? 0 : -1))
            if (r0 == 0) goto L18b
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72150a0
            I2.e.a(r0, r10)
        L18b:
            long r2 = r2 & r24
            int r0 = (r2 > r20 ? 1 : (r2 == r20 ? 0 : -1))
            if (r0 == 0) goto L196
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72150a0
            p338q8.T1.b(r0, r7, r10)
        L196:
            return
        L197:
            r0 = move-exception
            monitor-exit(r28)     // Catch: java.lang.Throwable -> L197
            throw r0
    }

    @Override // p338q8.AbstractC5858d8
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f72157h0 = r5
            monitor-enter(r4)
            long r0 = r4.f72240m0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f72240m0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.AbstractC5858d8
    public final void p0(com.apple.android.music.model.PlaybackItem r5) {
            r4 = this;
            r0 = 1
            r4.n0(r0, r5)
            r4.f72156g0 = r5
            monitor-enter(r4)
            long r0 = r4.f72240m0     // Catch: java.lang.Throwable -> L18
            r2 = 2
            long r0 = r0 | r2
            r4.f72240m0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.AbstractC5858d8
    public final void q0(com.apple.android.music.player.e1 r5) {
            r4 = this;
            r4.f72155f0 = r5
            monitor-enter(r4)
            long r0 = r4.f72240m0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f72240m0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.AbstractC5858d8
    public final void setArtistId(java.lang.String r5) {
            r4 = this;
            r4.f72158i0 = r5
            monitor-enter(r4)
            long r0 = r4.f72240m0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f72240m0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f72240m0     // Catch: java.lang.Throwable -> Lc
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

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 128(0x80, double:6.3E-322)
            r2.f72240m0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
