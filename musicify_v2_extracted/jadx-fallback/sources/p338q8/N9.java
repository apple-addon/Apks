package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N9 extends p338q8.M9 {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70657k0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f70658j0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.N9.f70657k0 = r0
            r1 = 2131363463(0x7f0a0687, float:1.8346736E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131363568(0x7f0a06f0, float:1.8346948E38)
            r2 = 7
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            androidx.lifecycle.H r5 = (androidx.lifecycle.H) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f70658j0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f70658j0 = r3     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            r2 = 1
            return r2
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 393(0x189, float:5.51E-43)
            if (r1 != r6) goto L1c
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r5.f70561i0 = r7
            monitor-enter(r5)
            long r6 = r5.f70658j0     // Catch: java.lang.Throwable -> L19
            r2 = 2
            long r6 = r6 | r2
            r5.f70658j0 = r6     // Catch: java.lang.Throwable -> L19
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L19
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L19:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L19
            throw r6
        L1c:
            r1 = 80
            if (r1 != r6) goto L37
            java.lang.String r7 = (java.lang.String) r7
            r5.f70558f0 = r7
            monitor-enter(r5)
            long r6 = r5.f70658j0     // Catch: java.lang.Throwable -> L34
            r2 = 4
            long r6 = r6 | r2
            r5.f70658j0 = r6     // Catch: java.lang.Throwable -> L34
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L34
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L34:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L34
            throw r6
        L37:
            r1 = 208(0xd0, float:2.91E-43)
            if (r1 != r6) goto L52
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r5.f70560h0 = r7
            monitor-enter(r5)
            long r6 = r5.f70658j0     // Catch: java.lang.Throwable -> L4f
            r2 = 8
            long r6 = r6 | r2
            r5.f70658j0 = r6     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L4f
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L4f:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L4f
            throw r6
        L52:
            r1 = 135(0x87, float:1.89E-43)
            if (r1 != r6) goto L6d
            android.text.SpannableString r7 = (android.text.SpannableString) r7
            r5.f70559g0 = r7
            monitor-enter(r5)
            long r6 = r5.f70658j0     // Catch: java.lang.Throwable -> L6a
            r2 = 16
            long r6 = r6 | r2
            r5.f70658j0 = r6     // Catch: java.lang.Throwable -> L6a
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L6a
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L6a:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L6a
            throw r6
        L6d:
            r1 = 131(0x83, float:1.84E-43)
            if (r1 != r6) goto L88
            java.lang.Integer r7 = (java.lang.Integer) r7
            r5.f70557e0 = r7
            monitor-enter(r5)
            long r6 = r5.f70658j0     // Catch: java.lang.Throwable -> L85
            r2 = 32
            long r6 = r6 | r2
            r5.f70658j0 = r6     // Catch: java.lang.Throwable -> L85
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L85
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L85:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L85
            throw r6
        L88:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r6) goto La3
            java.lang.String r7 = (java.lang.String) r7
            r5.f70556d0 = r7
            monitor-enter(r5)
            long r6 = r5.f70658j0     // Catch: java.lang.Throwable -> La0
            r2 = 64
            long r6 = r6 | r2
            r5.f70658j0 = r6     // Catch: java.lang.Throwable -> La0
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La0
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        La0:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La0
            throw r6
        La3:
            r1 = 0
            r2 = 191(0xbf, float:2.68E-43)
            if (r2 != r6) goto Lc2
            androidx.lifecycle.H r7 = (androidx.lifecycle.H) r7
            r5.m0(r1, r7)
            r5.f70555c0 = r7
            monitor-enter(r5)
            long r6 = r5.f70658j0     // Catch: java.lang.Throwable -> Lbf
            r3 = 1
            long r6 = r6 | r3
            r5.f70658j0 = r6     // Catch: java.lang.Throwable -> Lbf
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lbf
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        Lbf:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lbf
            throw r6
        Lc2:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r34 = this;
            r1 = r34
            monitor-enter(r34)
            long r2 = r1.f70658j0     // Catch: java.lang.Throwable -> L147
            r4 = 0
            r1.f70658j0 = r4     // Catch: java.lang.Throwable -> L147
            monitor-exit(r34)     // Catch: java.lang.Throwable -> L147
            java.lang.Boolean r0 = r1.f70561i0
            java.lang.String r10 = r1.f70558f0
            java.lang.Boolean r6 = r1.f70560h0
            android.text.SpannableString r7 = r1.f70559g0
            java.lang.Integer r8 = r1.f70557e0
            java.lang.String r9 = r1.f70556d0
            androidx.lifecycle.H<java.lang.String[]> r11 = r1.f70555c0
            r17 = 130(0x82, double:6.4E-322)
            long r12 = r2 & r17
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r13 = 8
            r14 = 0
            if (r12 == 0) goto L37
            boolean r0 = androidx.databinding.ViewDataBinding.f0(r0)
            if (r12 == 0) goto L32
            if (r0 == 0) goto L2f
            r15 = 8192(0x2000, double:4.0474E-320)
        L2d:
            long r2 = r2 | r15
            goto L32
        L2f:
            r15 = 4096(0x1000, double:2.0237E-320)
            goto L2d
        L32:
            if (r0 == 0) goto L35
            goto L37
        L35:
            r0 = r13
            goto L38
        L37:
            r0 = r14
        L38:
            r15 = 165(0xa5, double:8.15E-322)
            long r19 = r2 & r15
            int r12 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            r19 = 32768(0x8000, double:1.61895E-319)
            r21 = r4
            r4 = 1
            if (r12 == 0) goto L81
            int r8 = androidx.databinding.ViewDataBinding.e0(r8)
            if (r11 == 0) goto L53
            java.lang.Object r11 = r11.getValue()
            java.lang.String[] r11 = (java.lang.String[]) r11
            goto L54
        L53:
            r11 = 0
        L54:
            if (r11 == 0) goto L58
            int r5 = r11.length
            goto L59
        L58:
            r5 = r14
        L59:
            if (r5 <= r4) goto L5e
            r23 = r4
            goto L60
        L5e:
            r23 = r14
        L60:
            if (r5 != r4) goto L64
            r5 = r4
            goto L65
        L64:
            r5 = r14
        L65:
            if (r12 == 0) goto L71
            if (r23 == 0) goto L6e
            r24 = 512(0x200, double:2.53E-321)
        L6b:
            long r2 = r2 | r24
            goto L71
        L6e:
            r24 = 256(0x100, double:1.265E-321)
            goto L6b
        L71:
            long r24 = r2 & r15
            int r12 = (r24 > r21 ? 1 : (r24 == r21 ? 0 : -1))
            if (r12 == 0) goto L86
            if (r5 == 0) goto L7c
            long r2 = r2 | r19
            goto L86
        L7c:
            r24 = 16384(0x4000, double:8.095E-320)
            long r2 = r2 | r24
            goto L86
        L81:
            r5 = r14
            r8 = r5
            r23 = r8
            r11 = 0
        L86:
            r24 = 136(0x88, double:6.7E-322)
            long r26 = r2 & r24
            int r12 = (r26 > r21 ? 1 : (r26 == r21 ? 0 : -1))
            if (r12 == 0) goto L93
            boolean r6 = androidx.databinding.ViewDataBinding.f0(r6)
            goto L94
        L93:
            r6 = r14
        L94:
            r26 = 144(0x90, double:7.1E-322)
            long r28 = r2 & r26
            int r12 = (r28 > r21 ? 1 : (r28 == r21 ? 0 : -1))
            if (r12 == 0) goto Lb2
            if (r7 != 0) goto L9f
            goto La0
        L9f:
            r4 = r14
        La0:
            if (r12 == 0) goto Lac
            if (r4 == 0) goto La9
            r28 = 2048(0x800, double:1.012E-320)
        La6:
            long r2 = r2 | r28
            goto Lac
        La9:
            r28 = 1024(0x400, double:5.06E-321)
            goto La6
        Lac:
            if (r4 == 0) goto Laf
            goto Lb0
        Laf:
            r13 = r14
        Lb0:
            r4 = r13
            goto Lb3
        Lb2:
            r4 = r14
        Lb3:
            r12 = 192(0xc0, double:9.5E-322)
            long r12 = r12 & r2
            int r28 = (r12 > r21 ? 1 : (r12 == r21 ? 0 : -1))
            long r12 = r2 & r15
            int r12 = (r12 > r21 ? 1 : (r12 == r21 ? 0 : -1))
            if (r12 == 0) goto Lc2
            if (r23 == 0) goto Lc2
            r13 = r11
            goto Lc3
        Lc2:
            r13 = 0
        Lc3:
            long r14 = r2 & r19
            int r14 = (r14 > r21 ? 1 : (r14 == r21 ? 0 : -1))
            if (r14 == 0) goto Ld2
            if (r11 == 0) goto Ld2
            java.lang.Object r11 = androidx.databinding.ViewDataBinding.r(r11)
            java.lang.String r11 = (java.lang.String) r11
            goto Ld3
        Ld2:
            r11 = 0
        Ld3:
            if (r12 == 0) goto Ld9
            if (r5 == 0) goto Ld9
            r5 = r11
            goto Lda
        Ld9:
            r5 = 0
        Lda:
            if (r12 == 0) goto L10a
            androidx.databinding.f r11 = r1.f30570k
            q8.w0 r11 = (p338q8.InterfaceC6171w0) r11
            r12 = r7
            com.apple.android.music.common.CustomImageView r7 = r1.f70550X
            r14 = r12
            j7.a r12 = p199j7.a.BOUNDED_BOX
            r15 = r9
            r9 = r13
            com.apple.android.music.i0 r13 = com.apple.android.music.EnumC3607i0.SQUARE
            r16 = r6
            r6 = r11
            r11 = 0
            r19 = r14
            r14 = 0
            r20 = r16
            r16 = 0
            r30 = r8
            r8 = r5
            r5 = r19
            r31 = r15
            r15 = r30
            r32 = r2
            r2 = r31
            r3 = r20
            r19 = r32
            p338q8.G0.n(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L10f
        L10a:
            r19 = r2
            r3 = r6
            r5 = r7
            r2 = r9
        L10f:
            long r6 = r19 & r24
            int r6 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r6 == 0) goto L11f
            com.apple.android.music.common.views.CustomTextButton r6 = r1.f70551Y
            r6.setEnabled(r3)
            com.apple.android.music.common.views.CustomTextButton r6 = r1.f70552Z
            r6.setEnabled(r3)
        L11f:
            long r6 = r19 & r17
            int r3 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r3 == 0) goto L12f
            com.apple.android.music.common.views.CustomTextButton r3 = r1.f70551Y
            r3.setVisibility(r0)
            com.apple.android.music.common.views.CustomTextButton r3 = r1.f70552Z
            r3.setVisibility(r0)
        L12f:
            long r6 = r19 & r26
            int r0 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r0 == 0) goto L13f
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70553a0
            I2.e.a(r0, r5)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70553a0
            r0.setVisibility(r4)
        L13f:
            if (r28 == 0) goto L146
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70554b0
            I2.e.a(r0, r2)
        L146:
            return
        L147:
            r0 = move-exception
            monitor-exit(r34)     // Catch: java.lang.Throwable -> L147
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70658j0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70658j0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
