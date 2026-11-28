package p338q8;

/* JADX INFO: renamed from: q8.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6224z2 extends p338q8.AbstractC6207y2 implements U8.b.a {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final U8.b f74021l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f74022m0;

    public C6224z2(androidx.databinding.f r12, android.view.View r13) {
            r11 = this;
            r0 = 4
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r12, r13, r0, r1, r1)
            r2 = 1
            r3 = r0[r2]
            r8 = r3
            com.apple.android.music.common.CustomImageView r8 = (com.apple.android.music.common.CustomImageView) r8
            r3 = 2
            r3 = r0[r3]
            r9 = r3
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r3 = 0
            r3 = r0[r3]
            r6 = r3
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            r3 = 3
            r0 = r0[r3]
            r10 = r0
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r4 = r11
            r7 = r12
            r5 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r11 = -1
            r4.f74022m0 = r11
            com.apple.android.music.common.CustomImageView r11 = r4.f73897X
            r11.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r11 = r4.f73898Y
            r11.setTag(r1)
            androidx.constraintlayout.widget.ConstraintLayout r11 = r4.f73899Z
            r11.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r11 = r4.f73900a0
            r11.setTag(r1)
            r11 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r11, r4)
            U8.b r11 = new U8.b
            r11.<init>(r4, r2)
            r4.f74021l0 = r11
            r4.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // U8.b.a
    public final void a(android.view.View r1, int r2) {
            r0 = this;
            android.view.View$OnClickListener r0 = r0.f73910k0
            if (r0 == 0) goto L7
            r0.onClick(r1)
        L7:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 186(0xba, float:2.6E-43)
            if (r1 != r5) goto L20
            java.lang.Float r6 = (java.lang.Float) r6
            float r5 = r6.floatValue()
            r4.f73905f0 = r5
            monitor-enter(r4)
            long r5 = r4.f74022m0     // Catch: java.lang.Throwable -> L1d
            r2 = 1
            long r5 = r5 | r2
            r4.f74022m0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 207(0xcf, float:2.9E-43)
            if (r1 != r5) goto L3f
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f73909j0 = r5
            monitor-enter(r4)
            long r5 = r4.f74022m0     // Catch: java.lang.Throwable -> L3c
            r2 = 2
            long r5 = r5 | r2
            r4.f74022m0 = r5     // Catch: java.lang.Throwable -> L3c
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
            r4.f73901b0 = r6
            monitor-enter(r4)
            long r5 = r4.f74022m0     // Catch: java.lang.Throwable -> L57
            r2 = 4
            long r5 = r5 | r2
            r4.f74022m0 = r5     // Catch: java.lang.Throwable -> L57
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L57
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L57:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L57
            throw r5
        L5a:
            r1 = 141(0x8d, float:1.98E-43)
            if (r1 != r5) goto L75
            java.lang.String r6 = (java.lang.String) r6
            r4.f73908i0 = r6
            monitor-enter(r4)
            long r5 = r4.f74022m0     // Catch: java.lang.Throwable -> L72
            r2 = 8
            long r5 = r5 | r2
            r4.f74022m0 = r5     // Catch: java.lang.Throwable -> L72
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L72
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L72:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L72
            throw r5
        L75:
            r1 = 323(0x143, float:4.53E-43)
            if (r1 != r5) goto L90
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f73903d0 = r6
            monitor-enter(r4)
            long r5 = r4.f74022m0     // Catch: java.lang.Throwable -> L8d
            r2 = 16
            long r5 = r5 | r2
            r4.f74022m0 = r5     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L8d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8d
            throw r5
        L90:
            r1 = 26
            if (r1 != r5) goto Lab
            java.lang.String r6 = (java.lang.String) r6
            r4.f73902c0 = r6
            monitor-enter(r4)
            long r5 = r4.f74022m0     // Catch: java.lang.Throwable -> La8
            r2 = 32
            long r5 = r5 | r2
            r4.f74022m0 = r5     // Catch: java.lang.Throwable -> La8
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La8
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        La8:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La8
            throw r5
        Lab:
            r1 = 312(0x138, float:4.37E-43)
            if (r1 != r5) goto Lc6
            android.view.View$OnClickListener r6 = (android.view.View.OnClickListener) r6
            r4.f73910k0 = r6
            monitor-enter(r4)
            long r5 = r4.f74022m0     // Catch: java.lang.Throwable -> Lc3
            r2 = 64
            long r5 = r5 | r2
            r4.f74022m0 = r5     // Catch: java.lang.Throwable -> Lc3
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc3
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lc3:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc3
            throw r5
        Lc6:
            r1 = 28
            if (r1 != r5) goto Le1
            com.apple.android.music.i0 r6 = (com.apple.android.music.EnumC3607i0) r6
            r4.f73904e0 = r6
            monitor-enter(r4)
            long r5 = r4.f74022m0     // Catch: java.lang.Throwable -> Lde
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f74022m0 = r5     // Catch: java.lang.Throwable -> Lde
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lde
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lde:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lde
            throw r5
        Le1:
            r1 = 131(0x83, float:1.84E-43)
            if (r1 != r5) goto Lfc
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f73906g0 = r6
            monitor-enter(r4)
            long r5 = r4.f74022m0     // Catch: java.lang.Throwable -> Lf9
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f74022m0 = r5     // Catch: java.lang.Throwable -> Lf9
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lf9
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lf9:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lf9
            throw r5
        Lfc:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L117
            android.text.SpannableString r6 = (android.text.SpannableString) r6
            r4.f73907h0 = r6
            monitor-enter(r4)
            long r5 = r4.f74022m0     // Catch: java.lang.Throwable -> L114
            r2 = 512(0x200, double:2.53E-321)
            long r5 = r5 | r2
            r4.f74022m0 = r5     // Catch: java.lang.Throwable -> L114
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
            r34 = this;
            r1 = r34
            monitor-enter(r34)
            long r2 = r1.f74022m0     // Catch: java.lang.Throwable -> L168
            r4 = 0
            r1.f74022m0 = r4     // Catch: java.lang.Throwable -> L168
            monitor-exit(r34)     // Catch: java.lang.Throwable -> L168
            float r0 = r1.f73905f0
            boolean r6 = r1.f73909j0
            java.lang.String r9 = r1.f73901b0
            java.lang.String r7 = r1.f73908i0
            java.lang.Integer r15 = r1.f73903d0
            java.lang.String r8 = r1.f73902c0
            com.apple.android.music.i0 r14 = r1.f73904e0
            java.lang.Integer r10 = r1.f73906g0
            android.text.SpannableString r11 = r1.f73907h0
            r18 = 1026(0x402, double:5.07E-321)
            long r12 = r2 & r18
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r12 == 0) goto L4c
            if (r12 == 0) goto L32
            if (r6 == 0) goto L2e
            r16 = 65536(0x10000, double:3.2379E-319)
        L2b:
            long r2 = r2 | r16
            goto L32
        L2e:
            r16 = 32768(0x8000, double:1.61895E-319)
            goto L2b
        L32:
            if (r6 == 0) goto L42
            androidx.constraintlayout.widget.ConstraintLayout r6 = r1.f73899Z
            android.content.res.Resources r6 = r6.getResources()
            r12 = 2131165700(0x7f070204, float:1.7945625E38)
        L3d:
            float r6 = r6.getDimension(r12)
            goto L4d
        L42:
            androidx.constraintlayout.widget.ConstraintLayout r6 = r1.f73899Z
            android.content.res.Resources r6 = r6.getResources()
            r12 = 2131166474(0x7f07050a, float:1.7947194E38)
            goto L3d
        L4c:
            r6 = 0
        L4d:
            r16 = 1428(0x594, double:7.055E-321)
            long r20 = r2 & r16
            int r12 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            r20 = 1152(0x480, double:5.69E-321)
            r22 = 0
            if (r12 == 0) goto L7c
            long r23 = r2 & r20
            int r12 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            r23 = r4
            if (r12 == 0) goto L75
            com.apple.android.music.i0 r4 = com.apple.android.music.EnumC3607i0.CIRCLE
            if (r14 != r4) goto L67
            r4 = 1
            goto L69
        L67:
            r4 = r22
        L69:
            if (r12 == 0) goto L77
            if (r4 == 0) goto L72
            r25 = 4096(0x1000, double:2.0237E-320)
        L6f:
            long r2 = r2 | r25
            goto L77
        L72:
            r25 = 2048(0x800, double:1.012E-320)
            goto L6f
        L75:
            r4 = r22
        L77:
            int r5 = androidx.databinding.ViewDataBinding.e0(r10)
            goto L81
        L7c:
            r23 = r4
            r4 = r22
            r5 = r4
        L81:
            r25 = 1032(0x408, double:5.1E-321)
            long r27 = r2 & r25
            int r10 = (r27 > r23 ? 1 : (r27 == r23 ? 0 : -1))
            if (r10 == 0) goto Lb5
            com.apple.android.music.common.views.CustomTextView r12 = r1.f73898Y
            android.content.res.Resources r12 = r12.getResources()
            r13 = 2132017740(0x7f14024c, float:1.9673767E38)
            r29 = r2
            java.lang.Object[] r2 = new java.lang.Object[]{r7}
            java.lang.String r2 = r12.getString(r13, r2)
            boolean r3 = android.text.TextUtils.isEmpty(r7)
            if (r10 == 0) goto Lac
            if (r3 == 0) goto La9
            r12 = 16384(0x4000, double:8.095E-320)
        La6:
            long r12 = r29 | r12
            goto Lae
        La9:
            r12 = 8192(0x2000, double:4.0474E-320)
            goto La6
        Lac:
            r12 = r29
        Lae:
            if (r3 == 0) goto Lb2
            r22 = 8
        Lb2:
            r10 = r2
            r2 = r12
            goto Lb8
        Lb5:
            r29 = r2
            r10 = 0
        Lb8:
            r12 = 1056(0x420, double:5.217E-321)
            long r12 = r12 & r2
            int r12 = (r12 > r23 ? 1 : (r12 == r23 ? 0 : -1))
            r29 = 1536(0x600, double:7.59E-321)
            long r29 = r2 & r29
            int r29 = (r29 > r23 ? 1 : (r29 == r23 ? 0 : -1))
            if (r29 == 0) goto Ld9
            com.apple.android.music.common.views.CustomTextView r13 = r1.f73900a0
            android.content.res.Resources r13 = r13.getResources()
            r30 = r2
            r2 = 2132017741(0x7f14024d, float:1.9673769E38)
            java.lang.Object[] r3 = new java.lang.Object[]{r11}
            java.lang.String r2 = r13.getString(r2, r3)
            goto Ldc
        Ld9:
            r30 = r2
            r2 = 0
        Ldc:
            r32 = 1025(0x401, double:5.064E-321)
            long r32 = r30 & r32
            int r3 = (r32 > r23 ? 1 : (r32 == r23 ? 0 : -1))
            if (r3 == 0) goto Le9
            com.apple.android.music.common.CustomImageView r3 = r1.f73897X
            r3.setAspectRatio(r0)
        Le9:
            long r20 = r30 & r20
            int r0 = (r20 > r23 ? 1 : (r20 == r23 ? 0 : -1))
            if (r0 == 0) goto Lf4
            com.apple.android.music.common.CustomImageView r0 = r1.f73897X
            r0.setCircularImage(r4)
        Lf4:
            if (r12 == 0) goto Lfb
            com.apple.android.music.common.CustomImageView r0 = r1.f73897X
            r0.setBackgroundColor(r8)
        Lfb:
            long r3 = r30 & r16
            int r0 = (r3 > r23 ? 1 : (r3 == r23 ? 0 : -1))
            if (r0 == 0) goto L11d
            androidx.databinding.f r0 = r1.f30570k
            q8.w0 r0 = (p338q8.InterfaceC6171w0) r0
            com.apple.android.music.common.CustomImageView r8 = r1.f73897X
            r12 = 0
            r13 = 0
            r27 = r10
            r10 = 0
            r3 = r11
            r11 = 0
            r17 = 0
            r4 = r7
            r7 = r0
            r0 = r4
            r16 = r5
            r4 = r22
            r5 = r27
            p338q8.G0.n(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            goto L122
        L11d:
            r0 = r7
            r5 = r10
            r3 = r11
            r4 = r22
        L122:
            long r7 = r30 & r25
            int r7 = (r7 > r23 ? 1 : (r7 == r23 ? 0 : -1))
            r8 = 4
            if (r7 == 0) goto L13c
            int r7 = androidx.databinding.ViewDataBinding.f30553L
            if (r7 < r8) goto L132
            com.apple.android.music.common.views.CustomTextView r7 = r1.f73898Y
            r7.setContentDescription(r5)
        L132:
            com.apple.android.music.common.views.CustomTextView r5 = r1.f73898Y
            I2.e.a(r5, r0)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73898Y
            r0.setVisibility(r4)
        L13c:
            r4 = 1024(0x400, double:5.06E-321)
            long r4 = r30 & r4
            int r0 = (r4 > r23 ? 1 : (r4 == r23 ? 0 : -1))
            if (r0 == 0) goto L14b
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f73899Z
            U8.b r4 = r1.f74021l0
            r0.setOnClickListener(r4)
        L14b:
            long r4 = r30 & r18
            int r0 = (r4 > r23 ? 1 : (r4 == r23 ? 0 : -1))
            if (r0 == 0) goto L157
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f73899Z
            r4 = 0
            p338q8.G0.A(r0, r4, r6)
        L157:
            if (r29 == 0) goto L167
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            if (r0 < r8) goto L162
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73900a0
            r0.setContentDescription(r2)
        L162:
            com.apple.android.music.common.views.CustomTextView r0 = r1.f73900a0
            I2.e.a(r0, r3)
        L167:
            return
        L168:
            r0 = move-exception
            monitor-exit(r34)     // Catch: java.lang.Throwable -> L168
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f74022m0     // Catch: java.lang.Throwable -> Lc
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
            r2.f74022m0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
