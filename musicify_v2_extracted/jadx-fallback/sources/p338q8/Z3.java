package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z3 extends p338q8.E1 implements U8.b.a, U8.c.a {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final android.widget.LinearLayout f71681c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f71682d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71683e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final U8.b f71684f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final U8.c f71685g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f71686h0;

    public Z3(androidx.databinding.f r5, android.view.View r6) {
            r4 = this;
            r0 = 5
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r5, r6, r0, r1, r1)
            r2 = 3
            r2 = r0[r2]
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            r3 = 4
            r3 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r4.<init>(r5, r6, r2, r3)
            r2 = -1
            r4.f71686h0 = r2
            java.lang.Class<q8.w0> r5 = p338q8.InterfaceC6171w0.class
            r4.k(r5)
            android.view.View r5 = r4.f69831X
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            r5.setTag(r1)
            android.view.View r5 = r4.f69834a0
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            r5.setTag(r1)
            r5 = 0
            r5 = r0[r5]
            android.widget.LinearLayout r5 = (android.widget.LinearLayout) r5
            r4.f71681c0 = r5
            r5.setTag(r1)
            r5 = 1
            r2 = r0[r5]
            com.apple.android.music.common.CustomImageView r2 = (com.apple.android.music.common.CustomImageView) r2
            r4.f71682d0 = r2
            r2.setTag(r1)
            r2 = 2
            r0 = r0[r2]
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r4.f71683e0 = r0
            r0.setTag(r1)
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r0, r4)
            U8.b r6 = new U8.b
            r6.<init>(r4, r5)
            r4.f71684f0 = r6
            U8.c r5 = new U8.c
            r5.<init>(r4, r2)
            r4.f71685g0 = r5
            r4.x()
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
            long r4 = r2.f71686h0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f71686h0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f71686h0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f71686h0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f71686h0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f71686h0 = r4     // Catch: java.lang.Throwable -> L34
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
            long r4 = r2.f71686h0     // Catch: java.lang.Throwable -> L45
            r0 = 32
            long r4 = r4 | r0
            r2.f71686h0 = r4     // Catch: java.lang.Throwable -> L45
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
            java.lang.Object r3 = r1.f69832Y
            com.apple.android.music.common.R0 r3 = (com.apple.android.music.common.R0) r3
            int r0 = r1.f69833Z
            java.lang.Object r1 = r1.f69835b0
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            if (r3 == 0) goto Lf
            r3.z(r0, r2, r1)
        Lf:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            java.lang.Object r0 = r2.f69832Y
            com.apple.android.music.common.R0 r0 = (com.apple.android.music.common.R0) r0
            int r1 = r2.f69833Z
            java.lang.Object r2 = r2.f69835b0
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            if (r0 == 0) goto L11
            boolean r2 = r0.s(r1, r3, r2)
            return r2
        L11:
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
            r5.f69833Z = r6
            monitor-enter(r5)
            long r6 = r5.f71686h0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f71686h0 = r6     // Catch: java.lang.Throwable -> L1d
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
            r5.f69835b0 = r7
            monitor-enter(r5)
            long r6 = r5.f71686h0     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            long r6 = r6 | r3
            r5.f71686h0 = r6     // Catch: java.lang.Throwable -> L3c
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
            r5.f69832Y = r7
            monitor-enter(r5)
            long r6 = r5.f71686h0     // Catch: java.lang.Throwable -> L57
            r3 = 4
            long r6 = r6 | r3
            r5.f71686h0 = r6     // Catch: java.lang.Throwable -> L57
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
            r23 = this;
            r1 = r23
            monitor-enter(r23)
            long r2 = r1.f71686h0     // Catch: java.lang.Throwable -> L12a
            r4 = 0
            r1.f71686h0 = r4     // Catch: java.lang.Throwable -> L12a
            monitor-exit(r23)     // Catch: java.lang.Throwable -> L12a
            java.lang.Object r0 = r1.f69835b0
            r9 = r0
            com.apple.android.music.model.CollectionItemView r9 = (com.apple.android.music.model.CollectionItemView) r9
            r6 = 121(0x79, double:6.0E-322)
            long r6 = r6 & r2
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r6 = 73
            r17 = 113(0x71, double:5.6E-322)
            r8 = 0
            r10 = 65
            r12 = 0
            r13 = 0
            if (r0 == 0) goto L9f
            long r14 = r2 & r10
            int r0 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r0 == 0) goto L2b
            if (r9 == 0) goto L2b
            float r13 = r9.getImageAspectRatio()
        L2b:
            long r14 = r2 & r17
            int r0 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r0 == 0) goto L3c
            if (r9 == 0) goto L3c
            boolean r0 = r9.isExplicit()
            java.lang.String r14 = r9.getTitle()
            goto L3e
        L3c:
            r14 = r8
            r0 = r12
        L3e:
            long r15 = r2 & r6
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L98
            if (r9 == 0) goto L53
            java.lang.String r8 = r9.getImageUrl()
            int r16 = r9.getContentType()
            r19 = r4
            r4 = r16
            goto L56
        L53:
            r19 = r4
            r4 = r12
        L56:
            r5 = 6
            if (r4 != r5) goto L5b
            r4 = 1
            goto L5c
        L5b:
            r4 = r12
        L5c:
            if (r15 == 0) goto L67
            if (r4 == 0) goto L64
            r15 = 256(0x100, double:1.265E-321)
        L62:
            long r2 = r2 | r15
            goto L67
        L64:
            r15 = 128(0x80, double:6.3E-322)
            goto L62
        L67:
            long r15 = r2 & r10
            int r5 = (r15 > r19 ? 1 : (r15 == r19 ? 0 : -1))
            if (r5 == 0) goto L76
            if (r4 == 0) goto L73
            r15 = 1024(0x400, double:5.06E-321)
        L71:
            long r2 = r2 | r15
            goto L76
        L73:
            r15 = 512(0x200, double:2.53E-321)
            goto L71
        L76:
            if (r4 == 0) goto L7b
            com.apple.android.music.i0 r5 = com.apple.android.music.EnumC3607i0.CIRCLE
            goto L7d
        L7b:
            com.apple.android.music.i0 r5 = com.apple.android.music.EnumC3607i0.SQUARE
        L7d:
            long r15 = r2 & r10
            int r15 = (r15 > r19 ? 1 : (r15 == r19 ? 0 : -1))
            if (r15 == 0) goto L90
            if (r4 == 0) goto L88
            r4 = 8
            goto L89
        L88:
            r4 = r12
        L89:
            r21 = r10
            r11 = r5
            r5 = r14
            r14 = r21
            goto La6
        L90:
            r21 = r10
            r11 = r5
            r5 = r14
            r14 = r21
            r4 = r12
            goto La6
        L98:
            r19 = r4
            r4 = r12
            r5 = r14
            r14 = r10
            r11 = r8
            goto La6
        L9f:
            r19 = r4
            r5 = r8
            r14 = r10
            r0 = r12
            r4 = r0
            r11 = r5
        La6:
            long r14 = r14 & r2
            int r10 = (r14 > r19 ? 1 : (r14 == r19 ? 0 : -1))
            if (r10 == 0) goto Le7
            android.view.View r10 = r1.f69831X
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r10.setVisibility(r4)
            androidx.databinding.f r4 = r1.f30570k
            q8.W2 r4 = r4.p()
            android.view.View r10 = r1.f69831X
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r4.d(r10, r9, r12)
            androidx.databinding.f r4 = r1.f30570k
            q8.W2 r4 = r4.p()
            android.view.View r10 = r1.f69834a0
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r4.E(r10, r9)
            android.view.View r4 = r1.f69834a0
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            p338q8.G0.D(r4, r9)
            com.apple.android.music.common.CustomImageView r4 = r1.f71682d0
            r4.setAspectRatio(r13)
            com.apple.android.music.common.CustomImageView r4 = r1.f71682d0
            r4.setBadgeContentItem(r9)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71683e0
            p338q8.G0.w(r4, r9)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71683e0
            p338q8.G0.t(r4, r9)
        Le7:
            r12 = 64
            long r12 = r12 & r2
            int r4 = (r12 > r19 ? 1 : (r12 == r19 ? 0 : -1))
            if (r4 == 0) goto Lfc
            android.widget.LinearLayout r4 = r1.f71681c0
            U8.b r10 = r1.f71684f0
            r4.setOnClickListener(r10)
            android.widget.LinearLayout r4 = r1.f71681c0
            U8.c r10 = r1.f71685g0
            r4.setOnLongClickListener(r10)
        Lfc:
            long r6 = r6 & r2
            int r4 = (r6 > r19 ? 1 : (r6 == r19 ? 0 : -1))
            if (r4 == 0) goto L112
            androidx.databinding.f r4 = r1.f30570k
            r6 = r4
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f71682d0
            r13 = 0
            r14 = 0
            r10 = 0
            r12 = 0
            r15 = 0
            r16 = 0
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L112:
            r6 = 81
            long r6 = r6 & r2
            int r4 = (r6 > r19 ? 1 : (r6 == r19 ? 0 : -1))
            if (r4 == 0) goto L11e
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71683e0
            I2.e.a(r4, r5)
        L11e:
            long r2 = r2 & r17
            int r2 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r2 == 0) goto L129
            com.apple.android.music.common.views.CustomTextView r1 = r1.f71683e0
            p338q8.T1.b(r1, r0, r5)
        L129:
            return
        L12a:
            r0 = move-exception
            monitor-exit(r23)     // Catch: java.lang.Throwable -> L12a
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71686h0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71686h0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
