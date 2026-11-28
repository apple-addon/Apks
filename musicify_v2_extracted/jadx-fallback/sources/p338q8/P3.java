package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P3 extends p338q8.O3 implements U8.b.a, U8.c.a {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final U8.b f70795g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final U8.c f70796h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final U8.b f70797i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f70798j0;

    public P3(androidx.databinding.f r13, android.view.View r14) {
            r12 = this;
            r0 = 4
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r13, r14, r0, r1, r1)
            r2 = 1
            r3 = r0[r2]
            r7 = r3
            android.view.View r7 = (android.view.View) r7
            r3 = 2
            r4 = r0[r3]
            r8 = r4
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            r11 = 3
            r4 = r0[r11]
            r9 = r4
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r4 = 0
            r0 = r0[r4]
            r10 = r0
            android.widget.FrameLayout r10 = (android.widget.FrameLayout) r10
            r4 = r12
            r5 = r13
            r6 = r14
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r12 = -1
            r4.f70798j0 = r12
            android.view.View r12 = r4.f70706X
            r12.setTag(r1)
            android.widget.ImageView r12 = r4.f70707Y
            r12.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r12 = r4.f70708Z
            r12.setTag(r1)
            android.widget.FrameLayout r12 = r4.f70709a0
            r12.setTag(r1)
            r12 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r12, r4)
            U8.b r12 = new U8.b
            r12.<init>(r4, r2)
            r4.f70795g0 = r12
            U8.c r12 = new U8.c
            r12.<init>(r4, r11)
            r4.f70796h0 = r12
            U8.b r12 = new U8.b
            r12.<init>(r4, r3)
            r4.f70797i0 = r12
            r4.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L26
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f70798j0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f70798j0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f70798j0     // Catch: java.lang.Throwable -> L23
            r0 = 32
            long r4 = r4 | r0
            r2.f70798j0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            r0 = 1
            if (r3 == r0) goto L13
            r0 = 2
            if (r3 == r0) goto L7
            goto L1e
        L7:
            com.apple.android.music.common.R0 r3 = r1.f70711c0
            int r0 = r1.f70712d0
            com.apple.android.music.model.CollectionItemView r1 = r1.f70710b0
            if (r3 == 0) goto L1e
            r3.z(r0, r2, r1)
            return
        L13:
            com.apple.android.music.common.R0 r3 = r1.f70711c0
            int r0 = r1.f70712d0
            com.apple.android.music.model.CollectionItemView r1 = r1.f70710b0
            if (r3 == 0) goto L1e
            r3.z(r0, r2, r1)
        L1e:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f70711c0
            int r1 = r2.f70712d0
            com.apple.android.music.model.CollectionItemView r2 = r2.f70710b0
            if (r0 == 0) goto Ld
            boolean r2 = r0.s(r1, r3, r2)
            return r2
        Ld:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 219(0xdb, float:3.07E-43)
            if (r1 != r5) goto L20
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f70713e0 = r5
            monitor-enter(r4)
            long r5 = r4.f70798j0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r5 = r5 | r2
            r4.f70798j0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r5) goto L3f
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f70712d0 = r5
            monitor-enter(r4)
            long r5 = r4.f70798j0     // Catch: java.lang.Throwable -> L3c
            r2 = 4
            long r5 = r5 | r2
            r4.f70798j0 = r5     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L3c:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            throw r5
        L3f:
            r1 = 92
            if (r1 != r5) goto L49
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            r4.o0(r6)
            return r0
        L49:
            r1 = 95
            if (r1 != r5) goto L53
            com.apple.android.music.common.R0 r6 = (com.apple.android.music.common.R0) r6
            r4.p0(r6)
            return r0
        L53:
            r1 = 211(0xd3, float:2.96E-43)
            if (r1 != r5) goto L6e
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f70714f0 = r6
            monitor-enter(r4)
            long r5 = r4.f70798j0     // Catch: java.lang.Throwable -> L6b
            r2 = 16
            long r5 = r5 | r2
            r4.f70798j0 = r5     // Catch: java.lang.Throwable -> L6b
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6b
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L6b:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6b
            throw r5
        L6e:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r13 = this;
            monitor-enter(r13)
            long r0 = r13.f70798j0     // Catch: java.lang.Throwable -> L9a
            r2 = 0
            r13.f70798j0 = r2     // Catch: java.lang.Throwable -> L9a
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L9a
            boolean r4 = r13.f70713e0
            com.apple.android.music.model.CollectionItemView r5 = r13.f70710b0
            java.lang.Boolean r6 = r13.f70714f0
            r7 = 66
            long r9 = r0 & r7
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            r10 = 0
            if (r9 == 0) goto L3c
            if (r9 == 0) goto L22
            if (r4 == 0) goto L1f
            r11 = 1280(0x500, double:6.324E-321)
        L1d:
            long r0 = r0 | r11
            goto L22
        L1f:
            r11 = 640(0x280, double:3.16E-321)
            goto L1d
        L22:
            com.apple.android.music.common.views.CustomTextView r9 = r13.f70708Z
            android.content.res.Resources r9 = r9.getResources()
            if (r4 == 0) goto L32
            r11 = 2131166627(0x7f0705a3, float:1.7947505E38)
        L2d:
            float r9 = r9.getDimension(r11)
            goto L36
        L32:
            r11 = 2131165498(0x7f07013a, float:1.7945215E38)
            goto L2d
        L36:
            if (r4 == 0) goto L39
            goto L3d
        L39:
            r10 = 8
            goto L3d
        L3c:
            r9 = 0
        L3d:
            r11 = 97
            long r11 = r11 & r0
            int r4 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r4 == 0) goto L4b
            if (r5 == 0) goto L4b
            java.lang.String r5 = r5.getTitle()
            goto L4c
        L4b:
            r5 = 0
        L4c:
            r11 = 80
            long r11 = r11 & r0
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 == 0) goto L67
            android.view.View r11 = r13.f70706X
            p338q8.T1.i(r11, r6)
            com.apple.android.music.common.views.CustomTextView r11 = r13.f70708Z
            p338q8.T1.j(r11, r6)
            com.apple.android.music.common.views.CustomTextView r11 = r13.f70708Z
            p338q8.T1.g(r11, r6)
            android.widget.FrameLayout r11 = r13.f70709a0
            p338q8.T1.g(r11, r6)
        L67:
            r11 = 64
            long r11 = r11 & r0
            int r6 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r6 == 0) goto L83
            android.widget.ImageView r6 = r13.f70707Y
            U8.b r11 = r13.f70795g0
            r6.setOnClickListener(r11)
            com.apple.android.music.common.views.CustomTextView r6 = r13.f70708Z
            U8.b r11 = r13.f70797i0
            r6.setOnClickListener(r11)
            com.apple.android.music.common.views.CustomTextView r6 = r13.f70708Z
            U8.c r11 = r13.f70796h0
            r6.setOnLongClickListener(r11)
        L83:
            long r0 = r0 & r7
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L92
            android.widget.ImageView r0 = r13.f70707Y
            r0.setVisibility(r10)
            com.apple.android.music.common.views.CustomTextView r0 = r13.f70708Z
            I2.f.e(r0, r9)
        L92:
            if (r4 == 0) goto L99
            com.apple.android.music.common.views.CustomTextView r13 = r13.f70708Z
            I2.e.a(r13, r5)
        L99:
            return
        L9a:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L9a
            throw r0
    }

    @Override // p338q8.O3
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f70710b0 = r5
            monitor-enter(r4)
            long r0 = r4.f70798j0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f70798j0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.O3
    public final void p0(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f70711c0 = r5
            monitor-enter(r4)
            long r0 = r4.f70798j0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f70798j0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70798j0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 64
            r2.f70798j0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
