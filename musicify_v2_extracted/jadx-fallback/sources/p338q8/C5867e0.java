package p338q8;

/* JADX INFO: renamed from: q8.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5867e0 extends p338q8.AbstractC5850d0 {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72207h0 = null;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72208i0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final p338q8.Vf f72209f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72210g0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 9
            r0.<init>(r1)
            p338q8.C5867e0.f72207h0 = r0
            java.lang.String r1 = "view_loader_include"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 4
            int[] r2 = new int[]{r2}
            r3 = 2131560360(0x7f0d07a8, float:1.874609E38)
            int[] r3 = new int[]{r3}
            r4 = 1
            r0.a(r4, r1, r2, r3)
            java.lang.String r1 = "simple_center_title"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 3
            int[] r2 = new int[]{r2}
            r3 = 2131560243(0x7f0d0733, float:1.8745853E38)
            int[] r3 = new int[]{r3}
            r4 = 2
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5867e0.f72208i0 = r0
            r1 = 2131362134(0x7f0a0156, float:1.834404E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131362002(0x7f0a00d2, float:1.8343772E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131362812(0x7f0a03fc, float:1.8345415E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131362804(0x7f0a03f4, float:1.8345399E38)
            r2 = 8
            r0.put(r1, r2)
            return
    }

    public C5867e0(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5867e0.f72207h0
            android.util.SparseIntArray r1 = p338q8.C5867e0.f72208i0
            r2 = 9
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r2, r0, r1)
            r1 = 6
            r1 = r0[r1]
            com.google.android.material.appbar.AppBarLayout r1 = (com.google.android.material.appbar.AppBarLayout) r1
            r1 = 5
            r1 = r0[r1]
            eightbitlab.com.blurview.BlurTarget r1 = (eightbitlab.com.blurview.BlurTarget) r1
            r1 = 2
            r1 = r0[r1]
            r5 = r1
            com.google.android.material.appbar.CollapsingToolbarLayout r5 = (com.google.android.material.appbar.CollapsingToolbarLayout) r5
            r1 = 1
            r1 = r0[r1]
            r6 = r1
            androidx.coordinatorlayout.widget.CoordinatorLayout r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r6
            r1 = 0
            r1 = r0[r1]
            r7 = r1
            android.widget.FrameLayout r7 = (android.widget.FrameLayout) r7
            r1 = 8
            r1 = r0[r1]
            androidx.compose.ui.platform.ComposeView r1 = (androidx.compose.ui.platform.ComposeView) r1
            r1 = 7
            r1 = r0[r1]
            r8 = r1
            androidx.recyclerview.widget.RecyclerView r8 = (androidx.recyclerview.widget.RecyclerView) r8
            r1 = 3
            r1 = r0[r1]
            r9 = r1
            q8.Wc r9 = (p338q8.Wc) r9
            r2 = r10
            r3 = r11
            r4 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r10 = -1
            r2.f72210g0 = r10
            com.google.android.material.appbar.CollapsingToolbarLayout r10 = r2.f72098X
            r11 = 0
            r10.setTag(r11)
            androidx.coordinatorlayout.widget.CoordinatorLayout r10 = r2.f72099Y
            r10.setTag(r11)
            android.widget.FrameLayout r10 = r2.f72100Z
            r10.setTag(r11)
            r10 = 4
            r10 = r0[r10]
            q8.Vf r10 = (p338q8.Vf) r10
            r2.f72209f0 = r10
            if (r10 == 0) goto L5d
            r10.l = r2
        L5d:
            q8.Wc r10 = r2.f72102b0
            if (r10 == 0) goto L63
            r10.l = r2
        L63:
            r10 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r4.setTag(r10, r2)
            r2.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L17
            if (r4 == r0) goto L6
            goto L28
        L6:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f72210g0     // Catch: java.lang.Throwable -> L14
            r1 = 2
            long r4 = r4 | r1
            r3.f72210g0 = r4     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            return r0
        L14:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            throw r4
        L17:
            q8.Wc r6 = (p338q8.Wc) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f72210g0     // Catch: java.lang.Throwable -> L25
            r1 = 1
            long r4 = r4 | r1
            r3.f72210g0 = r4     // Catch: java.lang.Throwable -> L25
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            return r0
        L25:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            throw r4
        L28:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(androidx.lifecycle.C r2) {
            r1 = this;
            super.g0(r2)
            q8.Wc r0 = r1.f72102b0
            r0.g0(r2)
            q8.Vf r1 = r1.f72209f0
            r1.g0(r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 82
            r1 = 1
            if (r0 != r3) goto Lf
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.o0(r3)
            return r1
        Lf:
            r0 = 418(0x1a2, float:5.86E-43)
            if (r0 != r3) goto L19
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.p0(r4)
            return r1
        L19:
            r0 = 441(0x1b9, float:6.18E-43)
            if (r0 != r3) goto L23
            java.lang.String r4 = (java.lang.String) r4
            r2.setTitle(r4)
            return r1
        L23:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r10 = this;
            monitor-enter(r10)
            long r0 = r10.f72210g0     // Catch: java.lang.Throwable -> L45
            r2 = 0
            r10.f72210g0 = r2     // Catch: java.lang.Throwable -> L45
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L45
            int r4 = r10.f72104d0
            androidx.lifecycle.H<java.lang.Integer> r5 = r10.f72103c0
            java.lang.String r6 = r10.f72105e0
            r7 = 22
            long r7 = r7 & r0
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L25
            if (r5 == 0) goto L1e
            java.lang.Object r5 = r5.getValue()
            java.lang.Integer r5 = (java.lang.Integer) r5
            goto L1f
        L1e:
            r5 = 0
        L1f:
            int r5 = androidx.databinding.ViewDataBinding.e0(r5)
            int r5 = r5 + r4
            goto L26
        L25:
            r5 = 0
        L26:
            r8 = 24
            long r0 = r0 & r8
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 == 0) goto L33
            com.google.android.material.appbar.CollapsingToolbarLayout r1 = r10.f72098X
            float r2 = (float) r5
            I2.f.f(r1, r2)
        L33:
            if (r0 == 0) goto L3a
            q8.Wc r0 = r10.f72102b0
            r0.setTitle(r6)
        L3a:
            q8.Wc r0 = r10.f72102b0
            r0.m()
            q8.Vf r10 = r10.f72209f0
            r10.m()
            return
        L45:
            r0 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L45
            throw r0
    }

    @Override // p338q8.AbstractC5850d0
    public final void o0(int r5) {
            r4 = this;
            r4.f72104d0 = r5
            monitor-enter(r4)
            long r0 = r4.f72210g0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f72210g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 82
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5850d0
    public final void p0(androidx.lifecycle.H<java.lang.Integer> r5) {
            r4 = this;
            r0 = 1
            r4.m0(r0, r5)
            r4.f72103c0 = r5
            monitor-enter(r4)
            long r0 = r4.f72210g0     // Catch: java.lang.Throwable -> L18
            r2 = 2
            long r0 = r0 | r2
            r4.f72210g0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.AbstractC5850d0
    public final void setTitle(java.lang.String r5) {
            r4 = this;
            r4.f72105e0 = r5
            monitor-enter(r4)
            long r0 = r4.f72210g0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f72210g0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f72210g0     // Catch: java.lang.Throwable -> Lc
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
            q8.Wc r0 = r4.f72102b0
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.Vf r4 = r4.f72209f0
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
            r0 = 16
            r2.f72210g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            q8.Wc r0 = r2.f72102b0
            r0.x()
            q8.Vf r0 = r2.f72209f0
            r0.x()
            r2.b0()
            return
        L14:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r0
    }
}
