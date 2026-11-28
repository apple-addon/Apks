package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U9 extends p338q8.T9 implements U8.b.a {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final U8.b f71251d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f71252e0;

    public U9(androidx.databinding.f r5, android.view.View r6) {
            r4 = this;
            r0 = 1
            r1 = 0
            java.lang.Object[] r2 = androidx.databinding.ViewDataBinding.C(r5, r6, r0, r1, r1)
            r3 = 0
            r2 = r2[r3]
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            r4.<init>(r5, r6, r2)
            r2 = -1
            r4.f71252e0 = r2
            com.apple.android.music.common.views.CustomTextView r5 = r4.f71185X
            r5.setTag(r1)
            r5 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r5, r4)
            U8.b r5 = new U8.b
            r5.<init>(r4, r0)
            r4.f71251d0 = r5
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
            oi.l<android.view.View, kotlin.Unit> r0 = r0.f71190c0
            if (r0 == 0) goto La
            java.lang.Object r0 = r0.invoke(r1)
            kotlin.Unit r0 = (kotlin.Unit) r0
        La:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 184(0xb8, float:2.58E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            android.graphics.drawable.Drawable r4 = (android.graphics.drawable.Drawable) r4
            r2.o0(r4)
            return r1
        Lb:
            r0 = 220(0xdc, float:3.08E-43)
            if (r0 != r3) goto L19
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.q0(r3)
            return r1
        L19:
            r0 = 441(0x1b9, float:6.18E-43)
            if (r0 != r3) goto L23
            java.lang.String r4 = (java.lang.String) r4
            r2.setTitle(r4)
            return r1
        L23:
            r0 = 311(0x137, float:4.36E-43)
            if (r0 != r3) goto L2d
            oi.l r4 = (p308oi.l) r4
            r2.r0(r4)
            return r1
        L2d:
            r0 = 217(0xd9, float:3.04E-43)
            if (r0 != r3) goto L3b
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.p0(r3)
            return r1
        L3b:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r18 = this;
            r1 = r18
            monitor-enter(r18)
            long r2 = r1.f71252e0     // Catch: java.lang.Throwable -> Lc2
            r4 = 0
            r1.f71252e0 = r4     // Catch: java.lang.Throwable -> Lc2
            monitor-exit(r18)     // Catch: java.lang.Throwable -> Lc2
            android.graphics.drawable.Drawable r0 = r1.f71187Z
            boolean r6 = r1.f71189b0
            java.lang.String r7 = r1.f71186Y
            boolean r8 = r1.f71188a0
            r9 = 34
            long r11 = r2 & r9
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r11 == 0) goto L3c
            if (r11 == 0) goto L25
            if (r6 == 0) goto L22
            r11 = 128(0x80, double:6.3E-322)
        L20:
            long r2 = r2 | r11
            goto L25
        L22:
            r11 = 64
            goto L20
        L25:
            if (r6 == 0) goto L2a
            r11 = 1065353216(0x3f800000, float:1.0)
            goto L3d
        L2a:
            com.apple.android.music.common.views.CustomTextView r11 = r1.f71185X
            r12 = 2131100765(0x7f06045d, float:1.781392E38)
            int r11 = androidx.databinding.ViewDataBinding.p(r11, r12)
            android.graphics.Color r11 = android.graphics.Color.valueOf(r11)
            float r11 = r11.alpha()
            goto L3d
        L3c:
            r11 = 0
        L3d:
            r12 = 48
            long r14 = r2 & r12
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r15 = 0
            if (r14 == 0) goto L61
            if (r14 == 0) goto L52
            if (r8 == 0) goto L4f
            r16 = 512(0x200, double:2.53E-321)
        L4c:
            long r2 = r2 | r16
            goto L52
        L4f:
            r16 = 256(0x100, double:1.265E-321)
            goto L4c
        L52:
            if (r8 == 0) goto L61
            com.apple.android.music.common.views.CustomTextView r8 = r1.f71185X
            android.content.Context r8 = r8.getContext()
            r14 = 2131231626(0x7f08038a, float:1.8079338E38)
            android.graphics.drawable.Drawable r15 = Bj.a.f(r8, r14)
        L61:
            long r12 = r12 & r2
            int r8 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r8 == 0) goto L6b
            com.apple.android.music.common.views.CustomTextView r8 = r1.f71185X
            r8.setBackground(r15)
        L6b:
            long r8 = r2 & r9
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r8 == 0) goto L81
            int r8 = androidx.databinding.ViewDataBinding.f30553L
            r9 = 11
            if (r8 < r9) goto L7c
            com.apple.android.music.common.views.CustomTextView r8 = r1.f71185X
            r8.setAlpha(r11)
        L7c:
            com.apple.android.music.common.views.CustomTextView r8 = r1.f71185X
            r8.setEnabled(r6)
        L81:
            r8 = 36
            long r8 = r8 & r2
            int r6 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r6 == 0) goto L8d
            com.apple.android.music.common.views.CustomTextView r6 = r1.f71185X
            I2.e.a(r6, r7)
        L8d:
            r6 = 33
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 == 0) goto Lb3
            com.apple.android.music.common.views.CustomTextView r6 = r1.f71185X
            r7 = 0
            if (r0 == 0) goto La4
            int r8 = r0.getIntrinsicWidth()
            int r9 = r0.getIntrinsicHeight()
            r0.setBounds(r7, r7, r8, r9)
        La4:
            android.graphics.drawable.Drawable[] r8 = r6.getCompoundDrawablesRelative()
            r7 = r8[r7]
            r9 = 1
            r9 = r8[r9]
            r10 = 3
            r8 = r8[r10]
            r6.setCompoundDrawablesRelative(r7, r9, r0, r8)
        Lb3:
            r6 = 32
            long r2 = r2 & r6
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto Lc1
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71185X
            U8.b r1 = r1.f71251d0
            r0.setOnClickListener(r1)
        Lc1:
            return
        Lc2:
            r0 = move-exception
            monitor-exit(r18)     // Catch: java.lang.Throwable -> Lc2
            throw r0
    }

    @Override // p338q8.T9
    public final void o0(android.graphics.drawable.Drawable r5) {
            r4 = this;
            r4.f71187Z = r5
            monitor-enter(r4)
            long r0 = r4.f71252e0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f71252e0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 184(0xb8, float:2.58E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.T9
    public final void p0(boolean r5) {
            r4 = this;
            r4.f71188a0 = r5
            monitor-enter(r4)
            long r0 = r4.f71252e0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f71252e0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 217(0xd9, float:3.04E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.T9
    public final void q0(boolean r5) {
            r4 = this;
            r4.f71189b0 = r5
            monitor-enter(r4)
            long r0 = r4.f71252e0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f71252e0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 220(0xdc, float:3.08E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.T9
    public final void r0(p308oi.l<android.view.View, kotlin.Unit> r5) {
            r4 = this;
            r4.f71190c0 = r5
            monitor-enter(r4)
            long r0 = r4.f71252e0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f71252e0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 311(0x137, float:4.36E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.T9
    public final void setTitle(java.lang.String r5) {
            r4 = this;
            r4.f71186Y = r5
            monitor-enter(r4)
            long r0 = r4.f71252e0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f71252e0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 441(0x1b9, float:6.18E-43)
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
            long r0 = r4.f71252e0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 32
            r2.f71252e0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
