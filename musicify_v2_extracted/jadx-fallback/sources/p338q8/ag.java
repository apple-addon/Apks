package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ag extends p338q8.AbstractC6043o7 implements U8.b.a {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71873b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71874c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71875d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextButton f71876e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final U8.b f71877f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f71878g0;

    public ag(androidx.databinding.f r5, android.view.View r6) {
            r4 = this;
            r0 = 5
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r5, r6, r0, r1, r1)
            r2 = 0
            r2 = r0[r2]
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2
            r4.<init>(r5, r6, r2)
            r2 = -1
            r4.f71878g0 = r2
            java.lang.Class<q8.w0> r5 = p338q8.InterfaceC6171w0.class
            r4.k(r5)
            r5 = 1
            r2 = r0[r5]
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            r4.f71873b0 = r2
            r2.setTag(r1)
            r2 = 2
            r2 = r0[r2]
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            r4.f71874c0 = r2
            r2.setTag(r1)
            r2 = 3
            r2 = r0[r2]
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            r4.f71875d0 = r2
            r2.setTag(r1)
            r2 = 4
            r0 = r0[r2]
            com.apple.android.music.common.views.CustomTextButton r0 = (com.apple.android.music.common.views.CustomTextButton) r0
            r4.f71876e0 = r0
            r0.setTag(r1)
            java.lang.Object r0 = r4.f73125a0
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            r0.setTag(r1)
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r0, r4)
            U8.b r6 = new U8.b
            r6.<init>(r4, r5)
            r4.f71877f0 = r6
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
            long r4 = r2.f71878g0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f71878g0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 121(0x79, float:1.7E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f71878g0     // Catch: java.lang.Throwable -> L23
            r0 = 16
            long r4 = r4 | r0
            r2.f71878g0 = r4     // Catch: java.lang.Throwable -> L23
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
            com.apple.android.music.common.R0 r3 = r1.f73123Y
            int r0 = r1.f73124Z
            com.apple.android.music.model.CollectionItemView r1 = r1.f73122X
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L20
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f73124Z = r6
            monitor-enter(r5)
            long r6 = r5.f71878g0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f71878g0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 95
            if (r1 != r6) goto L3b
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f73123Y = r7
            monitor-enter(r5)
            long r6 = r5.f71878g0     // Catch: java.lang.Throwable -> L38
            r2 = 4
            long r6 = r6 | r2
            r5.f71878g0 = r6     // Catch: java.lang.Throwable -> L38
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L38:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            throw r6
        L3b:
            r1 = 400(0x190, float:5.6E-43)
            if (r1 != r6) goto L45
            java.lang.Integer r7 = (java.lang.Integer) r7
            r7.getClass()
            return r0
        L45:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L64
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f73122X = r7
            monitor-enter(r5)
            long r6 = r5.f71878g0     // Catch: java.lang.Throwable -> L61
            r3 = 1
            long r6 = r6 | r3
            r5.f71878g0 = r6     // Catch: java.lang.Throwable -> L61
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L61
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L61:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L61
            throw r6
        L64:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r17 = this;
            r1 = r17
            monitor-enter(r17)
            long r2 = r1.f71878g0     // Catch: java.lang.Throwable -> Lb2
            r4 = 0
            r1.f71878g0 = r4     // Catch: java.lang.Throwable -> Lb2
            monitor-exit(r17)     // Catch: java.lang.Throwable -> Lb2
            com.apple.android.music.model.CollectionItemView r0 = r1.f73122X
            r6 = 49
            long r8 = r2 & r6
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r9 = 33
            r11 = 0
            r12 = 0
            if (r8 == 0) goto L56
            long r13 = r2 & r9
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r13 == 0) goto L2d
            if (r0 == 0) goto L2d
            java.lang.String r12 = r0.getTitle()
            java.lang.String r13 = r0.getContentTitle1()
            java.lang.String r14 = r0.getSubTitle()
            goto L2f
        L2d:
            r13 = r12
            r14 = r13
        L2f:
            if (r0 == 0) goto L35
            boolean r11 = r0.isEditable()
        L35:
            if (r8 == 0) goto L40
            if (r11 == 0) goto L3d
            r15 = 128(0x80, double:6.3E-322)
        L3b:
            long r2 = r2 | r15
            goto L40
        L3d:
            r15 = 64
            goto L3b
        L40:
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71873b0
            if (r11 == 0) goto L4c
            r8 = 2131099777(0x7f060081, float:1.7811917E38)
        L47:
            int r0 = androidx.databinding.ViewDataBinding.p(r0, r8)
            goto L50
        L4c:
            r8 = 2131100716(0x7f06042c, float:1.7813821E38)
            goto L47
        L50:
            r8 = r11
            r11 = r0
            r0 = r8
            r8 = r12
            r12 = r13
            goto L59
        L56:
            r0 = r11
            r8 = r12
            r14 = r8
        L59:
            long r9 = r9 & r2
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 == 0) goto L6d
            com.apple.android.music.common.views.CustomTextView r9 = r1.f71873b0
            I2.e.a(r9, r12)
            com.apple.android.music.common.views.CustomTextView r9 = r1.f71874c0
            I2.e.a(r9, r8)
            com.apple.android.music.common.views.CustomTextView r8 = r1.f71875d0
            I2.e.a(r8, r14)
        L6d:
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 == 0) goto L7c
            com.apple.android.music.common.views.CustomTextView r6 = r1.f71873b0
            r6.setTextColor(r11)
            com.apple.android.music.common.views.CustomTextButton r6 = r1.f71876e0
            r6.setEnabled(r0)
        L7c:
            r6 = 32
            long r2 = r2 & r6
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto Lb1
            com.apple.android.music.common.views.CustomTextButton r0 = r1.f71876e0
            U8.b r2 = r1.f71877f0
            r0.setOnClickListener(r2)
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            java.lang.Object r2 = r1.f73125a0
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2
            android.content.res.Resources r3 = r2.getResources()
            r4 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r3 = r3.getDimension(r4)
            java.lang.Object r1 = r1.f73125a0
            android.widget.FrameLayout r1 = (android.widget.FrameLayout) r1
            android.content.res.Resources r1 = r1.getResources()
            float r4 = r1.getDimension(r4)
            r5 = 0
            r6 = 0
            r1 = r0
            r1.u(r2, r3, r4, r5, r6)
        Lb1:
            return
        Lb2:
            r0 = move-exception
            monitor-exit(r17)     // Catch: java.lang.Throwable -> Lb2
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71878g0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71878g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
