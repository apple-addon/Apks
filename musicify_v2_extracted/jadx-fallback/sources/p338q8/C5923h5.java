package p338q8;

/* JADX INFO: renamed from: q8.h5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5923h5 extends p338q8.AbstractC6136u {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72521Z = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72522a0 = null;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final p338q8.Vf f72523X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f72524Y;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 3
            r0.<init>(r1)
            p338q8.C5923h5.f72521Z = r0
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
            p338q8.C5923h5.f72522a0 = r0
            r1 = 2131363655(0x7f0a0747, float:1.8347125E38)
            r2 = 2
            r0.put(r1, r2)
            return
    }

    public C5923h5(androidx.databinding.f r5, android.view.View r6) {
            r4 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5923h5.f72521Z
            android.util.SparseIntArray r1 = p338q8.C5923h5.f72522a0
            r2 = 3
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r5, r6, r2, r0, r1)
            r1 = 2
            r1 = r0[r1]
            androidx.recyclerview.widget.RecyclerView r1 = (androidx.recyclerview.widget.RecyclerView) r1
            r1 = 0
            r4.<init>(r5, r6, r1)
            r2 = -1
            r4.f72524Y = r2
            r5 = 1
            r5 = r0[r5]
            q8.Vf r5 = (p338q8.Vf) r5
            r4.f72523X = r5
            if (r5 == 0) goto L21
            r5.l = r4
        L21:
            r5 = r0[r1]
            android.widget.FrameLayout r5 = (android.widget.FrameLayout) r5
            r0 = 0
            r5.setTag(r0)
            r5 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r5, r4)
            r4.x()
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
            r2.f72524Y = r0     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            q8.Vf r2 = r2.f72523X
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
            long r0 = r4.f72524Y     // Catch: java.lang.Throwable -> Lc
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
            q8.Vf r4 = r4.f72523X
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
            r2.f72524Y = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.Vf r0 = r2.f72523X
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
