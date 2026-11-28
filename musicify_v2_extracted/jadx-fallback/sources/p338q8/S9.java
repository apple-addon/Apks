package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S9 extends p338q8.R9 implements U8.c.a, U8.b.a {

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71098u0 = null;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final android.widget.RelativeLayout f71099i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f71100j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final com.apple.android.music.common.views.Monogram f71101k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final android.widget.ImageView f71102l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final android.widget.ImageView f71103m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71104n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71105o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71106p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final U8.c f71107q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final U8.b f71108r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final U8.b f71109s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public long f71110t0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.S9.f71098u0 = r0
            r1 = 2131363587(0x7f0a0703, float:1.8346987E38)
            r2 = 11
            r0.put(r1, r2)
            r1 = 2131363595(0x7f0a070b, float:1.8347003E38)
            r2 = 12
            r0.put(r1, r2)
            return
    }

    public S9(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            android.util.SparseIntArray r0 = p338q8.S9.f71098u0
            r1 = 13
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r1, r2, r0)
            r1 = 1
            r3 = r0[r1]
            r7 = r3
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r3 = 11
            r3 = r0[r3]
            android.widget.FrameLayout r3 = (android.widget.FrameLayout) r3
            r3 = 12
            r3 = r0[r3]
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            r3 = 10
            r3 = r0[r3]
            r8 = r3
            com.apple.android.music.common.TrackActionButton r8 = (com.apple.android.music.common.TrackActionButton) r8
            r3 = 6
            r3 = r0[r3]
            r9 = r3
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r4 = r10
            r5 = r11
            r6 = r12
            r4.<init>(r5, r6, r7, r8, r9)
            r10 = -1
            r4.f71110t0 = r10
            java.lang.Class<q8.w0> r10 = p338q8.InterfaceC6171w0.class
            r4.k(r10)
            android.widget.ImageView r10 = r4.f71006X
            r10.setTag(r2)
            r10 = 0
            r10 = r0[r10]
            android.widget.RelativeLayout r10 = (android.widget.RelativeLayout) r10
            r4.f71099i0 = r10
            r10.setTag(r2)
            r10 = 2
            r11 = r0[r10]
            com.apple.android.music.common.CustomImageView r11 = (com.apple.android.music.common.CustomImageView) r11
            r4.f71100j0 = r11
            r11.setTag(r2)
            r11 = 3
            r12 = r0[r11]
            com.apple.android.music.common.views.Monogram r12 = (com.apple.android.music.common.views.Monogram) r12
            r4.f71101k0 = r12
            r12.setTag(r2)
            r12 = 4
            r12 = r0[r12]
            android.widget.ImageView r12 = (android.widget.ImageView) r12
            r4.f71102l0 = r12
            r12.setTag(r2)
            r12 = 5
            r12 = r0[r12]
            android.widget.ImageView r12 = (android.widget.ImageView) r12
            r4.f71103m0 = r12
            r12.setTag(r2)
            r12 = 7
            r12 = r0[r12]
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r4.f71104n0 = r12
            r12.setTag(r2)
            r12 = 8
            r12 = r0[r12]
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r4.f71105o0 = r12
            r12.setTag(r2)
            r12 = 9
            r12 = r0[r12]
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r4.f71106p0 = r12
            r12.setTag(r2)
            com.apple.android.music.common.TrackActionButton r12 = r4.f71007Y
            r12.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r12 = r4.f71008Z
            r12.setTag(r2)
            r12 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r12, r4)
            U8.c r12 = new U8.c
            r12.<init>(r4, r10)
            r4.f71107q0 = r12
            U8.b r10 = new U8.b
            r10.<init>(r4, r11)
            r4.f71108r0 = r10
            U8.b r10 = new U8.b
            r10.<init>(r4, r1)
            r4.f71109s0 = r10
            r4.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L4
            goto L7c
        L4:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L16
            monitor-enter(r2)
            long r4 = r2.f71110t0     // Catch: java.lang.Throwable -> L13
            r0 = 1
            long r4 = r4 | r0
            r2.f71110t0 = r4     // Catch: java.lang.Throwable -> L13
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
            return r3
        L13:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
            throw r3
        L16:
            r5 = 190(0xbe, float:2.66E-43)
            if (r4 != r5) goto L27
            monitor-enter(r2)
            long r4 = r2.f71110t0     // Catch: java.lang.Throwable -> L24
            r0 = 512(0x200, double:2.53E-321)
            long r4 = r4 | r0
            r2.f71110t0 = r4     // Catch: java.lang.Throwable -> L24
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L24
            return r3
        L24:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L24
            throw r3
        L27:
            r5 = 191(0xbf, float:2.68E-43)
            if (r4 != r5) goto L38
            monitor-enter(r2)
            long r4 = r2.f71110t0     // Catch: java.lang.Throwable -> L35
            r0 = 1024(0x400, double:5.06E-321)
            long r4 = r4 | r0
            r2.f71110t0 = r4     // Catch: java.lang.Throwable -> L35
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L35
            return r3
        L35:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L35
            throw r3
        L38:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L49
            monitor-enter(r2)
            long r4 = r2.f71110t0     // Catch: java.lang.Throwable -> L46
            r0 = 2048(0x800, double:1.012E-320)
            long r4 = r4 | r0
            r2.f71110t0 = r4     // Catch: java.lang.Throwable -> L46
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L46
            return r3
        L46:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L46
            throw r3
        L49:
            r5 = 137(0x89, float:1.92E-43)
            if (r4 != r5) goto L5a
            monitor-enter(r2)
            long r4 = r2.f71110t0     // Catch: java.lang.Throwable -> L57
            r0 = 4096(0x1000, double:2.0237E-320)
            long r4 = r4 | r0
            r2.f71110t0 = r4     // Catch: java.lang.Throwable -> L57
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L57
            return r3
        L57:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L57
            throw r3
        L5a:
            r5 = 423(0x1a7, float:5.93E-43)
            if (r4 != r5) goto L6b
            monitor-enter(r2)
            long r4 = r2.f71110t0     // Catch: java.lang.Throwable -> L68
            r0 = 8192(0x2000, double:4.0474E-320)
            long r4 = r4 | r0
            r2.f71110t0 = r4     // Catch: java.lang.Throwable -> L68
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L68
            return r3
        L68:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L68
            throw r3
        L6b:
            r5 = 370(0x172, float:5.18E-43)
            if (r4 != r5) goto L7c
            monitor-enter(r2)
            long r4 = r2.f71110t0     // Catch: java.lang.Throwable -> L79
            r0 = 16384(0x4000, double:8.095E-320)
            long r4 = r4 | r0
            r2.f71110t0 = r4     // Catch: java.lang.Throwable -> L79
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L79
            return r3
        L79:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L79
            throw r3
        L7c:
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
            com.apple.android.music.common.R0 r3 = r1.f71010b0
            com.apple.android.music.model.CollectionItemView r1 = r1.f71009a0
            if (r3 == 0) goto L1c
            r3.b(r2, r1)
            return
        L11:
            com.apple.android.music.common.R0 r3 = r1.f71010b0
            int r0 = r1.f71011c0
            com.apple.android.music.model.CollectionItemView r1 = r1.f71009a0
            if (r3 == 0) goto L1c
            r3.z(r0, r2, r1)
        L1c:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f71010b0
            int r1 = r2.f71011c0
            com.apple.android.music.model.CollectionItemView r2 = r2.f71009a0
            if (r0 == 0) goto Ld
            boolean r2 = r0.s(r1, r3, r2)
            return r2
        Ld:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 45
            r1 = 1
            if (r0 != r3) goto Lb
            q8.w0 r4 = (p338q8.InterfaceC6171w0) r4
            r2.p0(r4)
            return r1
        Lb:
            r0 = 92
            if (r0 != r3) goto L15
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r2.q0(r4)
            return r1
        L15:
            r0 = 37
            if (r0 != r3) goto L1f
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            return r1
        L1f:
            r0 = 280(0x118, float:3.92E-43)
            if (r0 != r3) goto L2d
            java.lang.Float r4 = (java.lang.Float) r4
            float r3 = r4.floatValue()
            r2.u0(r3)
            return r1
        L2d:
            r0 = 219(0xdb, float:3.07E-43)
            if (r0 != r3) goto L3b
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.s0(r3)
            return r1
        L3b:
            r0 = 13
            if (r0 != r3) goto L49
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.o0(r3)
            return r1
        L49:
            r0 = 336(0x150, float:4.71E-43)
            if (r0 != r3) goto L57
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.setPosition(r3)
            return r1
        L57:
            r0 = 233(0xe9, float:3.27E-43)
            if (r0 != r3) goto L65
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.t0(r3)
            return r1
        L65:
            r0 = 95
            if (r0 != r3) goto L6f
            com.apple.android.music.common.R0 r4 = (com.apple.android.music.common.R0) r4
            r2.r0(r4)
            return r1
        L6f:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r66 = this;
            r1 = r66
            monitor-enter(r66)
            long r2 = r1.f71110t0     // Catch: java.lang.Throwable -> L44c
            r4 = 0
            r1.f71110t0 = r4     // Catch: java.lang.Throwable -> L44c
            monitor-exit(r66)     // Catch: java.lang.Throwable -> L44c
            q8.w0 r8 = r1.f71014f0
            com.apple.android.music.model.CollectionItemView r7 = r1.f71009a0
            float r0 = r1.f71016h0
            boolean r6 = r1.f71012d0
            boolean r9 = r1.f71013e0
            int r10 = r1.f71011c0
            boolean r11 = r1.f71015g0
            com.apple.android.music.common.R0 r12 = r1.f71010b0
            r13 = 65531(0xfffb, double:3.23766E-319)
            long r13 = r13 & r2
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r15 = 134217728(0x8000000, double:6.63123685E-316)
            r17 = 1048576(0x100000, double:5.180654E-318)
            r19 = 32777(0x8009, double:1.6194E-319)
            r21 = 8388608(0x800000, double:4.144523E-317)
            r23 = 34305(0x8601, double:1.6949E-319)
            r25 = 38913(0x9801, double:1.92256E-319)
            r27 = 40961(0xa001, double:2.02374E-319)
            r29 = 49153(0xc001, double:2.4285E-319)
            r31 = 33281(0x8201, double:1.6443E-319)
            r33 = 32769(0x8001, double:1.619E-319)
            r35 = 8
            r36 = 0
            r37 = 1
            r38 = 0
            if (r13 == 0) goto L1a3
            long r39 = r2 & r33
            int r13 = (r39 > r4 ? 1 : (r39 == r4 ? 0 : -1))
            if (r13 == 0) goto La7
            boolean r39 = p338q8.G0.G(r7)
            int r40 = p338q8.I8.f70159b
            if (r7 == 0) goto L6a
            java.lang.String r40 = r7.getSecondarySubTitle()
            if (r40 == 0) goto L6a
            java.lang.String r40 = r7.getSecondarySubTitle()
            boolean r40 = r40.isEmpty()
            if (r40 == 0) goto L67
            goto L6a
        L67:
            r40 = r38
            goto L6c
        L6a:
            r40 = r35
        L6c:
            if (r7 == 0) goto L82
            java.lang.String r41 = r7.getStationProviderName()
            if (r41 == 0) goto L82
            java.lang.String r41 = r7.getStationProviderName()
            boolean r41 = r41.isEmpty()
            if (r41 == 0) goto L7f
            goto L82
        L7f:
            r41 = r38
            goto L84
        L82:
            r41 = r35
        L84:
            int r42 = p338q8.G0.e(r7)
            if (r13 == 0) goto L96
            if (r39 == 0) goto L92
            r43 = 536870912(0x20000000, double:2.65249474E-315)
        L8f:
            long r2 = r2 | r43
            goto L96
        L92:
            r43 = 268435456(0x10000000, double:1.32624737E-315)
            goto L8f
        L96:
            if (r7 == 0) goto L9d
            float r13 = r7.getImageAspectRatio()
            goto L9f
        L9d:
            r13 = r36
        L9f:
            if (r39 == 0) goto La4
            r39 = r38
            goto Lb1
        La4:
            r39 = r35
            goto Lb1
        La7:
            r13 = r36
            r39 = r38
            r40 = r39
            r41 = r40
            r42 = r41
        Lb1:
            long r43 = r2 & r25
            int r43 = (r43 > r4 ? 1 : (r43 == r4 ? 0 : -1))
            if (r43 == 0) goto Lc2
            if (r7 == 0) goto Lc2
            boolean r43 = r7.isExplicit()
            java.lang.String r44 = r7.getTitle()
            goto Lc6
        Lc2:
            r43 = r38
            r44 = 0
        Lc6:
            long r45 = r2 & r23
            int r45 = (r45 > r4 ? 1 : (r45 == r4 ? 0 : -1))
            if (r45 == 0) goto Lf8
            if (r7 == 0) goto Ld7
            java.lang.String r45 = r7.getImageUrl()
            java.lang.String[] r46 = r7.getImageUrls()
            goto Ldb
        Ld7:
            r45 = 0
            r46 = 0
        Ldb:
            long r47 = r2 & r31
            int r47 = (r47 > r4 ? 1 : (r47 == r4 ? 0 : -1))
            if (r47 == 0) goto Lf5
            if (r45 != 0) goto Le6
            r48 = r37
            goto Le8
        Le6:
            r48 = r38
        Le8:
            if (r47 == 0) goto Lfe
            if (r48 == 0) goto Lef
            long r2 = r2 | r21
            goto Lfe
        Lef:
            r49 = 4194304(0x400000, double:2.0722615E-317)
            long r2 = r2 | r49
            goto Lfe
        Lf5:
            r48 = r38
            goto Lfe
        Lf8:
            r48 = r38
            r45 = 0
            r46 = 0
        Lfe:
            long r49 = r2 & r29
            int r47 = (r49 > r4 ? 1 : (r49 == r4 ? 0 : -1))
            if (r47 == 0) goto L124
            if (r7 == 0) goto L10b
            java.lang.String r49 = r7.getSecondarySubTitle()
            goto L10d
        L10b:
            r49 = 0
        L10d:
            if (r49 != 0) goto L112
            r50 = r37
            goto L114
        L112:
            r50 = r38
        L114:
            if (r47 == 0) goto L128
            if (r50 == 0) goto L120
            r51 = 2147483648(0x80000000, double:1.0609978955E-314)
        L11d:
            long r2 = r2 | r51
            goto L128
        L120:
            r51 = 1073741824(0x40000000, double:5.304989477E-315)
            goto L11d
        L124:
            r50 = r38
            r49 = 0
        L128:
            long r51 = r2 & r27
            int r47 = (r51 > r4 ? 1 : (r51 == r4 ? 0 : -1))
            if (r47 == 0) goto L14c
            if (r7 == 0) goto L135
            java.lang.String r51 = r7.getSubTitle()
            goto L137
        L135:
            r51 = 0
        L137:
            if (r51 != 0) goto L13c
            r52 = r37
            goto L13e
        L13c:
            r52 = r38
        L13e:
            if (r47 == 0) goto L150
            if (r52 == 0) goto L148
            r53 = 131072(0x20000, double:6.4758E-319)
        L145:
            long r2 = r2 | r53
            goto L150
        L148:
            r53 = 65536(0x10000, double:3.2379E-319)
            goto L145
        L14c:
            r52 = r38
            r51 = 0
        L150:
            long r53 = r2 & r19
            int r47 = (r53 > r4 ? 1 : (r53 == r4 ? 0 : -1))
            if (r47 == 0) goto L183
            if (r7 == 0) goto L15d
            int r53 = r7.getContentType()
            goto L15f
        L15d:
            r53 = r38
        L15f:
            java.lang.Integer r53 = java.lang.Integer.valueOf(r53)
            boolean r53 = com.apple.android.music.collection.mediaapi.controller.b.c.a(r53)
            if (r47 == 0) goto L173
            if (r53 == 0) goto L171
            r54 = 2097152(0x200000, double:1.036131E-317)
            long r2 = r2 | r54
            goto L173
        L171:
            long r2 = r2 | r17
        L173:
            long r54 = r2 & r33
            int r47 = (r54 > r4 ? 1 : (r54 == r4 ? 0 : -1))
            if (r47 == 0) goto L185
            if (r53 == 0) goto L17d
            long r2 = r2 | r15
            goto L185
        L17d:
            r54 = 67108864(0x4000000, double:3.3156184E-316)
            long r2 = r2 | r54
            goto L185
        L183:
            r53 = r38
        L185:
            r14 = r41
            r64 = r15
            r16 = r0
            r15 = r42
            r0 = r43
            r42 = r64
            r64 = r2
            r3 = r11
            r2 = r44
            r11 = r45
            r44 = r64
            r64 = r4
            r4 = r39
            r5 = r40
            r39 = r64
            goto L1c5
        L1a3:
            r44 = r2
            r39 = r4
            r3 = r11
            r42 = r15
            r13 = r36
            r4 = r38
            r5 = r4
            r14 = r5
            r15 = r14
            r48 = r15
            r50 = r48
            r52 = r50
            r53 = r52
            r2 = 0
            r11 = 0
            r46 = 0
            r49 = 0
            r51 = 0
            r16 = r0
            r0 = r53
        L1c5:
            r54 = 32776(0x8008, double:1.61935E-319)
            long r56 = r44 & r54
            int r47 = (r56 > r39 ? 1 : (r56 == r39 ? 0 : -1))
            r56 = 262144(0x40000, double:1.295163E-318)
            r58 = 524288(0x80000, double:2.590327E-318)
            r60 = 1081352(0x108008, double:5.34259E-318)
            if (r47 == 0) goto L1ee
            int r47 = (r16 > r36 ? 1 : (r16 == r36 ? 0 : -1))
            if (r47 != 0) goto L1de
            r47 = r37
            goto L1e0
        L1de:
            r47 = r38
        L1e0:
            long r62 = r44 & r60
            int r62 = (r62 > r39 ? 1 : (r62 == r39 ? 0 : -1))
            if (r62 == 0) goto L1f0
            if (r47 == 0) goto L1eb
            long r44 = r44 | r58
            goto L1f0
        L1eb:
            long r44 = r44 | r56
            goto L1f0
        L1ee:
            r47 = r38
        L1f0:
            long r62 = r44 & r27
            int r62 = (r62 > r39 ? 1 : (r62 == r39 ? 0 : -1))
            if (r62 == 0) goto L205
            if (r52 == 0) goto L1fa
            java.lang.String r51 = ""
        L1fa:
            android.text.Spanned r51 = android.text.Html.fromHtml(r51)
            r64 = r51
            r51 = r3
            r3 = r64
            goto L208
        L205:
            r51 = r3
            r3 = 0
        L208:
            long r17 = r44 & r17
            int r17 = (r17 > r39 ? 1 : (r17 == r39 ? 0 : -1))
            if (r17 == 0) goto L224
            int r17 = (r16 > r36 ? 1 : (r16 == r36 ? 0 : -1))
            if (r17 != 0) goto L215
            r47 = r37
            goto L217
        L215:
            r47 = r38
        L217:
            long r17 = r44 & r60
            int r17 = (r17 > r39 ? 1 : (r17 == r39 ? 0 : -1))
            if (r17 == 0) goto L224
            if (r47 == 0) goto L222
            long r44 = r44 | r58
            goto L224
        L222:
            long r44 = r44 | r56
        L224:
            long r17 = r44 & r42
            int r17 = (r17 > r39 ? 1 : (r17 == r39 ? 0 : -1))
            if (r17 == 0) goto L246
            boolean r18 = com.apple.android.music.collection.mediaapi.controller.b.p(r7)
            if (r17 == 0) goto L240
            if (r18 == 0) goto L23a
            r42 = 8589934592(0x200000000, double:4.243991582E-314)
        L237:
            long r44 = r44 | r42
            goto L240
        L23a:
            r42 = 4294967296(0x100000000, double:2.121995791E-314)
            goto L237
        L240:
            if (r18 == 0) goto L243
            goto L246
        L243:
            r17 = 4
            goto L248
        L246:
            r17 = r38
        L248:
            long r42 = r44 & r29
            int r18 = (r42 > r39 ? 1 : (r42 == r39 ? 0 : -1))
            if (r18 == 0) goto L25b
            if (r50 == 0) goto L252
            java.lang.String r49 = ""
        L252:
            android.text.Spanned r18 = android.text.Html.fromHtml(r49)
            r42 = r6
            r6 = r18
            goto L25e
        L25b:
            r42 = r6
            r6 = 0
        L25e:
            long r21 = r44 & r21
            int r18 = (r21 > r39 ? 1 : (r21 == r39 ? 0 : -1))
            if (r18 == 0) goto L27b
            if (r7 == 0) goto L271
            int r18 = r7.getContentType()
            r21 = r8
            r8 = r18
        L26e:
            r18 = r9
            goto L276
        L271:
            r21 = r8
            r8 = r38
            goto L26e
        L276:
            r9 = 37
            if (r8 != r9) goto L27f
            goto L281
        L27b:
            r21 = r8
            r18 = r9
        L27f:
            r37 = r38
        L281:
            long r8 = r44 & r31
            int r8 = (r8 > r39 ? 1 : (r8 == r39 ? 0 : -1))
            if (r8 == 0) goto L2a0
            if (r48 == 0) goto L28a
            goto L28c
        L28a:
            r37 = r38
        L28c:
            if (r8 == 0) goto L29a
            if (r37 == 0) goto L296
            r8 = 33554432(0x2000000, double:1.6578092E-316)
        L293:
            long r44 = r44 | r8
            goto L29a
        L296:
            r8 = 16777216(0x1000000, double:8.289046E-317)
            goto L293
        L29a:
            if (r37 == 0) goto L29d
            goto L2a0
        L29d:
            r8 = r35
            goto L2a2
        L2a0:
            r8 = r38
        L2a2:
            long r33 = r44 & r33
            int r9 = (r33 > r39 ? 1 : (r33 == r39 ? 0 : -1))
            if (r9 == 0) goto L2b1
            if (r53 == 0) goto L2ac
            r35 = r17
        L2ac:
            r17 = r9
            r9 = r35
            goto L2b5
        L2b1:
            r17 = r9
            r9 = r38
        L2b5:
            long r33 = r44 & r60
            int r22 = (r33 > r39 ? 1 : (r33 == r39 ? 0 : -1))
            if (r22 == 0) goto L2d6
            r22 = r10
            if (r47 == 0) goto L2d1
            android.widget.RelativeLayout r10 = r1.f71099i0
            android.content.res.Resources r10 = r10.getResources()
            r33 = r11
            r11 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r10 = r10.getDimension(r11)
            r16 = r10
            goto L2d3
        L2d1:
            r33 = r11
        L2d3:
            r10 = r16
            goto L2dc
        L2d6:
            r22 = r10
            r33 = r11
            r10 = r36
        L2dc:
            long r19 = r44 & r19
            int r11 = (r19 > r39 ? 1 : (r19 == r39 ? 0 : -1))
            if (r11 == 0) goto L30f
            if (r53 == 0) goto L304
            r16 = r11
            android.view.View r11 = r1.f30564d
            android.content.Context r11 = r11.getContext()
            r19 = r12
            android.widget.RelativeLayout r12 = r1.f71099i0
            android.content.res.Resources r12 = r12.getResources()
            r20 = r0
            r0 = 2131165589(0x7f070195, float:1.79454E38)
            float r0 = r12.getDimension(r0)
            float r0 = p338q8.G0.c(r0, r11)
            r36 = r0
            goto L30c
        L304:
            r20 = r0
            r16 = r11
            r19 = r12
            r36 = r10
        L30c:
            r0 = r36
            goto L316
        L30f:
            r20 = r0
            r16 = r11
            r19 = r12
            goto L30c
        L316:
            if (r17 == 0) goto L397
            android.widget.ImageView r11 = r1.f71006X
            r11.setVisibility(r9)
            com.apple.android.music.common.CustomImageView r9 = r1.f71100j0
            r9.setAspectRatio(r13)
            q8.w0 r9 = r1.f71014f0
            q8.W2 r9 = r9.p()
            android.widget.ImageView r11 = r1.f71102l0
            r9.y(r11, r7)
            android.widget.ImageView r9 = r1.f71103m0
            java.text.DateFormat r11 = p338q8.G0.f69971a
            r9.setImageResource(r15)
            android.widget.ImageView r9 = r1.f71103m0
            r9.setVisibility(r4)
            q8.w0 r4 = r1.f71014f0
            q8.W2 r4 = r4.p()
            com.apple.android.music.common.views.CustomTextView r9 = r1.f71104n0
            r4.H(r9, r7)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71104n0
            p338q8.G0.t(r4, r7)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71105o0
            r4.setVisibility(r5)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71105o0
            p338q8.G0.t(r4, r7)
            q8.w0 r4 = r1.f71014f0
            r4.p()
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71106p0
            if (r7 == 0) goto L37f
            boolean r5 = r7 instanceof com.apple.android.music.model.RadioStation
            if (r5 == 0) goto L37f
            r5 = r7
            com.apple.android.music.model.RadioStation r5 = (com.apple.android.music.model.RadioStation) r5
            java.lang.String r5 = r5.getStationProviderName()
            if (r5 == 0) goto L37f
            com.apple.android.music.AppleMusicApplication r9 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r9 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r9 = r9.getResources()
            r11 = 2132019285(0x7f140855, float:1.96769E38)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r5 = r9.getString(r11, r5)
            goto L380
        L37f:
            r5 = 0
        L380:
            p338q8.W2.N(r4, r5)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71106p0
            r4.setVisibility(r14)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71106p0
            p338q8.G0.t(r4, r7)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71008Z
            p338q8.G0.w(r4, r7)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71008Z
            p338q8.G0.t(r4, r7)
        L397:
            r4 = 32768(0x8000, double:1.61895E-319)
            long r4 = r44 & r4
            int r4 = (r4 > r39 ? 1 : (r4 == r39 ? 0 : -1))
            if (r4 == 0) goto L3b5
            android.widget.RelativeLayout r4 = r1.f71099i0
            U8.b r5 = r1.f71109s0
            r4.setOnClickListener(r5)
            android.widget.RelativeLayout r4 = r1.f71099i0
            U8.c r5 = r1.f71107q0
            r4.setOnLongClickListener(r5)
            android.widget.ImageView r4 = r1.f71102l0
            U8.b r5 = r1.f71108r0
            r4.setOnClickListener(r5)
        L3b5:
            long r4 = r44 & r54
            int r4 = (r4 > r39 ? 1 : (r4 == r39 ? 0 : -1))
            if (r4 == 0) goto L3c0
            android.widget.RelativeLayout r4 = r1.f71099i0
            I2.f.d(r4, r10)
        L3c0:
            if (r16 == 0) goto L3c7
            android.widget.RelativeLayout r4 = r1.f71099i0
            I2.f.e(r4, r0)
        L3c7:
            long r4 = r44 & r23
            int r0 = (r4 > r39 ? 1 : (r4 == r39 ? 0 : -1))
            if (r0 == 0) goto L3ea
            q8.w0 r9 = r1.f71014f0
            com.apple.android.music.common.CustomImageView r10 = r1.f71100j0
            r16 = 0
            r17 = 0
            r13 = 0
            r14 = 0
            r11 = r18
            r18 = 0
            r0 = r19
            r19 = 0
            r4 = r0
            r12 = r7
            r0 = r11
            r11 = r33
            r15 = r46
            p338q8.G0.m(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            goto L3ee
        L3ea:
            r0 = r18
            r4 = r19
        L3ee:
            r9 = 34817(0x8801, double:1.7202E-319)
            long r9 = r44 & r9
            int r5 = (r9 > r39 ? 1 : (r9 == r39 ? 0 : -1))
            if (r5 == 0) goto L401
            com.apple.android.music.common.views.Monogram r5 = r1.f71101k0
            r5.setUserName(r2)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f71008Z
            I2.e.a(r5, r2)
        L401:
            long r9 = r44 & r31
            int r5 = (r9 > r39 ? 1 : (r9 == r39 ? 0 : -1))
            if (r5 == 0) goto L40c
            com.apple.android.music.common.views.Monogram r5 = r1.f71101k0
            r5.setVisibility(r8)
        L40c:
            long r8 = r44 & r27
            int r5 = (r8 > r39 ? 1 : (r8 == r39 ? 0 : -1))
            if (r5 == 0) goto L417
            com.apple.android.music.common.views.CustomTextView r5 = r1.f71104n0
            I2.e.a(r5, r3)
        L417:
            long r8 = r44 & r29
            int r3 = (r8 > r39 ? 1 : (r8 == r39 ? 0 : -1))
            if (r3 == 0) goto L422
            com.apple.android.music.common.views.CustomTextView r3 = r1.f71105o0
            I2.e.a(r3, r6)
        L422:
            r5 = 33267(0x81f3, double:1.6436E-319)
            long r5 = r44 & r5
            int r3 = (r5 > r39 ? 1 : (r5 == r39 ? 0 : -1))
            if (r3 == 0) goto L43e
            com.apple.android.music.common.TrackActionButton r6 = r1.f71007Y
            r16 = 0
            r14 = 0
            r15 = 1
            r11 = r0
            r9 = r4
            r8 = r21
            r13 = r22
            r10 = r42
            r12 = r51
            com.apple.android.music.common.AbstractC3407a.a(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L43e:
            long r3 = r44 & r25
            int r0 = (r3 > r39 ? 1 : (r3 == r39 ? 0 : -1))
            if (r0 == 0) goto L44b
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71008Z
            r1 = r20
            p338q8.T1.b(r0, r1, r2)
        L44b:
            return
        L44c:
            r0 = move-exception
            monitor-exit(r66)     // Catch: java.lang.Throwable -> L44c
            throw r0
    }

    @Override // p338q8.R9
    public final void o0(boolean r5) {
            r4 = this;
            r4.f71013e0 = r5
            monitor-enter(r4)
            long r0 = r4.f71110t0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f71110t0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.R9
    public final void p0(p338q8.InterfaceC6171w0 r5) {
            r4 = this;
            r4.f71014f0 = r5
            monitor-enter(r4)
            long r0 = r4.f71110t0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f71110t0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 45
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.R9
    public final void q0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f71009a0 = r5
            monitor-enter(r4)
            long r0 = r4.f71110t0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f71110t0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.R9
    public final void r0(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f71010b0 = r5
            monitor-enter(r4)
            long r0 = r4.f71110t0     // Catch: java.lang.Throwable -> L14
            r2 = 256(0x100, double:1.265E-321)
            long r0 = r0 | r2
            r4.f71110t0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.R9
    public final void s0(boolean r5) {
            r4 = this;
            r4.f71012d0 = r5
            monitor-enter(r4)
            long r0 = r4.f71110t0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f71110t0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.R9
    public final void setPosition(int r5) {
            r4 = this;
            r4.f71011c0 = r5
            monitor-enter(r4)
            long r0 = r4.f71110t0     // Catch: java.lang.Throwable -> L14
            r2 = 64
            long r0 = r0 | r2
            r4.f71110t0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.R9
    public final void t0(boolean r5) {
            r4 = this;
            r4.f71015g0 = r5
            monitor-enter(r4)
            long r0 = r4.f71110t0     // Catch: java.lang.Throwable -> L14
            r2 = 128(0x80, double:6.3E-322)
            long r0 = r0 | r2
            r4.f71110t0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.R9
    public final void u0(float r5) {
            r4 = this;
            r4.f71016h0 = r5
            monitor-enter(r4)
            long r0 = r4.f71110t0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f71110t0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 280(0x118, float:3.92E-43)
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
            long r0 = r4.f71110t0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 32768(0x8000, double:1.61895E-319)
            r2.f71110t0 = r0     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lb
            r2.b0()
            return
        Lb:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }
}
