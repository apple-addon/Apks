package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4 extends p338q8.B4 {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f69700k0 = null;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final android.util.SparseIntArray f69701l0 = null;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final p338q8.Vf f69702i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f69703j0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 10
            r0.<init>(r1)
            p338q8.C4.f69700k0 = r0
            java.lang.String r1 = "view_loader_include"
            java.lang.String r2 = "search_offline_layout"
            java.lang.String r3 = "listen_now_page_header_c2_profile"
            java.lang.String r4 = "search_layout"
            java.lang.String[] r1 = new java.lang.String[]{r3, r4, r1, r2}
            r2 = 5
            r3 = 6
            r4 = 3
            r5 = 4
            int[] r2 = new int[]{r4, r5, r2, r3}
            r3 = 2131560360(0x7f0d07a8, float:1.874609E38)
            r4 = 2131560219(0x7f0d071b, float:1.8745804E38)
            r5 = 2131559433(0x7f0d0409, float:1.874421E38)
            r6 = 2131560214(0x7f0d0716, float:1.8745794E38)
            int[] r3 = new int[]{r5, r6, r3, r4}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C4.f69701l0 = r0
            r1 = 2131362134(0x7f0a0156, float:1.834404E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131363510(0x7f0a06b6, float:1.834683E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131362804(0x7f0a03f4, float:1.8345399E38)
            r2 = 9
            r0.put(r1, r2)
            return
    }

    public C4(androidx.databinding.f r14, android.view.View r15) {
            r13 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C4.f69700k0
            android.util.SparseIntArray r1 = p338q8.C4.f69701l0
            r3 = 10
            java.lang.Object[] r12 = androidx.databinding.ViewDataBinding.C(r14, r15, r3, r0, r1)
            r0 = 7
            r0 = r12[r0]
            r3 = r0
            eightbitlab.com.blurview.BlurTarget r3 = (eightbitlab.com.blurview.BlurTarget) r3
            r0 = 9
            r0 = r12[r0]
            androidx.compose.ui.platform.ComposeView r0 = (androidx.compose.ui.platform.ComposeView) r0
            r1 = 4
            r1 = r12[r1]
            r5 = r1
            q8.lc r5 = (p338q8.AbstractC5997lc) r5
            r1 = 2
            r1 = r12[r1]
            r6 = r1
            eightbitlab.com.blurview.BlurView r6 = (eightbitlab.com.blurview.BlurView) r6
            r1 = 8
            r1 = r12[r1]
            r7 = r1
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r7 = (com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView) r7
            r1 = 0
            r1 = r12[r1]
            r8 = r1
            androidx.constraintlayout.widget.ConstraintLayout r8 = (androidx.constraintlayout.widget.ConstraintLayout) r8
            r1 = 6
            r1 = r12[r1]
            r9 = r1
            q8.qc r9 = (p338q8.AbstractC6082qc) r9
            r1 = 1
            r1 = r12[r1]
            r10 = r1
            android.widget.Space r10 = (android.widget.Space) r10
            r1 = 3
            r1 = r12[r1]
            r11 = r1
            q8.S8 r11 = (p338q8.S8) r11
            r1 = r14
            r2 = r15
            r4 = r0
            r0 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r3 = -1
            r13.f69703j0 = r3
            q8.lc r1 = r13.f69600Z
            if (r1 == 0) goto L52
            r1.l = r13
        L52:
            eightbitlab.com.blurview.BlurView r1 = r13.f69601a0
            r3 = 0
            r1.setTag(r3)
            androidx.constraintlayout.widget.ConstraintLayout r1 = r13.f69603c0
            r1.setTag(r3)
            r1 = 5
            r1 = r12[r1]
            q8.Vf r1 = (p338q8.Vf) r1
            r13.f69702i0 = r1
            if (r1 == 0) goto L68
            r1.l = r13
        L68:
            q8.qc r1 = r13.f69604d0
            if (r1 == 0) goto L6e
            r1.l = r13
        L6e:
            android.widget.Space r1 = r13.f69605e0
            r1.setTag(r3)
            q8.S8 r1 = r13.f69606f0
            if (r1 == 0) goto L79
            r1.l = r13
        L79:
            r1 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r15.setTag(r1, r13)
            r13.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L3f
            if (r4 == r0) goto L2e
            r1 = 2
            if (r4 == r1) goto L1d
            r1 = 3
            if (r4 == r1) goto Lc
            goto L50
        Lc:
            q8.lc r6 = (p338q8.AbstractC5997lc) r6
            if (r5 != 0) goto L50
            monitor-enter(r3)
            long r4 = r3.f69703j0     // Catch: java.lang.Throwable -> L1a
            r1 = 8
            long r4 = r4 | r1
            r3.f69703j0 = r4     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1a
            return r0
        L1a:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1a
            throw r4
        L1d:
            q8.S8 r6 = (p338q8.S8) r6
            if (r5 != 0) goto L50
            monitor-enter(r3)
            long r4 = r3.f69703j0     // Catch: java.lang.Throwable -> L2b
            r1 = 4
            long r4 = r4 | r1
            r3.f69703j0 = r4     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2b
            return r0
        L2b:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2b
            throw r4
        L2e:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L50
            monitor-enter(r3)
            long r4 = r3.f69703j0     // Catch: java.lang.Throwable -> L3c
            r1 = 2
            long r4 = r4 | r1
            r3.f69703j0 = r4     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3c
            return r0
        L3c:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3c
            throw r4
        L3f:
            q8.qc r6 = (p338q8.AbstractC6082qc) r6
            if (r5 != 0) goto L50
            monitor-enter(r3)
            long r4 = r3.f69703j0     // Catch: java.lang.Throwable -> L4d
            r1 = 1
            long r4 = r4 | r1
            r3.f69703j0 = r4     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4d
            return r0
        L4d:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4d
            throw r4
        L50:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(androidx.lifecycle.C r2) {
            r1 = this;
            super.g0(r2)
            q8.S8 r0 = r1.f69606f0
            r0.g0(r2)
            q8.lc r0 = r1.f69600Z
            r0.g0(r2)
            q8.Vf r0 = r1.f69702i0
            r0.g0(r2)
            q8.qc r1 = r1.f69604d0
            r1.g0(r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 226(0xe2, float:3.17E-43)
            r1 = 1
            if (r0 != r3) goto Lf
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.o0(r3)
            return r1
        Lf:
            r0 = 418(0x1a2, float:5.86E-43)
            if (r0 != r3) goto L19
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.p0(r4)
            return r1
        L19:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r12 = this;
            monitor-enter(r12)
            long r0 = r12.f69703j0     // Catch: java.lang.Throwable -> L87
            r2 = 0
            r12.f69703j0 = r2     // Catch: java.lang.Throwable -> L87
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L87
            boolean r4 = r12.f69608h0
            androidx.lifecycle.H<java.lang.Integer> r5 = r12.f69607g0
            r6 = 48
            long r8 = r0 & r6
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 0
            if (r8 == 0) goto L25
            if (r8 == 0) goto L20
            if (r4 == 0) goto L1d
            r10 = 128(0x80, double:6.3E-322)
        L1b:
            long r0 = r0 | r10
            goto L20
        L1d:
            r10 = 64
            goto L1b
        L20:
            if (r4 == 0) goto L25
            r4 = 8
            goto L26
        L25:
            r4 = r9
        L26:
            r10 = 34
            long r10 = r10 & r0
            int r8 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r8 == 0) goto L3b
            if (r5 == 0) goto L36
            java.lang.Object r5 = r5.getValue()
            java.lang.Integer r5 = (java.lang.Integer) r5
            goto L37
        L36:
            r5 = 0
        L37:
            int r9 = androidx.databinding.ViewDataBinding.e0(r5)
        L3b:
            long r5 = r0 & r6
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 == 0) goto L4d
            q8.lc r5 = r12.f69600Z
            android.view.View r5 = r5.f30564d
            r5.setVisibility(r4)
            eightbitlab.com.blurview.BlurView r5 = r12.f69601a0
            r5.setVisibility(r4)
        L4d:
            r4 = 32
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            if (r0 == 0) goto L6a
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r2 = 21
            if (r0 < r2) goto L61
            eightbitlab.com.blurview.BlurView r0 = r12.f69601a0
            r2 = 1
            r0.setClipToOutline(r2)
        L61:
            q8.S8 r0 = r12.f69606f0
            java.lang.Float r2 = java.lang.Float.valueOf(r1)
            r0.o0(r2)
        L6a:
            if (r8 == 0) goto L72
            android.widget.Space r0 = r12.f69605e0
            float r2 = (float) r9
            p338q8.G0.A(r0, r2, r1)
        L72:
            q8.S8 r0 = r12.f69606f0
            r0.m()
            q8.lc r0 = r12.f69600Z
            r0.m()
            q8.Vf r0 = r12.f69702i0
            r0.m()
            q8.qc r12 = r12.f69604d0
            r12.m()
            return
        L87:
            r0 = move-exception
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L87
            throw r0
    }

    @Override // p338q8.B4
    public final void o0(boolean r5) {
            r4 = this;
            r4.f69608h0 = r5
            monitor-enter(r4)
            long r0 = r4.f69703j0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f69703j0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 226(0xe2, float:3.17E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.B4
    public final void p0(androidx.lifecycle.H<java.lang.Integer> r5) {
            r4 = this;
            r0 = 1
            r4.m0(r0, r5)
            r4.f69607g0 = r5
            monitor-enter(r4)
            long r0 = r4.f69703j0     // Catch: java.lang.Throwable -> L18
            r2 = 2
            long r0 = r0 | r2
            r4.f69703j0 = r0     // Catch: java.lang.Throwable -> L18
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
            long r0 = r4.f69703j0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L35
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.S8 r0 = r4.f69606f0
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.lc r0 = r4.f69600Z
            boolean r0 = r0.v()
            if (r0 == 0) goto L21
            return r1
        L21:
            q8.Vf r0 = r4.f69702i0
            boolean r0 = r0.v()
            if (r0 == 0) goto L2a
            return r1
        L2a:
            q8.qc r4 = r4.f69604d0
            boolean r4 = r4.v()
            if (r4 == 0) goto L33
            return r1
        L33:
            r4 = 0
            return r4
        L35:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 32
            r2.f69703j0 = r0     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1e
            q8.S8 r0 = r2.f69606f0
            r0.x()
            q8.lc r0 = r2.f69600Z
            r0.x()
            q8.Vf r0 = r2.f69702i0
            r0.x()
            q8.qc r0 = r2.f69604d0
            r0.x()
            r2.b0()
            return
        L1e:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1e
            throw r0
    }
}
