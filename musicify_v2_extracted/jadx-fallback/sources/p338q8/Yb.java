package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Yb extends p338q8.Xb {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71648m0 = null;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final androidx.constraintlayout.widget.ConstraintLayout f71649k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f71650l0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Yb.f71648m0 = r0
            r1 = 2131362572(0x7f0a030c, float:1.8344928E38)
            r2 = 4
            r0.put(r1, r2)
            return
    }

    public Yb(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            android.util.SparseIntArray r0 = p338q8.Yb.f71648m0
            r1 = 5
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r1, r2, r0)
            r1 = 2
            r1 = r0[r1]
            r6 = r1
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            r1 = 4
            r1 = r0[r1]
            r7 = r1
            android.view.View r7 = (android.view.View) r7
            r1 = 1
            r1 = r0[r1]
            r8 = r1
            com.apple.android.music.common.views.TintableImageView r8 = (com.apple.android.music.common.views.TintableImageView) r8
            r1 = 3
            r1 = r0[r1]
            r9 = r1
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r3 = r10
            r4 = r11
            r5 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10 = -1
            r3.f71650l0 = r10
            com.apple.android.music.common.CustomImageView r10 = r3.f71562X
            r10.setTag(r2)
            com.apple.android.music.common.views.TintableImageView r10 = r3.f71564Z
            r10.setTag(r2)
            r10 = 0
            r10 = r0[r10]
            androidx.constraintlayout.widget.ConstraintLayout r10 = (androidx.constraintlayout.widget.ConstraintLayout) r10
            r3.f71649k0 = r10
            r10.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r10 = r3.f71565a0
            r10.setTag(r2)
            r10 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r10, r3)
            r3.x()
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
            r4.f71568d0 = r5
            monitor-enter(r4)
            long r5 = r4.f71650l0     // Catch: java.lang.Throwable -> L1d
            r2 = 1
            long r5 = r5 | r2
            r4.f71650l0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 224(0xe0, float:3.14E-43)
            if (r1 != r5) goto L3f
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f71574j0 = r5
            monitor-enter(r4)
            long r5 = r4.f71650l0     // Catch: java.lang.Throwable -> L3c
            r2 = 2
            long r5 = r5 | r2
            r4.f71650l0 = r5     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L3c:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            throw r5
        L3f:
            r1 = 190(0xbe, float:2.66E-43)
            if (r1 != r5) goto L5a
            java.lang.String r6 = (java.lang.String) r6
            r4.f71566b0 = r6
            monitor-enter(r4)
            long r5 = r4.f71650l0     // Catch: java.lang.Throwable -> L57
            r2 = 4
            long r5 = r5 | r2
            r4.f71650l0 = r5     // Catch: java.lang.Throwable -> L57
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L57
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L57:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L57
            throw r5
        L5a:
            r1 = 223(0xdf, float:3.12E-43)
            if (r1 != r5) goto L79
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f71573i0 = r5
            monitor-enter(r4)
            long r5 = r4.f71650l0     // Catch: java.lang.Throwable -> L76
            r2 = 8
            long r5 = r5 | r2
            r4.f71650l0 = r5     // Catch: java.lang.Throwable -> L76
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L76
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L76:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L76
            throw r5
        L79:
            r1 = 323(0x143, float:4.53E-43)
            if (r1 != r5) goto L94
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f71572h0 = r6
            monitor-enter(r4)
            long r5 = r4.f71650l0     // Catch: java.lang.Throwable -> L91
            r2 = 16
            long r5 = r5 | r2
            r4.f71650l0 = r5     // Catch: java.lang.Throwable -> L91
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L91
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L91:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L91
            throw r5
        L94:
            r1 = 26
            if (r1 != r5) goto Laf
            java.lang.String r6 = (java.lang.String) r6
            r4.f71571g0 = r6
            monitor-enter(r4)
            long r5 = r4.f71650l0     // Catch: java.lang.Throwable -> Lac
            r2 = 32
            long r5 = r5 | r2
            r4.f71650l0 = r5     // Catch: java.lang.Throwable -> Lac
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lac
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lac:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lac
            throw r5
        Laf:
            r1 = 28
            if (r1 != r5) goto Lca
            com.apple.android.music.i0 r6 = (com.apple.android.music.EnumC3607i0) r6
            r4.f71570f0 = r6
            monitor-enter(r4)
            long r5 = r4.f71650l0     // Catch: java.lang.Throwable -> Lc7
            r2 = 64
            long r5 = r5 | r2
            r4.f71650l0 = r5     // Catch: java.lang.Throwable -> Lc7
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc7
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lc7:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc7
            throw r5
        Lca:
            r1 = 131(0x83, float:1.84E-43)
            if (r1 != r5) goto Le5
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f71569e0 = r6
            monitor-enter(r4)
            long r5 = r4.f71650l0     // Catch: java.lang.Throwable -> Le2
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f71650l0 = r5     // Catch: java.lang.Throwable -> Le2
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le2
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Le2:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le2
            throw r5
        Le5:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L100
            java.lang.String r6 = (java.lang.String) r6
            r4.f71567c0 = r6
            monitor-enter(r4)
            long r5 = r4.f71650l0     // Catch: java.lang.Throwable -> Lfd
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f71650l0 = r5     // Catch: java.lang.Throwable -> Lfd
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lfd
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lfd:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lfd
            throw r5
        L100:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r25 = this;
            r1 = r25
            monitor-enter(r25)
            long r2 = r1.f71650l0     // Catch: java.lang.Throwable -> Lcc
            r4 = 0
            r1.f71650l0 = r4     // Catch: java.lang.Throwable -> Lcc
            monitor-exit(r25)     // Catch: java.lang.Throwable -> Lcc
            float r0 = r1.f71568d0
            boolean r6 = r1.f71574j0
            java.lang.String r9 = r1.f71566b0
            boolean r7 = r1.f71573i0
            java.lang.Integer r15 = r1.f71572h0
            java.lang.String r8 = r1.f71571g0
            com.apple.android.music.i0 r14 = r1.f71570f0
            java.lang.Integer r10 = r1.f71569e0
            java.lang.String r11 = r1.f71567c0
            r18 = 514(0x202, double:2.54E-321)
            long r12 = r2 & r18
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r13 = 0
            if (r12 == 0) goto L36
            if (r12 == 0) goto L31
            if (r6 == 0) goto L2e
            r16 = 2048(0x800, double:1.012E-320)
        L2b:
            long r2 = r2 | r16
            goto L31
        L2e:
            r16 = 1024(0x400, double:5.06E-321)
            goto L2b
        L31:
            if (r6 == 0) goto L34
            goto L36
        L34:
            r6 = 4
            goto L37
        L36:
            r6 = r13
        L37:
            r16 = 724(0x2d4, double:3.577E-321)
            long r16 = r2 & r16
            int r12 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r12 == 0) goto L43
            int r13 = androidx.databinding.ViewDataBinding.e0(r10)
        L43:
            r16 = r13
            r20 = 776(0x308, double:3.834E-321)
            long r20 = r2 & r20
            int r20 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            r21 = 544(0x220, double:2.69E-321)
            long r21 = r2 & r21
            int r10 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            r21 = 513(0x201, double:2.535E-321)
            long r21 = r2 & r21
            int r13 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r13 == 0) goto L5e
            com.apple.android.music.common.CustomImageView r13 = r1.f71562X
            r13.setAspectRatio(r0)
        L5e:
            if (r10 == 0) goto L65
            com.apple.android.music.common.CustomImageView r0 = r1.f71562X
            r0.setBackgroundColor(r8)
        L65:
            if (r12 == 0) goto L86
            androidx.databinding.f r0 = r1.f30570k
            q8.w0 r0 = (p338q8.InterfaceC6171w0) r0
            com.apple.android.music.common.CustomImageView r8 = r1.f71562X
            r12 = 0
            r13 = 0
            r10 = 0
            r17 = r11
            r11 = 0
            r21 = r17
            r17 = 0
            r22 = r7
            r7 = r0
            r0 = r22
            r23 = r4
            r4 = r21
            r21 = r23
            p338q8.G0.n(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            goto L8a
        L86:
            r21 = r4
            r0 = r7
            r4 = r11
        L8a:
            long r7 = r2 & r18
            int r5 = (r7 > r21 ? 1 : (r7 == r21 ? 0 : -1))
            if (r5 == 0) goto L95
            com.apple.android.music.common.views.TintableImageView r5 = r1.f71564Z
            r5.setVisibility(r6)
        L95:
            r5 = 512(0x200, double:2.53E-321)
            long r5 = r5 & r2
            int r5 = (r5 > r21 ? 1 : (r5 == r21 ? 0 : -1))
            if (r5 == 0) goto Lb8
            androidx.constraintlayout.widget.ConstraintLayout r5 = r1.f71649k0
            android.view.View r6 = r1.f30564d
            android.content.Context r6 = r6.getContext()
            androidx.constraintlayout.widget.ConstraintLayout r7 = r1.f71649k0
            android.content.res.Resources r7 = r7.getResources()
            r8 = 2131165588(0x7f070194, float:1.7945397E38)
            float r7 = r7.getDimension(r8)
            float r6 = p338q8.G0.c(r7, r6)
            p338q8.I8.z(r5, r6)
        Lb8:
            r5 = 768(0x300, double:3.794E-321)
            long r2 = r2 & r5
            int r2 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r2 == 0) goto Lc4
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71565a0
            I2.e.a(r2, r4)
        Lc4:
            if (r20 == 0) goto Lcb
            com.apple.android.music.common.views.CustomTextView r1 = r1.f71565a0
            p338q8.T1.b(r1, r0, r4)
        Lcb:
            return
        Lcc:
            r0 = move-exception
            monitor-exit(r25)     // Catch: java.lang.Throwable -> Lcc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71650l0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 512(0x200, double:2.53E-321)
            r2.f71650l0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
