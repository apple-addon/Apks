package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Gd extends p338q8.Fd implements U8.b.a {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70033m0 = null;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final android.widget.FrameLayout f70034h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70035i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70036j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final U8.b f70037k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f70038l0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Gd.f70033m0 = r0
            r1 = 2131363575(0x7f0a06f7, float:1.8346963E38)
            r2 = 1
            r0.put(r1, r2)
            r1 = 2131362572(0x7f0a030c, float:1.8344928E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131364549(0x7f0a0ac5, float:1.8348938E38)
            r2 = 7
            r0.put(r1, r2)
            return
    }

    public Gd(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            android.util.SparseIntArray r0 = p338q8.Gd.f70033m0
            r1 = 8
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r1, r2, r0)
            r1 = 6
            r1 = r0[r1]
            r6 = r1
            android.view.View r6 = (android.view.View) r6
            r1 = 2
            r1 = r0[r1]
            r7 = r1
            com.apple.android.music.common.CustomImageView r7 = (com.apple.android.music.common.CustomImageView) r7
            androidx.databinding.p r8 = new androidx.databinding.p
            r1 = 1
            r3 = r0[r1]
            android.view.ViewStub r3 = (android.view.ViewStub) r3
            r8.<init>(r3)
            r3 = 5
            r3 = r0[r3]
            r9 = r3
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r3 = 7
            r3 = r0[r3]
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            r3 = r10
            r4 = r11
            r5 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10 = -1
            r3.f70038l0 = r10
            java.lang.Class<q8.w0> r10 = p338q8.InterfaceC6171w0.class
            r3.k(r10)
            com.apple.android.music.common.CustomImageView r10 = r3.f69945Y
            r10.setTag(r2)
            androidx.databinding.p r10 = r3.f69946Z
            r10.f30598e = r3
            com.apple.android.music.common.views.CustomTextView r10 = r3.f69947a0
            r10.setTag(r2)
            r10 = 0
            r10 = r0[r10]
            android.widget.FrameLayout r10 = (android.widget.FrameLayout) r10
            r3.f70034h0 = r10
            r10.setTag(r2)
            r10 = 3
            r10 = r0[r10]
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r3.f70035i0 = r10
            r10.setTag(r2)
            r10 = 4
            r10 = r0[r10]
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r3.f70036j0 = r10
            r10.setTag(r2)
            r10 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r10, r3)
            U8.b r10 = new U8.b
            r10.<init>(r3, r1)
            r3.f70037k0 = r10
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L6a
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f70038l0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f70038l0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f70038l0     // Catch: java.lang.Throwable -> L23
            r0 = 64
            long r4 = r4 | r0
            r2.f70038l0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f70038l0     // Catch: java.lang.Throwable -> L34
            r0 = 128(0x80, double:6.3E-322)
            long r4 = r4 | r0
            r2.f70038l0 = r4     // Catch: java.lang.Throwable -> L34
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
            long r4 = r2.f70038l0     // Catch: java.lang.Throwable -> L45
            r0 = 256(0x100, double:1.265E-321)
            long r4 = r4 | r0
            r2.f70038l0 = r4     // Catch: java.lang.Throwable -> L45
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            return r3
        L45:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            throw r3
        L48:
            r5 = 423(0x1a7, float:5.93E-43)
            if (r4 != r5) goto L59
            monitor-enter(r2)
            long r4 = r2.f70038l0     // Catch: java.lang.Throwable -> L56
            r0 = 512(0x200, double:2.53E-321)
            long r4 = r4 | r0
            r2.f70038l0 = r4     // Catch: java.lang.Throwable -> L56
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L56
            return r3
        L56:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L56
            throw r3
        L59:
            r5 = 370(0x172, float:5.18E-43)
            if (r4 != r5) goto L6a
            monitor-enter(r2)
            long r4 = r2.f70038l0     // Catch: java.lang.Throwable -> L67
            r0 = 1024(0x400, double:5.06E-321)
            long r4 = r4 | r0
            r2.f70038l0 = r4     // Catch: java.lang.Throwable -> L67
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L67
            return r3
        L67:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L67
            throw r3
        L6a:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            com.apple.android.music.common.R0 r3 = r1.f69949c0
            int r0 = r1.f69950d0
            com.apple.android.music.model.CollectionItemView r1 = r1.f69948b0
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 219(0xdb, float:3.07E-43)
            if (r1 != r6) goto L20
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f69952f0 = r6
            monitor-enter(r5)
            long r6 = r5.f70038l0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f70038l0 = r6     // Catch: java.lang.Throwable -> L1d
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
            r5.f69950d0 = r6
            monitor-enter(r5)
            long r6 = r5.f70038l0     // Catch: java.lang.Throwable -> L3c
            r2 = 4
            long r6 = r6 | r2
            r5.f70038l0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r1 = 45
            if (r1 != r6) goto L48
            q8.w0 r7 = (p338q8.InterfaceC6171w0) r7
            r5.f69953g0 = r7
            return r0
        L48:
            r1 = 233(0xe9, float:3.27E-43)
            if (r1 != r6) goto L67
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f69951e0 = r6
            monitor-enter(r5)
            long r6 = r5.f70038l0     // Catch: java.lang.Throwable -> L64
            r2 = 16
            long r6 = r6 | r2
            r5.f70038l0 = r6     // Catch: java.lang.Throwable -> L64
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L64
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L64:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L64
            throw r6
        L67:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L86
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f69948b0 = r7
            monitor-enter(r5)
            long r6 = r5.f70038l0     // Catch: java.lang.Throwable -> L83
            r3 = 1
            long r6 = r6 | r3
            r5.f70038l0 = r6     // Catch: java.lang.Throwable -> L83
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L83
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L83:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L83
            throw r6
        L86:
            r2 = 95
            if (r2 != r6) goto La1
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f69949c0 = r7
            monitor-enter(r5)
            long r6 = r5.f70038l0     // Catch: java.lang.Throwable -> L9e
            r3 = 32
            long r6 = r6 | r3
            r5.f70038l0 = r6     // Catch: java.lang.Throwable -> L9e
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L9e
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L9e:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L9e
            throw r6
        La1:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r38 = this;
            r1 = r38
            monitor-enter(r38)
            long r2 = r1.f70038l0     // Catch: java.lang.Throwable -> L236
            r4 = 0
            r1.f70038l0 = r4     // Catch: java.lang.Throwable -> L236
            monitor-exit(r38)     // Catch: java.lang.Throwable -> L236
            boolean r0 = r1.f69952f0
            int r6 = r1.f69950d0
            boolean r7 = r1.f69951e0
            com.apple.android.music.model.CollectionItemView r11 = r1.f69948b0
            com.apple.android.music.common.R0 r8 = r1.f69949c0
            r19 = 2050(0x802, double:1.013E-320)
            long r9 = r2 & r19
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 == 0) goto L24
            int r9 = p338q8.I8.f70159b
            if (r0 == 0) goto L21
            goto L24
        L21:
            r9 = 8
            goto L25
        L24:
            r9 = 0
        L25:
            r12 = 4033(0xfc1, double:1.9926E-320)
            long r12 = r12 & r2
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r13 = 2113(0x841, double:1.044E-320)
            r21 = 2433(0x981, double:1.202E-320)
            r23 = 3073(0xc01, double:1.5183E-320)
            r15 = 2049(0x801, double:1.0123E-320)
            r25 = 2561(0xa01, double:1.2653E-320)
            r17 = 0
            r18 = 0
            if (r12 == 0) goto Lca
            long r27 = r2 & r25
            int r12 = (r27 > r4 ? 1 : (r27 == r4 ? 0 : -1))
            if (r12 == 0) goto L47
            if (r11 == 0) goto L47
            java.lang.String r12 = r11.getSubTitle()
            goto L49
        L47:
            r12 = r17
        L49:
            long r27 = r2 & r15
            int r27 = (r27 > r4 ? 1 : (r27 == r4 ? 0 : -1))
            if (r27 == 0) goto L82
            int r18 = p338q8.I8.I(r11)
            boolean r28 = p338q8.I8.J(r11)
            r29 = r4
            android.view.View r4 = r1.f30564d
            android.content.Context r4 = r4.getContext()
            android.graphics.drawable.Drawable r4 = p338q8.I8.H(r4, r11)
            int r5 = r11.getContentType()
            float r31 = r11.getImageAspectRatio()
            r10 = 6
            if (r5 != r10) goto L70
            r5 = 1
            goto L71
        L70:
            r5 = 0
        L71:
            if (r27 == 0) goto L7d
            if (r5 == 0) goto L7a
            r33 = 8192(0x2000, double:4.0474E-320)
        L77:
            long r2 = r2 | r33
            goto L7d
        L7a:
            r33 = 4096(0x1000, double:2.0237E-320)
            goto L77
        L7d:
            r10 = r18
            r18 = r31
            goto L8a
        L82:
            r29 = r4
            r4 = r17
            r5 = 0
            r10 = 0
            r28 = 0
        L8a:
            long r33 = r2 & r23
            int r27 = (r33 > r29 ? 1 : (r33 == r29 ? 0 : -1))
            if (r27 == 0) goto L97
            if (r11 == 0) goto L97
            java.lang.String r27 = r11.getSecondarySubTitle()
            goto L99
        L97:
            r27 = r17
        L99:
            long r33 = r2 & r21
            int r31 = (r33 > r29 ? 1 : (r33 == r29 ? 0 : -1))
            if (r31 == 0) goto Laa
            if (r11 == 0) goto Laa
            boolean r31 = r11.isExplicit()
            java.lang.String r32 = r11.getTitle()
            goto Lae
        Laa:
            r32 = r17
            r31 = 0
        Lae:
            long r33 = r2 & r13
            int r33 = (r33 > r29 ? 1 : (r33 == r29 ? 0 : -1))
            if (r33 == 0) goto Lba
            if (r11 == 0) goto Lba
            java.lang.String r17 = r11.getImageUrl()
        Lba:
            r37 = r12
            r35 = r27
            r36 = r32
            r12 = r4
            r4 = r10
            r10 = r5
            r5 = r28
            r27 = r13
            r13 = r18
            goto Ldd
        Lca:
            r29 = r4
            r27 = r13
            r12 = r17
            r35 = r12
            r36 = r35
            r37 = r36
            r13 = r18
            r4 = 0
            r5 = 0
            r10 = 0
            r31 = 0
        Ldd:
            r32 = 2080(0x820, double:1.0277E-320)
            long r32 = r2 & r32
            int r32 = (r32 > r29 ? 1 : (r32 == r29 ? 0 : -1))
            long r14 = r2 & r15
            int r14 = (r14 > r29 ? 1 : (r14 == r29 ? 0 : -1))
            if (r14 == 0) goto L145
            com.apple.android.music.common.CustomImageView r14 = r1.f69945Y
            r14.setAspectRatio(r13)
            com.apple.android.music.common.CustomImageView r13 = r1.f69945Y
            r13.setCircularImage(r10)
            androidx.databinding.p r10 = r1.f69946Z
            boolean r10 = r10.a()
            if (r10 == 0) goto L104
            androidx.databinding.p r10 = r1.f69946Z
            androidx.databinding.ViewDataBinding r10 = r10.f30595b
            r13 = 75
            r10.j0(r13, r11)
        L104:
            android.widget.FrameLayout r10 = r1.f70034h0
            r10.setForeground(r12)
            android.widget.FrameLayout r10 = r1.f70034h0
            U8.b r12 = r1.f70037k0
            I2.f.b(r10, r12, r5)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70035i0
            r5.setMaxLines(r4)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70035i0
            p338q8.G0.w(r4, r11)
            q8.w0 r4 = r1.f69953g0
            q8.W2 r4 = r4.p()
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70035i0
            r4.s(r5, r11)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70035i0
            p338q8.G0.t(r4, r11)
            q8.w0 r4 = r1.f69953g0
            q8.W2 r4 = r4.p()
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70036j0
            r4.H(r5, r11)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70036j0
            p338q8.G0.t(r4, r11)
            q8.w0 r4 = r1.f69953g0
            q8.W2 r4 = r4.p()
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70036j0
            r4.m(r5, r11)
        L145:
            long r4 = r2 & r27
            int r4 = (r4 > r29 ? 1 : (r4 == r29 ? 0 : -1))
            if (r4 == 0) goto L166
            r4 = r8
            q8.w0 r8 = r1.f69953g0
            r10 = r9
            com.apple.android.music.common.CustomImageView r9 = r1.f69945Y
            r15 = 0
            r16 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r5 = r10
            r10 = r17
            r17 = 0
            r18 = 0
            r27 = r0
            r0 = r31
            p338q8.G0.m(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            goto L16c
        L166:
            r27 = r0
            r4 = r8
            r5 = r9
            r0 = r31
        L16c:
            if (r32 == 0) goto L17f
            androidx.databinding.p r8 = r1.f69946Z
            boolean r8 = r8.a()
            if (r8 == 0) goto L17f
            androidx.databinding.p r8 = r1.f69946Z
            androidx.databinding.ViewDataBinding r8 = r8.f30595b
            r9 = 95
            r8.j0(r9, r4)
        L17f:
            long r8 = r2 & r19
            int r4 = (r8 > r29 ? 1 : (r8 == r29 ? 0 : -1))
            if (r4 == 0) goto L1be
            androidx.databinding.p r4 = r1.f69946Z
            boolean r4 = r4.a()
            if (r4 == 0) goto L19a
            androidx.databinding.p r4 = r1.f69946Z
            androidx.databinding.ViewDataBinding r4 = r4.f30595b
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r27)
            r9 = 219(0xdb, float:3.07E-43)
            r4.j0(r9, r8)
        L19a:
            androidx.databinding.p r4 = r1.f69946Z
            boolean r4 = r4.a()
            if (r4 == 0) goto L1af
            androidx.databinding.p r4 = r1.f69946Z
            androidx.databinding.ViewDataBinding r4 = r4.f30595b
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
            r9 = 77
            r4.j0(r9, r8)
        L1af:
            androidx.databinding.p r4 = r1.f69946Z
            boolean r4 = r4.a()
            if (r4 != 0) goto L1be
            androidx.databinding.p r4 = r1.f69946Z
            android.view.ViewStub r4 = r4.f30594a
            r4.setVisibility(r5)
        L1be:
            r4 = 2052(0x804, double:1.014E-320)
            long r4 = r4 & r2
            int r4 = (r4 > r29 ? 1 : (r4 == r29 ? 0 : -1))
            if (r4 == 0) goto L1da
            androidx.databinding.p r4 = r1.f69946Z
            boolean r4 = r4.a()
            if (r4 == 0) goto L1da
            androidx.databinding.p r4 = r1.f69946Z
            androidx.databinding.ViewDataBinding r4 = r4.f30595b
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            r6 = 76
            r4.j0(r6, r5)
        L1da:
            r4 = 2064(0x810, double:1.0198E-320)
            long r4 = r4 & r2
            int r4 = (r4 > r29 ? 1 : (r4 == r29 ? 0 : -1))
            if (r4 == 0) goto L1f6
            androidx.databinding.p r4 = r1.f69946Z
            boolean r4 = r4.a()
            if (r4 == 0) goto L1f6
            androidx.databinding.p r4 = r1.f69946Z
            androidx.databinding.ViewDataBinding r4 = r4.f30595b
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r7)
            r6 = 233(0xe9, float:3.27E-43)
            r4.j0(r6, r5)
        L1f6:
            long r4 = r2 & r23
            int r4 = (r4 > r29 ? 1 : (r4 == r29 ? 0 : -1))
            if (r4 == 0) goto L203
            com.apple.android.music.common.views.CustomTextView r4 = r1.f69947a0
            r5 = r35
            I2.e.a(r4, r5)
        L203:
            r4 = 2177(0x881, double:1.0756E-320)
            long r4 = r4 & r2
            int r4 = (r4 > r29 ? 1 : (r4 == r29 ? 0 : -1))
            if (r4 == 0) goto L212
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70035i0
            r5 = r36
            I2.e.a(r4, r5)
            goto L214
        L212:
            r5 = r36
        L214:
            long r6 = r2 & r21
            int r4 = (r6 > r29 ? 1 : (r6 == r29 ? 0 : -1))
            if (r4 == 0) goto L21f
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70035i0
            p338q8.T1.b(r4, r0, r5)
        L21f:
            long r2 = r2 & r25
            int r0 = (r2 > r29 ? 1 : (r2 == r29 ? 0 : -1))
            if (r0 == 0) goto L22c
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70036j0
            r12 = r37
            I2.e.a(r0, r12)
        L22c:
            androidx.databinding.p r0 = r1.f69946Z
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            if (r0 == 0) goto L235
            r0.m()
        L235:
            return
        L236:
            r0 = move-exception
            monitor-exit(r38)     // Catch: java.lang.Throwable -> L236
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70038l0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 2048(0x800, double:1.012E-320)
            r2.f70038l0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
