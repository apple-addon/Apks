package p338q8;

/* JADX INFO: renamed from: q8.ce, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5847ce extends p338q8.Ib implements U8.c.a, U8.b.a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final android.widget.LinearLayout f72056a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f72057b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f72058c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f72059d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final U8.c f72060e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final U8.b f72061f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72062g0;

    public C5847ce(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 4
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 1
            r5.<init>(r6, r7, r2)
            r3 = -1
            r5.f72062g0 = r3
            java.lang.Class<q8.w0> r6 = p338q8.InterfaceC6171w0.class
            r5.k(r6)
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r5.f72056a0 = r6
            r6.setTag(r1)
            r6 = r0[r2]
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            r5.f72057b0 = r6
            r6.setTag(r1)
            r6 = 2
            r3 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r5.f72058c0 = r3
            r3.setTag(r1)
            r3 = 3
            r0 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r5.f72059d0 = r0
            r0.setTag(r1)
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r0, r5)
            U8.c r7 = new U8.c
            r7.<init>(r5, r6)
            r5.f72060e0 = r7
            U8.b r6 = new U8.b
            r6.<init>(r5, r2)
            r5.f72061f0 = r6
            r5.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L26
        L3:
            com.apple.android.music.model.Editor r5 = (com.apple.android.music.model.Editor) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f72062g0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f72062g0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f72062g0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f72062g0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            com.apple.android.music.common.R0 r3 = r1.f70169X
            int r0 = r1.f70170Y
            com.apple.android.music.model.BaseContentItem r1 = r1.f70171Z
            com.apple.android.music.model.Editor r1 = (com.apple.android.music.model.Editor) r1
            if (r3 == 0) goto Ld
            r3.z(r0, r2, r1)
        Ld:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f70169X
            int r1 = r2.f70170Y
            com.apple.android.music.model.BaseContentItem r2 = r2.f70171Z
            com.apple.android.music.model.Editor r2 = (com.apple.android.music.model.Editor) r2
            if (r0 == 0) goto Lf
            boolean r2 = r0.s(r1, r3, r2)
            return r2
        Lf:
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
            r5.f70170Y = r6
            monitor-enter(r5)
            long r6 = r5.f72062g0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f72062g0 = r6     // Catch: java.lang.Throwable -> L1d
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
            com.apple.android.music.model.Editor r7 = (com.apple.android.music.model.Editor) r7
            r5.n0(r1, r7)
            r5.f70171Z = r7
            monitor-enter(r5)
            long r6 = r5.f72062g0     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            long r6 = r6 | r3
            r5.f72062g0 = r6     // Catch: java.lang.Throwable -> L3c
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
            r5.f70169X = r7
            monitor-enter(r5)
            long r6 = r5.f72062g0     // Catch: java.lang.Throwable -> L57
            r3 = 4
            long r6 = r6 | r3
            r5.f72062g0 = r6     // Catch: java.lang.Throwable -> L57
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
            r22 = this;
            r1 = r22
            monitor-enter(r22)
            long r2 = r1.f72062g0     // Catch: java.lang.Throwable -> L10c
            r4 = 0
            r1.f72062g0 = r4     // Catch: java.lang.Throwable -> L10c
            monitor-exit(r22)     // Catch: java.lang.Throwable -> L10c
            int r0 = r1.f70170Y
            com.apple.android.music.model.BaseContentItem r6 = r1.f70171Z
            r10 = r6
            com.apple.android.music.model.Editor r10 = (com.apple.android.music.model.Editor) r10
            r6 = 27
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 25
            r11 = 17
            r9 = 0
            r13 = 0
            r14 = 0
            if (r6 == 0) goto L94
            long r15 = r2 & r11
            int r6 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r6 == 0) goto L78
            if (r10 == 0) goto L38
            java.lang.String r14 = r10.getShortName()
            java.lang.String r15 = r10.getTitle()
            int r16 = r10.getPosition()
            float r17 = r10.getImageAspectRatio()
            goto L3e
        L38:
            r15 = r9
            r16 = r13
            r17 = r14
            r14 = r15
        L3e:
            r18 = 1
            if (r15 != 0) goto L45
            r19 = r18
            goto L47
        L45:
            r19 = r13
        L47:
            if (r16 <= 0) goto L4c
            r16 = r18
            goto L4e
        L4c:
            r16 = r13
        L4e:
            if (r6 == 0) goto L5a
            if (r19 == 0) goto L57
            r20 = 256(0x100, double:1.265E-321)
        L54:
            long r2 = r2 | r20
            goto L5a
        L57:
            r20 = 128(0x80, double:6.3E-322)
            goto L54
        L5a:
            long r20 = r2 & r11
            int r6 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r6 == 0) goto L6a
            if (r16 == 0) goto L67
            r20 = 64
        L64:
            long r2 = r2 | r20
            goto L6a
        L67:
            r20 = 32
            goto L64
        L6a:
            if (r19 == 0) goto L6e
            r13 = 8
        L6e:
            if (r16 == 0) goto L71
            goto L74
        L71:
            r6 = 2
            r18 = r6
        L74:
            r6 = r13
            r13 = r18
            goto L7d
        L78:
            r15 = r9
            r6 = r13
            r17 = r14
            r14 = r15
        L7d:
            long r18 = r2 & r7
            int r16 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            if (r16 == 0) goto L89
            if (r10 == 0) goto L89
            java.lang.String r9 = r10.getImageUrl()
        L89:
            r18 = r14
            r14 = r6
            r6 = r9
            r9 = r18
            r18 = r4
            r4 = r17
            goto L9a
        L94:
            r18 = r4
            r6 = r9
            r15 = r6
            r4 = r14
            r14 = r13
        L9a:
            r16 = 16
            long r16 = r2 & r16
            int r5 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r5 == 0) goto Lb3
            android.widget.LinearLayout r5 = r1.f72056a0
            r16 = r7
            U8.b r7 = r1.f72061f0
            r5.setOnClickListener(r7)
            android.widget.LinearLayout r5 = r1.f72056a0
            U8.c r7 = r1.f72060e0
            r5.setOnLongClickListener(r7)
            goto Lb5
        Lb3:
            r16 = r7
        Lb5:
            long r7 = r2 & r11
            int r5 = (r7 > r18 ? 1 : (r7 == r18 ? 0 : -1))
            if (r5 == 0) goto Lde
            com.apple.android.music.common.CustomImageView r5 = r1.f72057b0
            r5.setAspectRatio(r4)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f72058c0
            r4.setMaxLines(r13)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f72058c0
            I2.e.a(r4, r9)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f72058c0
            p338q8.G0.D(r4, r10)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f72059d0
            I2.e.a(r4, r15)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f72059d0
            r4.setVisibility(r14)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f72059d0
            p338q8.G0.D(r4, r10)
        Lde:
            long r4 = r2 & r16
            int r4 = (r4 > r18 ? 1 : (r4 == r18 ? 0 : -1))
            if (r4 == 0) goto Lf9
            androidx.databinding.f r4 = r1.f30570k
            r7 = r4
            q8.w0 r7 = (p338q8.InterfaceC6171w0) r7
            com.apple.android.music.common.CustomImageView r8 = r1.f72057b0
            com.apple.android.music.i0 r12 = com.apple.android.music.EnumC3607i0.SQUARE
            r14 = 0
            r15 = 0
            r11 = 0
            r13 = 0
            r16 = 0
            r17 = 0
            r9 = r6
            p338q8.G0.m(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
        Lf9:
            r4 = 19
            long r2 = r2 & r4
            int r2 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            if (r2 == 0) goto L10b
            androidx.databinding.f r2 = r1.f30570k
            q8.W2 r2 = r2.p()
            com.apple.android.music.common.views.CustomTextView r1 = r1.f72059d0
            r2.a(r0, r1, r10)
        L10b:
            return
        L10c:
            r0 = move-exception
            monitor-exit(r22)     // Catch: java.lang.Throwable -> L10c
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72062g0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 16
            r2.f72062g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
