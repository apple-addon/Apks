package p338q8;

/* JADX INFO: renamed from: q8.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5815b extends p338q8.AbstractC5798a {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f71879m0 = null;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final p338q8.Wa f71880k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f71881l0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 6
            r0.<init>(r1)
            p338q8.C5815b.f71879m0 = r0
            java.lang.String r1 = "paragraph_a2_body"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 4
            int[] r2 = new int[]{r2}
            r3 = 2131559585(0x7f0d04a1, float:1.8744518E38)
            int[] r3 = new int[]{r3}
            r4 = 2
            r0.a(r4, r1, r2, r3)
            java.lang.String r1 = "paragraph_a2_description"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 5
            int[] r2 = new int[]{r2}
            r3 = 2131559587(0x7f0d04a3, float:1.8744522E38)
            int[] r3 = new int[]{r3}
            r4 = 3
            r0.a(r4, r1, r2, r3)
            return
    }

    public C5815b(androidx.databinding.f r10, android.view.View r11) {
            r9 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5815b.f71879m0
            r1 = 6
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r10, r11, r1, r0, r2)
            r1 = 4
            r1 = r0[r1]
            r6 = r1
            q8.Ra r6 = (p338q8.Ra) r6
            r1 = 2
            r1 = r0[r1]
            r7 = r1
            android.widget.FrameLayout r7 = (android.widget.FrameLayout) r7
            r1 = 1
            r1 = r0[r1]
            r8 = r1
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r3 = r9
            r4 = r10
            r5 = r11
            r3.<init>(r4, r5, r6, r7, r8)
            r9 = -1
            r3.f71881l0 = r9
            q8.Ra r9 = r3.f71778X
            if (r9 == 0) goto L2a
            r9.l = r3
        L2a:
            android.widget.FrameLayout r9 = r3.f71779Y
            r9.setTag(r2)
            r9 = 0
            r9 = r0[r9]
            androidx.constraintlayout.widget.ConstraintLayout r9 = (androidx.constraintlayout.widget.ConstraintLayout) r9
            r9.setTag(r2)
            r9 = 3
            r9 = r0[r9]
            android.widget.FrameLayout r9 = (android.widget.FrameLayout) r9
            r9.setTag(r2)
            r9 = 5
            r9 = r0[r9]
            q8.Wa r9 = (p338q8.Wa) r9
            r3.f71880k0 = r9
            if (r9 == 0) goto L4a
            r9.l = r3
        L4a:
            com.apple.android.music.common.views.CustomTextView r9 = r3.f71780Z
            r9.setTag(r2)
            r9 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r9, r3)
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            q8.Ra r5 = (p338q8.Ra) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f71881l0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f71881l0 = r3     // Catch: java.lang.Throwable -> L12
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
            r1 = 170(0xaa, float:2.38E-43)
            if (r1 != r5) goto L20
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f71783c0 = r5
            monitor-enter(r4)
            long r5 = r4.f71881l0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r5 = r5 | r2
            r4.f71881l0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 134(0x86, float:1.88E-43)
            if (r1 != r5) goto L3b
            android.view.View$OnClickListener r6 = (android.view.View.OnClickListener) r6
            r4.f71790j0 = r6
            monitor-enter(r4)
            long r5 = r4.f71881l0     // Catch: java.lang.Throwable -> L38
            r2 = 4
            long r5 = r5 | r2
            r4.f71881l0 = r5     // Catch: java.lang.Throwable -> L38
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L38:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            throw r5
        L3b:
            r1 = 229(0xe5, float:3.21E-43)
            if (r1 != r5) goto L56
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f71785e0 = r6
            monitor-enter(r4)
            long r5 = r4.f71881l0     // Catch: java.lang.Throwable -> L53
            r2 = 8
            long r5 = r5 | r2
            r4.f71881l0 = r5     // Catch: java.lang.Throwable -> L53
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L53:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            throw r5
        L56:
            r1 = 221(0xdd, float:3.1E-43)
            if (r1 != r5) goto L71
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f71789i0 = r6
            monitor-enter(r4)
            long r5 = r4.f71881l0     // Catch: java.lang.Throwable -> L6e
            r2 = 16
            long r5 = r5 | r2
            r4.f71881l0 = r5     // Catch: java.lang.Throwable -> L6e
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6e
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L6e:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6e
            throw r5
        L71:
            r1 = 179(0xb3, float:2.51E-43)
            if (r1 != r5) goto L8c
            java.lang.String r6 = (java.lang.String) r6
            r4.f71784d0 = r6
            monitor-enter(r4)
            long r5 = r4.f71881l0     // Catch: java.lang.Throwable -> L89
            r2 = 32
            long r5 = r5 | r2
            r4.f71881l0 = r5     // Catch: java.lang.Throwable -> L89
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L89
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L89:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L89
            throw r5
        L8c:
            r1 = 47
            if (r1 != r5) goto La7
            java.lang.String r6 = (java.lang.String) r6
            r4.f71786f0 = r6
            monitor-enter(r4)
            long r5 = r4.f71881l0     // Catch: java.lang.Throwable -> La4
            r2 = 64
            long r5 = r5 | r2
            r4.f71881l0 = r5     // Catch: java.lang.Throwable -> La4
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La4
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        La4:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La4
            throw r5
        La7:
            r1 = 152(0x98, float:2.13E-43)
            if (r1 != r5) goto Lc2
            java.lang.String r6 = (java.lang.String) r6
            r4.f71787g0 = r6
            monitor-enter(r4)
            long r5 = r4.f71881l0     // Catch: java.lang.Throwable -> Lbf
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f71881l0 = r5     // Catch: java.lang.Throwable -> Lbf
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lbf
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lbf:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lbf
            throw r5
        Lc2:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto Ldd
            java.lang.String r6 = (java.lang.String) r6
            r4.f71781a0 = r6
            monitor-enter(r4)
            long r5 = r4.f71881l0     // Catch: java.lang.Throwable -> Lda
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f71881l0 = r5     // Catch: java.lang.Throwable -> Lda
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lda
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lda:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lda
            throw r5
        Ldd:
            r1 = 108(0x6c, float:1.51E-43)
            if (r1 != r5) goto Lf8
            java.lang.String r6 = (java.lang.String) r6
            r4.f71782b0 = r6
            monitor-enter(r4)
            long r5 = r4.f71881l0     // Catch: java.lang.Throwable -> Lf5
            r2 = 512(0x200, double:2.53E-321)
            long r5 = r5 | r2
            r4.f71881l0 = r5     // Catch: java.lang.Throwable -> Lf5
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lf5
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lf5:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lf5
            throw r5
        Lf8:
            r1 = 462(0x1ce, float:6.47E-43)
            if (r1 != r5) goto L117
            java.lang.Float r6 = (java.lang.Float) r6
            float r5 = r6.floatValue()
            r4.f71788h0 = r5
            monitor-enter(r4)
            long r5 = r4.f71881l0     // Catch: java.lang.Throwable -> L114
            r2 = 1024(0x400, double:5.06E-321)
            long r5 = r5 | r2
            r4.f71881l0 = r5     // Catch: java.lang.Throwable -> L114
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L114
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L114:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L114
            throw r5
        L117:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r26 = this;
            r1 = r26
            monitor-enter(r26)
            long r2 = r1.f71881l0     // Catch: java.lang.Throwable -> Lc6
            r4 = 0
            r1.f71881l0 = r4     // Catch: java.lang.Throwable -> Lc6
            monitor-exit(r26)     // Catch: java.lang.Throwable -> Lc6
            boolean r0 = r1.f71783c0
            android.view.View$OnClickListener r6 = r1.f71790j0
            java.lang.Boolean r7 = r1.f71785e0
            java.lang.Boolean r8 = r1.f71789i0
            java.lang.String r9 = r1.f71784d0
            java.lang.String r10 = r1.f71786f0
            java.lang.String r11 = r1.f71787g0
            java.lang.String r12 = r1.f71781a0
            java.lang.String r13 = r1.f71782b0
            float r14 = r1.f71788h0
            r15 = 2050(0x802, double:1.013E-320)
            long r15 = r15 & r2
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r16 = 2052(0x804, double:1.014E-320)
            long r16 = r2 & r16
            int r16 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            r17 = 2056(0x808, double:1.016E-320)
            long r17 = r2 & r17
            int r17 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            r18 = 2064(0x810, double:1.0198E-320)
            long r18 = r2 & r18
            int r18 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            r19 = 2080(0x820, double:1.0277E-320)
            long r19 = r2 & r19
            int r19 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            r20 = 2112(0x840, double:1.0435E-320)
            long r20 = r2 & r20
            int r20 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            r21 = 2176(0x880, double:1.075E-320)
            long r21 = r2 & r21
            int r21 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            r22 = 2304(0x900, double:1.1383E-320)
            long r22 = r2 & r22
            int r22 = (r22 > r4 ? 1 : (r22 == r4 ? 0 : -1))
            r23 = 2560(0xa00, double:1.265E-320)
            long r23 = r2 & r23
            int r23 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            r24 = 3072(0xc00, double:1.518E-320)
            long r2 = r2 & r24
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r16 == 0) goto L60
            q8.Ra r3 = r1.f71778X
            r3.o0(r6)
        L60:
            if (r15 == 0) goto L6c
            q8.Ra r3 = r1.f71778X
            r3.p0(r0)
            q8.Wa r0 = r1.f71880k0
            r0.getClass()
        L6c:
            if (r18 == 0) goto L73
            q8.Ra r0 = r1.f71778X
            r0.q0(r8)
        L73:
            if (r23 == 0) goto L7a
            q8.Ra r0 = r1.f71778X
            r0.setText(r13)
        L7a:
            if (r2 == 0) goto L98
            android.widget.FrameLayout r0 = r1.f71779Y
            java.text.DateFormat r2 = p338q8.G0.f69971a
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r2 = (androidx.constraintlayout.widget.ConstraintLayout.b) r2
            r2.f30213R = r14
            r0.requestLayout()
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71780Z
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r2 = (androidx.constraintlayout.widget.ConstraintLayout.b) r2
            r2.f30213R = r14
            r0.requestLayout()
        L98:
            if (r17 == 0) goto L9f
            q8.Wa r0 = r1.f71880k0
            r0.r0(r7)
        L9f:
            if (r20 == 0) goto La6
            q8.Wa r0 = r1.f71880k0
            r0.o0(r10)
        La6:
            if (r21 == 0) goto Lad
            q8.Wa r0 = r1.f71880k0
            r0.p0(r11)
        Lad:
            if (r19 == 0) goto Lb4
            q8.Wa r0 = r1.f71880k0
            r0.q0(r9)
        Lb4:
            if (r22 == 0) goto Lbb
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71780Z
            I2.e.a(r0, r12)
        Lbb:
            q8.Ra r0 = r1.f71778X
            r0.m()
            q8.Wa r0 = r1.f71880k0
            r0.m()
            return
        Lc6:
            r0 = move-exception
            monitor-exit(r26)     // Catch: java.lang.Throwable -> Lc6
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71881l0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L23
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.Ra r0 = r4.f71778X
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.Wa r4 = r4.f71880k0
            boolean r4 = r4.v()
            if (r4 == 0) goto L21
            return r1
        L21:
            r4 = 0
            return r4
        L23:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 2048(0x800, double:1.012E-320)
            r2.f71881l0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            q8.Ra r0 = r2.f71778X
            r0.x()
            q8.Wa r0 = r2.f71880k0
            r0.x()
            r2.b0()
            return
        L14:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r0
    }
}
