package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Sc extends p338q8.S7 implements U8.b.a, U8.c.a {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final android.widget.FrameLayout f71114c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f71115d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final U8.b f71116e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final U8.c f71117f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f71118g0;

    public Sc(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 3
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 2
            r3 = r0[r2]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r5.<init>(r6, r7, r3)
            r3 = -1
            r5.f71118g0 = r3
            android.view.View r6 = r5.f71087b0
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r6.setTag(r1)
            r6 = 0
            r6 = r0[r6]
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r5.f71114c0 = r6
            r6.setTag(r1)
            r6 = 1
            r0 = r0[r6]
            com.apple.android.music.common.CustomImageView r0 = (com.apple.android.music.common.CustomImageView) r0
            r5.f71115d0 = r0
            r0.setTag(r1)
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r0, r5)
            U8.b r7 = new U8.b
            r7.<init>(r5, r6)
            r5.f71116e0 = r7
            U8.c r6 = new U8.c
            r6.<init>(r5, r2)
            r5.f71117f0 = r6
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
            long r4 = r2.f71118g0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f71118g0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f71118g0     // Catch: java.lang.Throwable -> L23
            r0 = 16
            long r4 = r4 | r0
            r2.f71118g0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 137(0x89, float:1.92E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f71118g0     // Catch: java.lang.Throwable -> L34
            r0 = 32
            long r4 = r4 | r0
            r2.f71118g0 = r4     // Catch: java.lang.Throwable -> L34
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
            com.apple.android.music.common.R0 r3 = r1.f71084Y
            int r0 = r1.f71085Z
            com.apple.android.music.model.CollectionItemView r1 = r1.f71083X
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f71084Y
            int r1 = r2.f71085Z
            com.apple.android.music.model.CollectionItemView r2 = r2.f71083X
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
            r1 = 224(0xe0, float:3.14E-43)
            if (r1 != r6) goto L20
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f71086a0 = r6
            monitor-enter(r5)
            long r6 = r5.f71118g0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f71118g0 = r6     // Catch: java.lang.Throwable -> L1d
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
            r5.f71085Z = r6
            monitor-enter(r5)
            long r6 = r5.f71118g0     // Catch: java.lang.Throwable -> L3c
            r2 = 4
            long r6 = r6 | r2
            r5.f71118g0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r1 = 95
            if (r1 != r6) goto L5a
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f71084Y = r7
            monitor-enter(r5)
            long r6 = r5.f71118g0     // Catch: java.lang.Throwable -> L57
            r2 = 8
            long r6 = r6 | r2
            r5.f71118g0 = r6     // Catch: java.lang.Throwable -> L57
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L57:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            throw r6
        L5a:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L79
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f71083X = r7
            monitor-enter(r5)
            long r6 = r5.f71118g0     // Catch: java.lang.Throwable -> L76
            r3 = 1
            long r6 = r6 | r3
            r5.f71118g0 = r6     // Catch: java.lang.Throwable -> L76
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
            r22 = this;
            r1 = r22
            monitor-enter(r22)
            long r2 = r1.f71118g0     // Catch: java.lang.Throwable -> Lae
            r4 = 0
            r1.f71118g0 = r4     // Catch: java.lang.Throwable -> Lae
            monitor-exit(r22)     // Catch: java.lang.Throwable -> Lae
            boolean r0 = r1.f71086a0
            com.apple.android.music.model.CollectionItemView r9 = r1.f71083X
            r6 = 115(0x73, double:5.7E-322)
            long r6 = r6 & r2
            int r17 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r6 = 65
            r8 = 0
            r10 = 0
            if (r17 == 0) goto L38
            long r11 = r2 & r6
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r11 == 0) goto L2c
            if (r9 == 0) goto L2c
            java.lang.String r11 = "browseCover"
            java.lang.String[] r11 = new java.lang.String[]{r11}
            java.lang.String r11 = r9.getImageUrlWithEditorialType(r11)
            goto L2d
        L2c:
            r11 = r8
        L2d:
            if (r9 == 0) goto L39
            boolean r10 = r9.isExplicit()
            java.lang.String r8 = r9.getTitle()
            goto L39
        L38:
            r11 = r8
        L39:
            r12 = 81
            long r12 = r12 & r2
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r12 == 0) goto L47
            android.view.View r12 = r1.f71087b0
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            I2.e.a(r12, r8)
        L47:
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 == 0) goto L75
            android.view.View r6 = r1.f71087b0
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            p338q8.G0.t(r6, r9)
            androidx.databinding.f r6 = r1.f30570k
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f71115d0
            r12 = r10
            j7.a r10 = p199j7.a.SPECIFIC_RECTANGLE
            r13 = 0
            r14 = 0
            r15 = r8
            r8 = r11
            r11 = 0
            r16 = r12
            r12 = 0
            r18 = r15
            r15 = 0
            r19 = r16
            r16 = 0
            r20 = r4
            r4 = r18
            r5 = r19
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L79
        L75:
            r20 = r4
            r4 = r8
            r5 = r10
        L79:
            r6 = 64
            long r2 = r2 & r6
            int r2 = (r2 > r20 ? 1 : (r2 == r20 ? 0 : -1))
            if (r2 == 0) goto La4
            int r2 = androidx.databinding.ViewDataBinding.f30553L
            r3 = 14
            if (r2 < r3) goto L96
            android.view.View r2 = r1.f71087b0
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            android.view.View r3 = r1.f30564d
            r3.getContext()
            boolean r3 = com.apple.android.music.utils.C4153i.e()
            r2.setAllCaps(r3)
        L96:
            android.widget.FrameLayout r2 = r1.f71114c0
            U8.b r3 = r1.f71116e0
            r2.setOnClickListener(r3)
            android.widget.FrameLayout r2 = r1.f71114c0
            U8.c r3 = r1.f71117f0
            r2.setOnLongClickListener(r3)
        La4:
            if (r17 == 0) goto Lad
            android.view.View r1 = r1.f71087b0
            com.apple.android.music.common.views.CustomTextView r1 = (com.apple.android.music.common.views.CustomTextView) r1
            p338q8.T1.a(r1, r5, r0, r4)
        Lad:
            return
        Lae:
            r0 = move-exception
            monitor-exit(r22)     // Catch: java.lang.Throwable -> Lae
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71118g0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71118g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
