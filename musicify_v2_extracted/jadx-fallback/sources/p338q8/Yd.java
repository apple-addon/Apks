package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Yd extends p338q8.Xd {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f71653i0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71654j0 = null;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f71655h0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 11
            r0.<init>(r1)
            p338q8.Yd.f71653i0 = r0
            java.lang.String r1 = "button_b"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 4
            int[] r2 = new int[]{r2}
            r3 = 2131558744(0x7f0d0158, float:1.8742812E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Yd.f71654j0 = r0
            r1 = 2131362498(0x7f0a02c2, float:1.8344778E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131362496(0x7f0a02c0, float:1.8344774E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131362497(0x7f0a02c1, float:1.8344776E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131363463(0x7f0a0687, float:1.8346736E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131364540(0x7f0a0abc, float:1.834892E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131364544(0x7f0a0ac0, float:1.8348928E38)
            r2 = 10
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            q8.f1 r5 = (p338q8.AbstractC5885f1) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f71655h0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f71655h0 = r3     // Catch: java.lang.Throwable -> L12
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
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 190(0xbe, float:2.66E-43)
            if (r1 != r5) goto L1c
            java.lang.String r6 = (java.lang.String) r6
            r4.f71581c0 = r6
            monitor-enter(r4)
            long r5 = r4.f71655h0     // Catch: java.lang.Throwable -> L19
            r2 = 2
            long r5 = r5 | r2
            r4.f71655h0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 424(0x1a8, float:5.94E-43)
            if (r1 != r5) goto L37
            java.lang.String r6 = (java.lang.String) r6
            r4.f71585g0 = r6
            monitor-enter(r4)
            long r5 = r4.f71655h0     // Catch: java.lang.Throwable -> L34
            r2 = 4
            long r5 = r5 | r2
            r4.f71655h0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r1 = 323(0x143, float:4.53E-43)
            if (r1 != r5) goto L52
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f71583e0 = r6
            monitor-enter(r4)
            long r5 = r4.f71655h0     // Catch: java.lang.Throwable -> L4f
            r2 = 8
            long r5 = r5 | r2
            r4.f71655h0 = r5     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L4f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            throw r5
        L52:
            r1 = 26
            if (r1 != r5) goto L6d
            java.lang.String r6 = (java.lang.String) r6
            r4.f71582d0 = r6
            monitor-enter(r4)
            long r5 = r4.f71655h0     // Catch: java.lang.Throwable -> L6a
            r2 = 16
            long r5 = r5 | r2
            r4.f71655h0 = r5     // Catch: java.lang.Throwable -> L6a
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6a
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L6a:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6a
            throw r5
        L6d:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L88
            java.lang.String r6 = (java.lang.String) r6
            r4.f71584f0 = r6
            monitor-enter(r4)
            long r5 = r4.f71655h0     // Catch: java.lang.Throwable -> L85
            r2 = 32
            long r5 = r5 | r2
            r4.f71655h0 = r5     // Catch: java.lang.Throwable -> L85
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L85
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L85:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L85
            throw r5
        L88:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r24 = this;
            r1 = r24
            monitor-enter(r24)
            long r2 = r1.f71655h0     // Catch: java.lang.Throwable -> Ld6
            r4 = 0
            r1.f71655h0 = r4     // Catch: java.lang.Throwable -> Ld6
            monitor-exit(r24)     // Catch: java.lang.Throwable -> Ld6
            java.lang.String r8 = r1.f71581c0
            java.lang.String r0 = r1.f71585g0
            java.lang.Integer r13 = r1.f71583e0
            java.lang.String r6 = r1.f71582d0
            java.lang.String r7 = r1.f71584f0
            r17 = 68
            long r9 = r2 & r17
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            r10 = 0
            if (r9 == 0) goto L32
            r11 = 1
            if (r0 != 0) goto L22
            r12 = r11
            goto L23
        L22:
            r12 = r10
        L23:
            if (r9 == 0) goto L2e
            if (r12 == 0) goto L2b
            r14 = 256(0x100, double:1.265E-321)
        L29:
            long r2 = r2 | r14
            goto L2e
        L2b:
            r14 = 128(0x80, double:6.3E-322)
            goto L29
        L2e:
            if (r12 == 0) goto L33
            r11 = 2
            goto L33
        L32:
            r11 = r10
        L33:
            r14 = 80
            long r14 = r14 & r2
            int r9 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r14 = 96
            long r14 = r14 & r2
            int r19 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r9 == 0) goto L44
            com.apple.android.music.common.CustomImageView r9 = r1.f71576X
            r9.setBackgroundColor(r6)
        L44:
            r14 = 64
            long r14 = r14 & r2
            int r6 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r6 == 0) goto L84
            com.apple.android.music.common.CustomImageView r6 = r1.f71576X
            r6.setDefaultBackgroundVisible(r10)
            q8.f1 r6 = r1.f71580b0
            android.view.View r9 = r1.f30564d
            android.content.Context r9 = r9.getContext()
            r10 = 2131231666(0x7f0803b2, float:1.807942E38)
            android.graphics.drawable.Drawable r9 = Bj.a.f(r9, r10)
            r6.p0(r9)
            q8.f1 r6 = r1.f71580b0
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            r6.t0(r9)
            q8.f1 r6 = r1.f71580b0
            android.view.View r9 = r1.f30564d
            android.content.res.Resources r9 = r9.getResources()
            r10 = 2132019153(0x7f1407d1, float:1.9676633E38)
            java.lang.String r9 = r9.getString(r10)
            java.lang.String r9 = java.lang.String.valueOf(r9)
            r6.q0(r9)
            q8.f1 r6 = r1.f71580b0
            r6.getClass()
        L84:
            r9 = 74
            long r9 = r9 & r2
            int r6 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r6 == 0) goto Laf
            androidx.databinding.f r6 = r1.f30570k
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            r9 = r7
            com.apple.android.music.common.CustomImageView r7 = r1.f71576X
            j7.a r10 = p199j7.a.BOUNDED_BOX
            r12 = r11
            com.apple.android.music.i0 r11 = com.apple.android.music.EnumC3607i0.SQUARE
            r14 = r12
            r12 = 0
            r15 = r14
            r14 = 0
            r16 = r9
            r9 = 0
            r20 = r15
            r15 = 0
            r21 = r16
            r16 = 0
            r22 = r4
            r5 = r20
            r4 = r21
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto Lb3
        Laf:
            r22 = r4
            r4 = r7
            r5 = r11
        Lb3:
            if (r19 == 0) goto Lba
            com.apple.android.music.common.views.CustomTextView r6 = r1.f71578Z
            I2.e.a(r6, r4)
        Lba:
            long r2 = r2 & r17
            int r2 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r2 == 0) goto Ld0
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71579a0
            I2.e.a(r2, r0)
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r2 = 16
            if (r0 < r2) goto Ld0
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71579a0
            r0.setImportantForAccessibility(r5)
        Ld0:
            q8.f1 r0 = r1.f71580b0
            r0.m()
            return
        Ld6:
            r0 = move-exception
            monitor-exit(r24)     // Catch: java.lang.Throwable -> Ld6
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71655h0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L1a
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.f1 r4 = r4.f71580b0
            boolean r4 = r4.v()
            if (r4 == 0) goto L18
            return r1
        L18:
            r4 = 0
            return r4
        L1a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 64
            r2.f71655h0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.f1 r0 = r2.f71580b0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
