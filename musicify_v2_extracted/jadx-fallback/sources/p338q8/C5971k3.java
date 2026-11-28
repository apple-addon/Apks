package p338q8;

/* JADX INFO: renamed from: q8.k3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5971k3 extends p338q8.AbstractC5954j3 implements U8.b.a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final U8.b f72772f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72773g0;

    public C5971k3(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            r0 = 3
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r0, r1, r1)
            r2 = 1
            r3 = r0[r2]
            r7 = r3
            androidx.appcompat.widget.Toolbar r7 = (androidx.appcompat.widget.Toolbar) r7
            r3 = 0
            r3 = r0[r3]
            r8 = r3
            androidx.constraintlayout.widget.ConstraintLayout r8 = (androidx.constraintlayout.widget.ConstraintLayout) r8
            r3 = 2
            r0 = r0[r3]
            r9 = r0
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r4 = r10
            r5 = r11
            r6 = r12
            r4.<init>(r5, r6, r7, r8, r9)
            r10 = -1
            r4.f72773g0 = r10
            androidx.appcompat.widget.Toolbar r10 = r4.f72692X
            r10.setTag(r1)
            androidx.constraintlayout.widget.ConstraintLayout r10 = r4.f72693Y
            r10.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r10 = r4.f72694Z
            r10.setTag(r1)
            r10 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r10, r4)
            U8.b r10 = new U8.b
            r10.<init>(r4, r2)
            r4.f72772f0 = r10
            r4.x()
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
            long r3 = r2.f72773g0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f72773g0 = r3     // Catch: java.lang.Throwable -> L12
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
            oi.l<android.view.View, kotlin.Unit> r0 = r0.f72697c0
            if (r0 == 0) goto La
            java.lang.Object r0 = r0.invoke(r1)
            kotlin.Unit r0 = (kotlin.Unit) r0
        La:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 288(0x120, float:4.04E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            oi.l r4 = (p308oi.l) r4
            r2.p0(r4)
            return r1
        Lb:
            r0 = 261(0x105, float:3.66E-43)
            if (r0 != r3) goto L19
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.o0(r3)
            return r1
        L19:
            r0 = 418(0x1a2, float:5.86E-43)
            if (r0 != r3) goto L23
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.r0(r4)
            return r1
        L23:
            r0 = 289(0x121, float:4.05E-43)
            if (r0 != r3) goto L2d
            android.graphics.drawable.Drawable r4 = (android.graphics.drawable.Drawable) r4
            r2.q0(r4)
            return r1
        L2d:
            r0 = 441(0x1b9, float:6.18E-43)
            if (r0 != r3) goto L37
            java.lang.String r4 = (java.lang.String) r4
            r2.setTitle(r4)
            return r1
        L37:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r14 = this;
            monitor-enter(r14)
            long r0 = r14.f72773g0     // Catch: java.lang.Throwable -> L7a
            r2 = 0
            r14.f72773g0 = r2     // Catch: java.lang.Throwable -> L7a
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L7a
            boolean r4 = r14.f72699e0
            androidx.lifecycle.H<java.lang.Integer> r5 = r14.f72695a0
            android.graphics.drawable.Drawable r6 = r14.f72696b0
            java.lang.String r7 = r14.f72698d0
            r8 = 36
            long r10 = r0 & r8
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            r11 = 0
            if (r10 == 0) goto L2a
            if (r10 == 0) goto L24
            if (r4 == 0) goto L21
            r12 = 128(0x80, double:6.3E-322)
        L1f:
            long r0 = r0 | r12
            goto L24
        L21:
            r12 = 64
            goto L1f
        L24:
            if (r4 == 0) goto L27
            goto L2a
        L27:
            r4 = 8
            goto L2b
        L2a:
            r4 = r11
        L2b:
            r12 = 33
            long r12 = r12 & r0
            int r10 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r10 == 0) goto L40
            if (r5 == 0) goto L3b
            java.lang.Object r5 = r5.getValue()
            java.lang.Integer r5 = (java.lang.Integer) r5
            goto L3c
        L3b:
            r5 = 0
        L3c:
            int r11 = androidx.databinding.ViewDataBinding.e0(r5)
        L40:
            r12 = 40
            long r12 = r12 & r0
            int r5 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            r12 = 48
            long r12 = r12 & r0
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r5 == 0) goto L51
            androidx.appcompat.widget.Toolbar r5 = r14.f72692X
            r5.setNavigationIcon(r6)
        L51:
            r5 = 32
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 == 0) goto L5f
            androidx.appcompat.widget.Toolbar r5 = r14.f72692X
            U8.b r6 = r14.f72772f0
            r5.setNavigationOnClickListener(r6)
        L5f:
            if (r10 == 0) goto L68
            androidx.constraintlayout.widget.ConstraintLayout r5 = r14.f72693Y
            float r6 = (float) r11
            r10 = 0
            p338q8.G0.A(r5, r6, r10)
        L68:
            if (r12 == 0) goto L6f
            com.apple.android.music.common.views.CustomTextView r5 = r14.f72694Z
            I2.e.a(r5, r7)
        L6f:
            long r0 = r0 & r8
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L79
            com.apple.android.music.common.views.CustomTextView r14 = r14.f72694Z
            r14.setVisibility(r4)
        L79:
            return
        L7a:
            r0 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L7a
            throw r0
    }

    @Override // p338q8.AbstractC5954j3
    public final void o0(boolean r5) {
            r4 = this;
            r4.f72699e0 = r5
            monitor-enter(r4)
            long r0 = r4.f72773g0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f72773g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 261(0x105, float:3.66E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5954j3
    public final void p0(p308oi.l<android.view.View, kotlin.Unit> r5) {
            r4 = this;
            r4.f72697c0 = r5
            monitor-enter(r4)
            long r0 = r4.f72773g0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f72773g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 288(0x120, float:4.04E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5954j3
    public final void q0(android.graphics.drawable.Drawable r5) {
            r4 = this;
            r4.f72696b0 = r5
            monitor-enter(r4)
            long r0 = r4.f72773g0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f72773g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 289(0x121, float:4.05E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5954j3
    public final void r0(androidx.lifecycle.H<java.lang.Integer> r5) {
            r4 = this;
            r0 = 0
            r4.m0(r0, r5)
            r4.f72695a0 = r5
            monitor-enter(r4)
            long r0 = r4.f72773g0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f72773g0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 418(0x1a2, float:5.86E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // p338q8.AbstractC5954j3
    public final void setTitle(java.lang.String r5) {
            r4 = this;
            r4.f72698d0 = r5
            monitor-enter(r4)
            long r0 = r4.f72773g0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f72773g0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f72773g0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72773g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
