package p338q8;

/* JADX INFO: renamed from: q8.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5833c0 extends p338q8.AbstractC5816b0 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f71961b0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71962c0 = null;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final p338q8.Vf f71963Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f71964a0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 6
            r0.<init>(r1)
            p338q8.C5833c0.f71961b0 = r0
            java.lang.String r1 = "view_loader_include"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 4
            int[] r2 = new int[]{r2}
            r3 = 2131560360(0x7f0d07a8, float:1.874609E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            java.lang.String r1 = "button_a"
            java.lang.String r2 = "button_a_inverse"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r2 = 2
            r3 = 3
            int[] r2 = new int[]{r2, r3}
            r3 = 2131558739(0x7f0d0153, float:1.8742802E38)
            r4 = 2131558740(0x7f0d0154, float:1.8742804E38)
            int[] r3 = new int[]{r3, r4}
            r4 = 1
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5833c0.f71962c0 = r0
            r1 = 2131362473(0x7f0a02a9, float:1.8344728E38)
            r2 = 5
            r0.put(r1, r2)
            return
    }

    public C5833c0(androidx.databinding.f r5, android.view.View r6) {
            r4 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5833c0.f71961b0
            android.util.SparseIntArray r1 = p338q8.C5833c0.f71962c0
            r2 = 6
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r5, r6, r2, r0, r1)
            r1 = 3
            r1 = r0[r1]
            q8.X0 r1 = (p338q8.X0) r1
            r2 = 2
            r2 = r0[r2]
            q8.V0 r2 = (p338q8.V0) r2
            r3 = 5
            r3 = r0[r3]
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            r3 = 2
            r4.<init>(r5, r6, r3)
            r4.f71882X = r1
            r4.f71883Y = r2
            r1 = -1
            r4.f71964a0 = r1
            java.lang.Object r5 = r4.f71882X
            q8.X0 r5 = (p338q8.X0) r5
            if (r5 == 0) goto L2c
            r5.l = r4
        L2c:
            java.lang.Object r5 = r4.f71883Y
            q8.V0 r5 = (p338q8.V0) r5
            if (r5 == 0) goto L34
            r5.l = r4
        L34:
            r5 = 0
            r5 = r0[r5]
            android.widget.FrameLayout r5 = (android.widget.FrameLayout) r5
            r1 = 0
            r5.setTag(r1)
            r5 = 4
            r5 = r0[r5]
            q8.Vf r5 = (p338q8.Vf) r5
            r4.f71963Z = r5
            if (r5 == 0) goto L48
            r5.l = r4
        L48:
            r5 = 1
            r5 = r0[r5]
            android.widget.RelativeLayout r5 = (android.widget.RelativeLayout) r5
            r5.setTag(r1)
            r5 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r5, r4)
            r4.x()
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
            q8.V0 r6 = (p338q8.V0) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f71964a0     // Catch: java.lang.Throwable -> L14
            r1 = 2
            long r4 = r4 | r1
            r3.f71964a0 = r4     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            return r0
        L14:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            throw r4
        L17:
            q8.X0 r6 = (p338q8.X0) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f71964a0     // Catch: java.lang.Throwable -> L25
            r1 = 1
            long r4 = r4 | r1
            r3.f71964a0 = r4     // Catch: java.lang.Throwable -> L25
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
            r2 = this;
            monitor-enter(r2)
            r0 = 0
            r2.f71964a0 = r0     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r0 = r2.f71883Y
            q8.V0 r0 = (p338q8.V0) r0
            r0.m()
            java.lang.Object r0 = r2.f71882X
            q8.X0 r0 = (p338q8.X0) r0
            r0.m()
            q8.Vf r2 = r2.f71963Z
            r2.m()
            return
        L1a:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1a
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71964a0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L30
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            java.lang.Object r0 = r4.f71883Y
            q8.V0 r0 = (p338q8.V0) r0
            boolean r0 = r0.v()
            if (r0 == 0) goto L1a
            return r1
        L1a:
            java.lang.Object r0 = r4.f71882X
            q8.X0 r0 = (p338q8.X0) r0
            boolean r0 = r0.v()
            if (r0 == 0) goto L25
            return r1
        L25:
            q8.Vf r4 = r4.f71963Z
            boolean r4 = r4.v()
            if (r4 == 0) goto L2e
            return r1
        L2e:
            r4 = 0
            return r4
        L30:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 4
            r2.f71964a0 = r0     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r0 = r2.f71883Y
            q8.V0 r0 = (p338q8.V0) r0
            r0.x()
            java.lang.Object r0 = r2.f71882X
            q8.X0 r0 = (p338q8.X0) r0
            r0.x()
            q8.Vf r0 = r2.f71963Z
            r0.x()
            r2.b0()
            return
        L1d:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1d
            throw r0
    }
}
