package p338q8;

/* JADX INFO: renamed from: q8.k2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5970k2 extends p338q8.AbstractC6001m {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72767b0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72768c0 = null;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final p338q8.Vf f72769Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final p338q8.K0 f72770Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f72771a0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 6
            r0.<init>(r1)
            p338q8.C5970k2.f72767b0 = r0
            java.lang.String r1 = "view_loader_include"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 3
            int[] r2 = new int[]{r2}
            r3 = 2131560360(0x7f0d07a8, float:1.874609E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            java.lang.String r1 = "bottom_navigation"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 2
            int[] r2 = new int[]{r2}
            r3 = 2131558533(0x7f0d0085, float:1.8742384E38)
            int[] r3 = new int[]{r3}
            r4 = 1
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5970k2.f72768c0 = r0
            r1 = 2131362481(0x7f0a02b1, float:1.8344744E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131363597(0x7f0a070d, float:1.8347007E38)
            r2 = 5
            r0.put(r1, r2)
            return
    }

    public C5970k2(androidx.databinding.f r4, android.view.View r5) {
            r3 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5970k2.f72767b0
            android.util.SparseIntArray r1 = p338q8.C5970k2.f72768c0
            r2 = 6
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r4, r5, r2, r0, r1)
            r1 = 4
            r1 = r0[r1]
            android.widget.RelativeLayout r1 = (android.widget.RelativeLayout) r1
            r1 = 1
            r1 = r0[r1]
            androidx.coordinatorlayout.widget.CoordinatorLayout r1 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r1
            r2 = 5
            r2 = r0[r2]
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            r3.<init>(r4, r5, r1)
            r1 = -1
            r3.f72771a0 = r1
            androidx.coordinatorlayout.widget.CoordinatorLayout r4 = r3.f72929X
            r1 = 0
            r4.setTag(r1)
            r4 = 0
            r4 = r0[r4]
            android.widget.FrameLayout r4 = (android.widget.FrameLayout) r4
            r4.setTag(r1)
            r4 = 3
            r4 = r0[r4]
            q8.Vf r4 = (p338q8.Vf) r4
            r3.f72769Y = r4
            if (r4 == 0) goto L38
            r4.l = r3
        L38:
            r4 = 2
            r4 = r0[r4]
            q8.K0 r4 = (p338q8.K0) r4
            r3.f72770Z = r4
            if (r4 == 0) goto L43
            r4.l = r3
        L43:
            r4 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r4, r3)
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r1, java.lang.Object r2) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r2 = this;
            monitor-enter(r2)
            r0 = 0
            r2.f72771a0 = r0     // Catch: java.lang.Throwable -> L11
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L11
            q8.K0 r0 = r2.f72770Z
            r0.m()
            q8.Vf r2 = r2.f72769Y
            r2.m()
            return
        L11:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L11
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72771a0     // Catch: java.lang.Throwable -> Lc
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
            q8.K0 r0 = r4.f72770Z
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.Vf r4 = r4.f72769Y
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
            r0 = 1
            r2.f72771a0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            q8.K0 r0 = r2.f72770Z
            r0.x()
            q8.Vf r0 = r2.f72769Y
            r0.x()
            r2.b0()
            return
        L14:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r0
    }
}
