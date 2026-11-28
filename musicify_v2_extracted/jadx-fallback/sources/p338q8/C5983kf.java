package p338q8;

/* JADX INFO: renamed from: q8.kf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5983kf extends p338q8.AbstractC5966jf {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f72818h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f72819i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f72820j0;

    public C5983kf(androidx.databinding.f r5, android.view.View r6) {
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
            r4.f72820j0 = r2
            com.apple.android.music.common.views.CustomTextView r5 = r4.f72741X
            r5.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r5 = r4.f72742Y
            r5.setTag(r1)
            r5 = 0
            r5 = r0[r5]
            android.widget.LinearLayout r5 = (android.widget.LinearLayout) r5
            r5.setTag(r1)
            r5 = 1
            r5 = r0[r5]
            com.apple.android.music.common.CustomImageView r5 = (com.apple.android.music.common.CustomImageView) r5
            r4.f72818h0 = r5
            r5.setTag(r1)
            r5 = 2
            r5 = r0[r5]
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            r4.f72819i0 = r5
            r5.setTag(r1)
            r5 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r5, r4)
            r4.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 186(0xba, float:2.6E-43)
            if (r1 != r5) goto L20
            java.lang.Float r6 = (java.lang.Float) r6
            float r5 = r6.floatValue()
            r4.f72743Z = r5
            monitor-enter(r4)
            long r5 = r4.f72820j0     // Catch: java.lang.Throwable -> L1d
            r2 = 1
            long r5 = r5 | r2
            r4.f72820j0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 138(0x8a, float:1.93E-43)
            if (r1 != r5) goto L3b
            java.lang.String r6 = (java.lang.String) r6
            r4.f72746c0 = r6
            monitor-enter(r4)
            long r5 = r4.f72820j0     // Catch: java.lang.Throwable -> L38
            r2 = 2
            long r5 = r5 | r2
            r4.f72820j0 = r5     // Catch: java.lang.Throwable -> L38
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L38:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            throw r5
        L3b:
            r1 = 190(0xbe, float:2.66E-43)
            if (r1 != r5) goto L56
            java.lang.String r6 = (java.lang.String) r6
            r4.f72750g0 = r6
            monitor-enter(r4)
            long r5 = r4.f72820j0     // Catch: java.lang.Throwable -> L53
            r2 = 4
            long r5 = r5 | r2
            r4.f72820j0 = r5     // Catch: java.lang.Throwable -> L53
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L53:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            throw r5
        L56:
            r1 = 137(0x89, float:1.92E-43)
            if (r1 != r5) goto L75
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72745b0 = r5
            monitor-enter(r4)
            long r5 = r4.f72820j0     // Catch: java.lang.Throwable -> L72
            r2 = 8
            long r5 = r5 | r2
            r4.f72820j0 = r5     // Catch: java.lang.Throwable -> L72
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L72
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L72:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L72
            throw r5
        L75:
            r1 = 93
            if (r1 != r5) goto L94
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f72749f0 = r5
            monitor-enter(r4)
            long r5 = r4.f72820j0     // Catch: java.lang.Throwable -> L91
            r2 = 16
            long r5 = r5 | r2
            r4.f72820j0 = r5     // Catch: java.lang.Throwable -> L91
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L91
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L91:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L91
            throw r5
        L94:
            r1 = 108(0x6c, float:1.51E-43)
            if (r1 != r5) goto Laf
            java.lang.String r6 = (java.lang.String) r6
            r4.f72748e0 = r6
            monitor-enter(r4)
            long r5 = r4.f72820j0     // Catch: java.lang.Throwable -> Lac
            r2 = 32
            long r5 = r5 | r2
            r4.f72820j0 = r5     // Catch: java.lang.Throwable -> Lac
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lac
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lac:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lac
            throw r5
        Laf:
            r1 = 424(0x1a8, float:5.94E-43)
            if (r1 != r5) goto Lca
            java.lang.String r6 = (java.lang.String) r6
            r4.f72747d0 = r6
            monitor-enter(r4)
            long r5 = r4.f72820j0     // Catch: java.lang.Throwable -> Lc7
            r2 = 64
            long r5 = r5 | r2
            r4.f72820j0 = r5     // Catch: java.lang.Throwable -> Lc7
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc7
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lc7:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc7
            throw r5
        Lca:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto Le5
            java.lang.String r6 = (java.lang.String) r6
            r4.f72744a0 = r6
            monitor-enter(r4)
            long r5 = r4.f72820j0     // Catch: java.lang.Throwable -> Le2
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f72820j0 = r5     // Catch: java.lang.Throwable -> Le2
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le2
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Le2:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le2
            throw r5
        Le5:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r27 = this;
            r1 = r27
            monitor-enter(r27)
            long r2 = r1.f72820j0     // Catch: java.lang.Throwable -> Lfb
            r4 = 0
            r1.f72820j0 = r4     // Catch: java.lang.Throwable -> Lfb
            monitor-exit(r27)     // Catch: java.lang.Throwable -> Lfb
            float r0 = r1.f72743Z
            java.lang.String r6 = r1.f72746c0
            java.lang.String r9 = r1.f72750g0
            boolean r7 = r1.f72745b0
            int r8 = r1.f72749f0
            java.lang.String r10 = r1.f72748e0
            java.lang.String r11 = r1.f72747d0
            java.lang.String r12 = r1.f72744a0
            r13 = 276(0x114, double:1.364E-321)
            long r15 = r2 & r13
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r16 = 0
            r18 = r4
            if (r15 == 0) goto L41
            r4 = 6
            if (r8 != r4) goto L2b
            r4 = 1
            goto L2d
        L2b:
            r4 = r16
        L2d:
            if (r15 == 0) goto L39
            if (r4 == 0) goto L36
            r20 = 16384(0x4000, double:8.095E-320)
        L33:
            long r2 = r2 | r20
            goto L39
        L36:
            r20 = 8192(0x2000, double:4.0474E-320)
            goto L33
        L39:
            if (r4 == 0) goto L3e
            com.apple.android.music.i0 r4 = com.apple.android.music.EnumC3607i0.CIRCLE
            goto L42
        L3e:
            com.apple.android.music.i0 r4 = com.apple.android.music.EnumC3607i0.SQUARE
            goto L42
        L41:
            r4 = 0
        L42:
            r20 = 288(0x120, double:1.423E-321)
            long r22 = r2 & r20
            int r5 = (r22 > r18 ? 1 : (r22 == r18 ? 0 : -1))
            r8 = 8
            if (r5 == 0) goto L60
            boolean r15 = android.text.TextUtils.isEmpty(r10)
            if (r5 == 0) goto L5c
            if (r15 == 0) goto L59
            r22 = 4096(0x1000, double:2.0237E-320)
        L56:
            long r2 = r2 | r22
            goto L5c
        L59:
            r22 = 2048(0x800, double:1.012E-320)
            goto L56
        L5c:
            if (r15 == 0) goto L60
            r5 = r8
            goto L62
        L60:
            r5 = r16
        L62:
            r22 = 320(0x140, double:1.58E-321)
            long r24 = r2 & r22
            int r15 = (r24 > r18 ? 1 : (r24 == r18 ? 0 : -1))
            if (r15 == 0) goto L7e
            boolean r17 = android.text.TextUtils.isEmpty(r11)
            if (r15 == 0) goto L7a
            if (r17 == 0) goto L77
            r24 = 1024(0x400, double:5.06E-321)
        L74:
            long r2 = r2 | r24
            goto L7a
        L77:
            r24 = 512(0x200, double:2.53E-321)
            goto L74
        L7a:
            if (r17 == 0) goto L7e
            r16 = r8
        L7e:
            r8 = r16
            long r15 = r2 & r22
            int r15 = (r15 > r18 ? 1 : (r15 == r18 ? 0 : -1))
            if (r15 == 0) goto L90
            com.apple.android.music.common.views.CustomTextView r15 = r1.f72741X
            I2.e.a(r15, r11)
            com.apple.android.music.common.views.CustomTextView r11 = r1.f72741X
            r11.setVisibility(r8)
        L90:
            long r15 = r2 & r20
            int r8 = (r15 > r18 ? 1 : (r15 == r18 ? 0 : -1))
            if (r8 == 0) goto La0
            com.apple.android.music.common.views.CustomTextView r8 = r1.f72742Y
            I2.e.a(r8, r10)
            com.apple.android.music.common.views.CustomTextView r8 = r1.f72742Y
            r8.setVisibility(r5)
        La0:
            r10 = 257(0x101, double:1.27E-321)
            long r10 = r10 & r2
            int r5 = (r10 > r18 ? 1 : (r10 == r18 ? 0 : -1))
            if (r5 == 0) goto Lac
            com.apple.android.music.common.CustomImageView r5 = r1.f72818h0
            r5.setAspectRatio(r0)
        Lac:
            long r10 = r2 & r13
            int r0 = (r10 > r18 ? 1 : (r10 == r18 ? 0 : -1))
            if (r0 == 0) goto Lcf
            androidx.databinding.f r0 = r1.f30570k
            q8.w0 r0 = (p338q8.InterfaceC6171w0) r0
            com.apple.android.music.common.CustomImageView r8 = r1.f72818h0
            r16 = 0
            r17 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r26 = r7
            r7 = r0
            r0 = r26
            r26 = r12
            r12 = r4
            r4 = r26
            p338q8.G0.m(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            goto Ld1
        Lcf:
            r0 = r7
            r4 = r12
        Ld1:
            r7 = 384(0x180, double:1.897E-321)
            long r7 = r7 & r2
            int r5 = (r7 > r18 ? 1 : (r7 == r18 ? 0 : -1))
            if (r5 == 0) goto Ldd
            com.apple.android.music.common.views.CustomTextView r5 = r1.f72819i0
            I2.e.a(r5, r4)
        Ldd:
            r7 = 258(0x102, double:1.275E-321)
            long r7 = r7 & r2
            int r5 = (r7 > r18 ? 1 : (r7 == r18 ? 0 : -1))
            if (r5 == 0) goto Lee
            int r5 = androidx.databinding.ViewDataBinding.f30553L
            r7 = 4
            if (r5 < r7) goto Lee
            com.apple.android.music.common.views.CustomTextView r5 = r1.f72819i0
            r5.setContentDescription(r6)
        Lee:
            r5 = 392(0x188, double:1.937E-321)
            long r2 = r2 & r5
            int r2 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            if (r2 == 0) goto Lfa
            com.apple.android.music.common.views.CustomTextView r1 = r1.f72819i0
            p338q8.T1.b(r1, r0, r4)
        Lfa:
            return
        Lfb:
            r0 = move-exception
            monitor-exit(r27)     // Catch: java.lang.Throwable -> Lfb
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72820j0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72820j0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
