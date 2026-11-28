package p338q8;

/* JADX INFO: renamed from: q8.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6070q0 extends p338q8.AbstractC6053p0 {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73233g0 = null;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73234h0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final android.widget.FrameLayout f73235e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f73236f0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 7
            r0.<init>(r1)
            p338q8.C6070q0.f73233g0 = r0
            java.lang.String r1 = "view_loader_include"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 3
            int[] r2 = new int[]{r2}
            r3 = 2131560360(0x7f0d07a8, float:1.874609E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            java.lang.String r1 = "bubble_tip_standard"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 2
            int[] r2 = new int[]{r2}
            r3 = 2131558738(0x7f0d0152, float:1.87428E38)
            int[] r3 = new int[]{r3}
            r4 = 1
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6070q0.f73234h0 = r0
            r1 = 2131362773(0x7f0a03d5, float:1.8345336E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131364151(0x7f0a0937, float:1.834813E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131362804(0x7f0a03f4, float:1.8345399E38)
            r2 = 6
            r0.put(r1, r2)
            return
    }

    public C6070q0(androidx.databinding.f r12, android.view.View r13) {
            r11 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C6070q0.f73233g0
            android.util.SparseIntArray r1 = p338q8.C6070q0.f73234h0
            r2 = 7
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r12, r13, r2, r0, r1)
            r1 = 1
            r1 = r0[r1]
            r5 = r1
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r1 = 4
            r1 = r0[r1]
            r6 = r1
            com.apple.android.music.library.FastScroller r6 = (com.apple.android.music.library.FastScroller) r6
            r1 = 6
            r1 = r0[r1]
            r7 = r1
            androidx.compose.ui.platform.ComposeView r7 = (androidx.compose.ui.platform.ComposeView) r7
            r1 = 3
            r1 = r0[r1]
            r8 = r1
            q8.Vf r8 = (p338q8.Vf) r8
            r1 = 2
            r1 = r0[r1]
            r9 = r1
            q8.T0 r9 = (p338q8.T0) r9
            r1 = 5
            r1 = r0[r1]
            r10 = r1
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r10 = (com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView) r10
            r2 = r11
            r3 = r12
            r4 = r13
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            r11 = -1
            r2.f73236f0 = r11
            androidx.constraintlayout.widget.ConstraintLayout r11 = r2.f73163X
            r12 = 0
            r11.setTag(r12)
            q8.Vf r11 = r2.f73166a0
            if (r11 == 0) goto L43
            r11.l = r2
        L43:
            r11 = 0
            r11 = r0[r11]
            android.widget.FrameLayout r11 = (android.widget.FrameLayout) r11
            r2.f73235e0 = r11
            r11.setTag(r12)
            q8.T0 r11 = r2.f73167b0
            if (r11 == 0) goto L53
            r11.l = r2
        L53:
            r11 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r4.setTag(r11, r2)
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
            q8.T0 r6 = (p338q8.T0) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f73236f0     // Catch: java.lang.Throwable -> L14
            r1 = 2
            long r4 = r4 | r1
            r3.f73236f0 = r4     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            return r0
        L14:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            throw r4
        L17:
            q8.Vf r6 = (p338q8.Vf) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f73236f0     // Catch: java.lang.Throwable -> L25
            r1 = 1
            long r4 = r4 | r1
            r3.f73236f0 = r4     // Catch: java.lang.Throwable -> L25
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
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 363(0x16b, float:5.09E-43)
            if (r1 != r5) goto L20
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f73169d0 = r5
            monitor-enter(r4)
            long r5 = r4.f73236f0     // Catch: java.lang.Throwable -> L1d
            r2 = 4
            long r5 = r5 | r2
            r4.f73236f0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r4 = 451(0x1c3, float:6.32E-43)
            if (r4 != r5) goto L2a
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r6.getClass()
            return r0
        L2a:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r7 = this;
            monitor-enter(r7)
            long r0 = r7.f73236f0     // Catch: java.lang.Throwable -> Lb9
            r2 = 0
            r7.f73236f0 = r2     // Catch: java.lang.Throwable -> Lb9
            monitor-exit(r7)     // Catch: java.lang.Throwable -> Lb9
            int r4 = r7.f73169d0
            r5 = 20
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 == 0) goto L17
            android.widget.FrameLayout r5 = r7.f73235e0
            float r4 = (float) r4
            I2.f.f(r5, r4)
        L17:
            r4 = 16
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lae
            q8.T0 r0 = r7.f73167b0
            android.view.View r1 = r7.f30564d
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r1 = r1.getDimension(r2)
            r0.o0(r1)
            q8.T0 r0 = r7.f73167b0
            r1 = 1
            r0.t0(r1)
            q8.T0 r0 = r7.f73167b0
            android.view.View r2 = r7.f30564d
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131166696(0x7f0705e8, float:1.7947645E38)
            float r2 = r2.getDimension(r3)
            r0.v0(r2)
            q8.T0 r0 = r7.f73167b0
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.u0(r2)
            q8.T0 r0 = r7.f73167b0
            r0.A0(r1)
            q8.T0 r0 = r7.f73167b0
            android.view.View r1 = r7.f30564d
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131166701(0x7f0705ed, float:1.7947655E38)
            float r1 = r1.getDimension(r2)
            r0.s0(r1)
            q8.T0 r0 = r7.f73167b0
            android.view.View r1 = r7.f30564d
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131166700(0x7f0705ec, float:1.7947653E38)
            float r1 = r1.getDimension(r2)
            r0.p0(r1)
            q8.T0 r0 = r7.f73167b0
            android.view.View r1 = r7.f30564d
            android.content.Context r1 = r1.getContext()
            r2 = 2131231988(0x7f0804f4, float:1.8080073E38)
            android.graphics.drawable.Drawable r1 = Bj.a.f(r1, r2)
            r0.q0(r1)
            q8.T0 r0 = r7.f73167b0
            android.view.View r1 = r7.f30564d
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2132020016(0x7f140b30, float:1.9678383E38)
            java.lang.String r1 = r1.getString(r2)
            r0.setTitle(r1)
            q8.T0 r0 = r7.f73167b0
            android.view.View r1 = r7.f30564d
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2132020014(0x7f140b2e, float:1.967838E38)
            java.lang.String r1 = r1.getString(r2)
            r0.w0(r1)
        Lae:
            q8.T0 r0 = r7.f73167b0
            r0.m()
            q8.Vf r7 = r7.f73166a0
            r7.m()
            return
        Lb9:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> Lb9
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73236f0     // Catch: java.lang.Throwable -> Lc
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
            q8.T0 r0 = r4.f73167b0
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.Vf r4 = r4.f73166a0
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
            r2.f73236f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            q8.T0 r0 = r2.f73167b0
            r0.x()
            q8.Vf r0 = r2.f73166a0
            r0.x()
            r2.b0()
            return
        L14:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r0
    }
}
