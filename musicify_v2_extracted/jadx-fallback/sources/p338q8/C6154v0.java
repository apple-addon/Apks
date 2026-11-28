package p338q8;

/* JADX INFO: renamed from: q8.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6154v0 extends p338q8.AbstractC6136u {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final android.util.SparseIntArray f73670Y = null;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public long f73671X;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6154v0.f73670Y = r0
            r1 = 2131364666(0x7f0a0b3a, float:1.8349176E38)
            r2 = 1
            r0.put(r1, r2)
            r1 = 2131364086(0x7f0a08f6, float:1.8348E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131362207(0x7f0a019f, float:1.8344188E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131362208(0x7f0a01a0, float:1.834419E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131364557(0x7f0a0acd, float:1.8348954E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131364093(0x7f0a08fd, float:1.8348013E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131364556(0x7f0a0acc, float:1.8348952E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131364092(0x7f0a08fc, float:1.8348011E38)
            r2 = 8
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
            r0 = 248(0xf8, float:3.48E-43)
            if (r0 != r1) goto Lb
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            r2.getClass()
            r0 = 1
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r2 = this;
            monitor-enter(r2)
            r0 = 0
            r2.f73671X = r0     // Catch: java.lang.Throwable -> L7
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
            long r0 = r4.f73671X     // Catch: java.lang.Throwable -> Lc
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
            r2.f73671X = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
