package p338q8;

/* JADX INFO: renamed from: q8.xe, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6202xe extends p338q8.AbstractC6185we implements U8.c.a, U8.b.a {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73882r0 = null;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final android.widget.LinearLayout f73883k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final android.widget.RelativeLayout f73884l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f73885m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final U8.c f73886n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final U8.b f73887o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final U8.b f73888p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public long f73889q0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6202xe.f73882r0 = r0
            r1 = 2131362572(0x7f0a030c, float:1.8344928E38)
            r2 = 10
            r0.put(r1, r2)
            r1 = 2131364572(0x7f0a0adc, float:1.8348985E38)
            r2 = 11
            r0.put(r1, r2)
            return
    }

    public C6202xe(androidx.databinding.f r17, android.view.View r18) {
            r16 = this;
            r2 = r18
            android.util.SparseIntArray r0 = p338q8.C6202xe.f73882r0
            r1 = 12
            r11 = 0
            r3 = r17
            java.lang.Object[] r12 = androidx.databinding.ViewDataBinding.C(r3, r2, r1, r11, r0)
            r0 = 10
            r0 = r12[r0]
            android.view.View r0 = (android.view.View) r0
            r13 = 3
            r1 = r12[r13]
            r4 = r1
            com.apple.android.music.common.views.ContentArtDancingBarView r4 = (com.apple.android.music.common.views.ContentArtDancingBarView) r4
            r14 = 1
            r1 = r12[r14]
            r5 = r1
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r15 = 2
            r1 = r12[r15]
            r6 = r1
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            r1 = 8
            r1 = r12[r1]
            r7 = r1
            com.apple.android.music.common.TrackActionButton r7 = (com.apple.android.music.common.TrackActionButton) r7
            r1 = 9
            r1 = r12[r1]
            r8 = r1
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            r1 = 5
            r1 = r12[r1]
            r9 = r1
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r1 = 7
            r1 = r12[r1]
            r10 = r1
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r1 = 11
            r1 = r12[r1]
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
            r1 = r3
            r3 = r0
            r0 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r3 = -1
            r0.f73889q0 = r3
            java.lang.Class<q8.w0> r1 = p338q8.InterfaceC6171w0.class
            r0.k(r1)
            com.apple.android.music.common.views.ContentArtDancingBarView r1 = r0.f73798Y
            r1.setTag(r11)
            android.widget.ImageView r1 = r0.f73799Z
            r1.setTag(r11)
            com.apple.android.music.common.CustomImageView r1 = r0.f73800a0
            r1.setTag(r11)
            com.apple.android.music.common.TrackActionButton r1 = r0.f73801b0
            r1.setTag(r11)
            r1 = 0
            r1 = r12[r1]
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
            r0.f73883k0 = r1
            r1.setTag(r11)
            r1 = 4
            r1 = r12[r1]
            android.widget.RelativeLayout r1 = (android.widget.RelativeLayout) r1
            r0.f73884l0 = r1
            r1.setTag(r11)
            r1 = 6
            r1 = r12[r1]
            com.apple.android.music.common.views.CustomTextView r1 = (com.apple.android.music.common.views.CustomTextView) r1
            r0.f73885m0 = r1
            r1.setTag(r11)
            android.widget.ImageView r1 = r0.f73802c0
            r1.setTag(r11)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f73803d0
            r1.setTag(r11)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f73804e0
            r1.setTag(r11)
            r1 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r1, r0)
            U8.c r1 = new U8.c
            r1.<init>(r0, r15)
            r0.f73886n0 = r1
            U8.b r1 = new U8.b
            r1.<init>(r0, r14)
            r0.f73887o0 = r1
            U8.b r1 = new U8.b
            r1.<init>(r0, r13)
            r0.f73888p0 = r1
            r0.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L48
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f73889q0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f73889q0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 190(0xbe, float:2.66E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f73889q0     // Catch: java.lang.Throwable -> L23
            r0 = 32
            long r4 = r4 | r0
            r2.f73889q0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f73889q0     // Catch: java.lang.Throwable -> L34
            r0 = 64
            long r4 = r4 | r0
            r2.f73889q0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r5 = 137(0x89, float:1.92E-43)
            if (r4 != r5) goto L48
            monitor-enter(r2)
            long r4 = r2.f73889q0     // Catch: java.lang.Throwable -> L45
            r0 = 128(0x80, double:6.3E-322)
            long r4 = r4 | r0
            r2.f73889q0 = r4     // Catch: java.lang.Throwable -> L45
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            return r3
        L45:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            throw r3
        L48:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            r0 = 1
            if (r3 == r0) goto L13
            r0 = 3
            if (r3 == r0) goto L7
            goto L1e
        L7:
            com.apple.android.music.common.R0 r3 = r1.f73806g0
            int r0 = r1.f73807h0
            com.apple.android.music.model.CollectionItemView r1 = r1.f73805f0
            if (r3 == 0) goto L1e
            r3.s(r0, r2, r1)
            return
        L13:
            com.apple.android.music.common.R0 r3 = r1.f73806g0
            int r0 = r1.f73807h0
            com.apple.android.music.model.CollectionItemView r1 = r1.f73805f0
            if (r3 == 0) goto L1e
            r3.z(r0, r2, r1)
        L1e:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f73806g0
            int r1 = r2.f73807h0
            com.apple.android.music.model.CollectionItemView r2 = r2.f73805f0
            if (r0 == 0) goto Ld
            boolean r2 = r0.s(r1, r3, r2)
            return r2
        Ld:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 219(0xdb, float:3.07E-43)
            if (r1 != r6) goto L20
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f73808i0 = r6
            monitor-enter(r5)
            long r6 = r5.f73889q0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f73889q0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L3f
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f73807h0 = r6
            monitor-enter(r5)
            long r6 = r5.f73889q0     // Catch: java.lang.Throwable -> L3c
            r2 = 4
            long r6 = r6 | r2
            r5.f73889q0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r1 = 240(0xf0, float:3.36E-43)
            if (r1 != r6) goto L5e
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f73809j0 = r6
            monitor-enter(r5)
            long r6 = r5.f73889q0     // Catch: java.lang.Throwable -> L5b
            r2 = 8
            long r6 = r6 | r2
            r5.f73889q0 = r6     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L5b:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            throw r6
        L5e:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L7d
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f73805f0 = r7
            monitor-enter(r5)
            long r6 = r5.f73889q0     // Catch: java.lang.Throwable -> L7a
            r3 = 1
            long r6 = r6 | r3
            r5.f73889q0 = r6     // Catch: java.lang.Throwable -> L7a
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7a
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L7a:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7a
            throw r6
        L7d:
            r2 = 95
            if (r2 != r6) goto L98
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f73806g0 = r7
            monitor-enter(r5)
            long r6 = r5.f73889q0     // Catch: java.lang.Throwable -> L95
            r3 = 16
            long r6 = r6 | r3
            r5.f73889q0 = r6     // Catch: java.lang.Throwable -> L95
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L95
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L95:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L95
            throw r6
        L98:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r41 = this;
            r1 = r41
            monitor-enter(r41)
            long r2 = r1.f73889q0     // Catch: java.lang.Throwable -> L1b7
            r4 = 0
            r1.f73889q0 = r4     // Catch: java.lang.Throwable -> L1b7
            monitor-exit(r41)     // Catch: java.lang.Throwable -> L1b7
            boolean r10 = r1.f73808i0
            boolean r0 = r1.f73809j0
            com.apple.android.music.model.CollectionItemView r7 = r1.f73805f0
            com.apple.android.music.common.R0 r9 = r1.f73806g0
            r17 = 256(0x100, double:1.265E-321)
            long r11 = r2 & r17
            int r6 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r6 == 0) goto L2f
            if (r6 == 0) goto L2f
            android.view.View r6 = r1.f30564d
            android.content.Context r6 = r6.getContext()
            boolean r6 = com.apple.android.music.utils.f1.j(r6)
            if (r6 == 0) goto L2c
            r11 = 4096(0x1000, double:2.0237E-320)
        L2a:
            long r2 = r2 | r11
            goto L2f
        L2c:
            r11 = 2048(0x800, double:1.012E-320)
            goto L2a
        L2f:
            r11 = 264(0x108, double:1.304E-321)
            long r13 = r2 & r11
            int r6 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r8 = 0
            if (r6 == 0) goto L49
            if (r6 == 0) goto L43
            if (r0 == 0) goto L40
            r13 = 16384(0x4000, double:8.095E-320)
        L3e:
            long r2 = r2 | r13
            goto L43
        L40:
            r13 = 8192(0x2000, double:4.0474E-320)
            goto L3e
        L43:
            if (r0 == 0) goto L46
            goto L49
        L46:
            r6 = 8
            goto L4a
        L49:
            r6 = r8
        L4a:
            r13 = 499(0x1f3, double:2.465E-321)
            long r13 = r13 & r2
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r14 = 289(0x121, double:1.43E-321)
            r19 = 449(0x1c1, double:2.22E-321)
            r21 = 257(0x101, double:1.27E-321)
            r16 = 0
            if (r13 == 0) goto Lc3
            long r23 = r2 & r21
            int r13 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            if (r13 == 0) goto L94
            int r23 = p338q8.I8.I(r7)
            if (r7 == 0) goto L78
            int r24 = r7.getLikeState()
            int r25 = r7.getPositionInPlaylist()
            r39 = r4
            r4 = r24
            r5 = r25
            r24 = r39
        L75:
            r26 = r11
            goto L7d
        L78:
            r24 = r4
            r4 = r8
            r5 = r4
            goto L75
        L7d:
            r11 = 2
            if (r4 != r11) goto L82
            r4 = 1
            goto L83
        L82:
            r4 = r8
        L83:
            if (r13 == 0) goto L8e
            if (r4 == 0) goto L8b
            r11 = 1024(0x400, double:5.06E-321)
        L89:
            long r2 = r2 | r11
            goto L8e
        L8b:
            r11 = 512(0x200, double:2.53E-321)
            goto L89
        L8e:
            if (r4 == 0) goto L92
            r4 = r8
            goto L9c
        L92:
            r4 = 4
            goto L9c
        L94:
            r24 = r4
            r26 = r11
            r4 = r8
            r5 = r4
            r23 = r5
        L9c:
            long r11 = r2 & r19
            int r11 = (r11 > r24 ? 1 : (r11 == r24 ? 0 : -1))
            if (r11 == 0) goto Lad
            if (r7 == 0) goto Lad
            boolean r11 = r7.isExplicit()
            java.lang.String r12 = r7.getTitle()
            goto Lb0
        Lad:
            r11 = r8
            r12 = r16
        Lb0:
            long r28 = r2 & r14
            int r13 = (r28 > r24 ? 1 : (r28 == r24 ? 0 : -1))
            if (r13 == 0) goto Lbc
            if (r7 == 0) goto Lbc
            java.lang.String r16 = r7.getImageUrl()
        Lbc:
            r30 = r16
            r16 = r12
            r12 = r23
            goto Lcd
        Lc3:
            r24 = r4
            r26 = r11
            r4 = r8
            r5 = r4
            r11 = r5
            r12 = r11
            r30 = r16
        Lcd:
            long r26 = r2 & r26
            int r13 = (r26 > r24 ? 1 : (r26 == r24 ? 0 : -1))
            if (r13 == 0) goto Ldd
            com.apple.android.music.common.views.ContentArtDancingBarView r13 = r1.f73798Y
            r13.setVisibility(r6)
            com.apple.android.music.common.views.ContentArtDancingBarView r6 = r1.f73798Y
            r6.setPlaying(r0)
        Ldd:
            long r21 = r2 & r21
            int r0 = (r21 > r24 ? 1 : (r21 == r24 ? 0 : -1))
            if (r0 == 0) goto L122
            android.widget.ImageView r0 = r1.f73799Z
            r0.setVisibility(r4)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73885m0
            r0.setMaxLines(r12)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73885m0
            p338q8.G0.w(r0, r7)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73885m0
            p338q8.G0.t(r0, r7)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73803d0
            p338q8.G0.t(r0, r7)
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r4 = r1.f73803d0
            r0.j(r4, r5)
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r4 = r1.f73804e0
            r0.H(r4, r7)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73804e0
            p338q8.G0.t(r0, r7)
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r4 = r1.f73804e0
            r0.d(r4, r7, r8)
        L122:
            long r4 = r2 & r14
            int r0 = (r4 > r24 ? 1 : (r4 == r24 ? 0 : -1))
            if (r0 == 0) goto L145
            androidx.databinding.f r0 = r1.f30570k
            r28 = r0
            q8.w0 r28 = (p338q8.InterfaceC6171w0) r28
            com.apple.android.music.common.CustomImageView r0 = r1.f73800a0
            r35 = 0
            r36 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r37 = 0
            r38 = 0
            r29 = r0
            p338q8.G0.m(r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38)
        L145:
            r4 = 275(0x113, double:1.36E-321)
            long r4 = r4 & r2
            int r0 = (r4 > r24 ? 1 : (r4 == r24 ? 0 : -1))
            if (r0 == 0) goto L15e
            com.apple.android.music.common.TrackActionButton r6 = r1.f73801b0
            r13 = 0
            r14 = 0
            r0 = r8
            r8 = 0
            r4 = r11
            r11 = 0
            r12 = 0
            r15 = 0
            r5 = r16
            r16 = 0
            com.apple.android.music.common.AbstractC3407a.a(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L162
        L15e:
            r0 = r8
            r4 = r11
            r5 = r16
        L162:
            long r6 = r2 & r17
            int r6 = (r6 > r24 ? 1 : (r6 == r24 ? 0 : -1))
            if (r6 == 0) goto L19f
            android.widget.LinearLayout r6 = r1.f73883k0
            U8.b r7 = r1.f73887o0
            r6.setOnClickListener(r7)
            android.widget.LinearLayout r6 = r1.f73883k0
            U8.c r7 = r1.f73886n0
            r6.setOnLongClickListener(r7)
            android.widget.RelativeLayout r6 = r1.f73884l0
            android.view.View r7 = r1.f30564d
            android.content.Context r7 = r7.getContext()
            boolean r7 = com.apple.android.music.utils.f1.j(r7)
            if (r7 == 0) goto L186
            r8 = r0
            goto L194
        L186:
            android.widget.RelativeLayout r0 = r1.f73884l0
            android.content.res.Resources r0 = r0.getResources()
            r7 = 2131166720(0x7f070600, float:1.7947693E38)
            float r0 = r0.getDimension(r7)
            int r8 = (int) r0
        L194:
            float r0 = (float) r8
            I2.f.d(r6, r0)
            android.widget.ImageView r0 = r1.f73802c0
            U8.b r6 = r1.f73888p0
            r0.setOnClickListener(r6)
        L19f:
            r6 = 321(0x141, double:1.586E-321)
            long r6 = r6 & r2
            int r0 = (r6 > r24 ? 1 : (r6 == r24 ? 0 : -1))
            if (r0 == 0) goto L1ab
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73885m0
            I2.e.a(r0, r5)
        L1ab:
            long r2 = r2 & r19
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L1b6
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73885m0
            p338q8.T1.b(r0, r4, r5)
        L1b6:
            return
        L1b7:
            r0 = move-exception
            monitor-exit(r41)     // Catch: java.lang.Throwable -> L1b7
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73889q0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 256(0x100, double:1.265E-321)
            r2.f73889q0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
