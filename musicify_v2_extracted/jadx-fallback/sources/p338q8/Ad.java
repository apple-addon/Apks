package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ad extends p338q8.AbstractC6235zd {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final android.util.SparseIntArray f69570p0 = null;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final com.apple.android.music.common.views.ContentArtDancingBarView f69571l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f69572m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final com.apple.android.music.social.views.SocialBadgeView f69573n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public long f69574o0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Ad.f69570p0 = r0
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

    public Ad(androidx.databinding.f r14, android.view.View r15) {
            r13 = this;
            android.util.SparseIntArray r0 = p338q8.Ad.f69570p0
            r1 = 13
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r14, r15, r1, r2, r0)
            r1 = 10
            r1 = r0[r1]
            r6 = r1
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r1 = 8
            r1 = r0[r1]
            r7 = r1
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r1 = 4
            r1 = r0[r1]
            r8 = r1
            android.widget.FrameLayout r8 = (android.widget.FrameLayout) r8
            r1 = 2
            r1 = r0[r1]
            r9 = r1
            com.apple.android.music.common.CustomImageView r9 = (com.apple.android.music.common.CustomImageView) r9
            r1 = 11
            r1 = r0[r1]
            android.widget.FrameLayout r1 = (android.widget.FrameLayout) r1
            androidx.databinding.p r10 = new androidx.databinding.p
            r1 = 1
            r1 = r0[r1]
            android.view.ViewStub r1 = (android.view.ViewStub) r1
            r10.<init>(r1)
            r1 = 6
            r1 = r0[r1]
            r11 = r1
            com.apple.android.music.common.views.ContentArtDancingBarView r11 = (com.apple.android.music.common.views.ContentArtDancingBarView) r11
            r1 = 12
            r1 = r0[r1]
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
            r1 = 9
            r1 = r0[r1]
            r12 = r1
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r3 = r13
            r4 = r14
            r5 = r15
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13 = -1
            r3.f69574o0 = r13
            java.lang.Class<q8.w0> r13 = p338q8.InterfaceC6171w0.class
            r3.k(r13)
            com.apple.android.music.common.views.CustomTextView r13 = r3.f74089X
            r13.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r13 = r3.f74090Y
            r13.setTag(r2)
            android.widget.FrameLayout r13 = r3.f74091Z
            r13.setTag(r2)
            com.apple.android.music.common.CustomImageView r13 = r3.f74092a0
            r13.setTag(r2)
            androidx.databinding.p r13 = r3.f74093b0
            r13.f30598e = r3
            com.apple.android.music.common.views.ContentArtDancingBarView r13 = r3.f74094c0
            r13.setTag(r2)
            r13 = 0
            r13 = r0[r13]
            android.widget.RelativeLayout r13 = (android.widget.RelativeLayout) r13
            r13.setTag(r2)
            r13 = 3
            r13 = r0[r13]
            com.apple.android.music.common.views.ContentArtDancingBarView r13 = (com.apple.android.music.common.views.ContentArtDancingBarView) r13
            r3.f69571l0 = r13
            r13.setTag(r2)
            r13 = 5
            r13 = r0[r13]
            com.apple.android.music.common.CustomImageView r13 = (com.apple.android.music.common.CustomImageView) r13
            r3.f69572m0 = r13
            r13.setTag(r2)
            r13 = 7
            r13 = r0[r13]
            com.apple.android.music.social.views.SocialBadgeView r13 = (com.apple.android.music.social.views.SocialBadgeView) r13
            r3.f69573n0 = r13
            r13.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r13 = r3.f74095d0
            r13.setTag(r2)
            r13 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r13, r3)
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
            long r4 = r2.f69574o0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f69574o0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f69574o0     // Catch: java.lang.Throwable -> L23
            r0 = 256(0x100, double:1.265E-321)
            long r4 = r4 | r0
            r2.f69574o0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f69574o0     // Catch: java.lang.Throwable -> L34
            r0 = 512(0x200, double:2.53E-321)
            long r4 = r4 | r0
            r2.f69574o0 = r4     // Catch: java.lang.Throwable -> L34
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
            long r4 = r2.f69574o0     // Catch: java.lang.Throwable -> L45
            r0 = 1024(0x400, double:5.06E-321)
            long r4 = r4 | r0
            r2.f69574o0 = r4     // Catch: java.lang.Throwable -> L45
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
            long r4 = r2.f69574o0     // Catch: java.lang.Throwable -> L56
            r0 = 2048(0x800, double:1.012E-320)
            long r4 = r4 | r0
            r2.f69574o0 = r4     // Catch: java.lang.Throwable -> L56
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
            r2.f74102k0 = r4
            return r1
        La:
            r0 = 92
            if (r0 != r3) goto L14
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r2.q0(r4)
            return r1
        L14:
            r0 = 219(0xdb, float:3.07E-43)
            if (r0 != r3) goto L22
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.s0(r3)
            return r1
        L22:
            r0 = 13
            if (r0 != r3) goto L30
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.o0(r3)
            return r1
        L30:
            r0 = 336(0x150, float:4.71E-43)
            if (r0 != r3) goto L3e
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.setPosition(r3)
            return r1
        L3e:
            r0 = 233(0xe9, float:3.27E-43)
            if (r0 != r3) goto L4c
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.t0(r3)
            return r1
        L4c:
            r0 = 196(0xc4, float:2.75E-43)
            if (r0 != r3) goto L56
            java.lang.Float r4 = (java.lang.Float) r4
            r4.getClass()
            return r1
        L56:
            r0 = 95
            if (r0 != r3) goto L60
            com.apple.android.music.common.R0 r4 = (com.apple.android.music.common.R0) r4
            r2.r0(r4)
            return r1
        L60:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r44 = this;
            r1 = r44
            monitor-enter(r44)
            long r2 = r1.f69574o0     // Catch: java.lang.Throwable -> L350
            r4 = 0
            r1.f69574o0 = r4     // Catch: java.lang.Throwable -> L350
            monitor-exit(r44)     // Catch: java.lang.Throwable -> L350
            com.apple.android.music.model.CollectionItemView r9 = r1.f74096e0
            boolean r0 = r1.f74100i0
            boolean r6 = r1.f74101j0
            int r7 = r1.f74098g0
            boolean r8 = r1.f74099h0
            com.apple.android.music.common.R0 r10 = r1.f74097f0
            r11 = 12033(0x2f01, double:5.945E-320)
            long r11 = r11 & r2
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r12 = 8961(0x2301, double:4.4273E-320)
            r17 = 11265(0x2c01, double:5.5656E-320)
            r14 = 524288(0x80000, double:2.590327E-318)
            r16 = 0
            r19 = 1
            r20 = 8193(0x2001, double:4.048E-320)
            r22 = r4
            r5 = 0
            if (r11 == 0) goto Lce
            long r24 = r2 & r20
            int r11 = (r24 > r22 ? 1 : (r24 == r22 ? 0 : -1))
            if (r11 == 0) goto L65
            int r24 = p338q8.I8.I(r9)
            if (r9 == 0) goto L4a
            java.util.Collection r5 = r9.getSocialProfiles()
            boolean r25 = r9.isPlaying()
            int r26 = r9.getPositionInPlaylist()
            float r27 = r9.getImageAspectRatio()
            goto L52
        L4a:
            r27 = r5
            r5 = r16
            r25 = 0
            r26 = 0
        L52:
            if (r5 == 0) goto L57
            r28 = r19
            goto L59
        L57:
            r28 = 0
        L59:
            if (r11 == 0) goto L71
            if (r28 == 0) goto L5f
            long r2 = r2 | r14
            goto L71
        L5f:
            r29 = 262144(0x40000, double:1.295163E-318)
            long r2 = r2 | r29
            goto L71
        L65:
            r27 = r5
            r5 = r16
            r24 = 0
            r25 = 0
            r26 = 0
            r28 = 0
        L71:
            long r29 = r2 & r17
            int r11 = (r29 > r22 ? 1 : (r29 == r22 ? 0 : -1))
            if (r11 == 0) goto L82
            if (r9 == 0) goto L82
            boolean r11 = r9.isExplicit()
            java.lang.String r29 = r9.getTitle()
            goto L85
        L82:
            r29 = r16
            r11 = 0
        L85:
            long r30 = r2 & r12
            int r30 = (r30 > r22 ? 1 : (r30 == r22 ? 0 : -1))
            if (r30 == 0) goto Lb4
            if (r9 == 0) goto Lb4
            java.lang.String r16 = r9.getImageUrl()
            java.lang.String[] r30 = r9.getImageUrls()
            r32 = r29
            r40 = r16
            r16 = r5
            r5 = r27
            r41 = r26
            r26 = r8
            r8 = r40
            r42 = r12
            r13 = r24
            r12 = r30
            r29 = r42
            r42 = r14
            r14 = r25
            r24 = r42
            r15 = r41
            goto Ldf
        Lb4:
            r32 = r29
            r29 = r12
            r12 = r16
            r13 = r24
            r16 = r5
            r5 = r27
            r40 = r26
            r26 = r8
            r8 = r12
            r41 = r14
            r14 = r25
            r24 = r41
            r15 = r40
            goto Ldf
        Lce:
            r26 = r8
            r29 = r12
            r24 = r14
            r8 = r16
            r12 = r8
            r32 = r12
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r28 = 0
        Ldf:
            r33 = 8196(0x2004, double:4.0494E-320)
            long r35 = r2 & r33
            int r27 = (r35 > r22 ? 1 : (r35 == r22 ? 0 : -1))
            r31 = 8
            if (r27 == 0) goto Lfd
            if (r27 == 0) goto Lf7
            if (r0 == 0) goto Lf3
            r35 = 8388608(0x800000, double:4.144523E-317)
        Lf0:
            long r2 = r2 | r35
            goto Lf7
        Lf3:
            r35 = 4194304(0x400000, double:2.0722615E-317)
            goto Lf0
        Lf7:
            if (r0 == 0) goto Lfa
            goto Lfd
        Lfa:
            r27 = r31
            goto Lff
        Lfd:
            r27 = 0
        Lff:
            long r24 = r2 & r24
            int r24 = (r24 > r22 ? 1 : (r24 == r22 ? 0 : -1))
            if (r24 == 0) goto L113
            if (r16 == 0) goto L10c
            int r16 = r16.size()
            goto L10e
        L10c:
            r16 = 0
        L10e:
            if (r16 <= 0) goto L113
            r16 = r19
            goto L115
        L113:
            r16 = 0
        L115:
            long r24 = r2 & r20
            int r24 = (r24 > r22 ? 1 : (r24 == r22 ? 0 : -1))
            if (r24 == 0) goto L196
            if (r28 == 0) goto L11e
            goto L120
        L11e:
            r16 = 0
        L120:
            if (r24 == 0) goto L12d
            if (r16 == 0) goto L12a
            r24 = 32768(0x8000, double:1.61895E-319)
        L127:
            long r2 = r2 | r24
            goto L12d
        L12a:
            r24 = 16384(0x4000, double:8.095E-320)
            goto L127
        L12d:
            if (r16 == 0) goto L132
            r16 = r31
            goto L134
        L132:
            r16 = 0
        L134:
            if (r16 != 0) goto L139
            r24 = r19
            goto L13b
        L139:
            r24 = 0
        L13b:
            if (r16 != 0) goto L140
            r25 = r19
            goto L142
        L140:
            r25 = 0
        L142:
            long r35 = r2 & r20
            int r28 = (r35 > r22 ? 1 : (r35 == r22 ? 0 : -1))
            if (r28 == 0) goto L154
            if (r24 == 0) goto L150
            r35 = 33554432(0x2000000, double:1.6578092E-316)
        L14d:
            long r2 = r2 | r35
            goto L154
        L150:
            r35 = 16777216(0x1000000, double:8.289046E-317)
            goto L14d
        L154:
            long r35 = r2 & r20
            int r28 = (r35 > r22 ? 1 : (r35 == r22 ? 0 : -1))
            if (r28 == 0) goto L166
            if (r25 == 0) goto L162
            r35 = 131072(0x20000, double:6.4758E-319)
        L15f:
            long r2 = r2 | r35
            goto L166
        L162:
            r35 = 65536(0x10000, double:3.2379E-319)
            goto L15f
        L166:
            if (r24 == 0) goto L16b
            r24 = r31
            goto L16d
        L16b:
            r24 = 0
        L16d:
            if (r25 == 0) goto L172
            r25 = r31
            goto L174
        L172:
            r25 = 0
        L174:
            if (r24 != 0) goto L177
            goto L179
        L177:
            r19 = 0
        L179:
            long r35 = r2 & r20
            int r24 = (r35 > r22 ? 1 : (r35 == r22 ? 0 : -1))
            if (r24 == 0) goto L18b
            if (r19 == 0) goto L187
            r35 = 2097152(0x200000, double:1.036131E-317)
        L184:
            long r2 = r2 | r35
            goto L18b
        L187:
            r35 = 1048576(0x100000, double:5.180654E-318)
            goto L184
        L18b:
            if (r19 == 0) goto L18f
            r31 = 0
        L18f:
            r37 = r16
            r38 = r25
            r39 = r31
            goto L19c
        L196:
            r37 = 0
            r38 = 0
            r39 = 0
        L19c:
            long r19 = r2 & r20
            int r16 = (r19 > r22 ? 1 : (r19 == r22 ? 0 : -1))
            if (r16 == 0) goto L250
            q8.w0 r4 = r1.f74102k0
            q8.W2 r4 = r4.p()
            r19 = r0
            com.apple.android.music.common.views.CustomTextView r0 = r1.f74089X
            r4.H(r0, r9)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f74089X
            p338q8.G0.t(r0, r9)
            q8.w0 r0 = r1.f74102k0
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r4 = r1.f74089X
            r0.m(r4, r9)
            q8.w0 r0 = r1.f74102k0
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r4 = r1.f74089X
            r20 = r2
            r2 = 0
            r0.d(r4, r9, r2)
            q8.w0 r0 = r1.f74102k0
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r2 = r1.f74090Y
            r0.j(r2, r15)
            android.widget.FrameLayout r0 = r1.f74091Z
            r4 = r38
            r0.setVisibility(r4)
            com.apple.android.music.common.CustomImageView r0 = r1.f74092a0
            r4 = r37
            r0.setVisibility(r4)
            com.apple.android.music.common.CustomImageView r0 = r1.f74092a0
            r0.setAspectRatio(r5)
            androidx.databinding.p r0 = r1.f74093b0
            boolean r0 = r0.a()
            if (r0 == 0) goto L1fc
            androidx.databinding.p r0 = r1.f74093b0
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            r2 = 75
            r0.j0(r2, r9)
        L1fc:
            com.apple.android.music.common.views.ContentArtDancingBarView r0 = r1.f74094c0
            r2 = r39
            r0.setVisibility(r2)
            com.apple.android.music.common.views.ContentArtDancingBarView r0 = r1.f74094c0
            r0.setAspectRatio(r5)
            com.apple.android.music.common.views.ContentArtDancingBarView r0 = r1.f74094c0
            r0.setContentItemForDancingBar(r9)
            com.apple.android.music.common.views.ContentArtDancingBarView r0 = r1.f74094c0
            r0.setPlaying(r14)
            com.apple.android.music.common.views.ContentArtDancingBarView r0 = r1.f69571l0
            r0.setVisibility(r4)
            com.apple.android.music.common.views.ContentArtDancingBarView r0 = r1.f69571l0
            r0.setAspectRatio(r5)
            com.apple.android.music.common.views.ContentArtDancingBarView r0 = r1.f69571l0
            r0.setContentItemForDancingBar(r9)
            com.apple.android.music.common.views.ContentArtDancingBarView r0 = r1.f69571l0
            r0.setPlaying(r14)
            com.apple.android.music.common.CustomImageView r0 = r1.f69572m0
            r0.setVisibility(r2)
            com.apple.android.music.common.CustomImageView r0 = r1.f69572m0
            r0.setAspectRatio(r5)
            com.apple.android.music.social.views.SocialBadgeView r0 = r1.f69573n0
            r0.setVisibility(r2)
            com.apple.android.music.social.views.SocialBadgeView r0 = r1.f69573n0
            r0.setBadgeContentItem(r9)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f74095d0
            r0.setMaxLines(r13)
            q8.w0 r0 = r1.f74102k0
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r2 = r1.f74095d0
            r0.s(r2, r9)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f74095d0
            p338q8.G0.t(r0, r9)
            goto L254
        L250:
            r19 = r0
            r20 = r2
        L254:
            long r2 = r20 & r29
            int r0 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r0 == 0) goto L274
            r0 = r6
            q8.w0 r6 = r1.f74102k0
            r2 = r7
            com.apple.android.music.common.CustomImageView r7 = r1.f74092a0
            r13 = 0
            r14 = 0
            r3 = r10
            r10 = 0
            r4 = r11
            r11 = 0
            r15 = 0
            r16 = 0
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            q8.w0 r6 = r1.f74102k0
            com.apple.android.music.common.CustomImageView r7 = r1.f69572m0
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L278
        L274:
            r0 = r6
            r2 = r7
            r3 = r10
            r4 = r11
        L278:
            r5 = 8320(0x2080, double:4.1106E-320)
            long r5 = r20 & r5
            int r5 = (r5 > r22 ? 1 : (r5 == r22 ? 0 : -1))
            if (r5 == 0) goto L291
            androidx.databinding.p r5 = r1.f74093b0
            boolean r5 = r5.a()
            if (r5 == 0) goto L291
            androidx.databinding.p r5 = r1.f74093b0
            androidx.databinding.ViewDataBinding r5 = r5.f30595b
            r6 = 95
            r5.j0(r6, r3)
        L291:
            long r5 = r20 & r33
            int r3 = (r5 > r22 ? 1 : (r5 == r22 ? 0 : -1))
            if (r3 == 0) goto L2d2
            androidx.databinding.p r3 = r1.f74093b0
            boolean r3 = r3.a()
            if (r3 == 0) goto L2ac
            androidx.databinding.p r3 = r1.f74093b0
            androidx.databinding.ViewDataBinding r3 = r3.f30595b
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r19)
            r6 = 219(0xdb, float:3.07E-43)
            r3.j0(r6, r5)
        L2ac:
            androidx.databinding.p r3 = r1.f74093b0
            boolean r3 = r3.a()
            if (r3 == 0) goto L2c1
            androidx.databinding.p r3 = r1.f74093b0
            androidx.databinding.ViewDataBinding r3 = r3.f30595b
            java.lang.Integer r5 = java.lang.Integer.valueOf(r27)
            r6 = 77
            r3.j0(r6, r5)
        L2c1:
            androidx.databinding.p r3 = r1.f74093b0
            boolean r3 = r3.a()
            if (r3 != 0) goto L2d2
            androidx.databinding.p r3 = r1.f74093b0
            android.view.ViewStub r3 = r3.f30594a
            r5 = r27
            r3.setVisibility(r5)
        L2d2:
            r5 = 8200(0x2008, double:4.0513E-320)
            long r5 = r20 & r5
            int r3 = (r5 > r22 ? 1 : (r5 == r22 ? 0 : -1))
            if (r3 == 0) goto L2ef
            androidx.databinding.p r3 = r1.f74093b0
            boolean r3 = r3.a()
            if (r3 == 0) goto L2ef
            androidx.databinding.p r3 = r1.f74093b0
            androidx.databinding.ViewDataBinding r3 = r3.f30595b
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r5 = 13
            r3.j0(r5, r0)
        L2ef:
            r5 = 8208(0x2010, double:4.0553E-320)
            long r5 = r20 & r5
            int r0 = (r5 > r22 ? 1 : (r5 == r22 ? 0 : -1))
            if (r0 == 0) goto L30c
            androidx.databinding.p r0 = r1.f74093b0
            boolean r0 = r0.a()
            if (r0 == 0) goto L30c
            androidx.databinding.p r0 = r1.f74093b0
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = 76
            r0.j0(r3, r2)
        L30c:
            r2 = 8224(0x2020, double:4.063E-320)
            long r2 = r20 & r2
            int r0 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r0 == 0) goto L329
            androidx.databinding.p r0 = r1.f74093b0
            boolean r0 = r0.a()
            if (r0 == 0) goto L329
            androidx.databinding.p r0 = r1.f74093b0
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r26)
            r3 = 233(0xe9, float:3.27E-43)
            r0.j0(r3, r2)
        L329:
            r2 = 9217(0x2401, double:4.554E-320)
            long r2 = r20 & r2
            int r0 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r0 == 0) goto L339
            com.apple.android.music.common.views.CustomTextView r0 = r1.f74095d0
            r2 = r32
            I2.e.a(r0, r2)
            goto L33b
        L339:
            r2 = r32
        L33b:
            long r5 = r20 & r17
            int r0 = (r5 > r22 ? 1 : (r5 == r22 ? 0 : -1))
            if (r0 == 0) goto L346
            com.apple.android.music.common.views.CustomTextView r0 = r1.f74095d0
            p338q8.T1.b(r0, r4, r2)
        L346:
            androidx.databinding.p r0 = r1.f74093b0
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            if (r0 == 0) goto L34f
            r0.m()
        L34f:
            return
        L350:
            r0 = move-exception
            monitor-exit(r44)     // Catch: java.lang.Throwable -> L350
            throw r0
    }

    @Override // p338q8.AbstractC6235zd
    public final void o0(boolean r5) {
            r4 = this;
            r4.f74101j0 = r5
            monitor-enter(r4)
            long r0 = r4.f69574o0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f69574o0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.AbstractC6235zd
    public final void p0(p338q8.InterfaceC6171w0 r1) {
            r0 = this;
            r0.f74102k0 = r1
            return
    }

    @Override // p338q8.AbstractC6235zd
    public final void q0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f74096e0 = r5
            monitor-enter(r4)
            long r0 = r4.f69574o0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f69574o0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.AbstractC6235zd
    public final void r0(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f74097f0 = r5
            monitor-enter(r4)
            long r0 = r4.f69574o0     // Catch: java.lang.Throwable -> L14
            r2 = 128(0x80, double:6.3E-322)
            long r0 = r0 | r2
            r4.f69574o0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.AbstractC6235zd
    public final void s0(boolean r5) {
            r4 = this;
            r4.f74100i0 = r5
            monitor-enter(r4)
            long r0 = r4.f69574o0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f69574o0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.AbstractC6235zd
    public final void setPosition(int r5) {
            r4 = this;
            r4.f74098g0 = r5
            monitor-enter(r4)
            long r0 = r4.f69574o0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f69574o0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.AbstractC6235zd
    public final void t0(boolean r5) {
            r4 = this;
            r4.f74099h0 = r5
            monitor-enter(r4)
            long r0 = r4.f69574o0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f69574o0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f69574o0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 8192(0x2000, double:4.0474E-320)
            r2.f69574o0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
