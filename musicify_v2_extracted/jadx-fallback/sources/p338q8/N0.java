package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N0 extends p338q8.K0 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f70614f0 = null;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70615g0 = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final p338q8.AbstractC5996lb f70616d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f70617e0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 7
            r0.<init>(r1)
            p338q8.N0.f70614f0 = r0
            java.lang.String r1 = "player"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 3
            int[] r2 = new int[]{r2}
            r3 = 2131559596(0x7f0d04ac, float:1.874454E38)
            int[] r3 = new int[]{r3}
            r4 = 2
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.N0.f70615g0 = r0
            r1 = 2131362152(0x7f0a0168, float:1.8344077E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131362149(0x7f0a0165, float:1.834407E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131362826(0x7f0a040a, float:1.8345444E38)
            r2 = 6
            r0.put(r1, r2)
            return
    }

    public N0(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.N0.f70614f0
            android.util.SparseIntArray r1 = p338q8.N0.f70615g0
            r2 = 7
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r2, r0, r1)
            r1 = 5
            r1 = r0[r1]
            com.google.android.material.bottomnavigation.BottomNavigationView r1 = (com.google.android.material.bottomnavigation.BottomNavigationView) r1
            r1 = 0
            r1 = r0[r1]
            r5 = r1
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r1 = 4
            r1 = r0[r1]
            android.widget.FrameLayout r1 = (android.widget.FrameLayout) r1
            r1 = 1
            r1 = r0[r1]
            r7 = r1
            android.view.View r7 = (android.view.View) r7
            r1 = 6
            r1 = r0[r1]
            android.widget.FrameLayout r1 = (android.widget.FrameLayout) r1
            r1 = 2
            r1 = r0[r1]
            r9 = r1
            androidx.coordinatorlayout.widget.CoordinatorLayout r9 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r9
            r6 = 0
            r8 = 0
            r2 = r10
            r3 = r11
            r4 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r10 = -1
            r2.f70617e0 = r10
            androidx.constraintlayout.widget.ConstraintLayout r10 = r2.f70310X
            r11 = 0
            r10.setTag(r11)
            android.view.View r10 = r2.f70312Z
            r10.setTag(r11)
            r10 = 3
            r10 = r0[r10]
            q8.lb r10 = (p338q8.AbstractC5996lb) r10
            r2.f70616d0 = r10
            if (r10 == 0) goto L4c
            r10.l = r2
        L4c:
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
            long r3 = r2.f70617e0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f70617e0 = r3     // Catch: java.lang.Throwable -> L12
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
            q8.lb r0 = r0.f70616d0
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
            if (r0 != r3) goto L16
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.o0(r3)
            return r1
        L16:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r11 = this;
            monitor-enter(r11)
            long r0 = r11.f70617e0     // Catch: java.lang.Throwable -> L57
            r2 = 0
            r11.f70617e0 = r2     // Catch: java.lang.Throwable -> L57
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L57
            boolean r4 = r11.f70315c0
            r5 = 6
            long r7 = r0 & r5
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r8 = 0
            if (r7 == 0) goto L23
            if (r7 == 0) goto L1e
            if (r4 == 0) goto L1b
            r9 = 16
        L19:
            long r0 = r0 | r9
            goto L1e
        L1b:
            r9 = 8
            goto L19
        L1e:
            if (r4 == 0) goto L21
            goto L23
        L21:
            r8 = 8
        L23:
            r9 = 4
            long r9 = r9 & r0
            int r4 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r4 == 0) goto L42
            int r4 = androidx.databinding.ViewDataBinding.f30553L
            r7 = 14
            if (r4 < r7) goto L42
            androidx.constraintlayout.widget.ConstraintLayout r4 = r11.f70310X
            android.content.res.Resources r7 = r4.getResources()
            r9 = 2131034119(0x7f050007, float:1.7678747E38)
            boolean r7 = r7.getBoolean(r9)
            r7 = r7 ^ 1
            r4.setFitsSystemWindows(r7)
        L42:
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L51
            android.view.View r0 = r11.f70312Z
            r0.setVisibility(r8)
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r11.f70314b0
            r0.setVisibility(r8)
        L51:
            q8.lb r11 = r11.f70616d0
            r11.m()
            return
        L57:
            r0 = move-exception
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L57
            throw r0
    }

    @Override // p338q8.K0
    public final void o0(boolean r5) {
            r4 = this;
            r4.f70315c0 = r5
            monitor-enter(r4)
            long r0 = r4.f70617e0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f70617e0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 243(0xf3, float:3.4E-43)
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
            long r0 = r4.f70617e0     // Catch: java.lang.Throwable -> Lc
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
            q8.lb r4 = r4.f70616d0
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
            r2.f70617e0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.lb r0 = r2.f70616d0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
