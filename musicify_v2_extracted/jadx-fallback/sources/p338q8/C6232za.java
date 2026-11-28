package p338q8;

/* JADX INFO: renamed from: q8.za, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6232za extends p338q8.AbstractC6215ya implements U8.b.a {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f74052l0 = null;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final androidx.constraintlayout.widget.ConstraintLayout f74053i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final U8.b f74054j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f74055k0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 5
            r0.<init>(r1)
            p338q8.C6232za.f74052l0 = r0
            java.lang.String r1 = "header_swiping_button_b"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 4
            int[] r2 = new int[]{r2}
            r3 = 2131559363(0x7f0d03c3, float:1.8744068E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    public C6232za(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C6232za.f74052l0
            r1 = 5
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r1, r0, r2)
            r1 = 4
            r1 = r0[r1]
            r6 = r1
            q8.d7 r6 = (p338q8.AbstractC5857d7) r6
            r1 = 1
            r3 = r0[r1]
            r7 = r3
            androidx.appcompat.widget.LinearLayoutCompat r7 = (androidx.appcompat.widget.LinearLayoutCompat) r7
            r3 = 3
            r3 = r0[r3]
            r8 = r3
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r3 = 2
            r3 = r0[r3]
            r9 = r3
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r3 = r10
            r4 = r11
            r5 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10 = -1
            r3.f74055k0 = r10
            q8.d7 r10 = r3.f73946X
            if (r10 == 0) goto L30
            r10.l = r3
        L30:
            androidx.appcompat.widget.LinearLayoutCompat r10 = r3.f73947Y
            r10.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r10 = r3.f73948Z
            r10.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r10 = r3.f73949a0
            r10.setTag(r2)
            r10 = 0
            r10 = r0[r10]
            androidx.constraintlayout.widget.ConstraintLayout r10 = (androidx.constraintlayout.widget.ConstraintLayout) r10
            r3.f74053i0 = r10
            r10.setTag(r2)
            r10 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r10, r3)
            U8.b r10 = new U8.b
            r10.<init>(r3, r1)
            r3.f74054j0 = r10
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            q8.d7 r5 = (p338q8.AbstractC5857d7) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f74055k0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f74055k0 = r3     // Catch: java.lang.Throwable -> L12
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

    @Override // U8.b.a
    public final void a(android.view.View r1, int r2) {
            r0 = this;
            android.view.View$OnClickListener r0 = r0.f73954f0
            if (r0 == 0) goto L7
            r0.onClick(r1)
        L7:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 207(0xcf, float:2.9E-43)
            if (r1 != r5) goto L20
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f73952d0 = r5
            monitor-enter(r4)
            long r5 = r4.f74055k0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r5 = r5 | r2
            r4.f74055k0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 181(0xb5, float:2.54E-43)
            if (r1 != r5) goto L3b
            java.lang.Float r6 = (java.lang.Float) r6
            r4.f73953e0 = r6
            monitor-enter(r4)
            long r5 = r4.f74055k0     // Catch: java.lang.Throwable -> L38
            r2 = 4
            long r5 = r5 | r2
            r4.f74055k0 = r5     // Catch: java.lang.Throwable -> L38
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L38:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            throw r5
        L3b:
            r1 = 424(0x1a8, float:5.94E-43)
            if (r1 != r5) goto L56
            java.lang.String r6 = (java.lang.String) r6
            r4.f73951c0 = r6
            monitor-enter(r4)
            long r5 = r4.f74055k0     // Catch: java.lang.Throwable -> L53
            r2 = 8
            long r5 = r5 | r2
            r4.f74055k0 = r5     // Catch: java.lang.Throwable -> L53
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L53:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            throw r5
        L56:
            r1 = 60
            if (r1 != r5) goto L75
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f73956h0 = r5
            monitor-enter(r4)
            long r5 = r4.f74055k0     // Catch: java.lang.Throwable -> L72
            r2 = 16
            long r5 = r5 | r2
            r4.f74055k0 = r5     // Catch: java.lang.Throwable -> L72
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L72
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L72:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L72
            throw r5
        L75:
            r1 = 312(0x138, float:4.37E-43)
            if (r1 != r5) goto L90
            android.view.View$OnClickListener r6 = (android.view.View.OnClickListener) r6
            r4.f73954f0 = r6
            monitor-enter(r4)
            long r5 = r4.f74055k0     // Catch: java.lang.Throwable -> L8d
            r2 = 32
            long r5 = r5 | r2
            r4.f74055k0 = r5     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L8d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8d
            throw r5
        L90:
            r1 = 101(0x65, float:1.42E-43)
            if (r1 != r5) goto Lab
            java.lang.String r6 = (java.lang.String) r6
            r4.f73955g0 = r6
            monitor-enter(r4)
            long r5 = r4.f74055k0     // Catch: java.lang.Throwable -> La8
            r2 = 64
            long r5 = r5 | r2
            r4.f74055k0 = r5     // Catch: java.lang.Throwable -> La8
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La8
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        La8:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La8
            throw r5
        Lab:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto Lc6
            android.text.SpannableString r6 = (android.text.SpannableString) r6
            r4.f73950b0 = r6
            monitor-enter(r4)
            long r5 = r4.f74055k0     // Catch: java.lang.Throwable -> Lc3
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f74055k0 = r5     // Catch: java.lang.Throwable -> Lc3
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc3
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lc3:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc3
            throw r5
        Lc6:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r33 = this;
            r1 = r33
            monitor-enter(r33)
            long r2 = r1.f74055k0     // Catch: java.lang.Throwable -> L1b3
            r4 = 0
            r1.f74055k0 = r4     // Catch: java.lang.Throwable -> L1b3
            monitor-exit(r33)     // Catch: java.lang.Throwable -> L1b3
            boolean r0 = r1.f73952d0
            java.lang.Float r6 = r1.f73953e0
            java.lang.String r7 = r1.f73951c0
            int r8 = r1.f73956h0
            android.view.View$OnClickListener r9 = r1.f73954f0
            java.lang.String r10 = r1.f73955g0
            android.text.SpannableString r11 = r1.f73950b0
            r12 = 258(0x102, double:1.275E-321)
            long r14 = r2 & r12
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r14 == 0) goto L46
            if (r14 == 0) goto L2c
            if (r0 == 0) goto L29
            r16 = 4096(0x1000, double:2.0237E-320)
        L26:
            long r2 = r2 | r16
            goto L2c
        L29:
            r16 = 2048(0x800, double:1.012E-320)
            goto L26
        L2c:
            if (r0 == 0) goto L3c
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f74053i0
            android.content.res.Resources r0 = r0.getResources()
            r14 = 2131165700(0x7f070204, float:1.7945625E38)
        L37:
            float r0 = r0.getDimension(r14)
            goto L47
        L3c:
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f74053i0
            android.content.res.Resources r0 = r0.getResources()
            r14 = 2131166474(0x7f07050a, float:1.7947194E38)
            goto L37
        L46:
            r0 = 0
        L47:
            r16 = 260(0x104, double:1.285E-321)
            long r18 = r2 & r16
            int r14 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            r18 = 1
            r19 = 0
            if (r14 == 0) goto L68
            if (r6 != 0) goto L58
            r20 = r18
            goto L5a
        L58:
            r20 = r19
        L5a:
            if (r14 == 0) goto L6a
            if (r20 == 0) goto L64
            r21 = 262144(0x40000, double:1.295163E-318)
        L61:
            long r2 = r2 | r21
            goto L6a
        L64:
            r21 = 131072(0x20000, double:6.4758E-319)
            goto L61
        L68:
            r20 = r19
        L6a:
            r21 = 264(0x108, double:1.304E-321)
            long r23 = r2 & r21
            int r14 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            r23 = 8
            r24 = 0
            r25 = r4
            if (r14 == 0) goto La2
            com.apple.android.music.common.views.CustomTextView r4 = r1.f73948Z
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2132017740(0x7f14024c, float:1.9673767E38)
            r27 = r12
            java.lang.Object[] r12 = new java.lang.Object[]{r7}
            java.lang.String r4 = r4.getString(r5, r12)
            boolean r5 = android.text.TextUtils.isEmpty(r7)
            if (r14 == 0) goto L9a
            if (r5 == 0) goto L97
            r12 = 1024(0x400, double:5.06E-321)
        L95:
            long r2 = r2 | r12
            goto L9a
        L97:
            r12 = 512(0x200, double:2.53E-321)
            goto L95
        L9a:
            if (r5 == 0) goto L9f
            r5 = r23
            goto La8
        L9f:
            r5 = r19
            goto La8
        La2:
            r27 = r12
            r5 = r19
            r4 = r24
        La8:
            r12 = 288(0x120, double:1.423E-321)
            long r29 = r2 & r12
            int r14 = (r29 > r25 ? 1 : (r29 == r25 ? 0 : -1))
            if (r14 == 0) goto Lc7
            if (r9 != 0) goto Lb3
            goto Lb5
        Lb3:
            r18 = r19
        Lb5:
            if (r14 == 0) goto Lc3
            if (r18 == 0) goto Lbf
            r29 = 65536(0x10000, double:3.2379E-319)
        Lbc:
            long r2 = r2 | r29
            goto Lc3
        Lbf:
            r29 = 32768(0x8000, double:1.61895E-319)
            goto Lbc
        Lc3:
            if (r18 == 0) goto Lc7
            r9 = 2
            goto Lc9
        Lc7:
            r9 = r19
        Lc9:
            r29 = 320(0x140, double:1.58E-321)
            long r31 = r2 & r29
            int r14 = (r31 > r25 ? 1 : (r31 == r25 ? 0 : -1))
            if (r14 == 0) goto Le5
            boolean r18 = android.text.TextUtils.isEmpty(r10)
            if (r14 == 0) goto Le1
            if (r18 == 0) goto Lde
            r31 = 16384(0x4000, double:8.095E-320)
        Ldb:
            long r2 = r2 | r31
            goto Le1
        Lde:
            r31 = 8192(0x2000, double:4.0474E-320)
            goto Ldb
        Le1:
            if (r18 == 0) goto Le5
            r19 = r23
        Le5:
            r14 = r19
            r18 = 384(0x180, double:1.897E-321)
            long r18 = r2 & r18
            int r18 = (r18 > r25 ? 1 : (r18 == r25 ? 0 : -1))
            r31 = r12
            if (r18 == 0) goto L102
            com.apple.android.music.common.views.CustomTextView r12 = r1.f73949a0
            android.content.res.Resources r12 = r12.getResources()
            r13 = 2132017741(0x7f14024d, float:1.9673769E38)
            java.lang.Object[] r15 = new java.lang.Object[]{r11}
            java.lang.String r24 = r12.getString(r13, r15)
        L102:
            r12 = r24
            long r15 = r2 & r16
            int r13 = (r15 > r25 ? 1 : (r15 == r25 ? 0 : -1))
            if (r13 == 0) goto L120
            if (r20 == 0) goto L11b
            androidx.constraintlayout.widget.ConstraintLayout r6 = r1.f74053i0
            android.content.res.Resources r6 = r6.getResources()
            r15 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r6 = r6.getDimension(r15)
        L119:
            r15 = r6
            goto L121
        L11b:
            float r6 = r6.floatValue()
            goto L119
        L120:
            r15 = 0
        L121:
            long r16 = r2 & r29
            int r6 = (r16 > r25 ? 1 : (r16 == r25 ? 0 : -1))
            if (r6 == 0) goto L138
            q8.d7 r6 = r1.f73946X
            android.view.View r6 = r6.f30564d
            r6.setVisibility(r14)
            q8.d7 r6 = r1.f73946X
            r6.q0(r10)
            q8.d7 r6 = r1.f73946X
            r6.o0(r10)
        L138:
            r16 = 272(0x110, double:1.344E-321)
            long r16 = r2 & r16
            int r6 = (r16 > r25 ? 1 : (r16 == r25 ? 0 : -1))
            if (r6 == 0) goto L145
            q8.d7 r6 = r1.f73946X
            r6.p0(r8)
        L145:
            r16 = 256(0x100, double:1.265E-321)
            long r16 = r2 & r16
            int r6 = (r16 > r25 ? 1 : (r16 == r25 ? 0 : -1))
            if (r6 == 0) goto L15b
            q8.d7 r6 = r1.f73946X
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r6.r0(r8)
            androidx.appcompat.widget.LinearLayoutCompat r6 = r1.f73947Y
            U8.b r8 = r1.f74054j0
            r6.setOnClickListener(r8)
        L15b:
            long r16 = r2 & r31
            int r6 = (r16 > r25 ? 1 : (r16 == r25 ? 0 : -1))
            if (r6 == 0) goto L16c
            int r6 = androidx.databinding.ViewDataBinding.f30553L
            r8 = 16
            if (r6 < r8) goto L16c
            androidx.appcompat.widget.LinearLayoutCompat r6 = r1.f73947Y
            r6.setImportantForAccessibility(r9)
        L16c:
            long r8 = r2 & r21
            int r6 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
            r8 = 4
            if (r6 == 0) goto L186
            int r6 = androidx.databinding.ViewDataBinding.f30553L
            if (r6 < r8) goto L17c
            com.apple.android.music.common.views.CustomTextView r6 = r1.f73948Z
            r6.setContentDescription(r4)
        L17c:
            com.apple.android.music.common.views.CustomTextView r4 = r1.f73948Z
            I2.e.a(r4, r7)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f73948Z
            r4.setVisibility(r5)
        L186:
            if (r18 == 0) goto L196
            int r4 = androidx.databinding.ViewDataBinding.f30553L
            if (r4 < r8) goto L191
            com.apple.android.music.common.views.CustomTextView r4 = r1.f73949a0
            r4.setContentDescription(r12)
        L191:
            com.apple.android.music.common.views.CustomTextView r4 = r1.f73949a0
            I2.e.a(r4, r11)
        L196:
            if (r13 == 0) goto L1a2
            androidx.constraintlayout.widget.ConstraintLayout r4 = r1.f74053i0
            p338q8.I8.z(r4, r15)
            androidx.constraintlayout.widget.ConstraintLayout r4 = r1.f74053i0
            p338q8.I8.y(r4, r15)
        L1a2:
            long r2 = r2 & r27
            int r2 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
            if (r2 == 0) goto L1ad
            androidx.constraintlayout.widget.ConstraintLayout r2 = r1.f74053i0
            I2.f.c(r2, r0)
        L1ad:
            q8.d7 r0 = r1.f73946X
            r0.m()
            return
        L1b3:
            r0 = move-exception
            monitor-exit(r33)     // Catch: java.lang.Throwable -> L1b3
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f74055k0     // Catch: java.lang.Throwable -> Lc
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
            q8.d7 r4 = r4.f73946X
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
            r0 = 256(0x100, double:1.265E-321)
            r2.f74055k0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.d7 r0 = r2.f73946X
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
