package p338q8;

/* JADX INFO: renamed from: q8.c2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5835c2 extends p338q8.AbstractC5934i implements U8.c.a, U8.b.a {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final android.widget.FrameLayout f71969b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71970c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71971d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final U8.c f71972e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final U8.b f71973f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f71974g0;

    public C5835c2(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 4
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 1
            r3 = r0[r2]
            com.apple.android.music.common.CustomImageView r3 = (com.apple.android.music.common.CustomImageView) r3
            r5.<init>(r6, r7, r3)
            r3 = -1
            r5.f71974g0 = r3
            com.apple.android.music.common.CustomImageView r6 = r5.f72570X
            r6.setTag(r1)
            r6 = 0
            r6 = r0[r6]
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r5.f71969b0 = r6
            r6.setTag(r1)
            r6 = 2
            r3 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r5.f71970c0 = r3
            r3.setTag(r1)
            r3 = 3
            r0 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r5.f71971d0 = r0
            r0.setTag(r1)
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r0, r5)
            U8.c r7 = new U8.c
            r7.<init>(r5, r6)
            r5.f71972e0 = r7
            U8.b r6 = new U8.b
            r6.<init>(r5, r2)
            r5.f71973f0 = r6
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
            long r4 = r2.f71974g0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f71974g0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f71974g0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f71974g0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f71974g0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f71974g0 = r4     // Catch: java.lang.Throwable -> L34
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
            long r4 = r2.f71974g0     // Catch: java.lang.Throwable -> L45
            r0 = 32
            long r4 = r4 | r0
            r2.f71974g0 = r4     // Catch: java.lang.Throwable -> L45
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
            long r4 = r2.f71974g0     // Catch: java.lang.Throwable -> L56
            r0 = 64
            long r4 = r4 | r0
            r2.f71974g0 = r4     // Catch: java.lang.Throwable -> L56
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
            com.apple.android.music.common.R0 r3 = r1.f72572Z
            int r0 = r1.f72573a0
            com.apple.android.music.model.CollectionItemView r1 = r1.f72571Y
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f72572Z
            int r1 = r2.f72573a0
            com.apple.android.music.model.CollectionItemView r2 = r2.f72571Y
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
            r5.f72573a0 = r6
            monitor-enter(r5)
            long r6 = r5.f71974g0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f71974g0 = r6     // Catch: java.lang.Throwable -> L1d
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
            r5.f72571Y = r7
            monitor-enter(r5)
            long r6 = r5.f71974g0     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            long r6 = r6 | r3
            r5.f71974g0 = r6     // Catch: java.lang.Throwable -> L3c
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
            r5.f72572Z = r7
            monitor-enter(r5)
            long r6 = r5.f71974g0     // Catch: java.lang.Throwable -> L57
            r3 = 4
            long r6 = r6 | r3
            r5.f71974g0 = r6     // Catch: java.lang.Throwable -> L57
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
            r36 = this;
            r1 = r36
            monitor-enter(r36)
            long r2 = r1.f71974g0     // Catch: java.lang.Throwable -> L12b
            r4 = 0
            r1.f71974g0 = r4     // Catch: java.lang.Throwable -> L12b
            monitor-exit(r36)     // Catch: java.lang.Throwable -> L12b
            com.apple.android.music.model.CollectionItemView r0 = r1.f72571Y
            r6 = 249(0xf9, double:1.23E-321)
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 129(0x81, double:6.37E-322)
            r9 = 137(0x89, double:6.77E-322)
            r11 = 177(0xb1, double:8.74E-322)
            r13 = 193(0xc1, double:9.54E-322)
            r15 = 0
            r16 = 0
            r17 = 0
            if (r6 == 0) goto L98
            long r18 = r2 & r13
            int r6 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            if (r6 == 0) goto L49
            if (r0 == 0) goto L2d
            java.lang.String r18 = r0.getSubTitle()
            goto L2f
        L2d:
            r18 = r16
        L2f:
            if (r18 == 0) goto L34
            r19 = 1
            goto L36
        L34:
            r19 = r15
        L36:
            if (r6 == 0) goto L42
            if (r19 == 0) goto L3f
            r20 = 512(0x200, double:2.53E-321)
        L3c:
            long r2 = r2 | r20
            goto L42
        L3f:
            r20 = 256(0x100, double:1.265E-321)
            goto L3c
        L42:
            if (r19 == 0) goto L46
            r6 = r15
            goto L4c
        L46:
            r6 = 8
            goto L4c
        L49:
            r6 = r15
            r18 = r16
        L4c:
            long r19 = r2 & r11
            int r19 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r19 == 0) goto L5d
            if (r0 == 0) goto L5d
            boolean r15 = r0.isExplicit()
            java.lang.String r19 = r0.getTitle()
            goto L5f
        L5d:
            r19 = r16
        L5f:
            long r20 = r2 & r9
            int r20 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r20 == 0) goto L6c
            if (r0 == 0) goto L6c
            java.lang.String r20 = r0.getImageUrl()
            goto L6e
        L6c:
            r20 = r16
        L6e:
            long r21 = r2 & r7
            int r21 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r21 == 0) goto L95
            r21 = r4
            android.view.View r4 = r1.f30564d
            android.content.Context r4 = r4.getContext()
            java.lang.String r16 = p338q8.C6105s2.H(r4, r0)
            if (r0 == 0) goto L86
            float r17 = r0.getImageAspectRatio()
        L86:
            r4 = r16
            r5 = r19
            r25 = r20
            r34 = r7
            r8 = r17
            r16 = r34
            r7 = r18
            goto La8
        L95:
            r21 = r4
            goto L86
        L98:
            r21 = r4
            r6 = r15
            r4 = r16
            r5 = r4
            r25 = r5
            r34 = r7
            r7 = r25
            r8 = r17
            r16 = r34
        La8:
            long r16 = r2 & r16
            int r16 = (r16 > r21 ? 1 : (r16 == r21 ? 0 : -1))
            if (r16 == 0) goto Lca
            r16 = r9
            com.apple.android.music.common.CustomImageView r9 = r1.f72570X
            r9.setAspectRatio(r8)
            com.apple.android.music.common.views.CustomTextView r8 = r1.f71970c0
            p338q8.G0.w(r8, r0)
            com.apple.android.music.common.views.CustomTextView r8 = r1.f71970c0
            p338q8.G0.t(r8, r0)
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r8 = 4
            if (r0 < r8) goto Lcc
            android.widget.FrameLayout r0 = r1.f71969b0
            r0.setContentDescription(r4)
            goto Lcc
        Lca:
            r16 = r9
        Lcc:
            long r8 = r2 & r16
            int r0 = (r8 > r21 ? 1 : (r8 == r21 ? 0 : -1))
            if (r0 == 0) goto Lef
            androidx.databinding.f r0 = r1.f30570k
            r23 = r0
            q8.w0 r23 = (p338q8.InterfaceC6171w0) r23
            com.apple.android.music.common.CustomImageView r0 = r1.f72570X
            j7.a r27 = p199j7.a.BOUNDED_BOX
            r30 = 0
            r31 = 0
            r26 = 0
            r28 = 0
            r29 = 0
            r32 = 0
            r33 = 0
            r24 = r0
            p338q8.G0.m(r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
        Lef:
            r8 = 128(0x80, double:6.3E-322)
            long r8 = r8 & r2
            int r0 = (r8 > r21 ? 1 : (r8 == r21 ? 0 : -1))
            if (r0 == 0) goto L104
            android.widget.FrameLayout r0 = r1.f71969b0
            U8.b r4 = r1.f71973f0
            r0.setOnClickListener(r4)
            android.widget.FrameLayout r0 = r1.f71969b0
            U8.c r4 = r1.f71972e0
            r0.setOnLongClickListener(r4)
        L104:
            r8 = 145(0x91, double:7.16E-322)
            long r8 = r8 & r2
            int r0 = (r8 > r21 ? 1 : (r8 == r21 ? 0 : -1))
            if (r0 == 0) goto L110
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71970c0
            I2.e.a(r0, r5)
        L110:
            long r8 = r2 & r11
            int r0 = (r8 > r21 ? 1 : (r8 == r21 ? 0 : -1))
            if (r0 == 0) goto L11b
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71970c0
            p338q8.T1.b(r0, r15, r5)
        L11b:
            long r2 = r2 & r13
            int r0 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r0 == 0) goto L12a
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71971d0
            I2.e.a(r0, r7)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71971d0
            r0.setVisibility(r6)
        L12a:
            return
        L12b:
            r0 = move-exception
            monitor-exit(r36)     // Catch: java.lang.Throwable -> L12b
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71974g0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71974g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
