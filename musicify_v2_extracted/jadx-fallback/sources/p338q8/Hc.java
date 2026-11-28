package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Hc extends p338q8.Gc implements U8.b.a, U8.c.a {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70108n0 = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final android.widget.LinearLayout f70109d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70110e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70111f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70112g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f70113h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70114i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70115j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final U8.b f70116k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final U8.c f70117l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f70118m0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Hc.f70108n0 = r0
            r1 = 2131362572(0x7f0a030c, float:1.8344928E38)
            r2 = 9
            r0.put(r1, r2)
            return
    }

    public Hc(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            android.util.SparseIntArray r0 = p338q8.Hc.f70108n0
            r1 = 10
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r2, r0)
            r1 = 8
            r1 = r0[r1]
            com.apple.android.music.common.CustomImageView r1 = (com.apple.android.music.common.CustomImageView) r1
            r3 = 9
            r3 = r0[r3]
            android.view.View r3 = (android.view.View) r3
            r5.<init>(r7, r3, r6, r1)
            r3 = -1
            r5.f70118m0 = r3
            java.lang.Class<q8.w0> r6 = p338q8.InterfaceC6171w0.class
            r5.k(r6)
            com.apple.android.music.common.CustomImageView r6 = r5.f70027X
            r6.setTag(r2)
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r5.f70109d0 = r6
            r6.setTag(r2)
            r6 = 1
            r1 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r1 = (com.apple.android.music.common.views.CustomTextView) r1
            r5.f70110e0 = r1
            r1.setTag(r2)
            r1 = 2
            r3 = r0[r1]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r5.f70111f0 = r3
            r3.setTag(r2)
            r3 = 3
            r3 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r5.f70112g0 = r3
            r3.setTag(r2)
            r3 = 4
            r3 = r0[r3]
            com.apple.android.music.common.CustomImageView r3 = (com.apple.android.music.common.CustomImageView) r3
            r5.f70113h0 = r3
            r3.setTag(r2)
            r3 = 5
            r3 = r0[r3]
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            r3.setTag(r2)
            r3 = 6
            r3 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r5.f70114i0 = r3
            r3.setTag(r2)
            r3 = 7
            r0 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r5.f70115j0 = r0
            r0.setTag(r2)
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r0, r5)
            U8.b r7 = new U8.b
            r7.<init>(r5, r6)
            r5.f70116k0 = r7
            U8.c r6 = new U8.c
            r6.<init>(r5, r1)
            r5.f70117l0 = r6
            r5.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L37
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f70118m0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f70118m0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 68
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f70118m0     // Catch: java.lang.Throwable -> L23
            r0 = 16
            long r4 = r4 | r0
            r2.f70118m0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 370(0x172, float:5.18E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f70118m0     // Catch: java.lang.Throwable -> L34
            r0 = 32
            long r4 = r4 | r0
            r2.f70118m0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            com.apple.android.music.common.R0 r3 = r1.f70030a0
            int r0 = r1.f70031b0
            com.apple.android.music.model.CollectionItemView r1 = r1.f70029Z
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f70030a0
            int r1 = r2.f70031b0
            com.apple.android.music.model.CollectionItemView r2 = r2.f70029Z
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
            r1 = 294(0x126, float:4.12E-43)
            if (r1 != r6) goto L20
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f70032c0 = r6
            monitor-enter(r5)
            long r6 = r5.f70118m0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f70118m0 = r6     // Catch: java.lang.Throwable -> L1d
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
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f70029Z = r7
            monitor-enter(r5)
            long r6 = r5.f70118m0     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            long r6 = r6 | r3
            r5.f70118m0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r2 = 336(0x150, float:4.71E-43)
            if (r2 != r6) goto L5e
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f70031b0 = r6
            monitor-enter(r5)
            long r6 = r5.f70118m0     // Catch: java.lang.Throwable -> L5b
            r3 = 4
            long r6 = r6 | r3
            r5.f70118m0 = r6     // Catch: java.lang.Throwable -> L5b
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
            r5.f70030a0 = r7
            monitor-enter(r5)
            long r6 = r5.f70118m0     // Catch: java.lang.Throwable -> L76
            r3 = 8
            long r6 = r6 | r3
            r5.f70118m0 = r6     // Catch: java.lang.Throwable -> L76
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
            r37 = this;
            r1 = r37
            monitor-enter(r37)
            long r2 = r1.f70118m0     // Catch: java.lang.Throwable -> L2b7
            r4 = 0
            r1.f70118m0 = r4     // Catch: java.lang.Throwable -> L2b7
            monitor-exit(r37)     // Catch: java.lang.Throwable -> L2b7
            int r0 = r1.f70032c0
            com.apple.android.music.model.CollectionItemView r9 = r1.f70029Z
            r6 = 115(0x73, double:5.7E-322)
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r17 = 0
            r8 = 8
            r10 = 0
            r11 = 512(0x200, double:2.53E-321)
            r18 = 81
            r20 = 97
            r13 = 65
            if (r6 == 0) goto Le0
            long r15 = r2 & r13
            int r6 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r6 == 0) goto L77
            if (r9 == 0) goto L41
            java.lang.String r15 = "subscriptionHero"
            r22 = r4
            java.lang.String r4 = "subscriptionCover"
            java.lang.String[] r4 = new java.lang.String[]{r15, r4}
            java.lang.String r4 = r9.getImageUrlWithEditorialType(r4)
            java.lang.String r5 = r9.getSecondaryImageUrl()
            int r15 = r9.getContentType()
            goto L47
        L41:
            r22 = r4
            r15 = r10
            r4 = r17
            r5 = r4
        L47:
            if (r5 != 0) goto L4c
            r16 = 1
            goto L4e
        L4c:
            r16 = r10
        L4e:
            r7 = 30
            if (r15 != r7) goto L54
            r7 = 1
            goto L55
        L54:
            r7 = r10
        L55:
            if (r6 == 0) goto L63
            if (r16 == 0) goto L5f
            r24 = 262144(0x40000, double:1.295163E-318)
        L5c:
            long r2 = r2 | r24
            goto L63
        L5f:
            r24 = 131072(0x20000, double:6.4758E-319)
            goto L5c
        L63:
            long r24 = r2 & r13
            int r6 = (r24 > r22 ? 1 : (r24 == r22 ? 0 : -1))
            if (r6 == 0) goto L71
            if (r7 == 0) goto L70
            r24 = 1024(0x400, double:5.06E-321)
            long r2 = r2 | r24
            goto L71
        L70:
            long r2 = r2 | r11
        L71:
            if (r16 == 0) goto L75
            r6 = r8
            goto L7f
        L75:
            r6 = r10
            goto L7f
        L77:
            r22 = r4
            r6 = r10
            r7 = r6
            r15 = r7
            r4 = r17
            r5 = r4
        L7f:
            long r24 = r2 & r20
            int r16 = (r24 > r22 ? 1 : (r24 == r22 ? 0 : -1))
            if (r16 == 0) goto Lab
            if (r9 == 0) goto L8c
            java.lang.String r24 = r9.getSecondarySubTitle()
            goto L8e
        L8c:
            r24 = r17
        L8e:
            if (r24 != 0) goto L93
            r25 = 1
            goto L95
        L93:
            r25 = r10
        L95:
            if (r16 == 0) goto La3
            if (r25 == 0) goto L9f
            r26 = 69632(0x11000, double:3.4403E-319)
        L9c:
            long r2 = r2 | r26
            goto La3
        L9f:
            r26 = 34816(0x8800, double:1.72014E-319)
            goto L9c
        La3:
            if (r25 == 0) goto La8
            r16 = r8
            goto Lb1
        La8:
            r16 = r10
            goto Lb1
        Lab:
            r16 = r10
            r25 = r16
            r24 = r17
        Lb1:
            long r26 = r2 & r18
            int r26 = (r26 > r22 ? 1 : (r26 == r22 ? 0 : -1))
            if (r26 == 0) goto Ld7
            if (r9 == 0) goto Lbe
            java.lang.String r27 = r9.getCaption()
            goto Lc0
        Lbe:
            r27 = r17
        Lc0:
            if (r27 != 0) goto Lc5
            r28 = 1
            goto Lc7
        Lc5:
            r28 = r10
        Lc7:
            if (r26 == 0) goto Lcf
            if (r28 == 0) goto Ld4
            r29 = 256(0x100, double:1.265E-321)
        Lcd:
            long r2 = r2 | r29
        Lcf:
            r26 = r4
            r4 = r16
            goto Lf2
        Ld4:
            r29 = 128(0x80, double:6.3E-322)
            goto Lcd
        Ld7:
            r26 = r4
            r28 = r10
            r4 = r16
            r27 = r17
            goto Lf2
        Le0:
            r22 = r4
            r4 = r10
            r6 = r4
            r7 = r6
            r15 = r7
            r25 = r15
            r28 = r25
            r5 = r17
            r24 = r5
            r26 = r24
            r27 = r26
        Lf2:
            long r29 = r2 & r18
            int r16 = (r29 > r22 ? 1 : (r29 == r22 ? 0 : -1))
            if (r16 == 0) goto L103
            if (r28 == 0) goto Lfc
            java.lang.String r27 = ""
        Lfc:
            android.text.Spanned r16 = android.text.Html.fromHtml(r27)
            r35 = r16
            goto L105
        L103:
            r35 = r17
        L105:
            long r11 = r11 & r2
            int r11 = (r11 > r22 ? 1 : (r11 == r22 ? 0 : -1))
            if (r11 == 0) goto L110
            r11 = 27
            if (r15 != r11) goto L110
            r11 = 1
            goto L111
        L110:
            r11 = r10
        L111:
            long r15 = r2 & r20
            int r12 = (r15 > r22 ? 1 : (r15 == r22 ? 0 : -1))
            if (r12 == 0) goto L120
            if (r25 == 0) goto L11b
            java.lang.String r24 = ""
        L11b:
            android.text.Spanned r12 = android.text.Html.fromHtml(r24)
            goto L122
        L120:
            r12 = r17
        L122:
            long r15 = r2 & r13
            int r15 = (r15 > r22 ? 1 : (r15 == r22 ? 0 : -1))
            r24 = 8192(0x2000, double:4.0474E-320)
            if (r15 == 0) goto L138
            if (r7 == 0) goto L12d
            r11 = 1
        L12d:
            if (r15 == 0) goto L139
            if (r11 == 0) goto L135
            r15 = 16384(0x4000, double:8.095E-320)
            long r2 = r2 | r15
            goto L139
        L135:
            long r2 = r2 | r24
            goto L139
        L138:
            r11 = r10
        L139:
            long r15 = r2 & r24
            int r7 = (r15 > r22 ? 1 : (r15 == r22 ? 0 : -1))
            r15 = 0
            if (r7 == 0) goto L147
            if (r9 == 0) goto L147
            float r7 = r9.getImageAspectRatio()
            goto L148
        L147:
            r7 = r15
        L148:
            long r13 = r13 & r2
            int r13 = (r13 > r22 ? 1 : (r13 == r22 ? 0 : -1))
            if (r13 == 0) goto L152
            if (r11 == 0) goto L151
            r7 = 1065353216(0x3f800000, float:1.0)
        L151:
            r15 = r7
        L152:
            if (r13 == 0) goto L1a5
            com.apple.android.music.common.CustomImageView r7 = r1.f70027X
            r7.setVisibility(r6)
            com.apple.android.music.common.CustomImageView r6 = r1.f70027X
            r6.setAspectRatio(r15)
            androidx.databinding.f r6 = r1.f30570k
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f70027X
            r13 = 0
            r14 = 0
            r11 = r10
            r10 = 0
            r15 = r11
            r11 = 0
            r16 = r12
            r12 = 0
            r24 = r15
            r15 = 0
            r25 = r16
            r16 = 0
            r8 = r5
            r5 = r24
            r36 = r25
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            androidx.databinding.f r6 = r1.f30570k
            q8.W2 r6 = r6.p()
            com.apple.android.music.common.views.CustomTextView r7 = r1.f70111f0
            r6.M(r7, r9)
            androidx.databinding.f r6 = r1.f30570k
            r24 = r6
            q8.w0 r24 = (p338q8.InterfaceC6171w0) r24
            com.apple.android.music.common.CustomImageView r6 = r1.f70113h0
            j7.a r28 = p199j7.a.SPECIFIC_RECTANGLE
            r31 = 0
            r32 = 0
            r27 = 0
            r29 = 0
            r30 = 0
            r33 = 0
            r34 = 0
            r25 = r6
            p338q8.G0.m(r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            goto L1a8
        L1a5:
            r5 = r10
            r36 = r12
        L1a8:
            r6 = 64
            long r6 = r6 & r2
            int r6 = (r6 > r22 ? 1 : (r6 == r22 ? 0 : -1))
            if (r6 == 0) goto L1bd
            android.widget.LinearLayout r6 = r1.f70109d0
            U8.b r7 = r1.f70116k0
            r6.setOnClickListener(r7)
            android.widget.LinearLayout r6 = r1.f70109d0
            U8.c r7 = r1.f70117l0
            r6.setOnLongClickListener(r7)
        L1bd:
            long r6 = r2 & r18
            int r6 = (r6 > r22 ? 1 : (r6 == r22 ? 0 : -1))
            if (r6 == 0) goto L1ca
            com.apple.android.music.common.views.CustomTextView r6 = r1.f70110e0
            r7 = r35
            I2.e.a(r6, r7)
        L1ca:
            r6 = 67
            long r6 = r6 & r2
            int r6 = (r6 > r22 ? 1 : (r6 == r22 ? 0 : -1))
            if (r6 == 0) goto L2a4
            androidx.databinding.f r6 = r1.f30570k
            r6.p()
            com.apple.android.music.common.views.CustomTextView r6 = r1.f70112g0
            java.lang.String r7 = r9.getTitle()
            boolean r8 = r9 instanceof com.apple.android.music.model.Show
            if (r8 == 0) goto L1e8
            r8 = r9
            com.apple.android.music.model.Show r8 = (com.apple.android.music.model.Show) r8
            java.lang.String r8 = r8.getTagline()
            goto L1f8
        L1e8:
            boolean r8 = r9 instanceof com.apple.android.music.model.Movie
            if (r8 == 0) goto L1f4
            r8 = r9
            com.apple.android.music.model.Movie r8 = (com.apple.android.music.model.Movie) r8
            java.lang.String r8 = r8.getTagline()
            goto L1f8
        L1f4:
            java.lang.String r8 = r9.getSubTitle()
        L1f8:
            boolean r10 = p338q8.G0.l(r9)
            if (r10 == 0) goto L1ff
            r7 = r8
        L1ff:
            r10 = 320(0x140, float:4.48E-43)
            if (r8 == 0) goto L209
            boolean r8 = p338q8.G0.l(r9)
            if (r8 == 0) goto L20c
        L209:
            r7 = 8
            goto L257
        L20c:
            r6.setVisibility(r5)
            if (r0 != r10) goto L22a
            if (r7 != 0) goto L22a
            r7 = 2
            r6.setMaxLines(r7)
            android.content.Context r7 = r6.getContext()
            android.content.res.Resources r7 = r7.getResources()
            r8 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r7 = r7.getColor(r8)
            r6.setTextColor(r7)
            goto L240
        L22a:
            r7 = 1
            r6.setMaxLines(r7)
            android.content.Context r7 = r6.getContext()
            android.content.res.Resources r7 = r7.getResources()
            r8 = 2131100658(0x7f0603f2, float:1.7813704E38)
            int r7 = r7.getColor(r8)
            r6.setTextColor(r7)
        L240:
            java.lang.String r7 = r9.getSubTitle()
            if (r7 != 0) goto L249
            java.lang.String r7 = ""
            goto L24d
        L249:
            java.lang.String r7 = r9.getSubTitle()
        L24d:
            android.text.Spanned r7 = android.text.Html.fromHtml(r7, r5)
            r6.setText(r7)
            r7 = 8
            goto L25a
        L257:
            r6.setVisibility(r7)
        L25a:
            androidx.databinding.f r6 = r1.f30570k
            r6.p()
            androidx.databinding.f r6 = r1.f30570k
            r6.p()
            com.apple.android.music.common.views.CustomTextView r6 = r1.f70115j0
            r8 = 316(0x13c, float:4.43E-43)
            if (r0 != r8) goto L2a4
            boolean r0 = r9 instanceof com.apple.android.music.model.PageModule
            if (r0 == 0) goto L2a4
            r0 = r9
            com.apple.android.music.model.PageModule r0 = (com.apple.android.music.model.PageModule) r0
            com.apple.android.music.model.CollectionItemView r8 = r0.getItemAtIndex(r5)
            boolean r8 = r8 instanceof com.apple.android.music.model.RadioStation
            if (r8 == 0) goto L2a4
            com.apple.android.music.model.CollectionItemView r0 = r0.getItemAtIndex(r5)
            com.apple.android.music.model.RadioStation r0 = (com.apple.android.music.model.RadioStation) r0
            com.apple.android.music.model.Notes r8 = r0.getNotes()
            if (r8 == 0) goto L28d
            com.apple.android.music.model.Notes r0 = r0.getNotes()
            java.lang.String r17 = r0.getShortNotes()
        L28d:
            if (r17 == 0) goto L2a1
            int r0 = r9.getKind()
            if (r0 != r10) goto L296
            goto L2a1
        L296:
            r6.setVisibility(r5)
            android.text.Spanned r0 = android.text.Html.fromHtml(r17)
            r6.setText(r0)
            goto L2a4
        L2a1:
            r6.setVisibility(r7)
        L2a4:
            long r2 = r2 & r20
            int r0 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r0 == 0) goto L2b6
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70114i0
            r12 = r36
            I2.e.a(r0, r12)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70114i0
            r0.setVisibility(r4)
        L2b6:
            return
        L2b7:
            r0 = move-exception
            monitor-exit(r37)     // Catch: java.lang.Throwable -> L2b7
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70118m0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 64
            r2.f70118m0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
