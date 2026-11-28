package p338q8;

/* JADX INFO: renamed from: q8.e2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5869e2 extends p338q8.AbstractC5852d2 implements U8.c.a, U8.b.a {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final android.widget.FrameLayout f72215c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f72216d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final U8.c f72217e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final U8.b f72218f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72219g0;

    public C5869e2(androidx.databinding.f r8, android.view.View r9) {
            r7 = this;
            r0 = 4
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r8, r9, r0, r1, r1)
            r2 = 1
            r3 = r0[r2]
            com.apple.android.music.common.CustomImageView r3 = (com.apple.android.music.common.CustomImageView) r3
            r4 = 2
            r5 = r0[r4]
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            r7.<init>(r8, r9, r3, r5)
            r5 = -1
            r7.f72219g0 = r5
            com.apple.android.music.common.CustomImageView r8 = r7.f72107X
            r8.setTag(r1)
            r8 = 0
            r8 = r0[r8]
            android.widget.FrameLayout r8 = (android.widget.FrameLayout) r8
            r7.f72215c0 = r8
            r8.setTag(r1)
            r8 = 3
            r8 = r0[r8]
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r7.f72216d0 = r8
            r8.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r8 = r7.f72108Y
            r8.setTag(r1)
            r8 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r9.setTag(r8, r7)
            U8.c r8 = new U8.c
            r8.<init>(r7, r4)
            r7.f72217e0 = r8
            U8.b r8 = new U8.b
            r8.<init>(r7, r2)
            r7.f72218f0 = r8
            r7.x()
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
            long r4 = r2.f72219g0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f72219g0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f72219g0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f72219g0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f72219g0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f72219g0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r5 = 423(0x1a7, float:5.93E-43)
            if (r4 != r5) goto L48
            monitor-enter(r2)
            long r4 = r2.f72219g0     // Catch: java.lang.Throwable -> L45
            r0 = 32
            long r4 = r4 | r0
            r2.f72219g0 = r4     // Catch: java.lang.Throwable -> L45
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            return r3
        L45:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            throw r3
        L48:
            r5 = 108(0x6c, float:1.51E-43)
            if (r4 != r5) goto L59
            monitor-enter(r2)
            long r4 = r2.f72219g0     // Catch: java.lang.Throwable -> L56
            r0 = 64
            long r4 = r4 | r0
            r2.f72219g0 = r4     // Catch: java.lang.Throwable -> L56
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
            com.apple.android.music.common.R0 r3 = r1.f72110a0
            int r0 = r1.f72111b0
            com.apple.android.music.model.CollectionItemView r1 = r1.f72109Z
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f72110a0
            int r1 = r2.f72111b0
            com.apple.android.music.model.CollectionItemView r2 = r2.f72109Z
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
            r5.f72111b0 = r6
            monitor-enter(r5)
            long r6 = r5.f72219g0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f72219g0 = r6     // Catch: java.lang.Throwable -> L1d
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
            r5.f72110a0 = r7
            monitor-enter(r5)
            long r6 = r5.f72219g0     // Catch: java.lang.Throwable -> L38
            r2 = 4
            long r6 = r6 | r2
            r5.f72219g0 = r6     // Catch: java.lang.Throwable -> L38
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
            r5.f72109Z = r7
            monitor-enter(r5)
            long r6 = r5.f72219g0     // Catch: java.lang.Throwable -> L57
            r3 = 1
            long r6 = r6 | r3
            r5.f72219g0 = r6     // Catch: java.lang.Throwable -> L57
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
            r35 = this;
            r1 = r35
            monitor-enter(r35)
            long r2 = r1.f72219g0     // Catch: java.lang.Throwable -> L10d
            r4 = 0
            r1.f72219g0 = r4     // Catch: java.lang.Throwable -> L10d
            monitor-exit(r35)     // Catch: java.lang.Throwable -> L10d
            com.apple.android.music.model.CollectionItemView r0 = r1.f72109Z
            r6 = 249(0xf9, double:1.23E-321)
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 129(0x81, double:6.37E-322)
            r9 = 145(0x91, double:7.16E-322)
            r11 = 137(0x89, double:6.77E-322)
            r13 = 512(0x200, double:2.53E-321)
            r15 = 225(0xe1, double:1.11E-321)
            r17 = 0
            r18 = 0
            r19 = 0
            if (r6 == 0) goto L87
            long r20 = r2 & r15
            int r6 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r6 == 0) goto L41
            if (r0 == 0) goto L30
            java.lang.String r20 = r0.getSubTitle()
            goto L32
        L30:
            r20 = r18
        L32:
            if (r20 != 0) goto L36
            r17 = 1
        L36:
            if (r6 == 0) goto L43
            if (r17 == 0) goto L3c
            long r2 = r2 | r13
            goto L43
        L3c:
            r21 = 256(0x100, double:1.265E-321)
            long r2 = r2 | r21
            goto L43
        L41:
            r20 = r18
        L43:
            long r21 = r2 & r11
            int r6 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r6 == 0) goto L50
            if (r0 == 0) goto L50
            java.lang.String r6 = r0.getImageUrl()
            goto L52
        L50:
            r6 = r18
        L52:
            long r21 = r2 & r9
            int r21 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r21 == 0) goto L5f
            if (r0 == 0) goto L5f
            java.lang.String r21 = r0.getTitle()
            goto L61
        L5f:
            r21 = r18
        L61:
            long r22 = r2 & r7
            int r22 = (r22 > r4 ? 1 : (r22 == r4 ? 0 : -1))
            if (r22 == 0) goto L80
            r22 = r4
            android.view.View r4 = r1.f30564d
            android.content.Context r4 = r4.getContext()
            java.lang.String r4 = p338q8.C6105s2.H(r4, r0)
            if (r0 == 0) goto L79
            float r19 = r0.getImageAspectRatio()
        L79:
            r26 = r6
        L7b:
            r5 = r19
            r6 = r21
            goto L92
        L80:
            r22 = r4
            r26 = r6
            r4 = r18
            goto L7b
        L87:
            r22 = r4
            r4 = r18
            r6 = r4
            r20 = r6
            r26 = r20
            r5 = r19
        L92:
            long r13 = r13 & r2
            int r13 = (r13 > r22 ? 1 : (r13 == r22 ? 0 : -1))
            if (r13 == 0) goto L9e
            if (r0 == 0) goto L9e
            java.lang.String r0 = r0.getDescription()
            goto La0
        L9e:
            r0 = r18
        La0:
            long r13 = r2 & r15
            int r13 = (r13 > r22 ? 1 : (r13 == r22 ? 0 : -1))
            if (r13 == 0) goto Lad
            if (r17 == 0) goto Lab
            r18 = r0
            goto Lad
        Lab:
            r18 = r20
        Lad:
            r0 = r18
            long r7 = r7 & r2
            int r7 = (r7 > r22 ? 1 : (r7 == r22 ? 0 : -1))
            if (r7 == 0) goto Lc3
            com.apple.android.music.common.CustomImageView r7 = r1.f72107X
            r7.setAspectRatio(r5)
            int r5 = androidx.databinding.ViewDataBinding.f30553L
            r7 = 4
            if (r5 < r7) goto Lc3
            android.widget.FrameLayout r5 = r1.f72215c0
            r5.setContentDescription(r4)
        Lc3:
            long r4 = r2 & r11
            int r4 = (r4 > r22 ? 1 : (r4 == r22 ? 0 : -1))
            if (r4 == 0) goto Le6
            androidx.databinding.f r4 = r1.f30570k
            r24 = r4
            q8.w0 r24 = (p338q8.InterfaceC6171w0) r24
            com.apple.android.music.common.CustomImageView r4 = r1.f72107X
            r31 = 0
            r32 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r33 = 0
            r34 = 0
            r25 = r4
            p338q8.G0.m(r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
        Le6:
            r4 = 128(0x80, double:6.3E-322)
            long r4 = r4 & r2
            int r4 = (r4 > r22 ? 1 : (r4 == r22 ? 0 : -1))
            if (r4 == 0) goto Lfb
            android.widget.FrameLayout r4 = r1.f72215c0
            U8.b r5 = r1.f72218f0
            r4.setOnClickListener(r5)
            android.widget.FrameLayout r4 = r1.f72215c0
            U8.c r5 = r1.f72217e0
            r4.setOnLongClickListener(r5)
        Lfb:
            if (r13 == 0) goto L102
            com.apple.android.music.common.views.CustomTextView r4 = r1.f72216d0
            I2.e.a(r4, r0)
        L102:
            long r2 = r2 & r9
            int r0 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r0 == 0) goto L10c
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72108Y
            I2.e.a(r0, r6)
        L10c:
            return
        L10d:
            r0 = move-exception
            monitor-exit(r35)     // Catch: java.lang.Throwable -> L10d
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72219g0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72219g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
