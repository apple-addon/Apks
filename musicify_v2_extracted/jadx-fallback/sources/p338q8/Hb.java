package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Hb extends p338q8.Gb implements U8.b.a, U8.c.a {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70101n0 = null;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final android.widget.RelativeLayout f70102h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final android.widget.ImageView f70103i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final U8.b f70104j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final U8.c f70105k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final U8.b f70106l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f70107m0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Hb.f70101n0 = r0
            r1 = 2131364085(0x7f0a08f5, float:1.8347997E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131364088(0x7f0a08f8, float:1.8348003E38)
            r2 = 9
            r0.put(r1, r2)
            return
    }

    public Hb(androidx.databinding.f r15, android.view.View r16) {
            r14 = this;
            r2 = r16
            android.util.SparseIntArray r0 = p338q8.Hb.f70101n0
            r1 = 10
            r9 = 0
            java.lang.Object[] r10 = androidx.databinding.ViewDataBinding.C(r15, r2, r1, r9, r0)
            r11 = 1
            r0 = r10[r11]
            r3 = r0
            com.apple.android.music.common.views.Monogram r3 = (com.apple.android.music.common.views.Monogram) r3
            r0 = 8
            r0 = r10[r0]
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r12 = 2
            r0 = r10[r12]
            r4 = r0
            com.apple.android.music.common.CustomImageView r4 = (com.apple.android.music.common.CustomImageView) r4
            r0 = 9
            r0 = r10[r0]
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            r0 = 7
            r0 = r10[r0]
            r5 = r0
            com.apple.android.music.common.views.CustomTextToggleButton r5 = (com.apple.android.music.common.views.CustomTextToggleButton) r5
            r13 = 3
            r0 = r10[r13]
            r6 = r0
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            r0 = 6
            r0 = r10[r0]
            r7 = r0
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r0 = 5
            r0 = r10[r0]
            r8 = r0
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r0 = r14
            r1 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r3 = -1
            r14.f70107m0 = r3
            r15 = 0
            r15 = r10[r15]
            android.widget.RelativeLayout r15 = (android.widget.RelativeLayout) r15
            r14.f70102h0 = r15
            r15.setTag(r9)
            r15 = 4
            r15 = r10[r15]
            android.widget.ImageView r15 = (android.widget.ImageView) r15
            r14.f70103i0 = r15
            r15.setTag(r9)
            com.apple.android.music.common.views.Monogram r15 = r14.f70017X
            r15.setTag(r9)
            com.apple.android.music.common.CustomImageView r15 = r14.f70018Y
            r15.setTag(r9)
            com.apple.android.music.common.views.CustomTextToggleButton r15 = r14.f70019Z
            r15.setTag(r9)
            com.apple.android.music.common.CustomImageView r15 = r14.f70020a0
            r15.setTag(r9)
            com.apple.android.music.common.views.CustomTextView r15 = r14.f70021b0
            r15.setTag(r9)
            com.apple.android.music.common.views.CustomTextView r15 = r14.f70022c0
            r15.setTag(r9)
            r15 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r15, r14)
            U8.b r15 = new U8.b
            r15.<init>(r14, r11)
            r14.f70104j0 = r15
            U8.c r15 = new U8.c
            r15.<init>(r14, r12)
            r14.f70105k0 = r15
            U8.b r15 = new U8.b
            r15.<init>(r14, r13)
            r14.f70106l0 = r15
            r14.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L48
        L3:
            com.apple.android.music.model.SocialProfile r5 = (com.apple.android.music.model.SocialProfile) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f70107m0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f70107m0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f70107m0     // Catch: java.lang.Throwable -> L23
            r0 = 32
            long r4 = r4 | r0
            r2.f70107m0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 301(0x12d, float:4.22E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f70107m0     // Catch: java.lang.Throwable -> L34
            r0 = 64
            long r4 = r4 | r0
            r2.f70107m0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r5 = 404(0x194, float:5.66E-43)
            if (r4 != r5) goto L48
            monitor-enter(r2)
            long r4 = r2.f70107m0     // Catch: java.lang.Throwable -> L45
            r0 = 128(0x80, double:6.3E-322)
            long r4 = r4 | r0
            r2.f70107m0 = r4     // Catch: java.lang.Throwable -> L45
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
            r0 = 1
            if (r3 == r0) goto L13
            r0 = 3
            if (r3 == r0) goto L7
            goto L1e
        L7:
            com.apple.android.music.common.R0 r3 = r1.f70024e0
            int r0 = r1.f70025f0
            com.apple.android.music.model.SocialProfile r1 = r1.f70023d0
            if (r3 == 0) goto L1e
            r3.y(r0, r2, r1)
            return
        L13:
            com.apple.android.music.common.R0 r3 = r1.f70024e0
            int r0 = r1.f70025f0
            com.apple.android.music.model.SocialProfile r1 = r1.f70023d0
            if (r3 == 0) goto L1e
            r3.z(r0, r2, r1)
        L1e:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f70024e0
            int r1 = r2.f70025f0
            com.apple.android.music.model.SocialProfile r2 = r2.f70023d0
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
            r0 = 92
            r1 = 1
            if (r0 != r3) goto Lb
            com.apple.android.music.model.SocialProfile r4 = (com.apple.android.music.model.SocialProfile) r4
            r2.o0(r4)
            return r1
        Lb:
            r0 = 302(0x12e, float:4.23E-43)
            if (r0 != r3) goto L15
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r4.getClass()
            return r1
        L15:
            r0 = 336(0x150, float:4.71E-43)
            if (r0 != r3) goto L23
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.setPosition(r3)
            return r1
        L23:
            r0 = 196(0xc4, float:2.75E-43)
            if (r0 != r3) goto L31
            java.lang.Float r4 = (java.lang.Float) r4
            float r3 = r4.floatValue()
            r2.q0(r3)
            return r1
        L31:
            r0 = 95
            if (r0 != r3) goto L3b
            com.apple.android.music.common.R0 r4 = (com.apple.android.music.common.R0) r4
            r2.p0(r4)
            return r1
        L3b:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r48 = this;
            r1 = r48
            monitor-enter(r48)
            long r2 = r1.f70107m0     // Catch: java.lang.Throwable -> L2b8
            r4 = 0
            r1.f70107m0 = r4     // Catch: java.lang.Throwable -> L2b8
            monitor-exit(r48)     // Catch: java.lang.Throwable -> L2b8
            com.apple.android.music.model.SocialProfile r0 = r1.f70023d0
            float r6 = r1.f70026g0
            r7 = 481(0x1e1, double:2.376E-321)
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r12 = 289(0x121, double:1.43E-321)
            r14 = 321(0x141, double:1.586E-321)
            r16 = 257(0x101, double:1.27E-321)
            r18 = 385(0x181, double:1.9E-321)
            r20 = 8
            r21 = 0
            r22 = 1
            r23 = 0
            r24 = 0
            if (r7 == 0) goto L161
            long r25 = r2 & r16
            int r7 = (r25 > r4 ? 1 : (r25 == r4 ? 0 : -1))
            if (r7 == 0) goto L83
            boolean r24 = p338q8.G0.G(r0)
            r25 = r4
            android.view.View r4 = r1.f30564d
            android.content.Context r4 = r4.getContext()
            java.lang.String r4 = p338q8.G0.g(r4, r0)
            int r5 = p338q8.G0.e(r0)
            if (r7 == 0) goto L4f
            if (r24 == 0) goto L4b
            r27 = 65536(0x10000, double:3.2379E-319)
        L48:
            long r2 = r2 | r27
            goto L4f
        L4b:
            r27 = 32768(0x8000, double:1.61895E-319)
            goto L48
        L4f:
            java.lang.String r7 = r0.getTitle()
            float r27 = r0.getImageAspectRatio()
            if (r24 == 0) goto L5c
            r24 = r23
            goto L5e
        L5c:
            r24 = r20
        L5e:
            if (r4 == 0) goto L63
            r28 = r22
            goto L65
        L63:
            r28 = r23
        L65:
            long r29 = r2 & r16
            int r29 = (r29 > r25 ? 1 : (r29 == r25 ? 0 : -1))
            if (r29 == 0) goto L75
            if (r28 == 0) goto L72
            r29 = 1024(0x400, double:5.06E-321)
        L6f:
            long r2 = r2 | r29
            goto L75
        L72:
            r29 = 512(0x200, double:2.53E-321)
            goto L6f
        L75:
            if (r28 == 0) goto L7a
            r28 = r23
            goto L7c
        L7a:
            r28 = r20
        L7c:
            r47 = r27
            r27 = r24
            r24 = r47
            goto L8e
        L83:
            r25 = r4
            r4 = r21
            r7 = r4
            r5 = r23
            r27 = r5
            r28 = r27
        L8e:
            long r29 = r2 & r18
            int r29 = (r29 > r25 ? 1 : (r29 == r25 ? 0 : -1))
            if (r29 == 0) goto Lca
            if (r0 == 0) goto L9f
            com.apple.android.music.model.SocialProfileStatus r30 = r0.getSocialProfileFollowStatus()
            r8 = r30
        L9c:
            r30 = 8192(0x2000, double:4.0474E-320)
            goto La2
        L9f:
            r8 = r21
            goto L9c
        La2:
            com.apple.android.music.model.SocialProfileStatus r9 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NOT_FOLLOWING
            if (r8 != r9) goto Lac
            r9 = r22
        La8:
            r32 = 524288(0x80000, double:2.590327E-318)
            goto Laf
        Lac:
            r9 = r23
            goto La8
        Laf:
            int r10 = p338q8.G0.d(r8)
            if (r29 == 0) goto Lbf
            if (r9 == 0) goto Lbd
            r34 = 1048576(0x100000, double:5.180654E-318)
            long r2 = r2 | r34
            goto Lbf
        Lbd:
            long r2 = r2 | r32
        Lbf:
            android.view.View r11 = r1.f30564d
            android.content.Context r11 = r11.getContext()
            java.lang.String r10 = r11.getString(r10)
            goto Ld4
        Lca:
            r30 = 8192(0x2000, double:4.0474E-320)
            r32 = 524288(0x80000, double:2.590327E-318)
            r8 = r21
            r10 = r8
            r9 = r23
        Ld4:
            long r34 = r2 & r14
            int r11 = (r34 > r25 ? 1 : (r34 == r25 ? 0 : -1))
            if (r11 == 0) goto Lf6
            if (r0 == 0) goto Le1
            java.lang.String r29 = r0.getNetworkBadgeUrl()
            goto Le3
        Le1:
            r29 = r21
        Le3:
            if (r29 == 0) goto Le8
            r34 = r22
            goto Lea
        Le8:
            r34 = r23
        Lea:
            if (r11 == 0) goto Lfa
            if (r34 == 0) goto Lf3
            r35 = 16384(0x4000, double:8.095E-320)
            long r2 = r2 | r35
            goto Lfa
        Lf3:
            long r2 = r2 | r30
            goto Lfa
        Lf6:
            r29 = r21
            r34 = r23
        Lfa:
            long r35 = r2 & r12
            int r11 = (r35 > r25 ? 1 : (r35 == r25 ? 0 : -1))
            if (r11 == 0) goto L153
            if (r0 == 0) goto L106
            java.lang.String r21 = r0.getImageUrl()
        L106:
            if (r21 != 0) goto L10b
            r35 = r22
            goto L10d
        L10b:
            r35 = r23
        L10d:
            if (r21 == 0) goto L112
            r36 = r22
            goto L114
        L112:
            r36 = r23
        L114:
            if (r11 == 0) goto L122
            if (r35 == 0) goto L11e
            r37 = 4194304(0x400000, double:2.0722615E-317)
        L11b:
            long r2 = r2 | r37
            goto L122
        L11e:
            r37 = 2097152(0x200000, double:1.036131E-317)
            goto L11b
        L122:
            long r37 = r2 & r12
            int r11 = (r37 > r25 ? 1 : (r37 == r25 ? 0 : -1))
            if (r11 == 0) goto L132
            if (r36 == 0) goto L12f
            r37 = 4096(0x1000, double:2.0237E-320)
        L12c:
            long r2 = r2 | r37
            goto L132
        L12f:
            r37 = 2048(0x800, double:1.012E-320)
            goto L12c
        L132:
            if (r35 == 0) goto L137
            r11 = r20
            goto L139
        L137:
            r11 = r23
        L139:
            if (r36 == 0) goto L13e
            r35 = r20
            goto L140
        L13e:
            r35 = r23
        L140:
            r37 = r2
            r45 = r14
            r36 = r21
            r14 = r27
            r15 = r28
            r2 = r35
        L14c:
            r27 = r12
            r13 = r24
            r12 = r29
            goto L181
        L153:
            r37 = r2
            r45 = r14
            r36 = r21
            r2 = r23
            r11 = r2
            r14 = r27
            r15 = r28
            goto L14c
        L161:
            r25 = r4
            r30 = 8192(0x2000, double:4.0474E-320)
            r32 = 524288(0x80000, double:2.590327E-318)
            r37 = r2
            r27 = r12
            r45 = r14
            r4 = r21
            r7 = r4
            r8 = r7
            r10 = r8
            r12 = r10
            r36 = r12
            r2 = r23
            r5 = r2
            r9 = r5
            r11 = r9
            r14 = r11
            r15 = r14
            r34 = r15
            r13 = r24
        L181:
            long r29 = r37 & r30
            int r3 = (r29 > r25 ? 1 : (r29 == r25 ? 0 : -1))
            if (r3 == 0) goto L18c
            if (r0 == 0) goto L18c
            boolean r0 = r0.isVerified
            goto L18e
        L18c:
            r0 = r23
        L18e:
            long r29 = r37 & r32
            int r3 = (r29 > r25 ? 1 : (r29 == r25 ? 0 : -1))
            if (r3 == 0) goto L19b
            com.apple.android.music.model.SocialProfileStatus r3 = com.apple.android.music.model.SocialProfileStatus.PROFILE_SELF
            if (r8 != r3) goto L19b
            r3 = r22
            goto L19d
        L19b:
            r3 = r23
        L19d:
            long r29 = r37 & r45
            int r21 = (r29 > r25 ? 1 : (r29 == r25 ? 0 : -1))
            if (r21 == 0) goto L1c0
            if (r34 == 0) goto L1a7
            r0 = r22
        L1a7:
            if (r21 == 0) goto L1b5
            if (r0 == 0) goto L1b1
            r29 = 16777216(0x1000000, double:8.289046E-317)
        L1ae:
            long r29 = r37 | r29
            goto L1b7
        L1b1:
            r29 = 8388608(0x800000, double:4.144523E-317)
            goto L1ae
        L1b5:
            r29 = r37
        L1b7:
            if (r0 == 0) goto L1bb
            r20 = r23
        L1bb:
            r0 = r20
            r37 = r29
            goto L1c2
        L1c0:
            r0 = r23
        L1c2:
            long r20 = r37 & r18
            int r20 = (r20 > r25 ? 1 : (r20 == r25 ? 0 : -1))
            r29 = 131072(0x20000, double:6.4758E-319)
            if (r20 == 0) goto L1dc
            if (r9 == 0) goto L1cf
            r3 = r22
        L1cf:
            if (r20 == 0) goto L1de
            if (r3 == 0) goto L1d9
            r20 = 262144(0x40000, double:1.295163E-318)
            long r37 = r37 | r20
            goto L1de
        L1d9:
            long r37 = r37 | r29
            goto L1de
        L1dc:
            r3 = r23
        L1de:
            long r20 = r37 & r29
            int r9 = (r20 > r25 ? 1 : (r20 == r25 ? 0 : -1))
            if (r9 == 0) goto L1eb
            com.apple.android.music.model.SocialProfileStatus r9 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NONE
            if (r8 != r9) goto L1eb
            r8 = r22
            goto L1ed
        L1eb:
            r8 = r23
        L1ed:
            long r20 = r37 & r18
            int r9 = (r20 > r25 ? 1 : (r20 == r25 ? 0 : -1))
            if (r9 == 0) goto L207
            if (r3 == 0) goto L1f7
            r8 = r22
        L1f7:
            if (r9 == 0) goto L205
            if (r8 == 0) goto L201
            r20 = 67108864(0x4000000, double:3.3156184E-316)
        L1fe:
            long r37 = r37 | r20
            goto L205
        L201:
            r20 = 33554432(0x2000000, double:1.6578092E-316)
            goto L1fe
        L205:
            r23 = r8 ^ 1
        L207:
            r3 = r23
            r8 = r37
            r20 = 256(0x100, double:1.265E-321)
            long r20 = r8 & r20
            int r20 = (r20 > r25 ? 1 : (r20 == r25 ? 0 : -1))
            if (r20 == 0) goto L22b
            r20 = r8
            android.widget.RelativeLayout r8 = r1.f70102h0
            U8.b r9 = r1.f70104j0
            r8.setOnClickListener(r9)
            android.widget.RelativeLayout r8 = r1.f70102h0
            U8.c r9 = r1.f70105k0
            r8.setOnLongClickListener(r9)
            com.apple.android.music.common.views.CustomTextToggleButton r8 = r1.f70019Z
            U8.b r9 = r1.f70106l0
            r8.setOnClickListener(r9)
            goto L22d
        L22b:
            r20 = r8
        L22d:
            r8 = 264(0x108, double:1.304E-321)
            long r8 = r20 & r8
            int r8 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
            if (r8 == 0) goto L23f
            android.widget.RelativeLayout r8 = r1.f70102h0
            p338q8.G0.z(r8, r6)
            android.widget.RelativeLayout r8 = r1.f70102h0
            p338q8.G0.y(r8, r6)
        L23f:
            long r8 = r20 & r16
            int r6 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
            if (r6 == 0) goto L26a
            android.widget.ImageView r6 = r1.f70103i0
            java.text.DateFormat r8 = p338q8.G0.f69971a
            r6.setImageResource(r5)
            android.widget.ImageView r5 = r1.f70103i0
            r5.setVisibility(r14)
            com.apple.android.music.common.views.Monogram r5 = r1.f70017X
            r5.setUserName(r7)
            com.apple.android.music.common.CustomImageView r5 = r1.f70018Y
            r5.setAspectRatio(r13)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70021b0
            I2.e.a(r5, r4)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70021b0
            r4.setVisibility(r15)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70022c0
            I2.e.a(r4, r7)
        L26a:
            long r4 = r20 & r27
            int r4 = (r4 > r25 ? 1 : (r4 == r25 ? 0 : -1))
            if (r4 == 0) goto L297
            com.apple.android.music.common.views.Monogram r4 = r1.f70017X
            r4.setVisibility(r2)
            com.apple.android.music.common.CustomImageView r2 = r1.f70018Y
            r2.setVisibility(r11)
            androidx.databinding.f r2 = r1.f30570k
            r34 = r2
            q8.w0 r34 = (p338q8.InterfaceC6171w0) r34
            com.apple.android.music.common.CustomImageView r2 = r1.f70018Y
            com.apple.android.music.i0 r39 = com.apple.android.music.EnumC3607i0.CIRCLE
            r41 = 0
            r42 = 0
            r37 = 0
            r38 = 0
            r40 = 0
            r43 = 0
            r44 = 0
            r35 = r2
            p338q8.G0.m(r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44)
        L297:
            long r4 = r20 & r18
            int r2 = (r4 > r25 ? 1 : (r4 == r25 ? 0 : -1))
            if (r2 == 0) goto L2a7
            com.apple.android.music.common.views.CustomTextToggleButton r2 = r1.f70019Z
            I2.a.a(r2, r3)
            com.apple.android.music.common.views.CustomTextToggleButton r2 = r1.f70019Z
            I2.e.a(r2, r10)
        L2a7:
            long r2 = r20 & r45
            int r2 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
            if (r2 == 0) goto L2b7
            com.apple.android.music.common.CustomImageView r2 = r1.f70020a0
            r2.setVisibility(r0)
            com.apple.android.music.common.CustomImageView r0 = r1.f70020a0
            p338q8.G0.o(r0, r12)
        L2b7:
            return
        L2b8:
            r0 = move-exception
            monitor-exit(r48)     // Catch: java.lang.Throwable -> L2b8
            throw r0
    }

    @Override // p338q8.Gb
    public final void o0(com.apple.android.music.model.SocialProfile r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f70023d0 = r5
            monitor-enter(r4)
            long r0 = r4.f70107m0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f70107m0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.Gb
    public final void p0(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f70024e0 = r5
            monitor-enter(r4)
            long r0 = r4.f70107m0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f70107m0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.Gb
    public final void q0(float r5) {
            r4 = this;
            r4.f70026g0 = r5
            monitor-enter(r4)
            long r0 = r4.f70107m0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f70107m0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 196(0xc4, float:2.75E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Gb
    public final void setPosition(int r5) {
            r4 = this;
            r4.f70025f0 = r5
            monitor-enter(r4)
            long r0 = r4.f70107m0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f70107m0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70107m0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 256(0x100, double:1.265E-321)
            r2.f70107m0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
