package p338q8;

/* JADX INFO: renamed from: q8.md, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6015md extends p338q8.AbstractC5998ld implements U8.b.a, U8.c.a {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72974o0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f72975j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final U8.b f72976k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final U8.b f72977l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final U8.c f72978m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f72979n0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6015md.f72974o0 = r0
            r1 = 2131362572(0x7f0a030c, float:1.8344928E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131363462(0x7f0a0686, float:1.8346734E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131364549(0x7f0a0ac5, float:1.8348938E38)
            r2 = 7
            r0.put(r1, r2)
            return
    }

    public C6015md(androidx.databinding.f r13, android.view.View r14) {
            r12 = this;
            android.util.SparseIntArray r0 = p338q8.C6015md.f72974o0
            r1 = 8
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r13, r14, r1, r2, r0)
            r1 = 5
            r1 = r0[r1]
            r6 = r1
            android.view.View r6 = (android.view.View) r6
            r1 = 1
            r3 = r0[r1]
            r7 = r3
            com.apple.android.music.common.CustomImageView r7 = (com.apple.android.music.common.CustomImageView) r7
            r3 = 6
            r3 = r0[r3]
            android.widget.FrameLayout r3 = (android.widget.FrameLayout) r3
            r3 = 4
            r3 = r0[r3]
            r8 = r3
            com.apple.android.music.common.TrackDownloadButton r8 = (com.apple.android.music.common.TrackDownloadButton) r8
            r3 = 0
            r3 = r0[r3]
            r9 = r3
            android.widget.FrameLayout r9 = (android.widget.FrameLayout) r9
            r3 = 7
            r3 = r0[r3]
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            r11 = 2
            r3 = r0[r11]
            r10 = r3
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r3 = r12
            r4 = r13
            r5 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r12 = -1
            r3.f72979n0 = r12
            java.lang.Class<q8.w0> r12 = p338q8.InterfaceC6171w0.class
            r3.k(r12)
            com.apple.android.music.common.CustomImageView r12 = r3.f72914Y
            r12.setTag(r2)
            com.apple.android.music.common.TrackDownloadButton r12 = r3.f72915Z
            r12.setTag(r2)
            r12 = 3
            r13 = r0[r12]
            com.apple.android.music.common.views.CustomTextView r13 = (com.apple.android.music.common.views.CustomTextView) r13
            r3.f72975j0 = r13
            r13.setTag(r2)
            android.widget.FrameLayout r13 = r3.f72916a0
            r13.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r13 = r3.f72917b0
            r13.setTag(r2)
            r13 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r13, r3)
            U8.b r13 = new U8.b
            r13.<init>(r3, r12)
            r3.f72976k0 = r13
            U8.b r12 = new U8.b
            r12.<init>(r3, r1)
            r3.f72977l0 = r12
            U8.c r12 = new U8.c
            r12.<init>(r3, r11)
            r3.f72978m0 = r12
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
            long r4 = r2.f72979n0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f72979n0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f72979n0     // Catch: java.lang.Throwable -> L23
            r0 = 128(0x80, double:6.3E-322)
            long r4 = r4 | r0
            r2.f72979n0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f72979n0     // Catch: java.lang.Throwable -> L34
            r0 = 256(0x100, double:1.265E-321)
            long r4 = r4 | r0
            r2.f72979n0 = r4     // Catch: java.lang.Throwable -> L34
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
            long r4 = r2.f72979n0     // Catch: java.lang.Throwable -> L45
            r0 = 512(0x200, double:2.53E-321)
            long r4 = r4 | r0
            r2.f72979n0 = r4     // Catch: java.lang.Throwable -> L45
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
            long r4 = r2.f72979n0     // Catch: java.lang.Throwable -> L56
            r0 = 1024(0x400, double:5.06E-321)
            long r4 = r4 | r0
            r2.f72979n0 = r4     // Catch: java.lang.Throwable -> L56
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L56
            return r3
        L56:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L56
            throw r3
        L59:
            r5 = 423(0x1a7, float:5.93E-43)
            if (r4 != r5) goto L6a
            monitor-enter(r2)
            long r4 = r2.f72979n0     // Catch: java.lang.Throwable -> L67
            r0 = 2048(0x800, double:1.012E-320)
            long r4 = r4 | r0
            r2.f72979n0 = r4     // Catch: java.lang.Throwable -> L67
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
            r0 = 1
            if (r3 == r0) goto L11
            r0 = 3
            if (r3 == r0) goto L7
            goto L1c
        L7:
            com.apple.android.music.common.R0 r3 = r1.f72919d0
            com.apple.android.music.model.CollectionItemView r1 = r1.f72918c0
            if (r3 == 0) goto L1c
            r3.t(r2, r1)
            return
        L11:
            com.apple.android.music.common.R0 r3 = r1.f72919d0
            int r0 = r1.f72920e0
            com.apple.android.music.model.CollectionItemView r1 = r1.f72918c0
            if (r3 == 0) goto L1c
            r3.z(r0, r2, r1)
        L1c:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f72919d0
            int r1 = r2.f72920e0
            com.apple.android.music.model.CollectionItemView r2 = r2.f72918c0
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
            r5.f72922g0 = r6
            monitor-enter(r5)
            long r6 = r5.f72979n0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f72979n0 = r6     // Catch: java.lang.Throwable -> L1d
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
            r5.f72923h0 = r6
            monitor-enter(r5)
            long r6 = r5.f72979n0     // Catch: java.lang.Throwable -> L3c
            r2 = 4
            long r6 = r6 | r2
            r5.f72979n0 = r6     // Catch: java.lang.Throwable -> L3c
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
            r5.f72920e0 = r6
            monitor-enter(r5)
            long r6 = r5.f72979n0     // Catch: java.lang.Throwable -> L5b
            r2 = 8
            long r6 = r6 | r2
            r5.f72979n0 = r6     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L5b:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            throw r6
        L5e:
            r1 = 45
            if (r1 != r6) goto L79
            q8.w0 r7 = (p338q8.InterfaceC6171w0) r7
            r5.f72924i0 = r7
            monitor-enter(r5)
            long r6 = r5.f72979n0     // Catch: java.lang.Throwable -> L76
            r2 = 16
            long r6 = r6 | r2
            r5.f72979n0 = r6     // Catch: java.lang.Throwable -> L76
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L76:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            throw r6
        L79:
            r1 = 233(0xe9, float:3.27E-43)
            if (r1 != r6) goto L98
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f72921f0 = r6
            monitor-enter(r5)
            long r6 = r5.f72979n0     // Catch: java.lang.Throwable -> L95
            r2 = 32
            long r6 = r6 | r2
            r5.f72979n0 = r6     // Catch: java.lang.Throwable -> L95
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L95
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L95:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L95
            throw r6
        L98:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto Lb7
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f72918c0 = r7
            monitor-enter(r5)
            long r6 = r5.f72979n0     // Catch: java.lang.Throwable -> Lb4
            r3 = 1
            long r6 = r6 | r3
            r5.f72979n0 = r6     // Catch: java.lang.Throwable -> Lb4
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lb4
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        Lb4:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lb4
            throw r6
        Lb7:
            r2 = 95
            if (r2 != r6) goto Ld2
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f72919d0 = r7
            monitor-enter(r5)
            long r6 = r5.f72979n0     // Catch: java.lang.Throwable -> Lcf
            r3 = 64
            long r6 = r6 | r3
            r5.f72979n0 = r6     // Catch: java.lang.Throwable -> Lcf
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lcf
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        Lcf:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lcf
            throw r6
        Ld2:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r36 = this;
            r1 = r36
            monitor-enter(r36)
            long r2 = r1.f72979n0     // Catch: java.lang.Throwable -> L165
            r4 = 0
            r1.f72979n0 = r4     // Catch: java.lang.Throwable -> L165
            monitor-exit(r36)     // Catch: java.lang.Throwable -> L165
            boolean r10 = r1.f72922g0
            boolean r11 = r1.f72923h0
            int r13 = r1.f72920e0
            q8.w0 r8 = r1.f72924i0
            boolean r12 = r1.f72921f0
            com.apple.android.music.model.CollectionItemView r7 = r1.f72918c0
            com.apple.android.music.common.R0 r9 = r1.f72919d0
            r14 = 8191(0x1fff, double:4.047E-320)
            long r14 = r14 & r2
            int r0 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r14 = 4481(0x1181, double:2.214E-320)
            r25 = 5633(0x1601, double:2.783E-320)
            r16 = 4097(0x1001, double:2.024E-320)
            r27 = 6145(0x1801, double:3.036E-320)
            r6 = 0
            r29 = r4
            r5 = 0
            if (r0 == 0) goto L9d
            long r18 = r2 & r27
            int r0 = (r18 > r29 ? 1 : (r18 == r29 ? 0 : -1))
            if (r0 == 0) goto L52
            if (r7 == 0) goto L38
            java.lang.String r18 = r7.getSubTitle()
            goto L3a
        L38:
            r18 = r6
        L3a:
            if (r18 != 0) goto L3f
            r18 = 1
            goto L41
        L3f:
            r18 = 0
        L41:
            if (r0 == 0) goto L4d
            if (r18 == 0) goto L4a
            r19 = 16384(0x4000, double:8.095E-320)
        L47:
            long r2 = r2 | r19
            goto L4d
        L4a:
            r19 = 8192(0x2000, double:4.0474E-320)
            goto L47
        L4d:
            if (r18 == 0) goto L52
            r0 = 8
            goto L53
        L52:
            r0 = 0
        L53:
            long r18 = r2 & r16
            int r18 = (r18 > r29 ? 1 : (r18 == r29 ? 0 : -1))
            if (r18 == 0) goto L64
            int r18 = p338q8.I8.I(r7)
            if (r7 == 0) goto L66
            float r5 = r7.getImageAspectRatio()
            goto L66
        L64:
            r18 = 0
        L66:
            long r19 = r2 & r25
            int r19 = (r19 > r29 ? 1 : (r19 == r29 ? 0 : -1))
            if (r19 == 0) goto L77
            if (r7 == 0) goto L77
            boolean r19 = r7.isExplicit()
            java.lang.String r20 = r7.getTitle()
            goto L7b
        L77:
            r20 = r6
            r19 = 0
        L7b:
            long r21 = r2 & r14
            int r21 = (r21 > r29 ? 1 : (r21 == r29 ? 0 : -1))
            if (r21 == 0) goto L98
            if (r7 == 0) goto L98
            java.lang.String r6 = r7.getImageUrl()
            java.lang.String[] r21 = r7.getImageUrls()
            r31 = r20
            r20 = r21
        L8f:
            r34 = r14
            r14 = r18
            r15 = r19
            r18 = r34
            goto La6
        L98:
            r31 = r20
            r20 = r6
            goto L8f
        L9d:
            r20 = r6
            r31 = r20
            r18 = r14
            r0 = 0
            r14 = 0
            r15 = 0
        La6:
            long r16 = r2 & r16
            int r16 = (r16 > r29 ? 1 : (r16 == r29 ? 0 : -1))
            if (r16 == 0) goto Le5
            com.apple.android.music.common.CustomImageView r4 = r1.f72914Y
            r4.setAspectRatio(r5)
            q8.w0 r4 = r1.f72924i0
            q8.W2 r4 = r4.p()
            com.apple.android.music.common.views.CustomTextView r5 = r1.f72975j0
            r4.m(r5, r7)
            q8.w0 r4 = r1.f72924i0
            q8.W2 r4 = r4.p()
            com.apple.android.music.common.views.CustomTextView r5 = r1.f72975j0
            r32 = r2
            r2 = 0
            r4.d(r5, r7, r2)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f72917b0
            r2.setMaxLines(r14)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f72917b0
            p338q8.G0.w(r2, r7)
            q8.w0 r2 = r1.f72924i0
            q8.W2 r2 = r2.p()
            com.apple.android.music.common.views.CustomTextView r3 = r1.f72917b0
            r2.s(r3, r7)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f72917b0
            p338q8.G0.t(r2, r7)
            goto Le7
        Le5:
            r32 = r2
        Le7:
            long r2 = r32 & r18
            int r2 = (r2 > r29 ? 1 : (r2 == r29 ? 0 : -1))
            if (r2 == 0) goto L109
            q8.w0 r14 = r1.f72924i0
            r19 = r15
            com.apple.android.music.common.CustomImageView r15 = r1.f72914Y
            r21 = 0
            r22 = 0
            r18 = 0
            r4 = r19
            r19 = 0
            r23 = 0
            r24 = 0
            r16 = r6
            r17 = r7
            p338q8.G0.m(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            goto L10c
        L109:
            r17 = r7
            r4 = r15
        L10c:
            r2 = 4096(0x1000, double:2.0237E-320)
            long r2 = r32 & r2
            int r2 = (r2 > r29 ? 1 : (r2 == r29 ? 0 : -1))
            if (r2 == 0) goto L129
            com.apple.android.music.common.TrackDownloadButton r2 = r1.f72915Z
            U8.b r3 = r1.f72976k0
            r2.setOnClickListener(r3)
            android.widget.FrameLayout r2 = r1.f72916a0
            U8.b r3 = r1.f72977l0
            r2.setOnClickListener(r3)
            android.widget.FrameLayout r2 = r1.f72916a0
            U8.c r3 = r1.f72978m0
            r2.setOnLongClickListener(r3)
        L129:
            r2 = 4223(0x107f, double:2.0864E-320)
            long r2 = r32 & r2
            int r2 = (r2 > r29 ? 1 : (r2 == r29 ? 0 : -1))
            if (r2 == 0) goto L13c
            com.apple.android.music.common.TrackDownloadButton r6 = r1.f72915Z
            r16 = 0
            r14 = 0
            r15 = 0
            r7 = r17
            com.apple.android.music.common.AbstractC3407a.a(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L13c:
            long r2 = r32 & r27
            int r2 = (r2 > r29 ? 1 : (r2 == r29 ? 0 : -1))
            if (r2 == 0) goto L147
            com.apple.android.music.common.views.CustomTextView r2 = r1.f72975j0
            r2.setVisibility(r0)
        L147:
            r2 = 4609(0x1201, double:2.277E-320)
            long r2 = r32 & r2
            int r0 = (r2 > r29 ? 1 : (r2 == r29 ? 0 : -1))
            if (r0 == 0) goto L157
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72917b0
            r6 = r31
            I2.e.a(r0, r6)
            goto L159
        L157:
            r6 = r31
        L159:
            long r2 = r32 & r25
            int r0 = (r2 > r29 ? 1 : (r2 == r29 ? 0 : -1))
            if (r0 == 0) goto L164
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72917b0
            p338q8.T1.b(r0, r4, r6)
        L164:
            return
        L165:
            r0 = move-exception
            monitor-exit(r36)     // Catch: java.lang.Throwable -> L165
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72979n0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 4096(0x1000, double:2.0237E-320)
            r2.f72979n0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
