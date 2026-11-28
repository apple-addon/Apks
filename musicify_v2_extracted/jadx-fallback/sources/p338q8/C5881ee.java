package p338q8;

/* JADX INFO: renamed from: q8.ee, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5881ee extends p338q8.AbstractC5864de implements U8.c.a, U8.b.a {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72252n0 = null;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72253o0 = null;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final p338q8.Oc f72254i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final U8.c f72255j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final U8.b f72256k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final U8.b f72257l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f72258m0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 10
            r0.<init>(r1)
            p338q8.C5881ee.f72252n0 = r0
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
            p338q8.C5881ee.f72253o0 = r0
            r1 = 2131362159(0x7f0a016f, float:1.834409E38)
            r2 = 9
            r0.put(r1, r2)
            return
    }

    public C5881ee(androidx.databinding.f r16, android.view.View r17) {
            r15 = this;
            r2 = r17
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5881ee.f72252n0
            android.util.SparseIntArray r1 = p338q8.C5881ee.f72253o0
            r3 = 10
            r4 = r16
            java.lang.Object[] r11 = androidx.databinding.ViewDataBinding.C(r4, r2, r3, r0, r1)
            r0 = 9
            r0 = r11[r0]
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r12 = 1
            r0 = r11[r12]
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            r0 = 7
            r0 = r11[r0]
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r1 = 6
            r1 = r11[r1]
            r5 = r1
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            r1 = 5
            r1 = r11[r1]
            r6 = r1
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r13 = 2
            r1 = r11[r13]
            r7 = r1
            android.widget.FrameLayout r7 = (android.widget.FrameLayout) r7
            r1 = 4
            r1 = r11[r1]
            r8 = r1
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            r14 = 3
            r1 = r11[r14]
            r9 = r1
            com.apple.android.music.common.CustomImageView r9 = (com.apple.android.music.common.CustomImageView) r9
            r1 = 0
            r1 = r11[r1]
            r10 = r1
            android.widget.LinearLayout r10 = (android.widget.LinearLayout) r10
            r1 = r4
            r4 = r0
            r0 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r3 = -1
            r15.f72258m0 = r3
            java.lang.Class<q8.w0> r1 = p338q8.InterfaceC6171w0.class
            r15.k(r1)
            android.view.View r1 = r15.f72173X
            r3 = 0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r15.f72174Y
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r15.f72175Z
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r15.f72176a0
            r1.setTag(r3)
            android.widget.FrameLayout r1 = r15.f72177b0
            r1.setTag(r3)
            android.widget.ImageView r1 = r15.f72178c0
            r1.setTag(r3)
            com.apple.android.music.common.CustomImageView r1 = r15.f72179d0
            r1.setTag(r3)
            r1 = 8
            r1 = r11[r1]
            q8.Oc r1 = (p338q8.Oc) r1
            r15.f72254i0 = r1
            if (r1 == 0) goto L82
            r1.l = r15
        L82:
            android.widget.LinearLayout r1 = r15.f72180e0
            r1.setTag(r3)
            r1 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r1, r15)
            U8.c r1 = new U8.c
            r1.<init>(r15, r13)
            r15.f72255j0 = r1
            U8.b r1 = new U8.b
            r1.<init>(r15, r12)
            r15.f72256k0 = r1
            U8.b r1 = new U8.b
            r1.<init>(r15, r14)
            r15.f72257l0 = r1
            r15.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.TvEpisode r5 = (com.apple.android.music.model.TvEpisode) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f72258m0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f72258m0 = r3     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            r2 = 1
            return r2
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            r0 = 1
            if (r3 == r0) goto L11
            r0 = 3
            if (r3 == r0) goto L7
            goto L1c
        L7:
            com.apple.android.music.common.R0 r3 = r1.f72181f0
            com.apple.android.music.model.TvEpisode r1 = r1.f72182g0
            if (r3 == 0) goto L1c
            r3.b(r2, r1)
            return
        L11:
            com.apple.android.music.common.R0 r3 = r1.f72181f0
            int r0 = r1.f72183h0
            com.apple.android.music.model.TvEpisode r1 = r1.f72182g0
            if (r3 == 0) goto L1c
            r3.z(r0, r2, r1)
        L1c:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f72181f0
            int r1 = r2.f72183h0
            com.apple.android.music.model.TvEpisode r2 = r2.f72182g0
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
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L20
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f72183h0 = r6
            monitor-enter(r5)
            long r6 = r5.f72258m0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f72258m0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L3f
            com.apple.android.music.model.TvEpisode r7 = (com.apple.android.music.model.TvEpisode) r7
            r5.n0(r1, r7)
            r5.f72182g0 = r7
            monitor-enter(r5)
            long r6 = r5.f72258m0     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            long r6 = r6 | r3
            r5.f72258m0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r2 = 95
            if (r2 != r6) goto L5a
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f72181f0 = r7
            monitor-enter(r5)
            long r6 = r5.f72258m0     // Catch: java.lang.Throwable -> L57
            r3 = 4
            long r6 = r6 | r3
            r5.f72258m0 = r6     // Catch: java.lang.Throwable -> L57
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L57:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            throw r6
        L5a:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r28 = this;
            r1 = r28
            monitor-enter(r28)
            long r2 = r1.f72258m0     // Catch: java.lang.Throwable -> L10d
            r4 = 0
            r1.f72258m0 = r4     // Catch: java.lang.Throwable -> L10d
            monitor-exit(r28)     // Catch: java.lang.Throwable -> L10d
            int r0 = r1.f72183h0
            com.apple.android.music.model.TvEpisode r6 = r1.f72182g0
            r7 = 11
            long r9 = r2 & r7
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            r10 = 9
            r12 = 0
            r13 = 0
            if (r9 == 0) goto L67
            long r14 = r2 & r10
            int r9 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r9 == 0) goto L67
            if (r6 == 0) goto L33
            java.lang.String r14 = r6.getDescription()
            java.lang.String r15 = r6.getTitle()
            java.lang.String r16 = r6.getSecondarySubTitle()
            java.lang.String r17 = r6.getImageUrl()
            goto L39
        L33:
            r14 = r13
            r15 = r14
            r16 = r15
            r17 = r16
        L39:
            r18 = 1
            if (r14 != 0) goto L40
            r19 = r18
            goto L42
        L40:
            r19 = r12
        L42:
            if (r16 != 0) goto L46
            r12 = r18
        L46:
            if (r9 == 0) goto L52
            if (r19 == 0) goto L4f
            r20 = 32
        L4c:
            long r2 = r2 | r20
            goto L52
        L4f:
            r20 = 16
            goto L4c
        L52:
            long r20 = r2 & r10
            int r9 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r9 == 0) goto L5e
            if (r12 == 0) goto L64
            r20 = 128(0x80, double:6.3E-322)
        L5c:
            long r2 = r2 | r20
        L5e:
            r9 = r12
            r12 = r19
            r19 = r17
            goto L6e
        L64:
            r20 = 64
            goto L5c
        L67:
            r9 = r12
            r14 = r13
            r15 = r14
            r16 = r15
            r19 = r16
        L6e:
            long r10 = r10 & r2
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 == 0) goto L84
            if (r12 == 0) goto L77
            java.lang.String r14 = ""
        L77:
            if (r9 == 0) goto L7b
            java.lang.String r16 = ""
        L7b:
            android.text.Spanned r13 = android.text.Html.fromHtml(r14)
            android.text.Spanned r9 = android.text.Html.fromHtml(r16)
            goto L85
        L84:
            r9 = r13
        L85:
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 == 0) goto L95
            androidx.databinding.f r7 = r1.f30570k
            q8.W2 r7 = r7.p()
            android.view.View r8 = r1.f72173X
            r7.a(r0, r8, r6)
        L95:
            if (r10 == 0) goto Lc8
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72174Y
            I2.e.a(r0, r13)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72175Z
            I2.e.a(r0, r15)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72176a0
            I2.e.a(r0, r9)
            androidx.databinding.f r0 = r1.f30570k
            r17 = r0
            q8.w0 r17 = (p338q8.InterfaceC6171w0) r17
            com.apple.android.music.common.CustomImageView r0 = r1.f72179d0
            j7.a r21 = p199j7.a.SPECIFIC_RECTANGLE
            r24 = 0
            r25 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r26 = 0
            r27 = 0
            r18 = r0
            p338q8.G0.m(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            q8.Oc r0 = r1.f72254i0
            r0.o0(r6)
        Lc8:
            r6 = 8
            long r2 = r2 & r6
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L107
            android.widget.ImageView r0 = r1.f72178c0
            U8.b r2 = r1.f72257l0
            r0.setOnClickListener(r2)
            android.widget.LinearLayout r0 = r1.f72180e0
            U8.b r2 = r1.f72256k0
            r0.setOnClickListener(r2)
            android.widget.LinearLayout r0 = r1.f72180e0
            U8.c r2 = r1.f72255j0
            r0.setOnLongClickListener(r2)
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r2 = r0.p()
            android.widget.LinearLayout r3 = r1.f72180e0
            android.content.res.Resources r0 = r3.getResources()
            r4 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r0 = r0.getDimension(r4)
            android.widget.LinearLayout r5 = r1.f72180e0
            android.content.res.Resources r5 = r5.getResources()
            float r5 = r5.getDimension(r4)
            r6 = 0
            r7 = 0
            r4 = r0
            r2.u(r3, r4, r5, r6, r7)
        L107:
            q8.Oc r0 = r1.f72254i0
            r0.m()
            return
        L10d:
            r0 = move-exception
            monitor-exit(r28)     // Catch: java.lang.Throwable -> L10d
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72258m0     // Catch: java.lang.Throwable -> Lc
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
            q8.Oc r4 = r4.f72254i0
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
            r0 = 8
            r2.f72258m0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.Oc r0 = r2.f72254i0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
