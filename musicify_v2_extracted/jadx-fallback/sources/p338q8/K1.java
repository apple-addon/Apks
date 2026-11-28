package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K1 extends p338q8.AbstractC6188x0 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final android.util.SparseIntArray f70316Z = null;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f70317Y;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.K1.f70316Z = r0
            r1 = 2131364496(0x7f0a0a90, float:1.834883E38)
            r2 = 1
            r0.put(r1, r2)
            r1 = 2131364495(0x7f0a0a8f, float:1.8348829E38)
            r2 = 2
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
    public final boolean j0(int r2, java.lang.Object r3) {
            r1 = this;
            r1 = 255(0xff, float:3.57E-43)
            r0 = 1
            if (r1 != r2) goto L8
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            return r0
        L8:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r2) goto Lf
            java.lang.String r3 = (java.lang.String) r3
            return r0
        Lf:
            r1 = 459(0x1cb, float:6.43E-43)
            if (r1 != r2) goto L16
            java.lang.String r3 = (java.lang.String) r3
            return r0
        L16:
            r1 = 0
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r2 = this;
            monitor-enter(r2)
            r0 = 0
            r2.f70317Y = r0     // Catch: java.lang.Throwable -> L7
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
            long r0 = r4.f70317Y     // Catch: java.lang.Throwable -> Lc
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
            r0 = 8
            r2.f70317Y = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
