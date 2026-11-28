package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ed extends p338q8.Dd implements U8.d.a {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final android.util.SparseIntArray f69879p0 = null;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final U8.d f69880n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public long f69881o0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Ed.f69879p0 = r0
            r1 = 2131362106(0x7f0a013a, float:1.8343983E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131362128(0x7f0a0150, float:1.8344028E38)
            r2 = 8
            r0.put(r1, r2)
            return
    }

    public Ed(androidx.databinding.f r14, android.view.View r15) {
            r13 = this;
            android.util.SparseIntArray r0 = p338q8.Ed.f69879p0
            r1 = 9
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r14, r15, r1, r2, r0)
            r1 = 7
            r1 = r0[r1]
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            r1 = 8
            r1 = r0[r1]
            androidx.constraintlayout.widget.Barrier r1 = (androidx.constraintlayout.widget.Barrier) r1
            r1 = 1
            r1 = r0[r1]
            r6 = r1
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            r1 = 6
            r1 = r0[r1]
            r7 = r1
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r1 = 5
            r1 = r0[r1]
            r8 = r1
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r1 = 4
            r1 = r0[r1]
            r9 = r1
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r1 = 3
            r1 = r0[r1]
            r10 = r1
            com.apple.android.music.common.CustomImageView r10 = (com.apple.android.music.common.CustomImageView) r10
            r1 = 2
            r1 = r0[r1]
            r11 = r1
            com.apple.android.music.common.views.Monogram r11 = (com.apple.android.music.common.views.Monogram) r11
            r1 = 0
            r0 = r0[r1]
            r12 = r0
            androidx.constraintlayout.widget.ConstraintLayout r12 = (androidx.constraintlayout.widget.ConstraintLayout) r12
            r3 = r13
            r4 = r14
            r5 = r15
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13 = -1
            r3.f69881o0 = r13
            com.apple.android.music.common.CustomImageView r13 = r3.f69800X
            r13.setTag(r2)
            android.widget.ImageView r13 = r3.f69801Y
            r13.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r13 = r3.f69802Z
            r13.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r13 = r3.f69803a0
            r13.setTag(r2)
            com.apple.android.music.common.CustomImageView r13 = r3.f69804b0
            r13.setTag(r2)
            com.apple.android.music.common.views.Monogram r13 = r3.f69805c0
            r13.setTag(r2)
            androidx.constraintlayout.widget.ConstraintLayout r13 = r3.f69806d0
            r13.setTag(r2)
            r13 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r13, r3)
            U8.d r13 = new U8.d
            r13.<init>(r3)
            r3.f69880n0 = r13
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // U8.d.a
    public final boolean h(android.view.View r2, android.view.MotionEvent r3) {
            r1 = this;
            com.apple.android.music.player.e1 r1 = r1.f69808f0
            if (r1 == 0) goto L22
            androidx.recyclerview.widget.p r0 = r1.f46402W
            if (r0 != 0) goto L9
            goto L22
        L9:
            int r3 = r3.getActionMasked()
            if (r3 != 0) goto L22
            androidx.recyclerview.widget.p r3 = r1.f46402W
            androidx.recyclerview.widget.RecyclerView r1 = r1.f46400U
            android.view.View r2 = r1.F(r2)
            if (r2 != 0) goto L1b
            r1 = 0
            goto L1f
        L1b:
            androidx.recyclerview.widget.RecyclerView$D r1 = r1.N(r2)
        L1f:
            r3.t(r1)
        L22:
            r1 = 0
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 223(0xdf, float:3.12E-43)
            r1 = 1
            if (r0 != r5) goto Lf
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.q0(r5)
            return r1
        Lf:
            r0 = 350(0x15e, float:4.9E-43)
            if (r0 != r5) goto L19
            z3.w r6 = (p509z3.C7059w) r6
            r4.s0(r6)
            return r1
        L19:
            r0 = 26
            if (r0 != r5) goto L23
            java.lang.String r6 = (java.lang.String) r6
            r4.setArtworkBGColor(r6)
            return r1
        L23:
            r0 = 29
            if (r0 != r5) goto L2d
            java.lang.String r6 = (java.lang.String) r6
            r4.setArtworkUrl(r6)
            return r1
        L2d:
            r0 = 336(0x150, float:4.71E-43)
            if (r0 != r5) goto L37
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            return r1
        L37:
            r0 = 121(0x79, float:1.7E-43)
            if (r0 != r5) goto L45
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.setEditable(r5)
            return r1
        L45:
            r0 = 43
            if (r0 != r5) goto L4f
            java.lang.String r6 = (java.lang.String) r6
            r4.o0(r6)
            return r1
        L4f:
            r0 = 342(0x156, float:4.79E-43)
            if (r0 != r5) goto L59
            java.lang.String r6 = (java.lang.String) r6
            r4.r0(r6)
            return r1
        L59:
            r0 = 213(0xd5, float:2.98E-43)
            if (r0 != r5) goto L78
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f69813k0 = r5
            monitor-enter(r4)
            long r5 = r4.f69881o0     // Catch: java.lang.Throwable -> L75
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f69881o0 = r5     // Catch: java.lang.Throwable -> L75
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L75
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L75:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L75
            throw r5
        L78:
            r0 = 95
            if (r0 != r5) goto L82
            com.apple.android.music.player.e1 r6 = (com.apple.android.music.player.e1) r6
            r4.p0(r6)
            return r1
        L82:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r41 = this;
            r1 = r41
            monitor-enter(r41)
            long r2 = r1.f69881o0     // Catch: java.lang.Throwable -> L1f4
            r4 = 0
            r1.f69881o0 = r4     // Catch: java.lang.Throwable -> L1f4
            monitor-exit(r41)     // Catch: java.lang.Throwable -> L1f4
            boolean r0 = r1.f69815m0
            z3.w r6 = r1.f69807e0
            java.lang.String r7 = r1.f69812j0
            java.lang.String r10 = r1.f69810h0
            boolean r8 = r1.f69809g0
            java.lang.String r9 = r1.f69811i0
            java.lang.String r11 = r1.f69814l0
            boolean r12 = r1.f69813k0
            r19 = 1027(0x403, double:5.074E-321)
            long r13 = r2 & r19
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r21 = 1026(0x402, double:5.07E-321)
            if (r13 == 0) goto L59
            if (r6 == 0) goto L29
            z3.y r6 = r6.f86992d
            goto L2a
        L29:
            r6 = 0
        L2a:
            if (r6 == 0) goto L2f
            java.lang.CharSequence r13 = r6.f87169a
            goto L30
        L2f:
            r13 = 0
        L30:
            long r15 = r2 & r21
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r23 = r4
            if (r15 == 0) goto L4a
            android.widget.ImageView r4 = r1.f69801Y
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2132017722(0x7f14023a, float:1.967373E38)
            java.lang.Object[] r14 = new java.lang.Object[]{r13}
            java.lang.String r4 = r4.getString(r5, r14)
            goto L4b
        L4a:
            r4 = 0
        L4b:
            if (r15 == 0) goto L55
            if (r6 == 0) goto L55
            java.lang.CharSequence r14 = r6.f87170b
            r6 = r4
            r5 = r13
            r4 = r14
            goto L5e
        L55:
            r6 = r4
            r5 = r13
            r4 = 0
            goto L5e
        L59:
            r23 = r4
            r4 = 0
            r5 = 0
            r6 = 0
        L5e:
            r25 = 1056(0x420, double:5.217E-321)
            long r13 = r2 & r25
            int r13 = (r13 > r23 ? 1 : (r13 == r23 ? 0 : -1))
            r15 = 0
            if (r13 == 0) goto L78
            if (r13 == 0) goto L73
            if (r8 == 0) goto L70
            r16 = 4096(0x1000, double:2.0237E-320)
        L6d:
            long r2 = r2 | r16
            goto L73
        L70:
            r16 = 2048(0x800, double:1.012E-320)
            goto L6d
        L73:
            if (r8 == 0) goto L76
            goto L78
        L76:
            r8 = 4
            goto L79
        L78:
            r8 = r15
        L79:
            r16 = 1216(0x4c0, double:6.01E-321)
            long r27 = r2 & r16
            int r13 = (r27 > r23 ? 1 : (r27 == r23 ? 0 : -1))
            r27 = 65536(0x10000, double:3.2379E-319)
            r18 = 1
            r29 = 8
            r30 = 1088(0x440, double:5.375E-321)
            if (r13 == 0) goto Lbc
            if (r9 != 0) goto L8f
            r32 = r18
            goto L91
        L8f:
            r32 = r15
        L91:
            if (r13 == 0) goto L9d
            if (r32 == 0) goto L98
            long r2 = r2 | r27
            goto L9d
        L98:
            r33 = 32768(0x8000, double:1.61895E-319)
            long r2 = r2 | r33
        L9d:
            long r33 = r2 & r30
            int r13 = (r33 > r23 ? 1 : (r33 == r23 ? 0 : -1))
            if (r13 == 0) goto Laf
            if (r32 == 0) goto Lab
            r33 = 1048576(0x100000, double:5.180654E-318)
        La8:
            long r2 = r2 | r33
            goto Laf
        Lab:
            r33 = 524288(0x80000, double:2.590327E-318)
            goto La8
        Laf:
            long r33 = r2 & r30
            int r13 = (r33 > r23 ? 1 : (r33 == r23 ? 0 : -1))
            if (r13 == 0) goto Lba
            if (r32 == 0) goto Lba
            r13 = r29
            goto Lbf
        Lba:
            r13 = r15
            goto Lbf
        Lbc:
            r13 = r15
            r32 = r13
        Lbf:
            r33 = 1280(0x500, double:6.324E-321)
            long r35 = r2 & r33
            int r35 = (r35 > r23 ? 1 : (r35 == r23 ? 0 : -1))
            if (r35 == 0) goto Le5
            if (r35 == 0) goto Ld3
            if (r12 == 0) goto Ld0
            r35 = 16384(0x4000, double:8.095E-320)
        Lcd:
            long r2 = r2 | r35
            goto Ld3
        Ld0:
            r35 = 8192(0x2000, double:4.0474E-320)
            goto Lcd
        Ld3:
            if (r12 == 0) goto Ldf
            androidx.constraintlayout.widget.ConstraintLayout r12 = r1.f69806d0
            r14 = 2131099708(0x7f06003c, float:1.7811777E38)
        Lda:
            int r12 = androidx.databinding.ViewDataBinding.p(r12, r14)
            goto Le6
        Ldf:
            androidx.constraintlayout.widget.ConstraintLayout r12 = r1.f69806d0
            r14 = 2131100649(0x7f0603e9, float:1.7813685E38)
            goto Lda
        Le5:
            r12 = r15
        Le6:
            long r27 = r2 & r27
            int r14 = (r27 > r23 ? 1 : (r27 == r23 ? 0 : -1))
            if (r14 == 0) goto L104
            if (r11 != 0) goto Lef
            goto Lf1
        Lef:
            r18 = r15
        Lf1:
            if (r14 == 0) goto Lff
            if (r18 == 0) goto Lfb
            r27 = 262144(0x40000, double:1.295163E-318)
        Lf8:
            long r2 = r2 | r27
            goto Lff
        Lfb:
            r27 = 131072(0x20000, double:6.4758E-319)
            goto Lf8
        Lff:
            if (r18 == 0) goto L104
            r14 = r29
            goto L105
        L104:
            r14 = r15
        L105:
            long r16 = r2 & r16
            int r27 = (r16 > r23 ? 1 : (r16 == r23 ? 0 : -1))
            if (r27 == 0) goto L111
            if (r32 == 0) goto L10f
            r15 = r14
            goto L111
        L10f:
            r15 = r29
        L111:
            r16 = 1028(0x404, double:5.08E-321)
            long r16 = r2 & r16
            int r14 = (r16 > r23 ? 1 : (r16 == r23 ? 0 : -1))
            if (r14 == 0) goto L11e
            com.apple.android.music.common.CustomImageView r14 = r1.f69800X
            r14.setBackgroundColor(r7)
        L11e:
            r16 = 1032(0x408, double:5.1E-321)
            long r16 = r2 & r16
            int r7 = (r16 > r23 ? 1 : (r16 == r23 ? 0 : -1))
            if (r7 == 0) goto L159
            androidx.databinding.f r7 = r1.f30570k
            q8.w0 r7 = (p338q8.InterfaceC6171w0) r7
            r14 = r9
            com.apple.android.music.common.CustomImageView r9 = r1.f69800X
            r16 = r15
            r15 = 0
            r17 = r16
            r16 = 0
            r18 = r11
            r11 = 0
            r28 = r12
            r12 = 0
            r29 = r13
            r13 = 0
            r32 = r14
            r14 = 0
            r36 = r17
            r17 = 0
            r37 = r18
            r18 = 0
            r39 = r28
            r38 = r29
            r40 = r36
            r28 = r2
            r3 = r8
            r2 = 4
            r8 = r7
            r7 = r37
            p338q8.G0.m(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            goto L166
        L159:
            r28 = r2
            r3 = r8
            r32 = r9
            r7 = r11
            r39 = r12
            r38 = r13
            r40 = r15
            r2 = 4
        L166:
            long r8 = r28 & r21
            int r8 = (r8 > r23 ? 1 : (r8 == r23 ? 0 : -1))
            if (r8 == 0) goto L17f
            int r8 = androidx.databinding.ViewDataBinding.f30553L
            if (r8 < r2) goto L175
            android.widget.ImageView r2 = r1.f69801Y
            r2.setContentDescription(r6)
        L175:
            com.apple.android.music.common.views.CustomTextView r2 = r1.f69802Z
            I2.e.a(r2, r4)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f69803a0
            I2.e.a(r2, r5)
        L17f:
            long r8 = r28 & r25
            int r2 = (r8 > r23 ? 1 : (r8 == r23 ? 0 : -1))
            if (r2 == 0) goto L18a
            android.widget.ImageView r2 = r1.f69801Y
            r2.setVisibility(r3)
        L18a:
            r2 = 1024(0x400, double:5.06E-321)
            long r2 = r28 & r2
            int r2 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r2 == 0) goto L199
            android.widget.ImageView r2 = r1.f69801Y
            U8.d r3 = r1.f69880n0
            r2.setOnTouchListener(r3)
        L199:
            long r2 = r28 & r19
            int r2 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r2 == 0) goto L1a4
            com.apple.android.music.common.views.CustomTextView r2 = r1.f69803a0
            p338q8.T1.b(r2, r0, r5)
        L1a4:
            long r2 = r28 & r30
            int r0 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r0 == 0) goto L1cb
            com.apple.android.music.common.CustomImageView r0 = r1.f69804b0
            r15 = r38
            r0.setVisibility(r15)
            androidx.databinding.f r0 = r1.f30570k
            r11 = r0
            q8.w0 r11 = (p338q8.InterfaceC6171w0) r11
            com.apple.android.music.common.CustomImageView r12 = r1.f69804b0
            j7.a r17 = p199j7.a.SQUARE_CENTER_CROP
            com.apple.android.music.i0 r18 = com.apple.android.music.EnumC3607i0.CIRCLE
            r16 = 0
            r19 = 0
            r14 = 0
            r15 = 0
            r20 = 37
            r21 = 0
            r13 = r32
            p338q8.G0.n(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
        L1cb:
            if (r27 == 0) goto L1d4
            com.apple.android.music.common.views.Monogram r0 = r1.f69805c0
            r15 = r40
            r0.setVisibility(r15)
        L1d4:
            r2 = 1152(0x480, double:5.69E-321)
            long r2 = r28 & r2
            int r0 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r0 == 0) goto L1e1
            com.apple.android.music.common.views.Monogram r0 = r1.f69805c0
            r0.setUserName(r7)
        L1e1:
            long r2 = r28 & r33
            int r0 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r0 == 0) goto L1f3
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f69806d0
            android.graphics.drawable.ColorDrawable r1 = new android.graphics.drawable.ColorDrawable
            r15 = r39
            r1.<init>(r15)
            r0.setBackground(r1)
        L1f3:
            return
        L1f4:
            r0 = move-exception
            monitor-exit(r41)     // Catch: java.lang.Throwable -> L1f4
            throw r0
    }

    @Override // p338q8.Dd
    public final void o0(java.lang.String r5) {
            r4 = this;
            r4.f69811i0 = r5
            monitor-enter(r4)
            long r0 = r4.f69881o0     // Catch: java.lang.Throwable -> L14
            r2 = 64
            long r0 = r0 | r2
            r4.f69881o0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 43
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Dd
    public final void p0(com.apple.android.music.player.e1 r5) {
            r4 = this;
            r4.f69808f0 = r5
            monitor-enter(r4)
            long r0 = r4.f69881o0     // Catch: java.lang.Throwable -> L14
            r2 = 512(0x200, double:2.53E-321)
            long r0 = r0 | r2
            r4.f69881o0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 95
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Dd
    public final void q0(boolean r5) {
            r4 = this;
            r4.f69815m0 = r5
            monitor-enter(r4)
            long r0 = r4.f69881o0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f69881o0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 223(0xdf, float:3.12E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Dd
    public final void r0(java.lang.String r5) {
            r4 = this;
            r4.f69814l0 = r5
            monitor-enter(r4)
            long r0 = r4.f69881o0     // Catch: java.lang.Throwable -> L14
            r2 = 128(0x80, double:6.3E-322)
            long r0 = r0 | r2
            r4.f69881o0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 342(0x156, float:4.79E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Dd
    public final void s0(p509z3.C7059w r5) {
            r4 = this;
            r4.f69807e0 = r5
            monitor-enter(r4)
            long r0 = r4.f69881o0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f69881o0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 350(0x15e, float:4.9E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Dd
    public final void setArtworkBGColor(java.lang.String r5) {
            r4 = this;
            r4.f69812j0 = r5
            monitor-enter(r4)
            long r0 = r4.f69881o0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f69881o0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 26
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Dd
    public final void setArtworkUrl(java.lang.String r5) {
            r4 = this;
            r4.f69810h0 = r5
            monitor-enter(r4)
            long r0 = r4.f69881o0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f69881o0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 29
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Dd
    public final void setEditable(boolean r5) {
            r4 = this;
            r4.f69809g0 = r5
            monitor-enter(r4)
            long r0 = r4.f69881o0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f69881o0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 121(0x79, float:1.7E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f69881o0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 1024(0x400, double:5.06E-321)
            r2.f69881o0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
