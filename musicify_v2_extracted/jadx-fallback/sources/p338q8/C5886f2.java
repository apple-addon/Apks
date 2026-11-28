package p338q8;

/* JADX INFO: renamed from: q8.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5886f2 extends p338q8.AbstractC5817b1 implements U8.c.a, U8.b.a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final android.widget.LinearLayout f72298a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final com.apple.android.music.common.ConnectSharedContentImageView f72299b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f72300c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f72301d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final U8.c f72302e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final U8.b f72303f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72304g0;

    public C5886f2(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 4
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 1
            r5.<init>(r6, r7, r2)
            r3 = -1
            r5.f72304g0 = r3
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r5.f72298a0 = r6
            r6.setTag(r1)
            r6 = r0[r2]
            com.apple.android.music.common.ConnectSharedContentImageView r6 = (com.apple.android.music.common.ConnectSharedContentImageView) r6
            r5.f72299b0 = r6
            r6.setTag(r1)
            r6 = 2
            r3 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r5.f72300c0 = r3
            r3.setTag(r1)
            r3 = 3
            r0 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r5.f72301d0 = r0
            r0.setTag(r1)
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r0, r5)
            U8.c r7 = new U8.c
            r7.<init>(r5, r6)
            r5.f72302e0 = r7
            U8.b r6 = new U8.b
            r6.<init>(r5, r2)
            r5.f72303f0 = r6
            r5.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L59
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f72304g0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f72304g0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f72304g0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f72304g0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f72304g0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f72304g0 = r4     // Catch: java.lang.Throwable -> L34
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
            long r4 = r2.f72304g0     // Catch: java.lang.Throwable -> L45
            r0 = 32
            long r4 = r4 | r0
            r2.f72304g0 = r4     // Catch: java.lang.Throwable -> L45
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
            long r4 = r2.f72304g0     // Catch: java.lang.Throwable -> L56
            r0 = 64
            long r4 = r4 | r0
            r2.f72304g0 = r4     // Catch: java.lang.Throwable -> L56
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L56
            return r3
        L56:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L56
            throw r3
        L59:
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
            r0 = 1
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L20
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f71886Z = r6
            monitor-enter(r5)
            long r6 = r5.f72304g0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f72304g0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 95
            if (r1 != r6) goto L3b
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f71885Y = r7
            monitor-enter(r5)
            long r6 = r5.f72304g0     // Catch: java.lang.Throwable -> L38
            r2 = 4
            long r6 = r6 | r2
            r5.f72304g0 = r6     // Catch: java.lang.Throwable -> L38
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L38:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            throw r6
        L3b:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L5a
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f71884X = r7
            monitor-enter(r5)
            long r6 = r5.f72304g0     // Catch: java.lang.Throwable -> L57
            r3 = 1
            long r6 = r6 | r3
            r5.f72304g0 = r6     // Catch: java.lang.Throwable -> L57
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
            r26 = this;
            r1 = r26
            monitor-enter(r26)
            long r2 = r1.f72304g0     // Catch: java.lang.Throwable -> L128
            r4 = 0
            r1.f72304g0 = r4     // Catch: java.lang.Throwable -> L128
            monitor-exit(r26)     // Catch: java.lang.Throwable -> L128
            com.apple.android.music.model.CollectionItemView r9 = r1.f71884X
            r6 = 249(0xf9, double:1.23E-321)
            long r6 = r6 & r2
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r17 = 177(0xb1, double:8.74E-322)
            r6 = 129(0x81, double:6.37E-322)
            r10 = 137(0x89, double:6.77E-322)
            r19 = 193(0xc1, double:9.54E-322)
            r8 = 0
            r12 = 0
            r13 = 0
            if (r0 == 0) goto L94
            long r14 = r2 & r19
            int r0 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r0 == 0) goto L43
            if (r9 == 0) goto L2b
            java.lang.String r14 = r9.getSubTitle()
            goto L2c
        L2b:
            r14 = r8
        L2c:
            if (r14 == 0) goto L30
            r15 = 1
            goto L31
        L30:
            r15 = r12
        L31:
            if (r0 == 0) goto L3d
            if (r15 == 0) goto L3a
            r21 = 512(0x200, double:2.53E-321)
        L37:
            long r2 = r2 | r21
            goto L3d
        L3a:
            r21 = 256(0x100, double:1.265E-321)
            goto L37
        L3d:
            if (r15 == 0) goto L40
            goto L44
        L40:
            r0 = 8
            goto L45
        L43:
            r14 = r8
        L44:
            r0 = r12
        L45:
            long r15 = r2 & r10
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L52
            if (r9 == 0) goto L52
            java.lang.String r15 = r9.getImageUrl()
            goto L53
        L52:
            r15 = r8
        L53:
            long r21 = r2 & r6
            int r16 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r16 == 0) goto L75
            if (r9 == 0) goto L66
            int r13 = r9.getBackgroundColor()
            float r16 = r9.getImageAspectRatio()
        L63:
            r21 = r4
            goto L6a
        L66:
            r16 = r13
            r13 = r12
            goto L63
        L6a:
            android.view.View r4 = r1.f30564d
            android.content.Context r4 = r4.getContext()
            java.lang.String r4 = p338q8.C6105s2.H(r4, r9)
            goto L7b
        L75:
            r21 = r4
            r4 = r8
            r16 = r13
            r13 = r12
        L7b:
            long r23 = r2 & r17
            int r5 = (r23 > r21 ? 1 : (r23 == r21 ? 0 : -1))
            if (r5 == 0) goto L8b
            if (r9 == 0) goto L8b
            boolean r12 = r9.isExplicit()
            java.lang.String r8 = r9.getTitle()
        L8b:
            r5 = r12
            r12 = r13
            r13 = r0
            r0 = r8
            r8 = r4
            r4 = r14
            r14 = r16
            goto L9c
        L94:
            r21 = r4
            r0 = r8
            r4 = r0
            r15 = r4
            r5 = r12
            r14 = r13
            r13 = r5
        L9c:
            long r6 = r6 & r2
            int r6 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r6 == 0) goto Lc4
            int r6 = androidx.databinding.ViewDataBinding.f30553L
            r7 = 4
            if (r6 < r7) goto Lab
            android.widget.LinearLayout r6 = r1.f72298a0
            r6.setContentDescription(r8)
        Lab:
            com.apple.android.music.common.ConnectSharedContentImageView r6 = r1.f72299b0
            r6.setAspectRatio(r14)
            com.apple.android.music.common.ConnectSharedContentImageView r6 = r1.f72299b0
            android.graphics.drawable.ColorDrawable r7 = new android.graphics.drawable.ColorDrawable
            r7.<init>(r12)
            r6.setBackground(r7)
            com.apple.android.music.common.views.CustomTextView r6 = r1.f72300c0
            p338q8.G0.w(r6, r9)
            com.apple.android.music.common.views.CustomTextView r6 = r1.f72300c0
            p338q8.G0.t(r6, r9)
        Lc4:
            r6 = 128(0x80, double:6.3E-322)
            long r6 = r6 & r2
            int r6 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r6 == 0) goto Ld9
            android.widget.LinearLayout r6 = r1.f72298a0
            U8.b r7 = r1.f72303f0
            r6.setOnClickListener(r7)
            android.widget.LinearLayout r6 = r1.f72298a0
            U8.c r7 = r1.f72302e0
            r6.setOnLongClickListener(r7)
        Ld9:
            long r6 = r2 & r10
            int r6 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r6 == 0) goto Lfc
            androidx.databinding.f r6 = r1.f30570k
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.ConnectSharedContentImageView r7 = r1.f72299b0
            r12 = r13
            r13 = 0
            r14 = 0
            r10 = 0
            r11 = 0
            r8 = r12
            r12 = 0
            r16 = r8
            r8 = r15
            r15 = 0
            r23 = r16
            r16 = 0
            r24 = r2
            r2 = r23
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto Lff
        Lfc:
            r24 = r2
            r2 = r13
        Lff:
            r6 = 145(0x91, double:7.16E-322)
            long r6 = r24 & r6
            int r3 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r3 == 0) goto L10c
            com.apple.android.music.common.views.CustomTextView r3 = r1.f72300c0
            I2.e.a(r3, r0)
        L10c:
            long r6 = r24 & r17
            int r3 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r3 == 0) goto L117
            com.apple.android.music.common.views.CustomTextView r3 = r1.f72300c0
            p338q8.T1.b(r3, r5, r0)
        L117:
            long r5 = r24 & r19
            int r0 = (r5 > r21 ? 1 : (r5 == r21 ? 0 : -1))
            if (r0 == 0) goto L127
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72301d0
            I2.e.a(r0, r4)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72301d0
            r0.setVisibility(r2)
        L127:
            return
        L128:
            r0 = move-exception
            monitor-exit(r26)     // Catch: java.lang.Throwable -> L128
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72304g0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 128(0x80, double:6.3E-322)
            r2.f72304g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
