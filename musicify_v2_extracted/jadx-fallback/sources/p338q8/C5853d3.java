package p338q8;

/* JADX INFO: renamed from: q8.d3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5853d3 extends p338q8.AbstractC6001m {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72112a0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72113b0 = null;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final p338q8.Vf f72114Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f72115Z;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 3
            r0.<init>(r1)
            p338q8.C5853d3.f72112a0 = r0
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
            p338q8.C5853d3.f72113b0 = r0
            r1 = 2131362813(0x7f0a03fd, float:1.8345417E38)
            r2 = 2
            r0.put(r1, r2)
            return
    }

    public C5853d3(androidx.databinding.f r4, android.view.View r5) {
            r3 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5853d3.f72112a0
            android.util.SparseIntArray r1 = p338q8.C5853d3.f72113b0
            r2 = 3
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r4, r5, r2, r0, r1)
            r1 = 0
            r1 = r0[r1]
            androidx.coordinatorlayout.widget.CoordinatorLayout r1 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r1
            r2 = 2
            r2 = r0[r2]
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2
            r3.<init>(r4, r5, r1)
            r1 = -1
            r3.f72115Z = r1
            androidx.coordinatorlayout.widget.CoordinatorLayout r4 = r3.f72929X
            r1 = 0
            r4.setTag(r1)
            r4 = 1
            r4 = r0[r4]
            q8.Vf r4 = (p338q8.Vf) r4
            r3.f72114Y = r4
            if (r4 == 0) goto L2b
            r4.l = r3
        L2b:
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
            r10 = this;
            monitor-enter(r10)
            long r0 = r10.f72115Z     // Catch: java.lang.Throwable -> L5d
            r2 = 0
            r10.f72115Z = r2     // Catch: java.lang.Throwable -> L5d
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L5d
            r4 = 1
            long r6 = r0 & r4
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            r7 = 2131034133(0x7f050015, float:1.7678775E38)
            if (r6 == 0) goto L28
            androidx.coordinatorlayout.widget.CoordinatorLayout r8 = r10.f72929X
            android.content.res.Resources r8 = r8.getResources()
            boolean r8 = r8.getBoolean(r7)
            if (r6 == 0) goto L28
            if (r8 == 0) goto L25
            r8 = 4
        L23:
            long r0 = r0 | r8
            goto L28
        L25:
            r8 = 2
            goto L23
        L28:
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L57
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r10.f72929X
            r1 = 0
            p338q8.G0.p(r0, r1)
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r10.f72929X
            android.content.res.Resources r1 = r0.getResources()
            boolean r1 = r1.getBoolean(r7)
            if (r1 == 0) goto L49
            androidx.coordinatorlayout.widget.CoordinatorLayout r1 = r10.f72929X
            r2 = 2131100723(0x7f060433, float:1.7813836E38)
        L44:
            int r1 = androidx.databinding.ViewDataBinding.p(r1, r2)
            goto L4f
        L49:
            androidx.coordinatorlayout.widget.CoordinatorLayout r1 = r10.f72929X
            r2 = 2131099697(0x7f060031, float:1.7811755E38)
            goto L44
        L4f:
            android.graphics.drawable.ColorDrawable r2 = new android.graphics.drawable.ColorDrawable
            r2.<init>(r1)
            r0.setBackground(r2)
        L57:
            q8.Vf r10 = r10.f72114Y
            r10.m()
            return
        L5d:
            r0 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L5d
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72115Z     // Catch: java.lang.Throwable -> Lc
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
            q8.Vf r4 = r4.f72114Y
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
            r2.f72115Z = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.Vf r0 = r2.f72114Y
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
