package p338q8;

/* JADX INFO: renamed from: q8.y5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6210y5 extends p338q8.AbstractC6001m {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final android.util.SparseIntArray f73916Z = null;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f73917Y;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6210y5.f73916Z = r0
            r1 = 2131364080(0x7f0a08f0, float:1.8347987E38)
            r2 = 1
            r0.put(r1, r2)
            r1 = 2131364128(0x7f0a0920, float:1.8348084E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131364133(0x7f0a0925, float:1.8348094E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131364494(0x7f0a0a8e, float:1.8348827E38)
            r2 = 4
            r0.put(r1, r2)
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
            r0 = 441(0x1b9, float:6.18E-43)
            if (r0 != r1) goto L8
            java.lang.String r2 = (java.lang.String) r2
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r2 = this;
            monitor-enter(r2)
            r0 = 0
            r2.f73917Y = r0     // Catch: java.lang.Throwable -> L7
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7
            return
        L7:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73917Y     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Le
            r0 = 1
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r0
        Lc:
            r0 = move-exception
            goto L11
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            r4 = 0
            return r4
        L11:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 2
            r2.f73917Y = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
