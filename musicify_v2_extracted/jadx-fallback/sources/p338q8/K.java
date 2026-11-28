package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K extends p338q8.AbstractC6136u {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final android.util.SparseIntArray f70308Y = null;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public long f70309X;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.K.f70308Y = r0
            r1 = 2131362814(0x7f0a03fe, float:1.834542E38)
            r2 = 1
            r0.put(r1, r2)
            r1 = 2131364563(0x7f0a0ad3, float:1.8348967E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131364136(0x7f0a0928, float:1.83481E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131364135(0x7f0a0927, float:1.8348099E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131364130(0x7f0a0922, float:1.8348088E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131362225(0x7f0a01b1, float:1.8344225E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131361969(0x7f0a00b1, float:1.8343705E38)
            r2 = 7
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
            r0 = 1
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r2 = this;
            monitor-enter(r2)
            r0 = 0
            r2.f70309X = r0     // Catch: java.lang.Throwable -> L7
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
            long r0 = r4.f70309X     // Catch: java.lang.Throwable -> Lc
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
            r0 = 1
            r2.f70309X = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
