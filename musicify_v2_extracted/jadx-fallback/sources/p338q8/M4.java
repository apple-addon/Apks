package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M4 extends p338q8.L4 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f70511e0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70512f0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final p338q8.Vf f70513c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f70514d0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 6
            r0.<init>(r1)
            p338q8.M4.f70511e0 = r0
            java.lang.String r1 = "view_loader_include"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 1
            int[] r2 = new int[]{r2}
            r3 = 2131560360(0x7f0d07a8, float:1.874609E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.M4.f70512f0 = r0
            r1 = 2131362134(0x7f0a0156, float:1.834404E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131363601(0x7f0a0711, float:1.8347015E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131363600(0x7f0a0710, float:1.8347013E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131362804(0x7f0a03f4, float:1.8345399E38)
            r2 = 5
            r0.put(r1, r2)
            return
    }

    public M4(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.M4.f70511e0
            android.util.SparseIntArray r1 = p338q8.M4.f70512f0
            r2 = 6
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r2, r0, r1)
            r1 = 2
            r1 = r0[r1]
            r5 = r1
            eightbitlab.com.blurview.BlurTarget r5 = (eightbitlab.com.blurview.BlurTarget) r5
            r1 = 5
            r1 = r0[r1]
            r6 = r1
            androidx.compose.ui.platform.ComposeView r6 = (androidx.compose.ui.platform.ComposeView) r6
            r1 = 0
            r1 = r0[r1]
            r7 = r1
            android.widget.FrameLayout r7 = (android.widget.FrameLayout) r7
            r1 = 4
            r1 = r0[r1]
            r8 = r1
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r8 = (com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView) r8
            r1 = 3
            r1 = r0[r1]
            r9 = r1
            androidx.swiperefreshlayout.widget.SwipeRefreshLayout r9 = (androidx.swiperefreshlayout.widget.SwipeRefreshLayout) r9
            r2 = r10
            r3 = r11
            r4 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r10 = -1
            r2.f70514d0 = r10
            android.widget.FrameLayout r10 = r2.f70417Z
            r11 = 0
            r10.setTag(r11)
            r10 = 1
            r10 = r0[r10]
            q8.Vf r10 = (p338q8.Vf) r10
            r2.f70513c0 = r10
            if (r10 == 0) goto L42
            r10.l = r2
        L42:
            r10 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r4.setTag(r10, r2)
            r2.x()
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
            r2.f70514d0 = r0     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            q8.Vf r2 = r2.f70513c0
            r2.m()
            return
        Lc:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70514d0     // Catch: java.lang.Throwable -> Lc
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
            q8.Vf r4 = r4.f70513c0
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
            r2.f70514d0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.Vf r0 = r2.f70513c0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
