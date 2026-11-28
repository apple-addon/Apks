package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E7 extends p338q8.AbstractC6144u7 implements U8.b.a, U8.a.InterfaceC0232a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final androidx.constraintlayout.widget.ConstraintLayout f69858f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final android.view.View f69859g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final U8.b f69860h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final U8.a f69861i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f69862j0;

    public E7(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            r0 = 6
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r0, r1, r1)
            r2 = 3
            r2 = r0[r2]
            r6 = r2
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r2 = 4
            r2 = r0[r2]
            r7 = r2
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r2 = 2
            r3 = r0[r2]
            r8 = r3
            com.apple.android.music.common.views.CustomCheckBox r8 = (com.apple.android.music.common.views.CustomCheckBox) r8
            r3 = 5
            r3 = r0[r3]
            r9 = r3
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            r3 = r10
            r4 = r11
            r5 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10 = -1
            r3.f69862j0 = r10
            java.lang.Class<q8.w0> r10 = p338q8.InterfaceC6171w0.class
            r3.k(r10)
            android.view.View r10 = r3.f73625c0
            android.widget.ImageView r10 = (android.widget.ImageView) r10
            r10.setTag(r1)
            android.view.View r10 = r3.f73626d0
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r10.setTag(r1)
            com.apple.android.music.common.views.CustomCheckBox r10 = r3.f73620X
            r10.setTag(r1)
            java.lang.Object r10 = r3.f73627e0
            android.widget.ImageView r10 = (android.widget.ImageView) r10
            r10.setTag(r1)
            r10 = 0
            r10 = r0[r10]
            androidx.constraintlayout.widget.ConstraintLayout r10 = (androidx.constraintlayout.widget.ConstraintLayout) r10
            r3.f69858f0 = r10
            r10.setTag(r1)
            r10 = 1
            r11 = r0[r10]
            android.view.View r11 = (android.view.View) r11
            r3.f69859g0 = r11
            r11.setTag(r1)
            r11 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r11, r3)
            U8.b r11 = new U8.b
            r11.<init>(r3, r10)
            r3.f69860h0 = r11
            U8.a r10 = new U8.a
            r10.<init>(r3, r2)
            r3.f69861i0 = r10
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
            long r4 = r2.f69862j0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f69862j0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 195(0xc3, float:2.73E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f69862j0     // Catch: java.lang.Throwable -> L23
            r0 = 32
            long r4 = r4 | r0
            r2.f69862j0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f69862j0     // Catch: java.lang.Throwable -> L34
            r0 = 64
            long r4 = r4 | r0
            r2.f69862j0 = r4     // Catch: java.lang.Throwable -> L34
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
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            com.apple.android.music.common.R0 r3 = r1.f73623a0
            int r0 = r1.f73624b0
            com.apple.android.music.model.CollectionItemView r1 = r1.f73621Y
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // U8.a.InterfaceC0232a
    public final void i(int r2, android.widget.CompoundButton r3, boolean r4) {
            r1 = this;
            com.apple.android.music.common.R0 r2 = r1.f73623a0
            int r0 = r1.f73624b0
            com.apple.android.music.model.CollectionItemView r1 = r1.f73621Y
            if (r2 == 0) goto Lb
            r2.e(r3, r4, r1, r0)
        Lb:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 219(0xdb, float:3.07E-43)
            if (r1 != r6) goto L20
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f73622Z = r6
            monitor-enter(r5)
            long r6 = r5.f69862j0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f69862j0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 13
            if (r1 != r6) goto L2a
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r7.getClass()
            return r0
        L2a:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L49
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f73624b0 = r6
            monitor-enter(r5)
            long r6 = r5.f69862j0     // Catch: java.lang.Throwable -> L46
            r2 = 8
            long r6 = r6 | r2
            r5.f69862j0 = r6     // Catch: java.lang.Throwable -> L46
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L46
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L46:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L46
            throw r6
        L49:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L68
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f73621Y = r7
            monitor-enter(r5)
            long r6 = r5.f69862j0     // Catch: java.lang.Throwable -> L65
            r3 = 1
            long r6 = r6 | r3
            r5.f69862j0 = r6     // Catch: java.lang.Throwable -> L65
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L65
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L65:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L65
            throw r6
        L68:
            r2 = 95
            if (r2 != r6) goto L83
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f73623a0 = r7
            monitor-enter(r5)
            long r6 = r5.f69862j0     // Catch: java.lang.Throwable -> L80
            r3 = 16
            long r6 = r6 | r3
            r5.f69862j0 = r6     // Catch: java.lang.Throwable -> L80
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L80
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L80:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L80
            throw r6
        L83:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r26 = this;
            r1 = r26
            monitor-enter(r26)
            long r2 = r1.f69862j0     // Catch: java.lang.Throwable -> L10f
            r4 = 0
            r1.f69862j0 = r4     // Catch: java.lang.Throwable -> L10f
            monitor-exit(r26)     // Catch: java.lang.Throwable -> L10f
            boolean r0 = r1.f73622Z
            int r6 = r1.f73624b0
            com.apple.android.music.model.CollectionItemView r7 = r1.f73621Y
            r8 = 130(0x82, double:6.4E-322)
            long r8 = r8 & r2
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r9 = 8
            r10 = 0
            if (r8 == 0) goto L21
            int r11 = p338q8.I8.f70159b
            if (r0 == 0) goto L1f
            goto L21
        L1f:
            r0 = r9
            goto L22
        L21:
            r0 = r10
        L22:
            r11 = 137(0x89, double:6.77E-322)
            long r11 = r11 & r2
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r12 = 233(0xe9, double:1.15E-321)
            long r12 = r12 & r2
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r13 = 161(0xa1, double:7.95E-322)
            r15 = 193(0xc1, double:9.54E-322)
            r17 = 0
            if (r12 == 0) goto L69
            long r18 = r2 & r15
            int r12 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            if (r12 == 0) goto L56
            if (r7 == 0) goto L40
            java.lang.String r17 = r7.getTitle()
        L40:
            java.lang.Object r12 = r1.f73627e0
            android.widget.ImageView r12 = (android.widget.ImageView) r12
            android.content.res.Resources r12 = r12.getResources()
            r18 = r4
            r4 = 2132017722(0x7f14023a, float:1.967373E38)
            java.lang.Object[] r5 = new java.lang.Object[]{r17}
            java.lang.String r17 = r12.getString(r4, r5)
            goto L58
        L56:
            r18 = r4
        L58:
            long r4 = r2 & r13
            int r4 = (r4 > r18 ? 1 : (r4 == r18 ? 0 : -1))
            if (r4 == 0) goto L67
            if (r7 == 0) goto L67
            boolean r4 = r7.isInLibrary()
        L64:
            r5 = r17
            goto L6c
        L67:
            r4 = r10
            goto L64
        L69:
            r18 = r4
            goto L67
        L6c:
            r20 = 129(0x81, double:6.37E-322)
            long r20 = r2 & r20
            int r12 = (r20 > r18 ? 1 : (r20 == r18 ? 0 : -1))
            if (r12 == 0) goto L9e
            androidx.databinding.f r12 = r1.f30570k
            r12.p()
            android.view.View r12 = r1.f73625c0
            android.widget.ImageView r12 = (android.widget.ImageView) r12
            android.graphics.drawable.Drawable r17 = r7.getIconDrawable()
            if (r17 == 0) goto L8e
            r12.setVisibility(r10)
            android.graphics.drawable.Drawable r9 = r7.getIconDrawable()
            r12.setImageDrawable(r9)
            goto L91
        L8e:
            r12.setVisibility(r9)
        L91:
            androidx.databinding.f r9 = r1.f30570k
            q8.W2 r9 = r9.p()
            android.view.View r10 = r1.f73626d0
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r9.c(r10, r7)
        L9e:
            long r9 = r2 & r13
            int r9 = (r9 > r18 ? 1 : (r9 == r18 ? 0 : -1))
            if (r9 == 0) goto Laf
            androidx.databinding.f r9 = r1.f30570k
            q8.W2 r9 = r9.p()
            com.apple.android.music.common.views.CustomCheckBox r10 = r1.f73620X
            r9.D(r10, r4)
        Laf:
            if (r8 == 0) goto Lbd
            com.apple.android.music.common.views.CustomCheckBox r4 = r1.f73620X
            r4.setVisibility(r0)
            java.lang.Object r4 = r1.f73627e0
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r4.setVisibility(r0)
        Lbd:
            r8 = 128(0x80, double:6.3E-322)
            long r8 = r8 & r2
            int r0 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            if (r0 == 0) goto Lf0
            com.apple.android.music.common.views.CustomCheckBox r0 = r1.f73620X
            U8.a r4 = r1.f69861i0
            r0.setOnCheckedChangeListener(r4)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f69858f0
            U8.b r4 = r1.f69860h0
            r0.setOnClickListener(r4)
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r20 = r0.p()
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f69858f0
            android.content.res.Resources r4 = r0.getResources()
            r8 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r22 = r4.getDimension(r8)
            r25 = 0
            r23 = 0
            r24 = 0
            r21 = r0
            r20.u(r21, r22, r23, r24, r25)
        Lf0:
            long r2 = r2 & r15
            int r0 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            if (r0 == 0) goto L101
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r2 = 4
            if (r0 < r2) goto L101
            java.lang.Object r0 = r1.f73627e0
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r0.setContentDescription(r5)
        L101:
            if (r11 == 0) goto L10e
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            android.view.View r1 = r1.f69859g0
            r0.a(r6, r1, r7)
        L10e:
            return
        L10f:
            r0 = move-exception
            monitor-exit(r26)     // Catch: java.lang.Throwable -> L10f
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f69862j0     // Catch: java.lang.Throwable -> Lc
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
            r2.f69862j0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
