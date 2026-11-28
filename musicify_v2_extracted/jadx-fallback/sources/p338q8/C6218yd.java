package p338q8;

/* JADX INFO: renamed from: q8.yd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6218yd extends p338q8.AbstractC6201xd {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73960q0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final android.widget.FrameLayout f73961j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final com.apple.android.music.common.views.ContentArtDancingBarView f73962k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f73963l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final com.apple.android.music.common.views.ContentArtDancingBarView f73964m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final com.apple.android.music.social.views.SocialBadgeView f73965n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f73966o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f73967p0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6218yd.f73960q0 = r0
            r1 = 2131363575(0x7f0a06f7, float:1.8346963E38)
            r2 = 1
            r0.put(r1, r2)
            r1 = 2131363462(0x7f0a0686, float:1.8346734E38)
            r2 = 11
            r0.put(r1, r2)
            r1 = 2131364549(0x7f0a0ac5, float:1.8348938E38)
            r2 = 12
            r0.put(r1, r2)
            return
    }

    public C6218yd(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            android.util.SparseIntArray r0 = p338q8.C6218yd.f73960q0
            r1 = 13
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r1, r2, r0)
            r1 = 10
            r1 = r0[r1]
            r6 = r1
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r1 = 5
            r1 = r0[r1]
            r7 = r1
            android.widget.FrameLayout r7 = (android.widget.FrameLayout) r7
            r1 = 3
            r1 = r0[r1]
            r8 = r1
            com.apple.android.music.common.CustomImageView r8 = (com.apple.android.music.common.CustomImageView) r8
            r1 = 11
            r1 = r0[r1]
            android.widget.FrameLayout r1 = (android.widget.FrameLayout) r1
            androidx.databinding.p r9 = new androidx.databinding.p
            r1 = 1
            r1 = r0[r1]
            android.view.ViewStub r1 = (android.view.ViewStub) r1
            r9.<init>(r1)
            r1 = 12
            r1 = r0[r1]
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
            r3 = r10
            r4 = r11
            r5 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10 = -1
            r3.f73967p0 = r10
            java.lang.Class<q8.w0> r10 = p338q8.InterfaceC6171w0.class
            r3.k(r10)
            com.apple.android.music.common.views.CustomTextView r10 = r3.f73870X
            r10.setTag(r2)
            android.widget.FrameLayout r10 = r3.f73871Y
            r10.setTag(r2)
            com.apple.android.music.common.CustomImageView r10 = r3.f73872Z
            r10.setTag(r2)
            androidx.databinding.p r10 = r3.f73873a0
            r10.f30598e = r3
            r10 = 0
            r10 = r0[r10]
            android.widget.RelativeLayout r10 = (android.widget.RelativeLayout) r10
            r10.setTag(r2)
            r10 = 2
            r10 = r0[r10]
            android.widget.FrameLayout r10 = (android.widget.FrameLayout) r10
            r3.f73961j0 = r10
            r10.setTag(r2)
            r10 = 4
            r10 = r0[r10]
            com.apple.android.music.common.views.ContentArtDancingBarView r10 = (com.apple.android.music.common.views.ContentArtDancingBarView) r10
            r3.f73962k0 = r10
            r10.setTag(r2)
            r10 = 6
            r10 = r0[r10]
            com.apple.android.music.common.CustomImageView r10 = (com.apple.android.music.common.CustomImageView) r10
            r3.f73963l0 = r10
            r10.setTag(r2)
            r10 = 7
            r10 = r0[r10]
            com.apple.android.music.common.views.ContentArtDancingBarView r10 = (com.apple.android.music.common.views.ContentArtDancingBarView) r10
            r3.f73964m0 = r10
            r10.setTag(r2)
            r10 = 8
            r10 = r0[r10]
            com.apple.android.music.social.views.SocialBadgeView r10 = (com.apple.android.music.social.views.SocialBadgeView) r10
            r3.f73965n0 = r10
            r10.setTag(r2)
            r10 = 9
            r10 = r0[r10]
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r3.f73966o0 = r10
            r10.setTag(r2)
            r10 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r10, r3)
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L59
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f73967p0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f73967p0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f73967p0     // Catch: java.lang.Throwable -> L23
            r0 = 512(0x200, double:2.53E-321)
            long r4 = r4 | r0
            r2.f73967p0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 191(0xbf, float:2.68E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f73967p0     // Catch: java.lang.Throwable -> L34
            r0 = 1024(0x400, double:5.06E-321)
            long r4 = r4 | r0
            r2.f73967p0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L48
            monitor-enter(r2)
            long r4 = r2.f73967p0     // Catch: java.lang.Throwable -> L45
            r0 = 2048(0x800, double:1.012E-320)
            long r4 = r4 | r0
            r2.f73967p0 = r4     // Catch: java.lang.Throwable -> L45
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            return r3
        L45:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            throw r3
        L48:
            r5 = 137(0x89, float:1.92E-43)
            if (r4 != r5) goto L59
            monitor-enter(r2)
            long r4 = r2.f73967p0     // Catch: java.lang.Throwable -> L56
            r0 = 4096(0x1000, double:2.0237E-320)
            long r4 = r4 | r0
            r2.f73967p0 = r4     // Catch: java.lang.Throwable -> L56
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L56
            return r3
        L56:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L56
            throw r3
        L59:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 45
            r1 = 1
            if (r0 != r3) goto La
            q8.w0 r4 = (p338q8.InterfaceC6171w0) r4
            r2.f73880h0 = r4
            return r1
        La:
            r0 = 92
            if (r0 != r3) goto L14
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r2.q0(r4)
            return r1
        L14:
            r0 = 206(0xce, float:2.89E-43)
            if (r0 != r3) goto L22
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.s0(r3)
            return r1
        L22:
            r0 = 219(0xdb, float:3.07E-43)
            if (r0 != r3) goto L30
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.t0(r3)
            return r1
        L30:
            r0 = 13
            if (r0 != r3) goto L3e
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.o0(r3)
            return r1
        L3e:
            r0 = 336(0x150, float:4.71E-43)
            if (r0 != r3) goto L4c
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.setPosition(r3)
            return r1
        L4c:
            r0 = 233(0xe9, float:3.27E-43)
            if (r0 != r3) goto L5a
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.u0(r3)
            return r1
        L5a:
            r0 = 196(0xc4, float:2.75E-43)
            if (r0 != r3) goto L64
            java.lang.Float r4 = (java.lang.Float) r4
            r4.getClass()
            return r1
        L64:
            r0 = 95
            if (r0 != r3) goto L6e
            com.apple.android.music.common.R0 r4 = (com.apple.android.music.common.R0) r4
            r2.r0(r4)
            return r1
        L6e:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r45 = this;
            r1 = r45
            monitor-enter(r45)
            long r2 = r1.f73967p0     // Catch: java.lang.Throwable -> L349
            r4 = 0
            r1.f73967p0 = r4     // Catch: java.lang.Throwable -> L349
            monitor-exit(r45)     // Catch: java.lang.Throwable -> L349
            com.apple.android.music.model.CollectionItemView r9 = r1.f73874b0
            boolean r0 = r1.f73881i0
            boolean r6 = r1.f73878f0
            boolean r7 = r1.f73879g0
            int r8 = r1.f73876d0
            boolean r10 = r1.f73877e0
            com.apple.android.music.common.R0 r11 = r1.f73875c0
            r12 = 24065(0x5e01, double:1.18897E-319)
            long r12 = r12 & r2
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r13 = 17921(0x4601, double:8.854E-320)
            r17 = 22529(0x5801, double:1.1131E-319)
            r15 = 4194304(0x400000, double:2.0722615E-317)
            r19 = 1
            r20 = 0
            r21 = 8
            r22 = 16385(0x4001, double:8.0953E-320)
            r24 = r4
            r5 = 0
            if (r12 == 0) goto Ldd
            long r26 = r2 & r22
            int r12 = (r26 > r24 ? 1 : (r26 == r24 ? 0 : -1))
            if (r12 == 0) goto L7b
            int r26 = p338q8.I8.I(r9)
            if (r9 == 0) goto L4a
            java.util.Collection r5 = r9.getSocialProfiles()
            boolean r27 = r9.isPlaying()
            float r28 = r9.getImageAspectRatio()
            goto L50
        L4a:
            r28 = r5
            r5 = r20
            r27 = 0
        L50:
            if (r12 == 0) goto L5e
            if (r27 == 0) goto L5a
            r29 = 1048576(0x100000, double:5.180654E-318)
        L57:
            long r2 = r2 | r29
            goto L5e
        L5a:
            r29 = 524288(0x80000, double:2.590327E-318)
            goto L57
        L5e:
            if (r5 == 0) goto L63
            r12 = r19
            goto L64
        L63:
            r12 = 0
        L64:
            if (r27 == 0) goto L69
            r29 = 0
            goto L6b
        L69:
            r29 = r21
        L6b:
            long r30 = r2 & r22
            int r30 = (r30 > r24 ? 1 : (r30 == r24 ? 0 : -1))
            if (r30 == 0) goto L86
            if (r12 == 0) goto L75
            long r2 = r2 | r15
            goto L86
        L75:
            r30 = 2097152(0x200000, double:1.036131E-317)
            long r2 = r2 | r30
            goto L86
        L7b:
            r28 = r5
            r5 = r20
            r12 = 0
            r26 = 0
            r27 = 0
            r29 = 0
        L86:
            long r30 = r2 & r17
            int r30 = (r30 > r24 ? 1 : (r30 == r24 ? 0 : -1))
            if (r30 == 0) goto L97
            if (r9 == 0) goto L97
            boolean r30 = r9.isExplicit()
            java.lang.String r31 = r9.getTitle()
            goto L9b
        L97:
            r31 = r20
            r30 = 0
        L9b:
            long r32 = r2 & r13
            int r32 = (r32 > r24 ? 1 : (r32 == r24 ? 0 : -1))
            if (r32 == 0) goto Lc8
            if (r9 == 0) goto Lc8
            java.lang.String r20 = r9.getImageUrl()
            java.lang.String[] r32 = r9.getImageUrls()
            r35 = r30
            r34 = r31
            r42 = r20
            r20 = r5
            r5 = r28
            r43 = r15
            r16 = r8
            r8 = r42
            r15 = r29
            r28 = r43
        Lbf:
            r42 = r13
            r13 = r26
            r14 = r27
            r26 = r42
            goto Lef
        Lc8:
            r32 = r20
            r35 = r30
            r34 = r31
            r20 = r5
            r5 = r28
            r42 = r15
            r16 = r8
            r8 = r32
            r15 = r29
            r28 = r42
            goto Lbf
        Ldd:
            r26 = r13
            r28 = r15
            r32 = r20
            r34 = r32
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r35 = 0
            r16 = r8
            r8 = r34
        Lef:
            r30 = 16392(0x4008, double:8.0987E-320)
            long r36 = r2 & r30
            int r33 = (r36 > r24 ? 1 : (r36 == r24 ? 0 : -1))
            if (r33 == 0) goto L10f
            if (r33 == 0) goto L105
            if (r6 == 0) goto L101
            r36 = 1073741824(0x40000000, double:5.304989477E-315)
        Lfe:
            long r2 = r2 | r36
            goto L105
        L101:
            r36 = 536870912(0x20000000, double:2.65249474E-315)
            goto Lfe
        L105:
            if (r6 == 0) goto L10a
            r33 = 0
            goto L10c
        L10a:
            r33 = r21
        L10c:
            r38 = r33
            goto L111
        L10f:
            r38 = 0
        L111:
            long r28 = r2 & r28
            int r28 = (r28 > r24 ? 1 : (r28 == r24 ? 0 : -1))
            if (r28 == 0) goto L125
            if (r20 == 0) goto L11e
            int r20 = r20.size()
            goto L120
        L11e:
            r20 = 0
        L120:
            if (r20 <= 0) goto L125
            r20 = r19
            goto L127
        L125:
            r20 = 0
        L127:
            long r28 = r2 & r22
            int r28 = (r28 > r24 ? 1 : (r28 == r24 ? 0 : -1))
            if (r28 == 0) goto L170
            if (r12 == 0) goto L130
            goto L132
        L130:
            r20 = 0
        L132:
            if (r28 == 0) goto L140
            if (r20 == 0) goto L13c
            r28 = 16842752(0x1010000, double:8.321425E-317)
        L139:
            long r2 = r2 | r28
            goto L140
        L13c:
            r28 = 8421376(0x808000, double:4.1607126E-317)
            goto L139
        L140:
            if (r20 == 0) goto L145
            r12 = r21
            goto L146
        L145:
            r12 = 0
        L146:
            if (r20 == 0) goto L14b
            r20 = 0
            goto L14d
        L14b:
            r20 = r21
        L14d:
            if (r20 != 0) goto L150
            goto L152
        L150:
            r19 = 0
        L152:
            long r28 = r2 & r22
            int r28 = (r28 > r24 ? 1 : (r28 == r24 ? 0 : -1))
            if (r28 == 0) goto L164
            if (r19 == 0) goto L160
            r28 = 67371008(0x4040000, double:3.32857006E-316)
        L15d:
            long r2 = r2 | r28
            goto L164
        L160:
            r28 = 33685504(0x2020000, double:1.66428503E-316)
            goto L15d
        L164:
            if (r19 == 0) goto L169
            r28 = 0
            goto L16b
        L169:
            r28 = r21
        L16b:
            r39 = r20
            r40 = r28
            goto L177
        L170:
            r12 = 0
            r19 = 0
            r39 = 0
            r40 = 0
        L177:
            long r28 = r2 & r22
            int r20 = (r28 > r24 ? 1 : (r28 == r24 ? 0 : -1))
            if (r20 == 0) goto L199
            if (r19 == 0) goto L182
            r19 = r14
            goto L184
        L182:
            r19 = 0
        L184:
            if (r20 == 0) goto L192
            if (r19 == 0) goto L18e
            r28 = 268435456(0x10000000, double:1.32624737E-315)
        L18b:
            long r2 = r2 | r28
            goto L192
        L18e:
            r28 = 134217728(0x8000000, double:6.63123685E-316)
            goto L18b
        L192:
            if (r19 == 0) goto L196
            r21 = 0
        L196:
            r41 = r21
            goto L19b
        L199:
            r41 = 0
        L19b:
            long r19 = r2 & r22
            int r19 = (r19 > r24 ? 1 : (r19 == r24 ? 0 : -1))
            if (r19 == 0) goto L239
            com.apple.android.music.common.views.CustomTextView r4 = r1.f73870X
            p338q8.G0.t(r4, r9)
            q8.w0 r4 = r1.f73880h0
            q8.W2 r4 = r4.p()
            r20 = r0
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73870X
            r4.m(r0, r9)
            q8.w0 r0 = r1.f73880h0
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r4 = r1.f73870X
            r21 = r2
            r2 = 0
            r0.d(r4, r9, r2)
            android.widget.FrameLayout r0 = r1.f73871Y
            r4 = r39
            r0.setVisibility(r4)
            com.apple.android.music.common.CustomImageView r0 = r1.f73872Z
            r0.setAspectRatio(r5)
            androidx.databinding.p r0 = r1.f73873a0
            boolean r0 = r0.a()
            if (r0 == 0) goto L1de
            androidx.databinding.p r0 = r1.f73873a0
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            r2 = 75
            r0.j0(r2, r9)
        L1de:
            android.widget.FrameLayout r0 = r1.f73961j0
            r0.setVisibility(r12)
            com.apple.android.music.common.views.ContentArtDancingBarView r0 = r1.f73962k0
            r0.setVisibility(r15)
            com.apple.android.music.common.views.ContentArtDancingBarView r0 = r1.f73962k0
            r0.setAspectRatio(r5)
            com.apple.android.music.common.views.ContentArtDancingBarView r0 = r1.f73962k0
            r0.setContentItemForDancingBar(r9)
            com.apple.android.music.common.views.ContentArtDancingBarView r0 = r1.f73962k0
            r0.setPlaying(r14)
            com.apple.android.music.common.CustomImageView r0 = r1.f73963l0
            r0.setAspectRatio(r5)
            com.apple.android.music.common.CustomImageView r0 = r1.f73963l0
            r4 = r40
            r0.setVisibility(r4)
            com.apple.android.music.common.views.ContentArtDancingBarView r0 = r1.f73964m0
            r2 = r41
            r0.setVisibility(r2)
            com.apple.android.music.common.views.ContentArtDancingBarView r0 = r1.f73964m0
            r0.setAspectRatio(r5)
            com.apple.android.music.common.views.ContentArtDancingBarView r0 = r1.f73964m0
            r0.setContentItemForDancingBar(r9)
            com.apple.android.music.common.views.ContentArtDancingBarView r0 = r1.f73964m0
            r0.setPlaying(r14)
            com.apple.android.music.social.views.SocialBadgeView r0 = r1.f73965n0
            r0.setBadgeContentItem(r9)
            com.apple.android.music.social.views.SocialBadgeView r0 = r1.f73965n0
            r0.setVisibility(r4)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73966o0
            r0.setMaxLines(r13)
            q8.w0 r0 = r1.f73880h0
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r2 = r1.f73966o0
            r0.s(r2, r9)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73966o0
            p338q8.G0.t(r0, r9)
            goto L23d
        L239:
            r20 = r0
            r21 = r2
        L23d:
            long r2 = r21 & r26
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L261
            r0 = r6
            q8.w0 r6 = r1.f73880h0
            r2 = r7
            com.apple.android.music.common.CustomImageView r7 = r1.f73872Z
            r13 = 0
            r14 = 0
            r3 = r10
            r10 = 0
            r4 = r11
            r11 = 0
            r15 = 0
            r5 = r16
            r16 = 0
            r12 = r32
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            q8.w0 r6 = r1.f73880h0
            com.apple.android.music.common.CustomImageView r7 = r1.f73963l0
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L267
        L261:
            r0 = r6
            r2 = r7
            r3 = r10
            r4 = r11
            r5 = r16
        L267:
            r6 = 16640(0x4100, double:8.2213E-320)
            long r6 = r21 & r6
            int r6 = (r6 > r24 ? 1 : (r6 == r24 ? 0 : -1))
            if (r6 == 0) goto L280
            androidx.databinding.p r6 = r1.f73873a0
            boolean r6 = r6.a()
            if (r6 == 0) goto L280
            androidx.databinding.p r6 = r1.f73873a0
            androidx.databinding.ViewDataBinding r6 = r6.f30595b
            r7 = 95
            r6.j0(r7, r4)
        L280:
            long r6 = r21 & r30
            int r4 = (r6 > r24 ? 1 : (r6 == r24 ? 0 : -1))
            if (r4 == 0) goto L2ac
            androidx.databinding.p r4 = r1.f73873a0
            boolean r4 = r4.a()
            if (r4 == 0) goto L29b
            androidx.databinding.p r4 = r1.f73873a0
            androidx.databinding.ViewDataBinding r4 = r4.f30595b
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r6 = 219(0xdb, float:3.07E-43)
            r4.j0(r6, r0)
        L29b:
            androidx.databinding.p r0 = r1.f73873a0
            boolean r0 = r0.a()
            if (r0 != 0) goto L2ac
            androidx.databinding.p r0 = r1.f73873a0
            android.view.ViewStub r0 = r0.f30594a
            r4 = r38
            r0.setVisibility(r4)
        L2ac:
            r6 = 16388(0x4004, double:8.0967E-320)
            long r6 = r21 & r6
            int r0 = (r6 > r24 ? 1 : (r6 == r24 ? 0 : -1))
            if (r0 == 0) goto L2c9
            androidx.databinding.p r0 = r1.f73873a0
            boolean r0 = r0.a()
            if (r0 == 0) goto L2c9
            androidx.databinding.p r0 = r1.f73873a0
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r20)
            r6 = 206(0xce, float:2.89E-43)
            r0.j0(r6, r4)
        L2c9:
            r6 = 16400(0x4010, double:8.1027E-320)
            long r6 = r21 & r6
            int r0 = (r6 > r24 ? 1 : (r6 == r24 ? 0 : -1))
            if (r0 == 0) goto L2e6
            androidx.databinding.p r0 = r1.f73873a0
            boolean r0 = r0.a()
            if (r0 == 0) goto L2e6
            androidx.databinding.p r0 = r1.f73873a0
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r4 = 13
            r0.j0(r4, r2)
        L2e6:
            r6 = 16416(0x4020, double:8.1106E-320)
            long r6 = r21 & r6
            int r0 = (r6 > r24 ? 1 : (r6 == r24 ? 0 : -1))
            if (r0 == 0) goto L303
            androidx.databinding.p r0 = r1.f73873a0
            boolean r0 = r0.a()
            if (r0 == 0) goto L303
            androidx.databinding.p r0 = r1.f73873a0
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
            r4 = 76
            r0.j0(r4, r2)
        L303:
            r4 = 16448(0x4040, double:8.1264E-320)
            long r4 = r21 & r4
            int r0 = (r4 > r24 ? 1 : (r4 == r24 ? 0 : -1))
            if (r0 == 0) goto L320
            androidx.databinding.p r0 = r1.f73873a0
            boolean r0 = r0.a()
            if (r0 == 0) goto L320
            androidx.databinding.p r0 = r1.f73873a0
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r3)
            r3 = 233(0xe9, float:3.27E-43)
            r0.j0(r3, r2)
        L320:
            r2 = 18433(0x4801, double:9.107E-320)
            long r2 = r21 & r2
            int r0 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            if (r0 == 0) goto L330
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73966o0
            r2 = r34
            I2.e.a(r0, r2)
            goto L332
        L330:
            r2 = r34
        L332:
            long r3 = r21 & r17
            int r0 = (r3 > r24 ? 1 : (r3 == r24 ? 0 : -1))
            if (r0 == 0) goto L33f
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73966o0
            r4 = r35
            p338q8.T1.b(r0, r4, r2)
        L33f:
            androidx.databinding.p r0 = r1.f73873a0
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            if (r0 == 0) goto L348
            r0.m()
        L348:
            return
        L349:
            r0 = move-exception
            monitor-exit(r45)     // Catch: java.lang.Throwable -> L349
            throw r0
    }

    @Override // p338q8.AbstractC6201xd
    public final void o0(boolean r5) {
            r4 = this;
            r4.f73879g0 = r5
            monitor-enter(r4)
            long r0 = r4.f73967p0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f73967p0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 13
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6201xd
    public final void p0(p338q8.InterfaceC6171w0 r1) {
            r0 = this;
            r0.f73880h0 = r1
            return
    }

    @Override // p338q8.AbstractC6201xd
    public final void q0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f73874b0 = r5
            monitor-enter(r4)
            long r0 = r4.f73967p0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f73967p0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.AbstractC6201xd
    public final void r0(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f73875c0 = r5
            monitor-enter(r4)
            long r0 = r4.f73967p0     // Catch: java.lang.Throwable -> L14
            r2 = 256(0x100, double:1.265E-321)
            long r0 = r0 | r2
            r4.f73967p0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.AbstractC6201xd
    public final void s0(boolean r5) {
            r4 = this;
            r4.f73881i0 = r5
            monitor-enter(r4)
            long r0 = r4.f73967p0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f73967p0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 206(0xce, float:2.89E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6201xd
    public final void setPosition(int r5) {
            r4 = this;
            r4.f73876d0 = r5
            monitor-enter(r4)
            long r0 = r4.f73967p0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f73967p0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 336(0x150, float:4.71E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6201xd
    public final void t0(boolean r5) {
            r4 = this;
            r4.f73878f0 = r5
            monitor-enter(r4)
            long r0 = r4.f73967p0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f73967p0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 219(0xdb, float:3.07E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6201xd
    public final void u0(boolean r5) {
            r4 = this;
            r4.f73877e0 = r5
            monitor-enter(r4)
            long r0 = r4.f73967p0     // Catch: java.lang.Throwable -> L14
            r2 = 64
            long r0 = r0 | r2
            r4.f73967p0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 233(0xe9, float:3.27E-43)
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
            long r0 = r4.f73967p0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 16384(0x4000, double:8.095E-320)
            r2.f73967p0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
