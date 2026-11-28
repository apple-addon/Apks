package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I5 extends p338q8.H5 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70150e0 = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f70151d0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.I5.f70150e0 = r0
            r1 = 2131362275(0x7f0a01e3, float:1.8344326E38)
            r2 = 1
            r0.put(r1, r2)
            r1 = 2131362235(0x7f0a01bb, float:1.8344245E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131361986(0x7f0a00c2, float:1.834374E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131361989(0x7f0a00c5, float:1.8343746E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131361988(0x7f0a00c4, float:1.8343744E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131361987(0x7f0a00c3, float:1.8343742E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131362610(0x7f0a0332, float:1.8345005E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131362486(0x7f0a02b6, float:1.8344754E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131363620(0x7f0a0724, float:1.8347054E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131364099(0x7f0a0903, float:1.8348025E38)
            r2 = 10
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
            r2.f70151d0 = r0     // Catch: java.lang.Throwable -> L7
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
            long r0 = r4.f70151d0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70151d0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
