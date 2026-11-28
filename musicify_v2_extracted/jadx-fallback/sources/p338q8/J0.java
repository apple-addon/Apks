package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J0 extends p338q8.I0 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f70208d0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70209e0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final p338q8.Vf f70210b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f70211c0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 6
            r0.<init>(r1)
            p338q8.J0.f70208d0 = r0
            java.lang.String r1 = "view_loader_include"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 4
            int[] r2 = new int[]{r2}
            r3 = 2131560360(0x7f0d07a8, float:1.874609E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            java.lang.String r1 = "bubble_tip_standard"
            java.lang.String[] r1 = new java.lang.String[]{r1, r1}
            r2 = 2
            r3 = 3
            int[] r2 = new int[]{r2, r3}
            r3 = 2131558738(0x7f0d0152, float:1.87428E38)
            int[] r3 = new int[]{r3, r3}
            r4 = 1
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.J0.f70209e0 = r0
            r1 = 2131364151(0x7f0a0937, float:1.834813E38)
            r2 = 5
            r0.put(r1, r2)
            return
    }

    public J0(androidx.databinding.f r10, android.view.View r11) {
            r9 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.J0.f70208d0
            android.util.SparseIntArray r1 = p338q8.J0.f70209e0
            r2 = 6
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r10, r11, r2, r0, r1)
            r1 = 1
            r1 = r0[r1]
            r5 = r1
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r1 = 3
            r1 = r0[r1]
            r6 = r1
            q8.T0 r6 = (p338q8.T0) r6
            r1 = 2
            r1 = r0[r1]
            r7 = r1
            q8.T0 r7 = (p338q8.T0) r7
            r1 = 5
            r1 = r0[r1]
            r8 = r1
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r8 = (com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView) r8
            r2 = r9
            r3 = r10
            r4 = r11
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r9 = -1
            r2.f70211c0 = r9
            androidx.constraintlayout.widget.ConstraintLayout r9 = r2.f70132X
            r10 = 0
            r9.setTag(r10)
            q8.T0 r9 = r2.f70133Y
            if (r9 == 0) goto L37
            r9.l = r2
        L37:
            r9 = 0
            r9 = r0[r9]
            android.widget.FrameLayout r9 = (android.widget.FrameLayout) r9
            r9.setTag(r10)
            r9 = 4
            r9 = r0[r9]
            q8.Vf r9 = (p338q8.Vf) r9
            r2.f70210b0 = r9
            if (r9 == 0) goto L4a
            r9.l = r2
        L4a:
            q8.T0 r9 = r2.f70134Z
            if (r9 == 0) goto L50
            r9.l = r2
        L50:
            r9 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r4.setTag(r9, r2)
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
            long r4 = r3.f70211c0     // Catch: java.lang.Throwable -> L14
            r1 = 2
            long r4 = r4 | r1
            r3.f70211c0 = r4     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            return r0
        L14:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            throw r4
        L17:
            q8.T0 r6 = (p338q8.T0) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f70211c0     // Catch: java.lang.Throwable -> L25
            r1 = 1
            long r4 = r4 | r1
            r3.f70211c0 = r4     // Catch: java.lang.Throwable -> L25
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
    public final boolean j0(int r1, java.lang.Object r2) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r7 = this;
            monitor-enter(r7)
            long r0 = r7.f70211c0     // Catch: java.lang.Throwable -> L148
            r2 = 0
            r7.f70211c0 = r2     // Catch: java.lang.Throwable -> L148
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L148
            r4 = 4
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L138
            q8.T0 r0 = r7.f70133Y
            android.view.View r1 = r7.f30564d
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r1 = r1.getDimension(r2)
            r0.o0(r1)
            q8.T0 r0 = r7.f70133Y
            r1 = 1
            r0.t0(r1)
            q8.T0 r0 = r7.f70133Y
            android.view.View r3 = r7.f30564d
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2131166696(0x7f0705e8, float:1.7947645E38)
            float r3 = r3.getDimension(r4)
            r0.v0(r3)
            q8.T0 r0 = r7.f70133Y
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.u0(r3)
            q8.T0 r0 = r7.f70133Y
            r0.A0(r1)
            q8.T0 r0 = r7.f70133Y
            android.view.View r5 = r7.f30564d
            android.content.res.Resources r5 = r5.getResources()
            r6 = 2131166713(0x7f0705f9, float:1.794768E38)
            float r5 = r5.getDimension(r6)
            r0.s0(r5)
            q8.T0 r0 = r7.f70133Y
            android.view.View r5 = r7.f30564d
            android.content.res.Resources r5 = r5.getResources()
            r6 = 2131166712(0x7f0705f8, float:1.7947677E38)
            float r5 = r5.getDimension(r6)
            r0.p0(r5)
            q8.T0 r0 = r7.f70133Y
            android.view.View r5 = r7.f30564d
            android.content.Context r5 = r5.getContext()
            r6 = 2131232854(0x7f080856, float:1.808183E38)
            android.graphics.drawable.Drawable r5 = Bj.a.f(r5, r6)
            r0.q0(r5)
            q8.T0 r0 = r7.f70133Y
            android.view.View r5 = r7.f30564d
            r6 = 2131100658(0x7f0603f2, float:1.7813704E38)
            int r5 = androidx.databinding.ViewDataBinding.p(r5, r6)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r0.r0(r5)
            q8.T0 r0 = r7.f70133Y
            android.view.View r5 = r7.f30564d
            android.content.res.Resources r5 = r5.getResources()
            r6 = 2132020021(0x7f140b35, float:1.9678393E38)
            java.lang.String r5 = r5.getString(r6)
            r0.setTitle(r5)
            q8.T0 r0 = r7.f70133Y
            android.view.View r5 = r7.f30564d
            android.content.res.Resources r5 = r5.getResources()
            r6 = 2132020020(0x7f140b34, float:1.9678391E38)
            java.lang.String r5 = r5.getString(r6)
            r0.w0(r5)
            q8.T0 r0 = r7.f70134Z
            android.view.View r5 = r7.f30564d
            android.content.res.Resources r5 = r5.getResources()
            float r2 = r5.getDimension(r2)
            r0.o0(r2)
            q8.T0 r0 = r7.f70134Z
            r0.t0(r1)
            q8.T0 r0 = r7.f70134Z
            android.view.View r2 = r7.f30564d
            android.content.res.Resources r2 = r2.getResources()
            float r2 = r2.getDimension(r4)
            r0.v0(r2)
            q8.T0 r0 = r7.f70134Z
            r0.u0(r3)
            q8.T0 r0 = r7.f70134Z
            r0.A0(r1)
            q8.T0 r0 = r7.f70134Z
            android.view.View r1 = r7.f30564d
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131166701(0x7f0705ed, float:1.7947655E38)
            float r1 = r1.getDimension(r2)
            r0.s0(r1)
            q8.T0 r0 = r7.f70134Z
            android.view.View r1 = r7.f30564d
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131166700(0x7f0705ec, float:1.7947653E38)
            float r1 = r1.getDimension(r2)
            r0.p0(r1)
            q8.T0 r0 = r7.f70134Z
            android.view.View r1 = r7.f30564d
            android.content.Context r1 = r1.getContext()
            r2 = 2131231988(0x7f0804f4, float:1.8080073E38)
            android.graphics.drawable.Drawable r1 = Bj.a.f(r1, r2)
            r0.q0(r1)
            q8.T0 r0 = r7.f70134Z
            android.view.View r1 = r7.f30564d
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2132020016(0x7f140b30, float:1.9678383E38)
            java.lang.String r1 = r1.getString(r2)
            r0.setTitle(r1)
            q8.T0 r0 = r7.f70134Z
            android.view.View r1 = r7.f30564d
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2132020015(0x7f140b2f, float:1.9678381E38)
            java.lang.String r1 = r1.getString(r2)
            r0.w0(r1)
        L138:
            q8.T0 r0 = r7.f70134Z
            r0.m()
            q8.T0 r0 = r7.f70133Y
            r0.m()
            q8.Vf r7 = r7.f70210b0
            r7.m()
            return
        L148:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L148
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70211c0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L2c
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.T0 r0 = r4.f70134Z
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.T0 r0 = r4.f70133Y
            boolean r0 = r0.v()
            if (r0 == 0) goto L21
            return r1
        L21:
            q8.Vf r4 = r4.f70210b0
            boolean r4 = r4.v()
            if (r4 == 0) goto L2a
            return r1
        L2a:
            r4 = 0
            return r4
        L2c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 4
            r2.f70211c0 = r0     // Catch: java.lang.Throwable -> L19
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            q8.T0 r0 = r2.f70134Z
            r0.x()
            q8.T0 r0 = r2.f70133Y
            r0.x()
            q8.Vf r0 = r2.f70210b0
            r0.x()
            r2.b0()
            return
        L19:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            throw r0
    }
}
