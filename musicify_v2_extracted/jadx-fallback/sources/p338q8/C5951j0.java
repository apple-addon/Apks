package p338q8;

/* JADX INFO: renamed from: q8.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5951j0 extends p338q8.AbstractC5935i0 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72677b0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72678c0 = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f72679a0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 4
            r0.<init>(r1)
            p338q8.C5951j0.f72677b0 = r0
            java.lang.String r1 = "button_a"
            java.lang.String r2 = "button_a_inverse"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r2 = 1
            r3 = 2
            int[] r2 = new int[]{r2, r3}
            r3 = 2131558739(0x7f0d0153, float:1.8742802E38)
            r4 = 2131558740(0x7f0d0154, float:1.8742804E38)
            int[] r3 = new int[]{r3, r4}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5951j0.f72678c0 = r0
            r1 = 2131362473(0x7f0a02a9, float:1.8344728E38)
            r2 = 3
            r0.put(r1, r2)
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
            long r4 = r3.f72679a0     // Catch: java.lang.Throwable -> L14
            r1 = 2
            long r4 = r4 | r1
            r3.f72679a0 = r4     // Catch: java.lang.Throwable -> L14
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
            long r4 = r3.f72679a0     // Catch: java.lang.Throwable -> L25
            r1 = 1
            long r4 = r4 | r1
            r3.f72679a0 = r4     // Catch: java.lang.Throwable -> L25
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
            r2.f72679a0 = r0     // Catch: java.lang.Throwable -> L15
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L15
            java.lang.Object r0 = r2.f72575Y
            q8.V0 r0 = (p338q8.V0) r0
            r0.m()
            java.lang.Object r2 = r2.f72574X
            q8.X0 r2 = (p338q8.X0) r2
            r2.m()
            return
        L15:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L15
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72679a0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L27
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            java.lang.Object r0 = r4.f72575Y
            q8.V0 r0 = (p338q8.V0) r0
            boolean r0 = r0.v()
            if (r0 == 0) goto L1a
            return r1
        L1a:
            java.lang.Object r4 = r4.f72574X
            q8.X0 r4 = (p338q8.X0) r4
            boolean r4 = r4.v()
            if (r4 == 0) goto L25
            return r1
        L25:
            r4 = 0
            return r4
        L27:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 4
            r2.f72679a0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            java.lang.Object r0 = r2.f72575Y
            q8.V0 r0 = (p338q8.V0) r0
            r0.x()
            java.lang.Object r0 = r2.f72574X
            q8.X0 r0 = (p338q8.X0) r0
            r0.x()
            r2.b0()
            return
        L18:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            throw r0
    }
}
