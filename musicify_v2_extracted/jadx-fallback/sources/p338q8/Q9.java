package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Q9 extends p338q8.P9 implements U8.c.a, U8.b.a {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f70911p0 = null;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70912q0 = null;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final android.widget.RelativeLayout f70913g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final p338q8.Oc f70914h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f70915i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70916j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70917k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final U8.c f70918l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final U8.b f70919m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final U8.b f70920n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public long f70921o0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 10
            r0.<init>(r1)
            p338q8.Q9.f70911p0 = r0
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
            p338q8.Q9.f70912q0 = r0
            r1 = 2131363595(0x7f0a070b, float:1.8347003E38)
            r2 = 9
            r0.put(r1, r2)
            return
    }

    public Q9(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.Q9.f70911p0
            android.util.SparseIntArray r1 = p338q8.Q9.f70912q0
            r2 = 10
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r2, r0, r1)
            r1 = 1
            r2 = r0[r1]
            r6 = r2
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r2 = 6
            r2 = r0[r2]
            r7 = r2
            com.apple.android.music.common.views.TintableImageView r7 = (com.apple.android.music.common.views.TintableImageView) r7
            r2 = 2
            r3 = r0[r2]
            r8 = r3
            android.widget.FrameLayout r8 = (android.widget.FrameLayout) r8
            r3 = 9
            r3 = r0[r3]
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            r3 = 7
            r3 = r0[r3]
            r9 = r3
            com.apple.android.music.common.TrackActionButton r9 = (com.apple.android.music.common.TrackActionButton) r9
            r3 = r10
            r4 = r11
            r5 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10 = -1
            r3.f70921o0 = r10
            java.lang.Class<q8.w0> r10 = p338q8.InterfaceC6171w0.class
            r3.k(r10)
            android.widget.ImageView r10 = r3.f70827X
            r11 = 0
            r10.setTag(r11)
            com.apple.android.music.common.views.TintableImageView r10 = r3.f70828Y
            r10.setTag(r11)
            android.widget.FrameLayout r10 = r3.f70829Z
            r10.setTag(r11)
            r10 = 0
            r10 = r0[r10]
            android.widget.RelativeLayout r10 = (android.widget.RelativeLayout) r10
            r3.f70913g0 = r10
            r10.setTag(r11)
            r10 = 8
            r10 = r0[r10]
            q8.Oc r10 = (p338q8.Oc) r10
            r3.f70914h0 = r10
            if (r10 == 0) goto L5d
            r10.l = r3
        L5d:
            r10 = 3
            r12 = r0[r10]
            com.apple.android.music.common.CustomImageView r12 = (com.apple.android.music.common.CustomImageView) r12
            r3.f70915i0 = r12
            r12.setTag(r11)
            r12 = 4
            r12 = r0[r12]
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r3.f70916j0 = r12
            r12.setTag(r11)
            r12 = 5
            r12 = r0[r12]
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r3.f70917k0 = r12
            r12.setTag(r11)
            com.apple.android.music.common.TrackActionButton r12 = r3.f70830a0
            r12.setTag(r11)
            r11 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r11, r3)
            U8.c r11 = new U8.c
            r11.<init>(r3, r2)
            r3.f70918l0 = r11
            U8.b r11 = new U8.b
            r11.<init>(r3, r1)
            r3.f70919m0 = r11
            U8.b r11 = new U8.b
            r11.<init>(r3, r10)
            r3.f70920n0 = r11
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
            long r4 = r2.f70921o0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f70921o0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f70921o0     // Catch: java.lang.Throwable -> L23
            r0 = 32
            long r4 = r4 | r0
            r2.f70921o0 = r4     // Catch: java.lang.Throwable -> L23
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
            com.apple.android.music.common.R0 r3 = r1.f70832c0
            int r0 = r1.f70833d0
            com.apple.android.music.model.BaseShow r1 = r1.f70831b0
            if (r3 == 0) goto L1e
            r3.s(r0, r2, r1)
            return
        L13:
            com.apple.android.music.common.R0 r3 = r1.f70832c0
            int r0 = r1.f70833d0
            com.apple.android.music.model.BaseShow r1 = r1.f70831b0
            if (r3 == 0) goto L1e
            r3.z(r0, r2, r1)
        L1e:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f70832c0
            int r1 = r2.f70833d0
            com.apple.android.music.model.BaseShow r2 = r2.f70831b0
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
            r5.f70834e0 = r6
            monitor-enter(r5)
            long r6 = r5.f70921o0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f70921o0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 13
            if (r1 != r6) goto L3f
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f70835f0 = r6
            monitor-enter(r5)
            long r6 = r5.f70921o0     // Catch: java.lang.Throwable -> L3c
            r2 = 4
            long r6 = r6 | r2
            r5.f70921o0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L5e
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f70833d0 = r6
            monitor-enter(r5)
            long r6 = r5.f70921o0     // Catch: java.lang.Throwable -> L5b
            r2 = 8
            long r6 = r6 | r2
            r5.f70921o0 = r6     // Catch: java.lang.Throwable -> L5b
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
            com.apple.android.music.model.BaseShow r7 = (com.apple.android.music.model.BaseShow) r7
            r5.n0(r1, r7)
            r5.f70831b0 = r7
            monitor-enter(r5)
            long r6 = r5.f70921o0     // Catch: java.lang.Throwable -> L7a
            r3 = 1
            long r6 = r6 | r3
            r5.f70921o0 = r6     // Catch: java.lang.Throwable -> L7a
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
            r5.f70832c0 = r7
            monitor-enter(r5)
            long r6 = r5.f70921o0     // Catch: java.lang.Throwable -> L95
            r3 = 16
            long r6 = r6 | r3
            r5.f70921o0 = r6     // Catch: java.lang.Throwable -> L95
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
            r34 = this;
            r1 = r34
            monitor-enter(r34)
            long r2 = r1.f70921o0     // Catch: java.lang.Throwable -> L1bf
            r4 = 0
            r1.f70921o0 = r4     // Catch: java.lang.Throwable -> L1bf
            monitor-exit(r34)     // Catch: java.lang.Throwable -> L1bf
            boolean r10 = r1.f70834e0
            boolean r11 = r1.f70835f0
            com.apple.android.music.model.BaseShow r15 = r1.f70831b0
            com.apple.android.music.common.R0 r9 = r1.f70832c0
            r6 = 87
            long r12 = r2 & r6
            int r0 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r12 = 66
            r14 = 0
            if (r0 == 0) goto L38
            long r16 = r2 & r12
            int r0 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r0 == 0) goto L2d
            if (r10 == 0) goto L2a
            r16 = 16384(0x4000, double:8.095E-320)
        L27:
            long r2 = r2 | r16
            goto L2d
        L2a:
            r16 = 8192(0x2000, double:4.0474E-320)
            goto L27
        L2d:
            long r16 = r2 & r12
            int r0 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r0 == 0) goto L38
            if (r10 == 0) goto L38
            r0 = 8
            goto L39
        L38:
            r0 = r14
        L39:
            r16 = 119(0x77, double:5.9E-322)
            long r16 = r2 & r16
            int r16 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            r17 = 97
            r19 = 0
            r20 = 65
            r22 = 0
            if (r16 == 0) goto Ld2
            long r23 = r2 & r20
            int r16 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            if (r16 == 0) goto Laa
            if (r15 == 0) goto L62
            boolean r23 = r15.isExplicit()
            java.lang.String r24 = r15.getTitle()
            java.lang.String r25 = r15.getSubTitle()
            int r26 = r15.getContentType()
            goto L6a
        L62:
            r23 = r14
            r26 = r23
            r24 = r22
            r25 = r24
        L6a:
            if (r25 != 0) goto L6f
            r27 = 1
            goto L71
        L6f:
            r27 = r14
        L71:
            java.lang.Integer r26 = java.lang.Integer.valueOf(r26)
            boolean r26 = com.apple.android.music.collection.mediaapi.controller.b.c.a(r26)
            if (r16 == 0) goto L85
            if (r27 == 0) goto L82
            r28 = 256(0x100, double:1.265E-321)
        L7f:
            long r2 = r2 | r28
            goto L85
        L82:
            r28 = 128(0x80, double:6.3E-322)
            goto L7f
        L85:
            long r28 = r2 & r20
            int r16 = (r28 > r4 ? 1 : (r28 == r4 ? 0 : -1))
            if (r16 == 0) goto L97
            if (r26 == 0) goto L93
            r28 = 66560(0x10400, double:3.2885E-319)
        L90:
            long r2 = r2 | r28
            goto L97
        L93:
            r28 = 33280(0x8200, double:1.64425E-319)
            goto L90
        L97:
            r28 = r4
            if (r26 == 0) goto L9c
            goto Lb6
        L9c:
            android.widget.RelativeLayout r4 = r1.f70913g0
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2131166476(0x7f07050c, float:1.7947198E38)
            float r19 = r4.getDimension(r5)
            goto Lb6
        Laa:
            r28 = r4
            r23 = r14
            r26 = r23
            r27 = r26
            r24 = r22
            r25 = r24
        Lb6:
            long r4 = r2 & r17
            int r4 = (r4 > r28 ? 1 : (r4 == r28 ? 0 : -1))
            if (r4 == 0) goto Lcd
            if (r15 == 0) goto Lcd
            java.lang.String r4 = r15.getImageUrl()
            r5 = r19
        Lc4:
            r32 = r6
            r6 = r23
            r7 = r24
            r23 = r32
            goto Le2
        Lcd:
            r5 = r19
            r4 = r22
            goto Lc4
        Ld2:
            r28 = r4
            r23 = r6
            r6 = r14
            r26 = r6
            r27 = r26
            r5 = r19
            r4 = r22
            r7 = r4
            r25 = r7
        Le2:
            long r30 = r2 & r20
            int r16 = (r30 > r28 ? 1 : (r30 == r28 ? 0 : -1))
            if (r16 == 0) goto Lf0
            if (r27 == 0) goto Lec
            java.lang.String r25 = ""
        Lec:
            android.text.Spanned r22 = android.text.Html.fromHtml(r25)
        Lf0:
            r8 = r22
            r30 = 1024(0x400, double:5.06E-321)
            long r30 = r2 & r30
            int r19 = (r30 > r28 ? 1 : (r30 == r28 ? 0 : -1))
            if (r19 == 0) goto L110
            boolean r22 = com.apple.android.music.collection.mediaapi.controller.b.p(r15)
            if (r19 == 0) goto L10a
            if (r22 == 0) goto L107
            r30 = 4096(0x1000, double:2.0237E-320)
        L104:
            long r2 = r2 | r30
            goto L10a
        L107:
            r30 = 2048(0x800, double:1.012E-320)
            goto L104
        L10a:
            if (r22 == 0) goto L10d
            goto L110
        L10d:
            r19 = 4
            goto L112
        L110:
            r19 = r14
        L112:
            long r20 = r2 & r20
            int r20 = (r20 > r28 ? 1 : (r20 == r28 ? 0 : -1))
            if (r20 == 0) goto L121
            if (r26 == 0) goto L11d
            r16 = r19
            goto L11f
        L11d:
            r16 = 8
        L11f:
            r14 = r16
        L121:
            if (r20 == 0) goto L15e
            r19 = r12
            android.widget.ImageView r12 = r1.f70827X
            r12.setVisibility(r14)
            android.widget.RelativeLayout r12 = r1.f70913g0
            I2.f.e(r12, r5)
            q8.Oc r5 = r1.f70914h0
            r5.o0(r15)
            androidx.databinding.f r5 = r1.f30570k
            q8.W2 r5 = r5.p()
            com.apple.android.music.common.views.CustomTextView r12 = r1.f70916j0
            r5.H(r12, r15)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70916j0
            I2.e.a(r5, r8)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70916j0
            p338q8.G0.t(r5, r15)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70917k0
            I2.e.a(r5, r7)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70917k0
            p338q8.G0.w(r5, r15)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70917k0
            p338q8.G0.t(r5, r15)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70917k0
            p338q8.T1.b(r5, r6, r7)
            goto L160
        L15e:
            r19 = r12
        L160:
            r5 = 64
            long r5 = r5 & r2
            int r5 = (r5 > r28 ? 1 : (r5 == r28 ? 0 : -1))
            if (r5 == 0) goto L17c
            com.apple.android.music.common.views.TintableImageView r5 = r1.f70828Y
            U8.b r6 = r1.f70920n0
            r5.setOnClickListener(r6)
            android.widget.RelativeLayout r5 = r1.f70913g0
            U8.b r6 = r1.f70919m0
            r5.setOnClickListener(r6)
            android.widget.RelativeLayout r5 = r1.f70913g0
            U8.c r6 = r1.f70918l0
            r5.setOnLongClickListener(r6)
        L17c:
            long r5 = r2 & r19
            int r5 = (r5 > r28 ? 1 : (r5 == r28 ? 0 : -1))
            if (r5 == 0) goto L187
            com.apple.android.music.common.views.TintableImageView r5 = r1.f70828Y
            r5.setVisibility(r0)
        L187:
            long r5 = r2 & r17
            int r0 = (r5 > r28 ? 1 : (r5 == r28 ? 0 : -1))
            if (r0 == 0) goto L1a6
            androidx.databinding.f r0 = r1.f30570k
            r12 = r0
            q8.w0 r12 = (p338q8.InterfaceC6171w0) r12
            com.apple.android.music.common.CustomImageView r13 = r1.f70915i0
            r19 = 0
            r20 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r21 = 0
            r22 = 0
            r14 = r4
            p338q8.G0.m(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
        L1a6:
            long r2 = r2 & r23
            int r0 = (r2 > r28 ? 1 : (r2 == r28 ? 0 : -1))
            if (r0 == 0) goto L1b9
            com.apple.android.music.common.TrackActionButton r6 = r1.f70830a0
            r13 = 0
            r14 = 0
            r8 = 0
            r12 = 0
            r7 = r15
            r15 = 1
            r16 = 0
            com.apple.android.music.common.AbstractC3407a.a(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L1b9:
            q8.Oc r0 = r1.f70914h0
            r0.m()
            return
        L1bf:
            r0 = move-exception
            monitor-exit(r34)     // Catch: java.lang.Throwable -> L1bf
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70921o0     // Catch: java.lang.Throwable -> Lc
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
            q8.Oc r4 = r4.f70914h0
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
            r0 = 64
            r2.f70921o0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.Oc r0 = r2.f70914h0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
