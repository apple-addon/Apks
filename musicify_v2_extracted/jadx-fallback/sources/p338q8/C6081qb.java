package p338q8;

/* JADX INFO: renamed from: q8.qb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6081qb extends p338q8.AbstractC6064pb implements U8.b.a {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73293p0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final androidx.constraintlayout.widget.ConstraintLayout f73294j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final M0.k f73295k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final O6.a f73296l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final E5.b f73297m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final U8.b f73298n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public long f73299o0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6081qb.f73293p0 = r0
            r1 = 2131362083(0x7f0a0123, float:1.8343937E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131363504(0x7f0a06b0, float:1.8346819E38)
            r2 = 10
            r0.put(r1, r2)
            return
    }

    public C6081qb(androidx.databinding.f r16, android.view.View r17) {
            r15 = this;
            r2 = r17
            android.util.SparseIntArray r0 = p338q8.C6081qb.f73293p0
            r1 = 11
            r12 = 0
            r3 = r16
            java.lang.Object[] r13 = androidx.databinding.ViewDataBinding.C(r3, r2, r1, r12, r0)
            r0 = 9
            r0 = r13[r0]
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r0 = 7
            r0 = r13[r0]
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r1 = 6
            r1 = r13[r1]
            r4 = r1
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            r1 = 5
            r1 = r13[r1]
            r5 = r1
            android.widget.LinearLayout r5 = (android.widget.LinearLayout) r5
            r1 = 3
            r1 = r13[r1]
            r6 = r1
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r1 = 8
            r1 = r13[r1]
            r7 = r1
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r7 = (com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout) r7
            r1 = 10
            r1 = r13[r1]
            r8 = r1
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r1 = 1
            r1 = r13[r1]
            r9 = r1
            com.apple.android.music.common.MinimalSeekBar r9 = (com.apple.android.music.common.MinimalSeekBar) r9
            r1 = 0
            r1 = r13[r1]
            r10 = r1
            android.widget.LinearLayout r10 = (android.widget.LinearLayout) r10
            r14 = 4
            r1 = r13[r14]
            r11 = r1
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            r1 = r3
            r3 = r0
            r0 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r3 = -1
            r15.f73299o0 = r3
            java.lang.Class<q8.w0> r1 = p338q8.InterfaceC6171w0.class
            r15.k(r1)
            android.widget.ImageView r1 = r15.f73201X
            r1.setTag(r12)
            com.apple.android.music.common.views.CustomTextView r1 = r15.f73202Y
            r1.setTag(r12)
            android.widget.LinearLayout r1 = r15.f73203Z
            r1.setTag(r12)
            com.apple.android.music.common.views.CustomTextView r1 = r15.f73204a0
            r1.setTag(r12)
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r1 = r15.f73205b0
            r1.setTag(r12)
            r1 = 2
            r1 = r13[r1]
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            r15.f73294j0 = r1
            r1.setTag(r12)
            com.apple.android.music.common.MinimalSeekBar r1 = r15.f73207d0
            r1.setTag(r12)
            android.widget.LinearLayout r1 = r15.f73208e0
            r1.setTag(r12)
            com.apple.android.music.common.views.CustomTextView r1 = r15.f73209f0
            r1.setTag(r12)
            r1 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r1, r15)
            M0.k r1 = new M0.k
            r1.<init>(r15)
            r15.f73295k0 = r1
            O6.a r1 = new O6.a
            r1.<init>(r15)
            r15.f73296l0 = r1
            E5.b r1 = new E5.b
            r1.<init>(r15)
            r15.f73297m0 = r1
            U8.b r1 = new U8.b
            r1.<init>(r15, r14)
            r15.f73298n0 = r1
            r15.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L4
            goto Laf
        L4:
            com.apple.android.music.player.Y0 r5 = (com.apple.android.music.player.Y0) r5
            r3 = 1
            if (r4 != 0) goto L16
            monitor-enter(r2)
            long r4 = r2.f73299o0     // Catch: java.lang.Throwable -> L13
            r0 = 1
            long r4 = r4 | r0
            r2.f73299o0 = r4     // Catch: java.lang.Throwable -> L13
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
            return r3
        L13:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
            throw r3
        L16:
            r5 = 275(0x113, float:3.85E-43)
            if (r4 != r5) goto L27
            monitor-enter(r2)
            long r4 = r2.f73299o0     // Catch: java.lang.Throwable -> L24
            r0 = 8
            long r4 = r4 | r0
            r2.f73299o0 = r4     // Catch: java.lang.Throwable -> L24
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L24
            return r3
        L24:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L24
            throw r3
        L27:
            r5 = 375(0x177, float:5.25E-43)
            if (r4 != r5) goto L38
            monitor-enter(r2)
            long r4 = r2.f73299o0     // Catch: java.lang.Throwable -> L35
            r0 = 16
            long r4 = r4 | r0
            r2.f73299o0 = r4     // Catch: java.lang.Throwable -> L35
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L35
            return r3
        L35:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L35
            throw r3
        L38:
            r5 = 122(0x7a, float:1.71E-43)
            if (r4 != r5) goto L49
            monitor-enter(r2)
            long r4 = r2.f73299o0     // Catch: java.lang.Throwable -> L46
            r0 = 32
            long r4 = r4 | r0
            r2.f73299o0 = r4     // Catch: java.lang.Throwable -> L46
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L46
            return r3
        L46:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L46
            throw r3
        L49:
            r5 = 448(0x1c0, float:6.28E-43)
            if (r4 != r5) goto L5a
            monitor-enter(r2)
            long r4 = r2.f73299o0     // Catch: java.lang.Throwable -> L57
            r0 = 64
            long r4 = r4 | r0
            r2.f73299o0 = r4     // Catch: java.lang.Throwable -> L57
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L57
            return r3
        L57:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L57
            throw r3
        L5a:
            r5 = 326(0x146, float:4.57E-43)
            if (r4 != r5) goto L6b
            monitor-enter(r2)
            long r4 = r2.f73299o0     // Catch: java.lang.Throwable -> L68
            r0 = 128(0x80, double:6.3E-322)
            long r4 = r4 | r0
            r2.f73299o0 = r4     // Catch: java.lang.Throwable -> L68
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L68
            return r3
        L68:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L68
            throw r3
        L6b:
            r5 = 123(0x7b, float:1.72E-43)
            if (r4 != r5) goto L7c
            monitor-enter(r2)
            long r4 = r2.f73299o0     // Catch: java.lang.Throwable -> L79
            r0 = 256(0x100, double:1.265E-321)
            long r4 = r4 | r0
            r2.f73299o0 = r4     // Catch: java.lang.Throwable -> L79
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L79
            return r3
        L79:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L79
            throw r3
        L7c:
            r5 = 376(0x178, float:5.27E-43)
            if (r4 != r5) goto L8d
            monitor-enter(r2)
            long r4 = r2.f73299o0     // Catch: java.lang.Throwable -> L8a
            r0 = 512(0x200, double:2.53E-321)
            long r4 = r4 | r0
            r2.f73299o0 = r4     // Catch: java.lang.Throwable -> L8a
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L8a
            return r3
        L8a:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L8a
            throw r3
        L8d:
            r5 = 449(0x1c1, float:6.29E-43)
            if (r4 != r5) goto L9e
            monitor-enter(r2)
            long r4 = r2.f73299o0     // Catch: java.lang.Throwable -> L9b
            r0 = 1024(0x400, double:5.06E-321)
            long r4 = r4 | r0
            r2.f73299o0 = r4     // Catch: java.lang.Throwable -> L9b
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L9b
            return r3
        L9b:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L9b
            throw r3
        L9e:
            r5 = 33
            if (r4 != r5) goto Laf
            monitor-enter(r2)
            long r4 = r2.f73299o0     // Catch: java.lang.Throwable -> Lac
            r0 = 2048(0x800, double:1.012E-320)
            long r4 = r4 | r0
            r2.f73299o0 = r4     // Catch: java.lang.Throwable -> Lac
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lac
            return r3
        Lac:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lac
            throw r3
        Laf:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r6, int r7) {
            r5 = this;
            com.apple.android.music.player.e1 r7 = r5.f73211h0
            com.apple.android.music.player.Y0 r5 = r5.f73210g0
            if (r7 == 0) goto Lfb
            if (r5 == 0) goto Lfb
            int r5 = r5.f46300W
            int r6 = r6.getId()
            r0 = 2131362086(0x7f0a0126, float:1.8343943E38)
            if (r6 == r0) goto L15
            goto Lfb
        L15:
            com.apple.android.music.common.activity.BaseActivity r6 = r7.K()
            android.view.LayoutInflater r6 = android.view.LayoutInflater.from(r6)
            q8.W2 r0 = androidx.databinding.g.f30585b
            r1 = 2131558911(0x7f0d01ff, float:1.8743151E38)
            r2 = 0
            r3 = 0
            androidx.databinding.ViewDataBinding r6 = androidx.databinding.g.d(r6, r1, r2, r3, r0)
            q8.X2 r6 = (p338q8.X2) r6
            r0 = 2131231999(0x7f0804ff, float:1.8080095E38)
            r6.o0(r0)
            com.apple.android.music.player.Y0 r0 = r7.f46401V
            int r1 = r0.f46298U
            float r1 = (float) r1
            r3 = 1148846080(0x447a0000, float:1000.0)
            float r1 = r1 / r3
            int r3 = r0.f46297T
            if (r3 <= 0) goto L75
            r3 = 0
            int r4 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r4 <= 0) goto L75
            java.lang.String r0 = r0.f46299V
            if (r0 == 0) goto L75
            com.apple.android.music.common.activity.BaseActivity r0 = r7.K()
            r4 = 1065353216(0x3f800000, float:1.0)
            float r4 = r1 % r4
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 != 0) goto L55
            r3 = 2132019262(0x7f14083e, float:1.9676854E38)
            goto L58
        L55:
            r3 = 2132019263(0x7f14083f, float:1.9676856E38)
        L58:
            java.lang.String r0 = r0.getString(r3)
            com.apple.android.music.player.Y0 r3 = r7.f46401V
            int r3 = r3.f46297T
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            com.apple.android.music.player.Y0 r4 = r7.f46401V
            java.lang.String r4 = r4.f46299V
            java.lang.Object[] r1 = new java.lang.Object[]{r3, r1, r4}
            java.lang.String r0 = java.lang.String.format(r0, r1)
            goto L76
        L75:
            r0 = r2
        L76:
            r1 = 3
            if (r5 != r1) goto L83
            r5 = 2132019176(0x7f1407e8, float:1.967668E38)
            r6.r0(r5)
            r6.p0(r0)
            goto Lad
        L83:
            r1 = 2
            if (r5 != r1) goto Lfb
            r5 = 2132019177(0x7f1407e9, float:1.9676682E38)
            r6.r0(r5)
            r6.p0(r0)
            com.apple.android.music.player.Y0 r5 = r7.f46401V
            int r5 = r5.f46301X
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            com.apple.android.music.model.AudioCapability r1 = com.apple.android.music.model.AudioCapability.HiResLossless
            boolean r5 = com.apple.android.music.util.AudioDeviceCapabilities.a(r5, r1)
            if (r5 == 0) goto Lad
            com.apple.android.music.common.activity.BaseActivity r5 = r7.K()
            r1 = 2132018757(0x7f140645, float:1.967583E38)
            java.lang.String r5 = r5.getString(r1)
            r6.q0(r5)
        Lad:
            com.apple.android.music.player.b1 r5 = new com.apple.android.music.player.b1
            r5.<init>(r7, r0)
            com.apple.android.music.player.c1 r1 = new com.apple.android.music.player.c1
            r1.<init>(r7, r0)
            androidx.appcompat.app.d$a r0 = new androidx.appcompat.app.d$a
            com.apple.android.music.common.activity.BaseActivity r3 = r7.K()
            r0.<init>(r3)
            android.view.View r3 = r6.f30564d
            androidx.appcompat.app.d$a r0 = r0.setView(r3)
            r3 = 2132017390(0x7f1400ee, float:1.9673057E38)
            androidx.appcompat.app.d$a r5 = r0.setPositiveButton(r3, r5)
            com.apple.android.music.common.activity.BaseActivity r0 = r7.K()
            r3 = 2132019512(0x7f140938, float:1.967736E38)
            java.lang.String r0 = r0.getString(r3)
            r5.b(r0, r1)
            androidx.appcompat.app.d r5 = r5.create()
            r5.show()
            com.apple.android.music.common.activity.BaseActivity r5 = r7.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r3 = "AudioQualityDisclosure"
            com.apple.android.music.metrics.b.v(r5, r0, r1, r3, r2)
            com.apple.android.music.common.activity.BaseActivity r5 = r7.K()
            com.apple.android.music.player.d1 r0 = new com.apple.android.music.player.d1
            r0.<init>(r7, r6)
            com.apple.android.music.metrics.b.B(r5, r0)
        Lfb:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 330(0x14a, float:4.62E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            com.apple.android.music.player.Y0 r4 = (com.apple.android.music.player.Y0) r4
            r2.q0(r4)
            return r1
        Lb:
            r0 = 182(0xb6, float:2.55E-43)
            if (r0 != r3) goto L15
            java.lang.Float r4 = (java.lang.Float) r4
            r2.p0(r4)
            return r1
        L15:
            r0 = 95
            if (r0 != r3) goto L1f
            com.apple.android.music.player.e1 r4 = (com.apple.android.music.player.e1) r4
            r2.o0(r4)
            return r1
        L1f:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r43 = this;
            r1 = r43
            monitor-enter(r43)
            long r2 = r1.f73299o0     // Catch: java.lang.Throwable -> L271
            r4 = 0
            r1.f73299o0 = r4     // Catch: java.lang.Throwable -> L271
            monitor-exit(r43)     // Catch: java.lang.Throwable -> L271
            com.apple.android.music.player.Y0 r0 = r1.f73210g0
            java.lang.Float r6 = r1.f73212i0
            r7 = 8185(0x1ff9, double:4.044E-320)
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r16 = r4
            r18 = 4105(0x1009, double:2.028E-320)
            r20 = 4225(0x1081, double:2.0874E-320)
            r22 = 4609(0x1201, double:2.277E-320)
            r24 = 4161(0x1041, double:2.056E-320)
            r26 = 4193(0x1061, double:2.0716E-320)
            r28 = 5121(0x1401, double:2.53E-320)
            if (r7 == 0) goto L11f
            long r30 = r2 & r26
            int r7 = (r30 > r16 ? 1 : (r30 == r16 ? 0 : -1))
            if (r7 == 0) goto L7d
            if (r0 == 0) goto L32
            int r7 = r0.f46305b
            r30 = 4113(0x1011, double:2.032E-320)
            int r10 = r0.f46306c
            goto L36
        L32:
            r30 = 4113(0x1011, double:2.032E-320)
            r7 = 0
            r10 = 0
        L36:
            long r32 = r2 & r24
            int r11 = (r32 > r16 ? 1 : (r32 == r16 ? 0 : -1))
            if (r11 == 0) goto L4f
            if (r10 <= 0) goto L41
            r32 = 1
            goto L43
        L41:
            r32 = 0
        L43:
            if (r11 == 0) goto L51
            if (r32 == 0) goto L4c
            r33 = 16384(0x4000, double:8.095E-320)
        L49:
            long r2 = r2 | r33
            goto L51
        L4c:
            r33 = 8192(0x2000, double:4.0474E-320)
            goto L49
        L4f:
            r32 = 0
        L51:
            android.view.View r11 = r1.f30564d
            android.content.Context r11 = r11.getContext()
            L7.b r33 = L7.b.f11625a
            r33 = 4353(0x1101, double:2.1507E-320)
            java.lang.String r12 = "context"
            kotlin.jvm.internal.l.g(r11, r12)
            java.lang.String r12 = Bj.a.g(r11, r7)
            r13 = 2132018322(0x7f140492, float:1.9674947E38)
            java.lang.String r13 = r11.getString(r13)
            r35 = 6145(0x1801, double:3.036E-320)
            java.lang.String r14 = Bj.a.g(r11, r10)
            r15 = 2132018319(0x7f14048f, float:1.9674941E38)
            java.lang.String r11 = r11.getString(r15)
            java.lang.String r11 = I3.C1283d.d(r12, r13, r14, r11)
            goto L88
        L7d:
            r30 = 4113(0x1011, double:2.032E-320)
            r33 = 4353(0x1101, double:2.1507E-320)
            r35 = 6145(0x1801, double:3.036E-320)
            r7 = 0
            r10 = 0
            r11 = 0
            r32 = 0
        L88:
            long r12 = r2 & r22
            int r12 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r12 == 0) goto L93
            if (r0 == 0) goto L93
            boolean r12 = r0.f46310g
            goto L94
        L93:
            r12 = 0
        L94:
            long r13 = r2 & r20
            int r13 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r13 == 0) goto La4
            if (r0 == 0) goto L9f
            int r13 = r0.f46307d
            goto La0
        L9f:
            r13 = 0
        La0:
            if (r13 != 0) goto La4
            r13 = 1
            goto La5
        La4:
            r13 = 0
        La5:
            long r14 = r2 & r18
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 == 0) goto Lc3
            if (r0 == 0) goto Lb0
            boolean r15 = r0.f46304a
            goto Lb1
        Lb0:
            r15 = 0
        Lb1:
            if (r14 == 0) goto Lbf
            if (r15 == 0) goto Lbb
            r37 = 65536(0x10000, double:3.2379E-319)
        Lb8:
            long r2 = r2 | r37
            goto Lbf
        Lbb:
            r37 = 32768(0x8000, double:1.61895E-319)
            goto Lb8
        Lbf:
            if (r15 == 0) goto Lc3
            r14 = 4
            goto Lc4
        Lc3:
            r14 = 0
        Lc4:
            long r37 = r2 & r35
            int r15 = (r37 > r16 ? 1 : (r37 == r16 ? 0 : -1))
            if (r15 == 0) goto Lcf
            if (r0 == 0) goto Lcf
            int r15 = r0.f46300W
            goto Ld0
        Lcf:
            r15 = 0
        Ld0:
            long r37 = r2 & r33
            int r37 = (r37 > r16 ? 1 : (r37 == r16 ? 0 : -1))
            if (r37 == 0) goto Le1
            if (r0 == 0) goto Le1
            java.lang.StringBuilder r4 = r0.f46312j
            int r8 = r0.f46305b
            java.lang.String r4 = Bj.a.d(r8, r4)
            goto Le2
        Le1:
            r4 = 0
        Le2:
            long r39 = r2 & r30
            int r8 = (r39 > r16 ? 1 : (r39 == r16 ? 0 : -1))
            if (r8 == 0) goto Led
            if (r0 == 0) goto Led
            boolean r8 = r0.f46311h
            goto Lee
        Led:
            r8 = 0
        Lee:
            long r39 = r2 & r28
            int r39 = (r39 > r16 ? 1 : (r39 == r16 ? 0 : -1))
            if (r39 == 0) goto L119
            if (r0 == 0) goto L119
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r9 = "-"
            r5.<init>(r9)
            int r9 = r0.f46306c
            r41 = r2
            int r2 = r0.f46305b
            int r9 = r9 - r2
            r2 = 0
            int r3 = java.lang.Math.max(r2, r9)
            java.lang.StringBuilder r0 = r0.f46313k
            java.lang.String r0 = Bj.a.d(r3, r0)
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            r2 = r41
            goto L131
        L119:
            r41 = r2
            r2 = r41
            r0 = 0
            goto L131
        L11f:
            r30 = 4113(0x1011, double:2.032E-320)
            r33 = 4353(0x1101, double:2.1507E-320)
            r35 = 6145(0x1801, double:3.036E-320)
            r0 = 0
            r4 = 0
            r7 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r32 = 0
        L131:
            r41 = 4098(0x1002, double:2.0247E-320)
            long r41 = r2 & r41
            int r5 = (r41 > r16 ? 1 : (r41 == r16 ? 0 : -1))
            if (r5 == 0) goto L13e
            float r6 = androidx.databinding.ViewDataBinding.c0(r6)
            goto L13f
        L13e:
            r6 = 0
        L13f:
            long r24 = r2 & r24
            int r24 = (r24 > r16 ? 1 : (r24 == r16 ? 0 : -1))
            if (r24 == 0) goto L14b
            if (r32 == 0) goto L148
            goto L14c
        L148:
            r10 = 100
            goto L14c
        L14b:
            r10 = 0
        L14c:
            long r35 = r2 & r35
            int r25 = (r35 > r16 ? 1 : (r35 == r16 ? 0 : -1))
            if (r25 == 0) goto L18e
            androidx.databinding.f r9 = r1.f30570k
            q8.W2 r9 = r9.p()
            r35 = r2
            android.widget.ImageView r2 = r1.f73201X
            r3 = 1
            r9.F(r2, r15, r3)
            androidx.databinding.f r2 = r1.f30570k
            q8.W2 r2 = r2.p()
            com.apple.android.music.common.views.CustomTextView r9 = r1.f73202Y
            r2.I(r9, r15, r3)
            androidx.databinding.f r2 = r1.f30570k
            q8.W2 r2 = r2.p()
            android.widget.LinearLayout r9 = r1.f73203Z
            r2.I(r9, r15, r3)
            androidx.databinding.f r2 = r1.f30570k
            q8.W2 r2 = r2.p()
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r3 = r1.f73205b0
            r9 = 0
            r2.F(r3, r15, r9)
            androidx.databinding.f r2 = r1.f30570k
            q8.W2 r2 = r2.p()
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r3 = r1.f73205b0
            r2.I(r3, r15, r9)
            goto L190
        L18e:
            r35 = r2
        L190:
            r2 = 4096(0x1000, double:2.0237E-320)
            long r2 = r35 & r2
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L1d1
            android.widget.LinearLayout r2 = r1.f73203Z
            U8.b r3 = r1.f73298n0
            r2.setOnClickListener(r3)
            androidx.constraintlayout.widget.ConstraintLayout r2 = r1.f73294j0
            android.content.res.Resources r3 = r2.getResources()
            r9 = 2131166209(0x7f070401, float:1.7946657E38)
            float r3 = r3.getDimension(r9)
            float r3 = -r3
            r9 = 0
            p338q8.G0.A(r2, r3, r9)
            com.apple.android.music.common.MinimalSeekBar r2 = r1.f73207d0
            O6.a r3 = r1.f73296l0
            E5.b r9 = r1.f73297m0
            M0.k r15 = r1.f73295k0
            if (r3 != 0) goto L1c6
            if (r9 != 0) goto L1c6
            if (r15 != 0) goto L1c6
            r25 = r5
            r5 = 0
            r2.setOnSeekBarChangeListener(r5)
            goto L1d3
        L1c6:
            r25 = r5
            I2.c r5 = new I2.c
            r5.<init>(r15, r3, r9)
            r2.setOnSeekBarChangeListener(r5)
            goto L1d3
        L1d1:
            r25 = r5
        L1d3:
            long r2 = r35 & r33
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L1de
            com.apple.android.music.common.views.CustomTextView r2 = r1.f73204a0
            I2.e.a(r2, r4)
        L1de:
            long r2 = r35 & r22
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L1ee
            com.apple.android.music.common.views.CustomTextView r2 = r1.f73204a0
            r2.setSelected(r12)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f73209f0
            r2.setSelected(r12)
        L1ee:
            long r2 = r35 & r30
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L1f9
            com.apple.android.music.common.MinimalSeekBar r2 = r1.f73207d0
            r2.setEnabled(r8)
        L1f9:
            long r2 = r35 & r26
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L209
            int r2 = androidx.databinding.ViewDataBinding.f30553L
            r3 = 4
            if (r2 < r3) goto L209
            com.apple.android.music.common.MinimalSeekBar r2 = r1.f73207d0
            r2.setContentDescription(r11)
        L209:
            long r2 = r35 & r20
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L214
            com.apple.android.music.common.MinimalSeekBar r2 = r1.f73207d0
            r2.setIndeterminate(r13)
        L214:
            if (r24 == 0) goto L21b
            com.apple.android.music.common.MinimalSeekBar r2 = r1.f73207d0
            r2.setMax(r10)
        L21b:
            r2 = 4129(0x1021, double:2.04E-320)
            long r2 = r35 & r2
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L22e
            com.apple.android.music.common.MinimalSeekBar r2 = r1.f73207d0
            int r3 = r2.getProgress()
            if (r7 == r3) goto L22e
            r2.setProgress(r7)
        L22e:
            if (r25 == 0) goto L25a
            android.widget.LinearLayout r2 = r1.f73208e0
            int r3 = I2.f.a(r6)
            int r4 = r2.getPaddingTop()
            int r5 = r2.getPaddingRight()
            int r7 = r2.getPaddingBottom()
            r2.setPadding(r3, r4, r5, r7)
            android.widget.LinearLayout r2 = r1.f73208e0
            int r3 = I2.f.a(r6)
            int r4 = r2.getPaddingLeft()
            int r5 = r2.getPaddingTop()
            int r6 = r2.getPaddingBottom()
            r2.setPadding(r4, r5, r3, r6)
        L25a:
            long r2 = r35 & r18
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L265
            android.widget.LinearLayout r2 = r1.f73208e0
            r2.setVisibility(r14)
        L265:
            long r2 = r35 & r28
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L270
            com.apple.android.music.common.views.CustomTextView r1 = r1.f73209f0
            I2.e.a(r1, r0)
        L270:
            return
        L271:
            r0 = move-exception
            monitor-exit(r43)     // Catch: java.lang.Throwable -> L271
            throw r0
    }

    @Override // p338q8.AbstractC6064pb
    public final void o0(com.apple.android.music.player.e1 r5) {
            r4 = this;
            r4.f73211h0 = r5
            monitor-enter(r4)
            long r0 = r4.f73299o0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f73299o0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.AbstractC6064pb
    public final void p0(java.lang.Float r5) {
            r4 = this;
            r4.f73212i0 = r5
            monitor-enter(r4)
            long r0 = r4.f73299o0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f73299o0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 182(0xb6, float:2.55E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6064pb
    public final void q0(com.apple.android.music.player.Y0 r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f73210g0 = r5
            monitor-enter(r4)
            long r0 = r4.f73299o0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f73299o0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 330(0x14a, float:4.62E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73299o0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73299o0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
