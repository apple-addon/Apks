package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T6 extends p338q8.S6 implements U8.b.a {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final U8.b f71172e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f71173f0;

    public T6(androidx.databinding.f r10, android.view.View r11) {
            r9 = this;
            r0 = 3
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r10, r11, r0, r1, r1)
            r2 = 2
            r2 = r0[r2]
            r6 = r2
            com.apple.android.music.common.views.AutosizeTextView r6 = (com.apple.android.music.common.views.AutosizeTextView) r6
            r2 = 1
            r3 = r0[r2]
            r7 = r3
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r3 = 0
            r0 = r0[r3]
            r8 = r0
            android.widget.LinearLayout r8 = (android.widget.LinearLayout) r8
            r3 = r9
            r4 = r10
            r5 = r11
            r3.<init>(r4, r5, r6, r7, r8)
            r9 = -1
            r3.f71173f0 = r9
            com.apple.android.music.common.views.AutosizeTextView r9 = r3.f71076X
            r9.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r9 = r3.f71077Y
            r9.setTag(r1)
            android.widget.LinearLayout r9 = r3.f71078Z
            r9.setTag(r1)
            r9 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r9, r3)
            U8.b r9 = new U8.b
            r9.<init>(r3, r2)
            r3.f71172e0 = r9
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L37
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f71173f0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f71173f0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f71173f0     // Catch: java.lang.Throwable -> L23
            r0 = 64
            long r4 = r4 | r0
            r2.f71173f0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 423(0x1a7, float:5.93E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f71173f0     // Catch: java.lang.Throwable -> L34
            r0 = 128(0x80, double:6.3E-322)
            long r4 = r4 | r0
            r2.f71173f0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r1, int r2) {
            r0 = this;
            com.apple.android.music.common.R0 r2 = r0.f71080b0
            com.apple.android.music.model.CollectionItemView r0 = r0.f71079a0
            if (r2 == 0) goto L9
            r2.x(r1, r0)
        L9:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 336(0x150, float:4.71E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            return r1
        Lb:
            r0 = 92
            if (r0 != r3) goto L15
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r2.p0(r4)
            return r1
        L15:
            r0 = 250(0xfa, float:3.5E-43)
            if (r0 != r3) goto L1f
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r4.getClass()
            return r1
        L1f:
            r0 = 37
            if (r0 != r3) goto L2d
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.o0(r3)
            return r1
        L2d:
            r0 = 95
            if (r0 != r3) goto L37
            com.apple.android.music.common.R0 r4 = (com.apple.android.music.common.R0) r4
            r2.q0(r4)
            return r1
        L37:
            r0 = 280(0x118, float:3.92E-43)
            if (r0 != r3) goto L45
            java.lang.Float r4 = (java.lang.Float) r4
            float r3 = r4.floatValue()
            r2.r0(r3)
            return r1
        L45:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r30 = this;
            r1 = r30
            monitor-enter(r30)
            long r2 = r1.f71173f0     // Catch: java.lang.Throwable -> L184
            r4 = 0
            r1.f71173f0 = r4     // Catch: java.lang.Throwable -> L184
            monitor-exit(r30)     // Catch: java.lang.Throwable -> L184
            com.apple.android.music.model.CollectionItemView r0 = r1.f71079a0
            int r6 = r1.f71082d0
            float r7 = r1.f71081c0
            r8 = 449(0x1c1, double:2.22E-321)
            long r8 = r8 & r2
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r10 = 321(0x141, double:1.586E-321)
            r12 = 257(0x101, double:1.27E-321)
            r14 = 385(0x181, double:1.9E-321)
            r16 = 1
            r17 = 0
            if (r8 == 0) goto La3
            long r18 = r2 & r14
            int r8 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            if (r8 == 0) goto L43
            if (r0 == 0) goto L2e
            java.lang.String r18 = r0.getSubTitle()
            goto L30
        L2e:
            r18 = r17
        L30:
            if (r18 != 0) goto L35
            r19 = r16
            goto L37
        L35:
            r19 = 0
        L37:
            if (r8 == 0) goto L47
            if (r19 == 0) goto L40
            r20 = 4096(0x1000, double:2.0237E-320)
        L3d:
            long r2 = r2 | r20
            goto L47
        L40:
            r20 = 2048(0x800, double:1.012E-320)
            goto L3d
        L43:
            r18 = r17
            r19 = 0
        L47:
            long r20 = r2 & r12
            int r8 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            r20 = 8
            if (r8 == 0) goto L5c
            int r8 = p338q8.I8.f70159b
            if (r0 == 0) goto L5c
            java.lang.String r8 = r0.getSubTitle()
            if (r8 != 0) goto L5c
            r8 = r20
            goto L5d
        L5c:
            r8 = 0
        L5d:
            long r21 = r2 & r10
            int r21 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r21 == 0) goto L9c
            if (r0 == 0) goto L6c
            java.lang.String r0 = r0.getTitle()
        L69:
            r22 = r4
            goto L6f
        L6c:
            r0 = r17
            goto L69
        L6f:
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71077Y
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2132017741(0x7f14024d, float:1.9673769E38)
            java.lang.Object[] r9 = new java.lang.Object[]{r0}
            java.lang.String r4 = r4.getString(r5, r9)
            if (r0 != 0) goto L85
            r5 = r16
            goto L86
        L85:
            r5 = 0
        L86:
            if (r21 == 0) goto L94
            if (r5 == 0) goto L90
            r24 = 65536(0x10000, double:3.2379E-319)
        L8d:
            long r2 = r2 | r24
            goto L94
        L90:
            r24 = 32768(0x8000, double:1.61895E-319)
            goto L8d
        L94:
            if (r5 == 0) goto L97
            goto L99
        L97:
            r20 = 0
        L99:
            r5 = r20
            goto Lae
        L9c:
            r22 = r4
            r0 = r17
            r4 = r0
            r5 = 0
            goto Lae
        La3:
            r22 = r4
            r0 = r17
            r4 = r0
            r18 = r4
            r5 = 0
            r8 = 0
            r19 = 0
        Lae:
            r20 = 264(0x108, double:1.304E-321)
            long r24 = r2 & r20
            int r9 = (r24 > r22 ? 1 : (r24 == r22 ? 0 : -1))
            if (r9 == 0) goto Lc9
            if (r6 != 0) goto Lbb
            r24 = r16
            goto Lbd
        Lbb:
            r24 = 0
        Lbd:
            if (r9 == 0) goto Lcb
            if (r24 == 0) goto Lc6
            r25 = 16384(0x4000, double:8.095E-320)
        Lc3:
            long r2 = r2 | r25
            goto Lcb
        Lc6:
            r25 = 8192(0x2000, double:4.0474E-320)
            goto Lc3
        Lc9:
            r24 = 0
        Lcb:
            r25 = 288(0x120, double:1.423E-321)
            long r27 = r2 & r25
            int r9 = (r27 > r22 ? 1 : (r27 == r22 ? 0 : -1))
            r27 = 0
            if (r9 == 0) goto Le8
            int r28 = (r7 > r27 ? 1 : (r7 == r27 ? 0 : -1))
            if (r28 != 0) goto Lda
            goto Ldc
        Lda:
            r16 = 0
        Ldc:
            if (r9 == 0) goto Lea
            if (r16 == 0) goto Le5
            r28 = 1024(0x400, double:5.06E-321)
        Le2:
            long r2 = r2 | r28
            goto Lea
        Le5:
            r28 = 512(0x200, double:2.53E-321)
            goto Le2
        Le8:
            r16 = 0
        Lea:
            long r25 = r2 & r25
            int r9 = (r25 > r22 ? 1 : (r25 == r22 ? 0 : -1))
            if (r9 == 0) goto L105
            if (r16 == 0) goto L102
            android.widget.LinearLayout r7 = r1.f71078Z
            android.content.res.Resources r7 = r7.getResources()
            r25 = r10
            r10 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r7 = r7.getDimension(r10)
            goto L109
        L102:
            r25 = r10
            goto L109
        L105:
            r25 = r10
            r7 = r27
        L109:
            long r10 = r2 & r14
            int r10 = (r10 > r22 ? 1 : (r10 == r22 ? 0 : -1))
            if (r10 == 0) goto L117
            if (r19 == 0) goto L113
            java.lang.String r18 = ""
        L113:
            android.text.Spanned r17 = android.text.Html.fromHtml(r18)
        L117:
            r11 = r17
            long r14 = r2 & r20
            int r14 = (r14 > r22 ? 1 : (r14 == r22 ? 0 : -1))
            if (r14 == 0) goto L12b
            if (r24 == 0) goto L12c
            android.widget.LinearLayout r6 = r1.f71078Z
            r15 = 2131100656(0x7f0603f0, float:1.78137E38)
            int r6 = androidx.databinding.ViewDataBinding.p(r6, r15)
            goto L12c
        L12b:
            r6 = 0
        L12c:
            r15 = 256(0x100, double:1.265E-321)
            long r15 = r15 & r2
            int r15 = (r15 > r22 ? 1 : (r15 == r22 ? 0 : -1))
            if (r15 == 0) goto L13d
            com.apple.android.music.common.views.AutosizeTextView r15 = r1.f71076X
            r16 = r12
            U8.b r12 = r1.f71172e0
            r15.setOnClickListener(r12)
            goto L13f
        L13d:
            r16 = r12
        L13f:
            if (r10 == 0) goto L146
            com.apple.android.music.common.views.AutosizeTextView r10 = r1.f71076X
            I2.e.a(r10, r11)
        L146:
            long r10 = r2 & r16
            int r10 = (r10 > r22 ? 1 : (r10 == r22 ? 0 : -1))
            if (r10 == 0) goto L151
            com.apple.android.music.common.views.AutosizeTextView r10 = r1.f71076X
            r10.setVisibility(r8)
        L151:
            long r2 = r2 & r25
            int r2 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r2 == 0) goto L16b
            int r2 = androidx.databinding.ViewDataBinding.f30553L
            r3 = 4
            if (r2 < r3) goto L161
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71077Y
            r2.setContentDescription(r4)
        L161:
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71077Y
            I2.e.a(r2, r0)
            android.widget.LinearLayout r0 = r1.f71078Z
            r0.setVisibility(r5)
        L16b:
            if (r9 == 0) goto L177
            android.widget.LinearLayout r0 = r1.f71078Z
            I2.f.d(r0, r7)
            android.widget.LinearLayout r0 = r1.f71078Z
            I2.f.e(r0, r7)
        L177:
            if (r14 == 0) goto L183
            android.widget.LinearLayout r0 = r1.f71078Z
            android.graphics.drawable.ColorDrawable r1 = new android.graphics.drawable.ColorDrawable
            r1.<init>(r6)
            r0.setBackground(r1)
        L183:
            return
        L184:
            r0 = move-exception
            monitor-exit(r30)     // Catch: java.lang.Throwable -> L184
            throw r0
    }

    @Override // p338q8.S6
    public final void o0(int r5) {
            r4 = this;
            r4.f71082d0 = r5
            monitor-enter(r4)
            long r0 = r4.f71173f0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f71173f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 37
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.S6
    public final void p0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f71079a0 = r5
            monitor-enter(r4)
            long r0 = r4.f71173f0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f71173f0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 92
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // p338q8.S6
    public final void q0(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f71080b0 = r5
            monitor-enter(r4)
            long r0 = r4.f71173f0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f71173f0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.S6
    public final void r0(float r5) {
            r4 = this;
            r4.f71081c0 = r5
            monitor-enter(r4)
            long r0 = r4.f71173f0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f71173f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 280(0x118, float:3.92E-43)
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
            long r0 = r4.f71173f0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71173f0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
