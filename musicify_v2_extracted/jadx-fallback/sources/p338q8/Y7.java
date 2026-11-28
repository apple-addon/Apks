package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y7 extends p338q8.X7 implements U8.c.a, U8.b.a {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f71625o0 = null;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71626p0 = null;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final android.widget.RelativeLayout f71627g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final p338q8.Oc f71628h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71629i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71630j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final U8.c f71631k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final U8.b f71632l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final U8.b f71633m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f71634n0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 10
            r0.<init>(r1)
            p338q8.Y7.f71625o0 = r0
            java.lang.String r1 = "shows_bookmark_bar"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 8
            int[] r2 = new int[]{r2}
            r3 = 2131560237(0x7f0d072d, float:1.874584E38)
            int[] r3 = new int[]{r3}
            r4 = 2
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Y7.f71626p0 = r0
            r1 = 2131363595(0x7f0a070b, float:1.8347003E38)
            r2 = 9
            r0.put(r1, r2)
            return
    }

    public Y7(androidx.databinding.f r13, android.view.View r14) {
            r12 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.Y7.f71625o0
            android.util.SparseIntArray r1 = p338q8.Y7.f71626p0
            r2 = 10
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r13, r14, r2, r0, r1)
            r1 = 3
            r2 = r0[r1]
            r6 = r2
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            r2 = 1
            r3 = r0[r2]
            r7 = r3
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r3 = 6
            r3 = r0[r3]
            r8 = r3
            com.apple.android.music.common.views.TintableImageView r8 = (com.apple.android.music.common.views.TintableImageView) r8
            r11 = 2
            r3 = r0[r11]
            r9 = r3
            android.widget.FrameLayout r9 = (android.widget.FrameLayout) r9
            r3 = 9
            r3 = r0[r3]
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            r3 = 7
            r3 = r0[r3]
            r10 = r3
            com.apple.android.music.common.TrackActionButton r10 = (com.apple.android.music.common.TrackActionButton) r10
            r3 = r12
            r4 = r13
            r5 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r12 = -1
            r3.f71634n0 = r12
            java.lang.Class<q8.w0> r12 = p338q8.InterfaceC6171w0.class
            r3.k(r12)
            com.apple.android.music.common.CustomImageView r12 = r3.f71531X
            r13 = 0
            r12.setTag(r13)
            android.widget.ImageView r12 = r3.f71532Y
            r12.setTag(r13)
            com.apple.android.music.common.views.TintableImageView r12 = r3.f71533Z
            r12.setTag(r13)
            android.widget.FrameLayout r12 = r3.f71534a0
            r12.setTag(r13)
            r12 = 0
            r12 = r0[r12]
            android.widget.RelativeLayout r12 = (android.widget.RelativeLayout) r12
            r3.f71627g0 = r12
            r12.setTag(r13)
            r12 = 8
            r12 = r0[r12]
            q8.Oc r12 = (p338q8.Oc) r12
            r3.f71628h0 = r12
            if (r12 == 0) goto L68
            r12.l = r3
        L68:
            r12 = 4
            r12 = r0[r12]
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r3.f71629i0 = r12
            r12.setTag(r13)
            r12 = 5
            r12 = r0[r12]
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r3.f71630j0 = r12
            r12.setTag(r13)
            com.apple.android.music.common.TrackActionButton r12 = r3.f71535b0
            r12.setTag(r13)
            r12 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r12, r3)
            U8.c r12 = new U8.c
            r12.<init>(r3, r11)
            r3.f71631k0 = r12
            U8.b r12 = new U8.b
            r12.<init>(r3, r1)
            r3.f71632l0 = r12
            U8.b r12 = new U8.b
            r12.<init>(r3, r2)
            r3.f71633m0 = r12
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L26
        L3:
            com.apple.android.music.model.BaseShow r5 = (com.apple.android.music.model.BaseShow) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f71634n0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f71634n0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f71634n0     // Catch: java.lang.Throwable -> L23
            r0 = 16
            long r4 = r4 | r0
            r2.f71634n0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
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
            com.apple.android.music.common.R0 r3 = r1.f71537d0
            int r0 = r1.f71538e0
            com.apple.android.music.model.BaseShow r1 = r1.f71536c0
            if (r3 == 0) goto L1e
            r3.s(r0, r2, r1)
            return
        L13:
            com.apple.android.music.common.R0 r3 = r1.f71537d0
            int r0 = r1.f71538e0
            com.apple.android.music.model.BaseShow r1 = r1.f71536c0
            if (r3 == 0) goto L1e
            r3.z(r0, r2, r1)
        L1e:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f71537d0
            int r1 = r2.f71538e0
            com.apple.android.music.model.BaseShow r2 = r2.f71536c0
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
            r5.f71539f0 = r6
            monitor-enter(r5)
            long r6 = r5.f71634n0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f71634n0 = r6     // Catch: java.lang.Throwable -> L1d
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
            r5.f71538e0 = r6
            monitor-enter(r5)
            long r6 = r5.f71634n0     // Catch: java.lang.Throwable -> L3c
            r2 = 4
            long r6 = r6 | r2
            r5.f71634n0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L5e
            com.apple.android.music.model.BaseShow r7 = (com.apple.android.music.model.BaseShow) r7
            r5.n0(r1, r7)
            r5.f71536c0 = r7
            monitor-enter(r5)
            long r6 = r5.f71634n0     // Catch: java.lang.Throwable -> L5b
            r3 = 1
            long r6 = r6 | r3
            r5.f71634n0 = r6     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L5b:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            throw r6
        L5e:
            r2 = 95
            if (r2 != r6) goto L79
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f71537d0 = r7
            monitor-enter(r5)
            long r6 = r5.f71634n0     // Catch: java.lang.Throwable -> L76
            r3 = 8
            long r6 = r6 | r3
            r5.f71634n0 = r6     // Catch: java.lang.Throwable -> L76
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L76:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            throw r6
        L79:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r32 = this;
            r1 = r32
            monitor-enter(r32)
            long r2 = r1.f71634n0     // Catch: java.lang.Throwable -> L1ba
            r4 = 0
            r1.f71634n0 = r4     // Catch: java.lang.Throwable -> L1ba
            monitor-exit(r32)     // Catch: java.lang.Throwable -> L1ba
            boolean r10 = r1.f71539f0
            com.apple.android.music.model.BaseShow r7 = r1.f71536c0
            com.apple.android.music.common.R0 r9 = r1.f71537d0
            r22 = 43
            long r11 = r2 & r22
            int r0 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r24 = 34
            r8 = 0
            if (r0 == 0) goto L35
            long r11 = r2 & r24
            int r0 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r0 == 0) goto L2a
            if (r10 == 0) goto L27
            r11 = 8192(0x2000, double:4.0474E-320)
        L25:
            long r2 = r2 | r11
            goto L2a
        L27:
            r11 = 4096(0x1000, double:2.0237E-320)
            goto L25
        L2a:
            long r11 = r2 & r24
            int r0 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r0 == 0) goto L35
            if (r10 == 0) goto L35
            r0 = 8
            goto L36
        L35:
            r0 = r8
        L36:
            r11 = 59
            long r11 = r11 & r2
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r12 = 49
            r14 = 0
            r15 = 33
            r17 = 0
            if (r11 == 0) goto Lce
            long r18 = r2 & r15
            int r11 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            if (r11 == 0) goto La2
            if (r7 == 0) goto L5d
            boolean r18 = r7.isExplicit()
            java.lang.String r19 = r7.getTitle()
            java.lang.String r20 = r7.getSubTitle()
            int r21 = r7.getContentType()
            goto L65
        L5d:
            r18 = r8
            r21 = r18
            r19 = r17
            r20 = r19
        L65:
            if (r20 != 0) goto L6a
            r26 = 1
            goto L6c
        L6a:
            r26 = r8
        L6c:
            java.lang.Integer r21 = java.lang.Integer.valueOf(r21)
            boolean r21 = com.apple.android.music.collection.mediaapi.controller.b.c.a(r21)
            if (r11 == 0) goto L80
            if (r26 == 0) goto L7d
            r27 = 128(0x80, double:6.3E-322)
        L7a:
            long r2 = r2 | r27
            goto L80
        L7d:
            r27 = 64
            goto L7a
        L80:
            long r27 = r2 & r15
            int r11 = (r27 > r4 ? 1 : (r27 == r4 ? 0 : -1))
            if (r11 == 0) goto L91
            if (r21 == 0) goto L8e
            r27 = 33280(0x8200, double:1.64425E-319)
        L8b:
            long r2 = r2 | r27
            goto L91
        L8e:
            r27 = 16640(0x4100, double:8.2213E-320)
            goto L8b
        L91:
            if (r21 == 0) goto L94
            goto Lac
        L94:
            android.widget.RelativeLayout r11 = r1.f71627g0
            android.content.res.Resources r11 = r11.getResources()
            r14 = 2131166476(0x7f07050c, float:1.7947198E38)
            float r14 = r11.getDimension(r14)
            goto Lac
        La2:
            r18 = r8
            r21 = r18
            r26 = r21
            r19 = r17
            r20 = r19
        Lac:
            long r27 = r2 & r12
            int r11 = (r27 > r4 ? 1 : (r27 == r4 ? 0 : -1))
            if (r11 == 0) goto Lc3
            if (r7 == 0) goto Lc3
            java.lang.String r11 = r7.getImageUrl()
            r30 = r4
            r4 = r18
            r18 = r26
            r26 = r30
        Lc0:
            r5 = r19
            goto Lda
        Lc3:
            r30 = r4
            r4 = r18
            r18 = r26
            r26 = r30
            r11 = r17
            goto Lc0
        Lce:
            r26 = r4
            r4 = r8
            r18 = r4
            r21 = r18
            r5 = r17
            r11 = r5
            r20 = r11
        Lda:
            long r28 = r2 & r15
            int r19 = (r28 > r26 ? 1 : (r28 == r26 ? 0 : -1))
            if (r19 == 0) goto Le8
            if (r18 == 0) goto Le4
            java.lang.String r20 = ""
        Le4:
            android.text.Spanned r17 = android.text.Html.fromHtml(r20)
        Le8:
            r6 = r17
            r19 = 512(0x200, double:2.53E-321)
            long r19 = r2 & r19
            int r17 = (r19 > r26 ? 1 : (r19 == r26 ? 0 : -1))
            if (r17 == 0) goto L108
            boolean r19 = com.apple.android.music.collection.mediaapi.controller.b.p(r7)
            if (r17 == 0) goto L102
            if (r19 == 0) goto Lff
            r28 = 2048(0x800, double:1.012E-320)
        Lfc:
            long r2 = r2 | r28
            goto L102
        Lff:
            r28 = 1024(0x400, double:5.06E-321)
            goto Lfc
        L102:
            if (r19 == 0) goto L105
            goto L108
        L105:
            r17 = 4
            goto L10a
        L108:
            r17 = r8
        L10a:
            long r15 = r15 & r2
            int r28 = (r15 > r26 ? 1 : (r15 == r26 ? 0 : -1))
            if (r28 == 0) goto L116
            if (r21 == 0) goto L112
            goto L114
        L112:
            r17 = 8
        L114:
            r8 = r17
        L116:
            long r12 = r12 & r2
            int r12 = (r12 > r26 ? 1 : (r12 == r26 ? 0 : -1))
            if (r12 == 0) goto L13a
            androidx.databinding.f r12 = r1.f30570k
            q8.w0 r12 = (p338q8.InterfaceC6171w0) r12
            r13 = r11
            r11 = r12
            com.apple.android.music.common.CustomImageView r12 = r1.f71531X
            j7.a r15 = p199j7.a.SPECIFIC_RECTANGLE
            r18 = 0
            r19 = 0
            r16 = 0
            r17 = 0
            r20 = 0
            r21 = 0
            r30 = r14
            r14 = r7
            r7 = r30
            p338q8.G0.m(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            goto L13f
        L13a:
            r30 = r14
            r14 = r7
            r7 = r30
        L13f:
            if (r28 == 0) goto L179
            android.widget.ImageView r11 = r1.f71532Y
            r11.setVisibility(r8)
            android.widget.RelativeLayout r8 = r1.f71627g0
            I2.f.e(r8, r7)
            q8.Oc r7 = r1.f71628h0
            r7.o0(r14)
            com.apple.android.music.common.views.CustomTextView r7 = r1.f71629i0
            I2.e.a(r7, r5)
            com.apple.android.music.common.views.CustomTextView r7 = r1.f71629i0
            p338q8.G0.w(r7, r14)
            com.apple.android.music.common.views.CustomTextView r7 = r1.f71629i0
            p338q8.G0.t(r7, r14)
            com.apple.android.music.common.views.CustomTextView r7 = r1.f71629i0
            p338q8.T1.b(r7, r4, r5)
            androidx.databinding.f r4 = r1.f30570k
            q8.W2 r4 = r4.p()
            com.apple.android.music.common.views.CustomTextView r5 = r1.f71630j0
            r4.H(r5, r14)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71630j0
            I2.e.a(r4, r6)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71630j0
            p338q8.G0.t(r4, r14)
        L179:
            r4 = 32
            long r4 = r4 & r2
            int r4 = (r4 > r26 ? 1 : (r4 == r26 ? 0 : -1))
            if (r4 == 0) goto L195
            com.apple.android.music.common.views.TintableImageView r4 = r1.f71533Z
            U8.b r5 = r1.f71632l0
            r4.setOnClickListener(r5)
            android.widget.RelativeLayout r4 = r1.f71627g0
            U8.b r5 = r1.f71633m0
            r4.setOnClickListener(r5)
            android.widget.RelativeLayout r4 = r1.f71627g0
            U8.c r5 = r1.f71631k0
            r4.setOnLongClickListener(r5)
        L195:
            long r4 = r2 & r24
            int r4 = (r4 > r26 ? 1 : (r4 == r26 ? 0 : -1))
            if (r4 == 0) goto L1a0
            com.apple.android.music.common.views.TintableImageView r4 = r1.f71533Z
            r4.setVisibility(r0)
        L1a0:
            long r2 = r2 & r22
            int r0 = (r2 > r26 ? 1 : (r2 == r26 ? 0 : -1))
            if (r0 == 0) goto L1b4
            com.apple.android.music.common.TrackActionButton r6 = r1.f71535b0
            r13 = 0
            r7 = r14
            r14 = 0
            r8 = 0
            r11 = 0
            r12 = 0
            r15 = 1
            r16 = 0
            com.apple.android.music.common.AbstractC3407a.a(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L1b4:
            q8.Oc r0 = r1.f71628h0
            r0.m()
            return
        L1ba:
            r0 = move-exception
            monitor-exit(r32)     // Catch: java.lang.Throwable -> L1ba
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71634n0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L1a
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.Oc r4 = r4.f71628h0
            boolean r4 = r4.v()
            if (r4 == 0) goto L18
            return r1
        L18:
            r4 = 0
            return r4
        L1a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 32
            r2.f71634n0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.Oc r0 = r2.f71628h0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
