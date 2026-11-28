package p338q8;

/* JADX INFO: renamed from: q8.uc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6149uc extends p338q8.AbstractC6001m {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73654a0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73655b0 = null;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final p338q8.Vf f73656Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f73657Z;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 5
            r0.<init>(r1)
            p338q8.C6149uc.f73654a0 = r0
            java.lang.String r1 = "view_loader_include"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 2
            int[] r2 = new int[]{r2}
            r3 = 2131560360(0x7f0d07a8, float:1.874609E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6149uc.f73655b0 = r0
            r1 = 2131363655(0x7f0a0747, float:1.8347125E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131362558(0x7f0a02fe, float:1.83449E38)
            r2 = 4
            r0.put(r1, r2)
            return
    }

    public C6149uc(androidx.databinding.f r4, android.view.View r5) {
            r3 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C6149uc.f73654a0
            android.util.SparseIntArray r1 = p338q8.C6149uc.f73655b0
            r2 = 5
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r4, r5, r2, r0, r1)
            r1 = 0
            r1 = r0[r1]
            androidx.coordinatorlayout.widget.CoordinatorLayout r1 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r1
            r2 = 4
            r2 = r0[r2]
            com.apple.android.music.common.views.DialogFrameLayout r2 = (com.apple.android.music.common.views.DialogFrameLayout) r2
            r2 = 3
            r2 = r0[r2]
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2
            r3.<init>(r4, r5, r1)
            r1 = -1
            r3.f73657Z = r1
            androidx.coordinatorlayout.widget.CoordinatorLayout r4 = r3.f72929X
            r1 = 0
            r4.setTag(r1)
            r4 = 2
            r4 = r0[r4]
            q8.Vf r4 = (p338q8.Vf) r4
            r3.f73656Y = r4
            if (r4 == 0) goto L30
            r4.l = r3
        L30:
            r4 = 1
            r4 = r0[r4]
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r4.setTag(r1)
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
            r6 = this;
            monitor-enter(r6)
            long r0 = r6.f73657Z     // Catch: java.lang.Throwable -> L1b
            r2 = 0
            r6.f73657Z = r2     // Catch: java.lang.Throwable -> L1b
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L1b
            r4 = 1
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L15
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r6.f72929X
            r1 = 0
            p338q8.G0.p(r0, r1)
        L15:
            q8.Vf r6 = r6.f73656Y
            r6.m()
            return
        L1b:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L1b
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73657Z     // Catch: java.lang.Throwable -> Lc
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
            q8.Vf r4 = r4.f73656Y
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
            r0 = 1
            r2.f73657Z = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.Vf r0 = r2.f73656Y
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
