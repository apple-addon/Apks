package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L1 extends p338q8.AbstractC5816b0 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f70407b0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70408c0 = null;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final p338q8.Vf f70409Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f70410a0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 5
            r0.<init>(r1)
            p338q8.L1.f70407b0 = r0
            java.lang.String r1 = "view_loader_include"
            java.lang.String[] r2 = new java.lang.String[]{r1}
            r3 = 3
            int[] r3 = new int[]{r3}
            r4 = 2131560360(0x7f0d07a8, float:1.874609E38)
            int[] r5 = new int[]{r4}
            r6 = 0
            r0.a(r6, r2, r3, r5)
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 2
            int[] r2 = new int[]{r2}
            int[] r3 = new int[]{r4}
            r4 = 1
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.L1.f70408c0 = r0
            r1 = 2131364048(0x7f0a08d0, float:1.8347922E38)
            r2 = 4
            r0.put(r1, r2)
            return
    }

    public L1(androidx.databinding.f r5, android.view.View r6) {
            r4 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.L1.f70407b0
            android.util.SparseIntArray r1 = p338q8.L1.f70408c0
            r2 = 5
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r5, r6, r2, r0, r1)
            r1 = 1
            r1 = r0[r1]
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
            r2 = 3
            r2 = r0[r2]
            q8.Vf r2 = (p338q8.Vf) r2
            r3 = 4
            r3 = r0[r3]
            androidx.recyclerview.widget.RecyclerView r3 = (androidx.recyclerview.widget.RecyclerView) r3
            r3 = 1
            r4.<init>(r5, r6, r3)
            r4.f71882X = r1
            r4.f71883Y = r2
            r1 = -1
            r4.f70410a0 = r1
            java.lang.Object r5 = r4.f71882X
            android.widget.LinearLayout r5 = (android.widget.LinearLayout) r5
            r1 = 0
            r5.setTag(r1)
            java.lang.Object r5 = r4.f71883Y
            q8.Vf r5 = (p338q8.Vf) r5
            if (r5 == 0) goto L34
            r5.l = r4
        L34:
            r5 = 0
            r5 = r0[r5]
            android.widget.FrameLayout r5 = (android.widget.FrameLayout) r5
            r5.setTag(r1)
            r5 = 2
            r5 = r0[r5]
            q8.Vf r5 = (p338q8.Vf) r5
            r4.f70409Z = r5
            if (r5 == 0) goto L47
            r5.l = r4
        L47:
            r5 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r5, r4)
            r4.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            q8.Vf r5 = (p338q8.Vf) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f70410a0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f70410a0 = r3     // Catch: java.lang.Throwable -> L12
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
            r2.f70410a0 = r0     // Catch: java.lang.Throwable -> L13
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
            q8.Vf r0 = r2.f70409Z
            r0.m()
            java.lang.Object r2 = r2.f71883Y
            q8.Vf r2 = (p338q8.Vf) r2
            r2.m()
            return
        L13:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70410a0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L25
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.Vf r0 = r4.f70409Z
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            java.lang.Object r4 = r4.f71883Y
            q8.Vf r4 = (p338q8.Vf) r4
            boolean r4 = r4.v()
            if (r4 == 0) goto L23
            return r1
        L23:
            r4 = 0
            return r4
        L25:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 2
            r2.f70410a0 = r0     // Catch: java.lang.Throwable -> L16
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L16
            q8.Vf r0 = r2.f70409Z
            r0.x()
            java.lang.Object r0 = r2.f71883Y
            q8.Vf r0 = (p338q8.Vf) r0
            r0.x()
            r2.b0()
            return
        L16:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L16
            throw r0
    }
}
