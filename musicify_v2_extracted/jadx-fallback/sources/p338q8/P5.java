package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P5 extends p338q8.AbstractC5817b1 implements U8.c.a, U8.b.a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final android.widget.LinearLayout f70803a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f70804b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final com.apple.android.music.common.views.Monogram f70805c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final android.widget.ImageView f70806d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final android.widget.ImageView f70807e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70808f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70809g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70810h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final U8.c f70811i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final U8.b f70812j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f70813k0;

    public P5(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 8
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 1
            r5.<init>(r6, r7, r2)
            r3 = -1
            r5.f70813k0 = r3
            java.lang.Class<q8.w0> r6 = p338q8.InterfaceC6171w0.class
            r5.k(r6)
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r5.f70803a0 = r6
            r6.setTag(r1)
            r6 = r0[r2]
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            r5.f70804b0 = r6
            r6.setTag(r1)
            r6 = 2
            r3 = r0[r6]
            com.apple.android.music.common.views.Monogram r3 = (com.apple.android.music.common.views.Monogram) r3
            r5.f70805c0 = r3
            r3.setTag(r1)
            r3 = 3
            r3 = r0[r3]
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            r5.f70806d0 = r3
            r3.setTag(r1)
            r3 = 4
            r3 = r0[r3]
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            r5.f70807e0 = r3
            r3.setTag(r1)
            r3 = 5
            r3 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r5.f70808f0 = r3
            r3.setTag(r1)
            r3 = 6
            r3 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r5.f70809g0 = r3
            r3.setTag(r1)
            r3 = 7
            r0 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r5.f70810h0 = r0
            r0.setTag(r1)
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r0, r5)
            U8.c r7 = new U8.c
            r7.<init>(r5, r6)
            r5.f70811i0 = r7
            U8.b r6 = new U8.b
            r6.<init>(r5, r2)
            r5.f70812j0 = r6
            r5.x()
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
            long r4 = r2.f70813k0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f70813k0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f70813k0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f70813k0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f70813k0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f70813k0 = r4     // Catch: java.lang.Throwable -> L34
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
            long r4 = r2.f70813k0     // Catch: java.lang.Throwable -> L45
            r0 = 32
            long r4 = r4 | r0
            r2.f70813k0 = r4     // Catch: java.lang.Throwable -> L45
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
            com.apple.android.music.common.R0 r3 = r1.f71885Y
            int r0 = r1.f71886Z
            com.apple.android.music.model.CollectionItemView r1 = r1.f71884X
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f71885Y
            int r1 = r2.f71886Z
            com.apple.android.music.model.CollectionItemView r2 = r2.f71884X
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
            r0 = 0
            r1 = 1
            r2 = 92
            if (r2 != r6) goto L20
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r0, r7)
            r5.f71884X = r7
            monitor-enter(r5)
            long r6 = r5.f70813k0     // Catch: java.lang.Throwable -> L1d
            r3 = 1
            long r6 = r6 | r3
            r5.f70813k0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r2 = 336(0x150, float:4.71E-43)
            if (r2 != r6) goto L3f
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f71886Z = r6
            monitor-enter(r5)
            long r6 = r5.f70813k0     // Catch: java.lang.Throwable -> L3c
            r3 = 2
            long r6 = r6 | r3
            r5.f70813k0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r2 = 95
            if (r2 != r6) goto L5a
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f71885Y = r7
            monitor-enter(r5)
            long r6 = r5.f70813k0     // Catch: java.lang.Throwable -> L57
            r3 = 4
            long r6 = r6 | r3
            r5.f70813k0 = r6     // Catch: java.lang.Throwable -> L57
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L57:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            throw r6
        L5a:
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r42 = this;
            r1 = r42
            monitor-enter(r42)
            long r2 = r1.f70813k0     // Catch: java.lang.Throwable -> L293
            r4 = 0
            r1.f70813k0 = r4     // Catch: java.lang.Throwable -> L293
            monitor-exit(r42)     // Catch: java.lang.Throwable -> L293
            com.apple.android.music.model.CollectionItemView r9 = r1.f71884X
            int r0 = r1.f71886Z
            r6 = 123(0x7b, double:6.1E-322)
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r10 = 131072(0x20000, double:6.4758E-319)
            r12 = 37
            r17 = 113(0x71, double:5.6E-322)
            r15 = 73
            r19 = 65
            r21 = 1
            r22 = r4
            r4 = 0
            r5 = 0
            if (r6 == 0) goto L165
            long r24 = r2 & r19
            int r6 = (r24 > r22 ? 1 : (r24 == r22 ? 0 : -1))
            r24 = 2
            if (r6 == 0) goto L91
            boolean r25 = p338q8.G0.G(r9)
            int r26 = p338q8.G0.e(r9)
            if (r6 == 0) goto L44
            if (r25 == 0) goto L40
            r27 = 16777216(0x1000000, double:8.289046E-317)
        L3d:
            long r2 = r2 | r27
            goto L44
        L40:
            r27 = 8388608(0x800000, double:4.144523E-317)
            goto L3d
        L44:
            if (r9 == 0) goto L53
            boolean r5 = r9.isHiddenOnSocialProfile()
            int r6 = r9.getPosition()
            float r27 = r9.getImageAspectRatio()
            goto L57
        L53:
            r6 = r4
            r27 = r5
            r5 = r6
        L57:
            long r28 = r2 & r19
            int r28 = (r28 > r22 ? 1 : (r28 == r22 ? 0 : -1))
            if (r28 == 0) goto L67
            if (r5 == 0) goto L64
            r28 = 1024(0x400, double:5.06E-321)
        L61:
            long r2 = r2 | r28
            goto L67
        L64:
            r28 = 512(0x200, double:2.53E-321)
            goto L61
        L67:
            if (r25 == 0) goto L6c
            r25 = r4
            goto L6e
        L6c:
            r25 = 8
        L6e:
            if (r5 == 0) goto L72
            r5 = r4
            goto L73
        L72:
            r5 = 4
        L73:
            if (r6 <= 0) goto L78
            r6 = r21
            goto L79
        L78:
            r6 = r4
        L79:
            long r28 = r2 & r19
            int r28 = (r28 > r22 ? 1 : (r28 == r22 ? 0 : -1))
            if (r28 == 0) goto L89
            if (r6 == 0) goto L86
            r28 = 256(0x100, double:1.265E-321)
        L83:
            long r2 = r2 | r28
            goto L89
        L86:
            r28 = 128(0x80, double:6.3E-322)
            goto L83
        L89:
            if (r6 == 0) goto L8e
            r6 = r21
            goto L9a
        L8e:
            r6 = r24
            goto L9a
        L91:
            r6 = r4
            r25 = r6
            r26 = r25
            r27 = r5
            r5 = r26
        L9a:
            long r28 = r2 & r17
            int r28 = (r28 > r22 ? 1 : (r28 == r22 ? 0 : -1))
            if (r28 == 0) goto Lab
            if (r9 == 0) goto Lab
            boolean r28 = r9.isExplicit()
            java.lang.String r29 = r9.getTitle()
            goto Laf
        Lab:
            r28 = r4
            r29 = 0
        Laf:
            long r30 = r2 & r15
            int r30 = (r30 > r22 ? 1 : (r30 == r22 ? 0 : -1))
            if (r30 == 0) goto L149
            if (r9 == 0) goto Lc5
            java.lang.String r30 = r9.getImageUrl()
            int r31 = r9.getContentType()
            r7 = r31
        Lc1:
            r31 = 32768(0x8000, double:1.61895E-319)
            goto Lc9
        Lc5:
            r7 = r4
            r30 = 0
            goto Lc1
        Lc9:
            r8 = 11
            if (r7 != r8) goto Ld0
            r8 = r21
            goto Ld1
        Ld0:
            r8 = r4
        Ld1:
            if (r7 == r12) goto Ld6
            r33 = r21
            goto Ld8
        Ld6:
            r33 = r4
        Ld8:
            long r34 = r2 & r19
            int r34 = (r34 > r22 ? 1 : (r34 == r22 ? 0 : -1))
            if (r34 == 0) goto Le8
            if (r8 == 0) goto Le5
            r34 = 16384(0x4000, double:8.095E-320)
        Le2:
            long r2 = r2 | r34
            goto Le8
        Le5:
            r34 = 8192(0x2000, double:4.0474E-320)
            goto Le2
        Le8:
            long r34 = r2 & r15
            int r34 = (r34 > r22 ? 1 : (r34 == r22 ? 0 : -1))
            if (r34 == 0) goto Lf7
            if (r8 == 0) goto Lf6
            r34 = 262144(0x40000, double:1.295163E-318)
            long r2 = r2 | r34
            goto Lf7
        Lf6:
            long r2 = r2 | r10
        Lf7:
            long r34 = r2 & r15
            int r34 = (r34 > r22 ? 1 : (r34 == r22 ? 0 : -1))
            if (r34 == 0) goto L107
            if (r33 == 0) goto L105
            r34 = 65536(0x10000, double:3.2379E-319)
            long r2 = r2 | r34
            goto L107
        L105:
            long r2 = r2 | r31
        L107:
            long r34 = r2 & r19
            int r34 = (r34 > r22 ? 1 : (r34 == r22 ? 0 : -1))
            if (r34 == 0) goto L112
            if (r8 == 0) goto L112
            r35 = r24
            goto L114
        L112:
            r35 = r4
        L114:
            r36 = r10
            if (r34 == 0) goto L146
            r10 = 6
            if (r7 != r10) goto L11e
            r10 = r21
            goto L11f
        L11e:
            r10 = r4
        L11f:
            if (r34 == 0) goto L12d
            if (r10 == 0) goto L129
            r38 = 1048576(0x100000, double:5.180654E-318)
        L126:
            long r2 = r2 | r38
            goto L12d
        L129:
            r38 = 524288(0x80000, double:2.590327E-318)
            goto L126
        L12d:
            if (r10 == 0) goto L130
            goto L132
        L130:
            r24 = r4
        L132:
            r10 = r8
            r11 = r24
        L135:
            r13 = r25
            r14 = r26
            r40 = r28
            r41 = r29
            r8 = r7
            r7 = r6
            r6 = r27
            r26 = r15
            r15 = r35
            goto L17e
        L146:
            r11 = r4
            r10 = r8
            goto L135
        L149:
            r36 = r10
            r31 = 32768(0x8000, double:1.61895E-319)
            r8 = r4
            r10 = r8
            r11 = r10
            r33 = r11
            r7 = r6
            r13 = r25
            r14 = r26
            r6 = r27
            r40 = r28
            r41 = r29
            r30 = 0
            r26 = r15
            r15 = r33
            goto L17e
        L165:
            r36 = r10
            r31 = 32768(0x8000, double:1.61895E-319)
            r7 = r4
            r8 = r7
            r10 = r8
            r11 = r10
            r13 = r11
            r14 = r13
            r33 = r14
            r40 = r33
            r6 = r5
            r26 = r15
            r30 = 0
            r41 = 0
            r5 = r40
            r15 = r5
        L17e:
            long r28 = r2 & r31
            int r16 = (r28 > r22 ? 1 : (r28 == r22 ? 0 : -1))
            if (r16 == 0) goto L189
            if (r30 == 0) goto L189
            r16 = r21
            goto L18b
        L189:
            r16 = r4
        L18b:
            long r28 = r2 & r36
            int r28 = (r28 > r22 ? 1 : (r28 == r22 ? 0 : -1))
            if (r28 == 0) goto L196
            if (r8 != r12) goto L196
            r8 = r21
            goto L197
        L196:
            r8 = r4
        L197:
            long r28 = r2 & r26
            int r12 = (r28 > r22 ? 1 : (r28 == r22 ? 0 : -1))
            if (r12 == 0) goto L1d3
            if (r33 == 0) goto L1a1
            r16 = r21
        L1a1:
            if (r10 == 0) goto L1a4
            goto L1a6
        L1a4:
            r21 = r8
        L1a6:
            if (r12 == 0) goto L1b2
            if (r16 == 0) goto L1af
            r28 = 4096(0x1000, double:2.0237E-320)
        L1ac:
            long r2 = r2 | r28
            goto L1b2
        L1af:
            r28 = 2048(0x800, double:1.012E-320)
            goto L1ac
        L1b2:
            long r28 = r2 & r26
            int r8 = (r28 > r22 ? 1 : (r28 == r22 ? 0 : -1))
            if (r8 == 0) goto L1c4
            if (r21 == 0) goto L1c0
            r28 = 4194304(0x400000, double:2.0722615E-317)
        L1bd:
            long r2 = r2 | r28
            goto L1c4
        L1c0:
            r28 = 2097152(0x200000, double:1.036131E-317)
            goto L1bd
        L1c4:
            if (r16 == 0) goto L1c9
            r24 = 8
            goto L1cb
        L1c9:
            r24 = r4
        L1cb:
            if (r21 == 0) goto L1d0
            com.apple.android.music.i0 r8 = com.apple.android.music.EnumC3607i0.CIRCLE
            goto L1d6
        L1d0:
            com.apple.android.music.i0 r8 = com.apple.android.music.EnumC3607i0.SQUARE
            goto L1d6
        L1d3:
            r24 = r4
            r8 = 0
        L1d6:
            r28 = 64
            long r28 = r2 & r28
            int r10 = (r28 > r22 ? 1 : (r28 == r22 ? 0 : -1))
            if (r10 == 0) goto L1ec
            android.widget.LinearLayout r10 = r1.f70803a0
            U8.b r12 = r1.f70812j0
            r10.setOnClickListener(r12)
            android.widget.LinearLayout r10 = r1.f70803a0
            U8.c r12 = r1.f70811i0
            r10.setOnLongClickListener(r12)
        L1ec:
            long r19 = r2 & r19
            int r10 = (r19 > r22 ? 1 : (r19 == r22 ? 0 : -1))
            if (r10 == 0) goto L23c
            com.apple.android.music.common.CustomImageView r10 = r1.f70804b0
            r10.setAspectRatio(r6)
            com.apple.android.music.common.CustomImageView r6 = r1.f70804b0
            r6.setBadgeContentItem(r9)
            android.widget.ImageView r6 = r1.f70806d0
            r6.setVisibility(r5)
            android.widget.ImageView r5 = r1.f70807e0
            java.text.DateFormat r6 = p338q8.G0.f69971a
            r5.setImageResource(r14)
            android.widget.ImageView r5 = r1.f70807e0
            r5.setVisibility(r13)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70808f0
            r5.setMaxLines(r7)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70808f0
            r5.setMinLines(r15)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70808f0
            p338q8.G0.w(r5, r9)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70808f0
            p338q8.G0.t(r5, r9)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70809g0
            r5.setMinLines(r11)
            androidx.databinding.f r5 = r1.f30570k
            q8.W2 r5 = r5.p()
            com.apple.android.music.common.views.CustomTextView r6 = r1.f70809g0
            r5.d(r6, r9, r4)
            androidx.databinding.f r4 = r1.f30570k
            q8.W2 r4 = r4.p()
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70810h0
            r4.E(r5, r9)
        L23c:
            long r4 = r2 & r26
            int r4 = (r4 > r22 ? 1 : (r4 == r22 ? 0 : -1))
            if (r4 == 0) goto L25d
            androidx.databinding.f r4 = r1.f30570k
            r6 = r4
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f70804b0
            r13 = 0
            r14 = 0
            r10 = 0
            r12 = 0
            r15 = 0
            r16 = 0
            r11 = r8
            r4 = r24
            r8 = r30
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            com.apple.android.music.common.views.Monogram r5 = r1.f70805c0
            r5.setVisibility(r4)
        L25d:
            r4 = 81
            long r4 = r4 & r2
            int r4 = (r4 > r22 ? 1 : (r4 == r22 ? 0 : -1))
            if (r4 == 0) goto L271
            com.apple.android.music.common.views.Monogram r4 = r1.f70805c0
            r14 = r41
            r4.setUserName(r14)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70808f0
            I2.e.a(r4, r14)
            goto L273
        L271:
            r14 = r41
        L273:
            long r4 = r2 & r17
            int r4 = (r4 > r22 ? 1 : (r4 == r22 ? 0 : -1))
            if (r4 == 0) goto L280
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70808f0
            r5 = r40
            p338q8.T1.b(r4, r5, r14)
        L280:
            r4 = 67
            long r2 = r2 & r4
            int r2 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r2 == 0) goto L292
            androidx.databinding.f r2 = r1.f30570k
            q8.W2 r2 = r2.p()
            com.apple.android.music.common.views.CustomTextView r1 = r1.f70809g0
            r2.a(r0, r1, r9)
        L292:
            return
        L293:
            r0 = move-exception
            monitor-exit(r42)     // Catch: java.lang.Throwable -> L293
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70813k0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70813k0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
