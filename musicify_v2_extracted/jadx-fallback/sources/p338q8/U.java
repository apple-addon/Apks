package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U extends p338q8.S implements U8.b.a {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71212r0 = null;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final U8.b f71213p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public long f71214q0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.U.f71212r0 = r0
            r1 = 2131363654(0x7f0a0746, float:1.8347123E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131362134(0x7f0a0156, float:1.834404E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131362479(0x7f0a02af, float:1.834474E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131363878(0x7f0a0826, float:1.8347577E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131364604(0x7f0a0afc, float:1.834905E38)
            r2 = 10
            r0.put(r1, r2)
            r1 = 2131362559(0x7f0a02ff, float:1.8344902E38)
            r2 = 11
            r0.put(r1, r2)
            return
    }

    public U(androidx.databinding.f r17, android.view.View r18) {
            r16 = this;
            r2 = r18
            android.util.SparseIntArray r0 = p338q8.U.f71212r0
            r1 = 12
            r14 = 0
            r3 = r17
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r3, r2, r1, r14, r0)
            r1 = 7
            r1 = r0[r1]
            eightbitlab.com.blurview.BlurTarget r1 = (eightbitlab.com.blurview.BlurTarget) r1
            r4 = 8
            r4 = r0[r4]
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r4 = 11
            r4 = r0[r4]
            androidx.compose.ui.platform.ComposeView r4 = (androidx.compose.ui.platform.ComposeView) r4
            r5 = 3
            r5 = r0[r5]
            eightbitlab.com.blurview.BlurView r5 = (eightbitlab.com.blurview.BlurView) r5
            r6 = 5
            r6 = r0[r6]
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            r7 = 0
            r7 = r0[r7]
            androidx.drawerlayout.widget.DrawerLayout r7 = (androidx.drawerlayout.widget.DrawerLayout) r7
            r8 = 4
            r8 = r0[r8]
            com.google.android.material.navigation.NavigationView r8 = (com.google.android.material.navigation.NavigationView) r8
            r9 = 6
            r9 = r0[r9]
            android.view.View r9 = (android.view.View) r9
            r10 = 2
            r10 = r0[r10]
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r15 = 1
            r11 = r0[r15]
            androidx.appcompat.widget.Toolbar r11 = (androidx.appcompat.widget.Toolbar) r11
            r12 = 9
            r12 = r0[r12]
            androidx.fragment.app.FragmentContainerView r12 = (androidx.fragment.app.FragmentContainerView) r12
            r13 = 10
            r0 = r0[r13]
            r13 = r0
            androidx.compose.ui.platform.ComposeView r13 = (androidx.compose.ui.platform.ComposeView) r13
            r0 = r3
            r3 = r1
            r1 = r0
            r0 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r3 = -1
            r0.f71214q0 = r3
            eightbitlab.com.blurview.BlurView r1 = r0.f71049Z
            r1.setTag(r14)
            androidx.constraintlayout.widget.ConstraintLayout r1 = r0.f71050a0
            r1.setTag(r14)
            androidx.drawerlayout.widget.DrawerLayout r1 = r0.f71051b0
            r1.setTag(r14)
            com.google.android.material.navigation.NavigationView r1 = r0.f71052c0
            r1.setTag(r14)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f71054e0
            r1.setTag(r14)
            androidx.appcompat.widget.Toolbar r1 = r0.f71055f0
            r1.setTag(r14)
            r1 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r1, r0)
            U8.b r1 = new U8.b
            r1.<init>(r0, r15)
            r0.f71213p0 = r1
            r0.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L67
            if (r4 == r0) goto L56
            r1 = 2
            if (r4 == r1) goto L45
            r1 = 3
            if (r4 == r1) goto L34
            r1 = 4
            if (r4 == r1) goto L23
            r1 = 5
            if (r4 == r1) goto L12
            goto L78
        L12:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L78
            monitor-enter(r3)
            long r4 = r3.f71214q0     // Catch: java.lang.Throwable -> L20
            r1 = 32
            long r4 = r4 | r1
            r3.f71214q0 = r4     // Catch: java.lang.Throwable -> L20
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L20
            return r0
        L20:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L20
            throw r4
        L23:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L78
            monitor-enter(r3)
            long r4 = r3.f71214q0     // Catch: java.lang.Throwable -> L31
            r1 = 16
            long r4 = r4 | r1
            r3.f71214q0 = r4     // Catch: java.lang.Throwable -> L31
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L31
            return r0
        L31:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L31
            throw r4
        L34:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L78
            monitor-enter(r3)
            long r4 = r3.f71214q0     // Catch: java.lang.Throwable -> L42
            r1 = 8
            long r4 = r4 | r1
            r3.f71214q0 = r4     // Catch: java.lang.Throwable -> L42
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L42
            return r0
        L42:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L42
            throw r4
        L45:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L78
            monitor-enter(r3)
            long r4 = r3.f71214q0     // Catch: java.lang.Throwable -> L53
            r1 = 4
            long r4 = r4 | r1
            r3.f71214q0 = r4     // Catch: java.lang.Throwable -> L53
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L53
            return r0
        L53:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L53
            throw r4
        L56:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L78
            monitor-enter(r3)
            long r4 = r3.f71214q0     // Catch: java.lang.Throwable -> L64
            r1 = 2
            long r4 = r4 | r1
            r3.f71214q0 = r4     // Catch: java.lang.Throwable -> L64
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L64
            return r0
        L64:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L64
            throw r4
        L67:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L78
            monitor-enter(r3)
            long r4 = r3.f71214q0     // Catch: java.lang.Throwable -> L75
            r1 = 1
            long r4 = r4 | r1
            r3.f71214q0 = r4     // Catch: java.lang.Throwable -> L75
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L75
            return r0
        L75:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L75
            throw r4
        L78:
            r3 = 0
            return r3
    }

    @Override // U8.b.a
    public final void a(android.view.View r1, int r2) {
            r0 = this;
            oi.l<android.view.View, kotlin.Unit> r0 = r0.f71064o0
            if (r0 == 0) goto La
            java.lang.Object r0 = r0.invoke(r1)
            kotlin.Unit r0 = (kotlin.Unit) r0
        La:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 4
            r1 = 1
            if (r0 != r3) goto La
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.p0(r4)
            return r1
        La:
            r0 = 6
            if (r0 != r3) goto L13
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.r0(r4)
            return r1
        L13:
            r0 = 5
            if (r0 != r3) goto L1c
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.q0(r4)
            return r1
        L1c:
            r0 = 145(0x91, float:2.03E-43)
            if (r0 != r3) goto L26
            oi.l r4 = (p308oi.l) r4
            r2.s0(r4)
            return r1
        L26:
            r0 = 297(0x129, float:4.16E-43)
            if (r0 != r3) goto L30
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.t0(r4)
            return r1
        L30:
            r0 = 418(0x1a2, float:5.86E-43)
            if (r0 != r3) goto L3a
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.u0(r4)
            return r1
        L3a:
            r0 = 3
            if (r0 != r3) goto L43
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.o0(r4)
            return r1
        L43:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r22 = this;
            r1 = r22
            monitor-enter(r22)
            long r2 = r1.f71214q0     // Catch: java.lang.Throwable -> Lf9
            r4 = 0
            r1.f71214q0 = r4     // Catch: java.lang.Throwable -> Lf9
            monitor-exit(r22)     // Catch: java.lang.Throwable -> Lf9
            androidx.lifecycle.H<java.lang.String> r0 = r1.f71062m0
            androidx.lifecycle.H<java.lang.Float> r6 = r1.f71060k0
            androidx.lifecycle.H<java.lang.Integer> r7 = r1.f71061l0
            androidx.lifecycle.H<java.lang.Integer> r8 = r1.f71059j0
            androidx.lifecycle.H<java.lang.Integer> r9 = r1.f71058i0
            androidx.lifecycle.H<java.lang.Float> r10 = r1.f71063n0
            r11 = 129(0x81, double:6.37E-322)
            long r11 = r11 & r2
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r12 = 0
            if (r11 == 0) goto L27
            if (r0 == 0) goto L27
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            goto L28
        L27:
            r0 = r12
        L28:
            r13 = 130(0x82, double:6.4E-322)
            long r13 = r13 & r2
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r14 = 0
            if (r13 == 0) goto L3f
            if (r6 == 0) goto L39
            java.lang.Object r6 = r6.getValue()
            java.lang.Float r6 = (java.lang.Float) r6
            goto L3a
        L39:
            r6 = r12
        L3a:
            float r6 = androidx.databinding.ViewDataBinding.c0(r6)
            goto L40
        L3f:
            r6 = r14
        L40:
            r15 = 132(0x84, double:6.5E-322)
            long r15 = r15 & r2
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r16 = r4
            r4 = 0
            if (r15 == 0) goto L59
            if (r7 == 0) goto L53
            java.lang.Object r5 = r7.getValue()
            java.lang.Integer r5 = (java.lang.Integer) r5
            goto L54
        L53:
            r5 = r12
        L54:
            int r5 = androidx.databinding.ViewDataBinding.e0(r5)
            goto L5a
        L59:
            r5 = r4
        L5a:
            r18 = 136(0x88, double:6.7E-322)
            long r18 = r2 & r18
            int r7 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r7 == 0) goto L71
            if (r8 == 0) goto L6b
            java.lang.Object r8 = r8.getValue()
            java.lang.Integer r8 = (java.lang.Integer) r8
            goto L6c
        L6b:
            r8 = r12
        L6c:
            int r8 = androidx.databinding.ViewDataBinding.e0(r8)
            goto L72
        L71:
            r8 = r4
        L72:
            r18 = 144(0x90, double:7.1E-322)
            long r18 = r2 & r18
            int r18 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r18 == 0) goto L89
            if (r9 == 0) goto L83
            java.lang.Object r9 = r9.getValue()
            java.lang.Integer r9 = (java.lang.Integer) r9
            goto L84
        L83:
            r9 = r12
        L84:
            int r9 = androidx.databinding.ViewDataBinding.e0(r9)
            goto L8a
        L89:
            r9 = r4
        L8a:
            r19 = 160(0xa0, double:7.9E-322)
            long r19 = r2 & r19
            int r19 = (r19 > r16 ? 1 : (r19 == r16 ? 0 : -1))
            if (r19 == 0) goto L9f
            if (r10 == 0) goto L9b
            java.lang.Object r10 = r10.getValue()
            r12 = r10
            java.lang.Float r12 = (java.lang.Float) r12
        L9b:
            float r14 = androidx.databinding.ViewDataBinding.c0(r12)
        L9f:
            r20 = 128(0x80, double:6.3E-322)
            long r2 = r2 & r20
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto Lc6
            int r2 = androidx.databinding.ViewDataBinding.f30553L
            r3 = 21
            if (r2 < r3) goto Lb3
            eightbitlab.com.blurview.BlurView r2 = r1.f71049Z
            r3 = 1
            r2.setClipToOutline(r3)
        Lb3:
            androidx.constraintlayout.widget.ConstraintLayout r2 = r1.f71050a0
            U8.b r3 = r1.f71213p0
            r2.setOnClickListener(r3)
            androidx.drawerlayout.widget.DrawerLayout r2 = r1.f71051b0
            r3 = 2131099710(0x7f06003e, float:1.781178E38)
            int r3 = androidx.databinding.ViewDataBinding.p(r2, r3)
            r2.setScrimColor(r3)
        Lc6:
            if (r7 == 0) goto Lce
            com.google.android.material.navigation.NavigationView r2 = r1.f71052c0
            float r3 = (float) r8
            I2.f.c(r2, r3)
        Lce:
            if (r19 == 0) goto Ld5
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71054e0
            r2.setTextSize(r4, r14)
        Ld5:
            if (r13 == 0) goto Le2
            int r2 = androidx.databinding.ViewDataBinding.f30553L
            r3 = 11
            if (r2 < r3) goto Le2
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71054e0
            r2.setTranslationY(r6)
        Le2:
            if (r11 == 0) goto Le9
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71054e0
            I2.e.a(r2, r0)
        Le9:
            if (r15 == 0) goto Lf0
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71054e0
            r0.setTextColor(r5)
        Lf0:
            if (r18 == 0) goto Lf8
            androidx.appcompat.widget.Toolbar r0 = r1.f71055f0
            float r1 = (float) r9
            I2.f.f(r0, r1)
        Lf8:
            return
        Lf9:
            r0 = move-exception
            monitor-exit(r22)     // Catch: java.lang.Throwable -> Lf9
            throw r0
    }

    @Override // p338q8.S
    public final void o0(androidx.lifecycle.H<java.lang.Float> r5) {
            r4 = this;
            r0 = 5
            r4.m0(r0, r5)
            r4.f71063n0 = r5
            monitor-enter(r4)
            long r0 = r4.f71214q0     // Catch: java.lang.Throwable -> L17
            r2 = 32
            long r0 = r0 | r2
            r4.f71214q0 = r0     // Catch: java.lang.Throwable -> L17
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L17
            r5 = 3
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L17:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L17
            throw r5
    }

    @Override // p338q8.S
    public final void p0(androidx.lifecycle.H<java.lang.String> r5) {
            r4 = this;
            r0 = 0
            r4.m0(r0, r5)
            r4.f71062m0 = r5
            monitor-enter(r4)
            long r0 = r4.f71214q0     // Catch: java.lang.Throwable -> L17
            r2 = 1
            long r0 = r0 | r2
            r4.f71214q0 = r0     // Catch: java.lang.Throwable -> L17
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L17
            r5 = 4
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L17:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L17
            throw r5
    }

    @Override // p338q8.S
    public final void q0(androidx.lifecycle.H<java.lang.Integer> r5) {
            r4 = this;
            r0 = 2
            r4.m0(r0, r5)
            r4.f71061l0 = r5
            monitor-enter(r4)
            long r0 = r4.f71214q0     // Catch: java.lang.Throwable -> L17
            r2 = 4
            long r0 = r0 | r2
            r4.f71214q0 = r0     // Catch: java.lang.Throwable -> L17
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L17
            r5 = 5
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L17:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L17
            throw r5
    }

    @Override // p338q8.S
    public final void r0(androidx.lifecycle.H<java.lang.Float> r5) {
            r4 = this;
            r0 = 1
            r4.m0(r0, r5)
            r4.f71060k0 = r5
            monitor-enter(r4)
            long r0 = r4.f71214q0     // Catch: java.lang.Throwable -> L17
            r2 = 2
            long r0 = r0 | r2
            r4.f71214q0 = r0     // Catch: java.lang.Throwable -> L17
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L17
            r5 = 6
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L17:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L17
            throw r5
    }

    @Override // p338q8.S
    public final void s0(p308oi.l<android.view.View, kotlin.Unit> r5) {
            r4 = this;
            r4.f71064o0 = r5
            monitor-enter(r4)
            long r0 = r4.f71214q0     // Catch: java.lang.Throwable -> L14
            r2 = 64
            long r0 = r0 | r2
            r4.f71214q0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 145(0x91, float:2.03E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.S
    public final void t0(androidx.lifecycle.H<java.lang.Integer> r5) {
            r4 = this;
            r0 = 3
            r4.m0(r0, r5)
            r4.f71059j0 = r5
            monitor-enter(r4)
            long r0 = r4.f71214q0     // Catch: java.lang.Throwable -> L18
            r2 = 8
            long r0 = r0 | r2
            r4.f71214q0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 297(0x129, float:4.16E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // p338q8.S
    public final void u0(androidx.lifecycle.H<java.lang.Integer> r5) {
            r4 = this;
            r0 = 4
            r4.m0(r0, r5)
            r4.f71058i0 = r5
            monitor-enter(r4)
            long r0 = r4.f71214q0     // Catch: java.lang.Throwable -> L18
            r2 = 16
            long r0 = r0 | r2
            r4.f71214q0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71214q0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71214q0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
