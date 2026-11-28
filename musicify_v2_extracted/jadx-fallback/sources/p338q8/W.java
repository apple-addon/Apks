package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W extends p338q8.V {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f71397i0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71398j0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final p338q8.K0 f71399f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final android.widget.TextView f71400g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f71401h0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 7
            r0.<init>(r1)
            p338q8.W.f71397i0 = r0
            java.lang.String r1 = "toolbar_collapsing_actionbar"
            java.lang.String r2 = "bottom_navigation"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r2 = 3
            r3 = 4
            int[] r2 = new int[]{r2, r3}
            r3 = 2131560333(0x7f0d078d, float:1.8746035E38)
            r4 = 2131558533(0x7f0d0085, float:1.8742384E38)
            int[] r3 = new int[]{r3, r4}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.W.f71398j0 = r0
            r1 = 2131362558(0x7f0a02fe, float:1.83449E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131362449(0x7f0a0291, float:1.8344679E38)
            r2 = 6
            r0.put(r1, r2)
            return
    }

    public W(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.W.f71397i0
            android.util.SparseIntArray r1 = p338q8.W.f71398j0
            r2 = 7
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r2, r0, r1)
            r1 = 3
            r1 = r0[r1]
            r5 = r1
            q8.yf r5 = (p338q8.AbstractC6220yf) r5
            r1 = 6
            r1 = r0[r1]
            r6 = r1
            androidx.compose.ui.platform.ComposeView r6 = (androidx.compose.ui.platform.ComposeView) r6
            r1 = 0
            r1 = r0[r1]
            r7 = r1
            androidx.coordinatorlayout.widget.CoordinatorLayout r7 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r7
            r1 = 5
            r1 = r0[r1]
            r8 = r1
            com.apple.android.music.common.views.DialogFrameLayout r8 = (com.apple.android.music.common.views.DialogFrameLayout) r8
            r1 = 1
            r1 = r0[r1]
            r9 = r1
            android.widget.FrameLayout r9 = (android.widget.FrameLayout) r9
            r2 = r10
            r3 = r11
            r4 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r10 = -1
            r2.f71401h0 = r10
            q8.yf r10 = r2.f71286X
            if (r10 == 0) goto L37
            r10.l = r2
        L37:
            androidx.coordinatorlayout.widget.CoordinatorLayout r10 = r2.f71288Z
            r11 = 0
            r10.setTag(r11)
            r10 = 4
            r10 = r0[r10]
            q8.K0 r10 = (p338q8.K0) r10
            r2.f71399f0 = r10
            if (r10 == 0) goto L48
            r10.l = r2
        L48:
            r10 = 2
            r10 = r0[r10]
            android.widget.TextView r10 = (android.widget.TextView) r10
            r2.f71400g0 = r10
            r10.setTag(r11)
            android.widget.FrameLayout r10 = r2.f71290b0
            r10.setTag(r11)
            r10 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r4.setTag(r10, r2)
            r2.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L2b
            if (r4 == r0) goto L1a
            r1 = 2
            if (r4 == r1) goto L9
            goto L3c
        L9:
            q8.yf r6 = (p338q8.AbstractC6220yf) r6
            if (r5 != 0) goto L3c
            monitor-enter(r3)
            long r4 = r3.f71401h0     // Catch: java.lang.Throwable -> L17
            r1 = 4
            long r4 = r4 | r1
            r3.f71401h0 = r4     // Catch: java.lang.Throwable -> L17
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L17
            return r0
        L17:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L17
            throw r4
        L1a:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L3c
            monitor-enter(r3)
            long r4 = r3.f71401h0     // Catch: java.lang.Throwable -> L28
            r1 = 2
            long r4 = r4 | r1
            r3.f71401h0 = r4     // Catch: java.lang.Throwable -> L28
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            return r0
        L28:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            throw r4
        L2b:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L3c
            monitor-enter(r3)
            long r4 = r3.f71401h0     // Catch: java.lang.Throwable -> L39
            r1 = 1
            long r4 = r4 | r1
            r3.f71401h0 = r4     // Catch: java.lang.Throwable -> L39
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L39
            return r0
        L39:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L39
            throw r4
        L3c:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(androidx.lifecycle.C r2) {
            r1 = this;
            super.g0(r2)
            q8.yf r0 = r1.f71286X
            r0.g0(r2)
            q8.K0 r1 = r1.f71399f0
            r1.g0(r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 297(0x129, float:4.16E-43)
            r1 = 1
            if (r0 != r5) goto Lb
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            r4.o0(r6)
            return r1
        Lb:
            r0 = 389(0x185, float:5.45E-43)
            if (r0 != r5) goto L12
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            return r1
        L12:
            r0 = 418(0x1a2, float:5.86E-43)
            if (r0 != r5) goto L1c
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            r4.p0(r6)
            return r1
        L1c:
            r0 = 287(0x11f, float:4.02E-43)
            if (r0 != r5) goto L37
            java.lang.String r6 = (java.lang.String) r6
            r4.f71293e0 = r6
            monitor-enter(r4)
            long r5 = r4.f71401h0     // Catch: java.lang.Throwable -> L34
            r2 = 16
            long r5 = r5 | r2
            r4.f71401h0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r19 = this;
            r1 = r19
            monitor-enter(r19)
            long r2 = r1.f71401h0     // Catch: java.lang.Throwable -> L8e
            r4 = 0
            r1.f71401h0 = r4     // Catch: java.lang.Throwable -> L8e
            monitor-exit(r19)     // Catch: java.lang.Throwable -> L8e
            androidx.lifecycle.H<java.lang.Integer> r0 = r1.f71292d0
            androidx.lifecycle.H<java.lang.Integer> r6 = r1.f71291c0
            java.lang.String r7 = r1.f71293e0
            r8 = 33
            long r10 = r2 & r8
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r11 = 0
            if (r10 == 0) goto L28
            if (r0 == 0) goto L22
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            goto L23
        L22:
            r0 = 0
        L23:
            int r0 = androidx.databinding.ViewDataBinding.e0(r0)
            goto L29
        L28:
            r0 = r11
        L29:
            r12 = 34
            long r14 = r2 & r12
            int r10 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r10 == 0) goto L39
            if (r6 == 0) goto L39
            java.lang.Object r10 = r6.getValue()
            java.lang.Integer r10 = (java.lang.Integer) r10
        L39:
            r14 = 48
            long r16 = r2 & r14
            int r10 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r10 == 0) goto L59
            if (r7 == 0) goto L46
            r16 = 1
            goto L48
        L46:
            r16 = r11
        L48:
            if (r10 == 0) goto L54
            if (r16 == 0) goto L51
            r17 = 128(0x80, double:6.3E-322)
        L4e:
            long r2 = r2 | r17
            goto L54
        L51:
            r17 = 64
            goto L4e
        L54:
            if (r16 == 0) goto L57
            goto L59
        L57:
            r11 = 8
        L59:
            long r12 = r12 & r2
            int r10 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r10 == 0) goto L63
            q8.yf r10 = r1.f71286X
            r10.o0(r6)
        L63:
            long r8 = r8 & r2
            int r6 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r6 == 0) goto L74
            q8.K0 r6 = r1.f71399f0
            r6.getClass()
            android.widget.FrameLayout r6 = r1.f71290b0
            r8 = 0
            float r0 = (float) r0
            p338q8.G0.A(r6, r8, r0)
        L74:
            long r2 = r2 & r14
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L83
            android.widget.TextView r0 = r1.f71400g0
            r0.setVisibility(r11)
            android.widget.TextView r0 = r1.f71400g0
            I2.e.a(r0, r7)
        L83:
            q8.yf r0 = r1.f71286X
            r0.m()
            q8.K0 r0 = r1.f71399f0
            r0.m()
            return
        L8e:
            r0 = move-exception
            monitor-exit(r19)     // Catch: java.lang.Throwable -> L8e
            throw r0
    }

    @Override // p338q8.V
    public final void o0(androidx.lifecycle.H<java.lang.Integer> r5) {
            r4 = this;
            r0 = 0
            r4.m0(r0, r5)
            r4.f71292d0 = r5
            monitor-enter(r4)
            long r0 = r4.f71401h0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f71401h0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.V
    public final void p0(androidx.lifecycle.H<java.lang.Integer> r5) {
            r4 = this;
            r0 = 1
            r4.m0(r0, r5)
            r4.f71291c0 = r5
            monitor-enter(r4)
            long r0 = r4.f71401h0     // Catch: java.lang.Throwable -> L18
            r2 = 2
            long r0 = r0 | r2
            r4.f71401h0 = r0     // Catch: java.lang.Throwable -> L18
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
            long r0 = r4.f71401h0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L23
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.yf r0 = r4.f71286X
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.K0 r4 = r4.f71399f0
            boolean r4 = r4.v()
            if (r4 == 0) goto L21
            return r1
        L21:
            r4 = 0
            return r4
        L23:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 32
            r2.f71401h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            q8.yf r0 = r2.f71286X
            r0.x()
            q8.K0 r0 = r2.f71399f0
            r0.x()
            r2.b0()
            return
        L14:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r0
    }
}
