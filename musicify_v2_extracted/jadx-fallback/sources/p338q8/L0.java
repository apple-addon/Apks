package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L0 extends p338q8.K0 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f70403f0 = null;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70404g0 = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final p338q8.AbstractC5996lb f70405d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f70406e0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 6
            r0.<init>(r1)
            p338q8.L0.f70403f0 = r0
            java.lang.String r1 = "player"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 2
            int[] r2 = new int[]{r2}
            r3 = 2131559596(0x7f0d04ac, float:1.874454E38)
            int[] r3 = new int[]{r3}
            r4 = 1
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.L0.f70404g0 = r0
            r1 = 2131362152(0x7f0a0168, float:1.8344077E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131362149(0x7f0a0165, float:1.834407E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131363889(0x7f0a0831, float:1.83476E38)
            r2 = 5
            r0.put(r1, r2)
            return
    }

    public L0(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.L0.f70403f0
            android.util.SparseIntArray r1 = p338q8.L0.f70404g0
            r2 = 6
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r2, r0, r1)
            r1 = 4
            r1 = r0[r1]
            com.google.android.material.bottomnavigation.BottomNavigationView r1 = (com.google.android.material.bottomnavigation.BottomNavigationView) r1
            r1 = 0
            r1 = r0[r1]
            r6 = r1
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            r1 = 3
            r1 = r0[r1]
            android.widget.FrameLayout r1 = (android.widget.FrameLayout) r1
            r1 = 5
            r1 = r0[r1]
            r8 = r1
            android.view.View r8 = (android.view.View) r8
            r1 = 1
            r1 = r0[r1]
            r9 = r1
            androidx.coordinatorlayout.widget.CoordinatorLayout r9 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r9
            r7 = 0
            r5 = 0
            r2 = r10
            r3 = r11
            r4 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r10 = -1
            r2.f70406e0 = r10
            androidx.constraintlayout.widget.ConstraintLayout r10 = r2.f70311Y
            r11 = 0
            r10.setTag(r11)
            r10 = 2
            r10 = r0[r10]
            q8.lb r10 = (p338q8.AbstractC5996lb) r10
            r2.f70405d0 = r10
            if (r10 == 0) goto L42
            r10.l = r2
        L42:
            androidx.coordinatorlayout.widget.CoordinatorLayout r10 = r2.f70314b0
            r10.setTag(r11)
            r10 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r4.setTag(r10, r2)
            r2.x()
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
            long r3 = r2.f70406e0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f70406e0 = r3     // Catch: java.lang.Throwable -> L12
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

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(androidx.lifecycle.C r1) {
            r0 = this;
            super.g0(r1)
            q8.lb r0 = r0.f70405d0
            r0.g0(r1)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 297(0x129, float:4.16E-43)
            r1 = 1
            if (r0 != r3) goto L8
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            return r1
        L8:
            r0 = 243(0xf3, float:3.4E-43)
            if (r0 != r3) goto L15
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.f70315c0 = r3
            return r1
        L15:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r6 = this;
            monitor-enter(r6)
            long r0 = r6.f70406e0     // Catch: java.lang.Throwable -> L2d
            r2 = 0
            r6.f70406e0 = r2     // Catch: java.lang.Throwable -> L2d
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L2d
            r4 = 4
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L27
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r1 = 14
            if (r0 < r1) goto L27
            androidx.constraintlayout.widget.ConstraintLayout r0 = r6.f70311Y
            android.content.res.Resources r1 = r0.getResources()
            r2 = 2131034119(0x7f050007, float:1.7678747E38)
            boolean r1 = r1.getBoolean(r2)
            r1 = r1 ^ 1
            r0.setFitsSystemWindows(r1)
        L27:
            q8.lb r6 = r6.f70405d0
            r6.m()
            return
        L2d:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L2d
            throw r0
    }

    @Override // p338q8.K0
    public final void o0(boolean r1) {
            r0 = this;
            r0.f70315c0 = r1
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70406e0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L1a
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.lb r4 = r4.f70405d0
            boolean r4 = r4.v()
            if (r4 == 0) goto L18
            return r1
        L18:
            r4 = 0
            return r4
        L1a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 4
            r2.f70406e0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.lb r0 = r2.f70405d0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
