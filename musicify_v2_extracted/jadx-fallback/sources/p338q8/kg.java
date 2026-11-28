package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class kg extends p338q8.jg {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72821g0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f72822f0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.kg.f72821g0 = r0
            r1 = 2131362069(0x7f0a0115, float:1.8343908E38)
            r2 = 1
            r0.put(r1, r2)
            r1 = 2131364326(0x7f0a09e6, float:1.8348486E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131362404(0x7f0a0264, float:1.8344588E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131363353(0x7f0a0619, float:1.8346512E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131364567(0x7f0a0ad7, float:1.8348975E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131363702(0x7f0a0776, float:1.834722E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131362236(0x7f0a01bc, float:1.8344247E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131364390(0x7f0a0a26, float:1.8348616E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131362809(0x7f0a03f9, float:1.834541E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131364387(0x7f0a0a23, float:1.834861E38)
            r2 = 10
            r0.put(r1, r2)
            r1 = 2131363933(0x7f0a085d, float:1.8347689E38)
            r2 = 11
            r0.put(r1, r2)
            r1 = 2131362121(0x7f0a0149, float:1.8344014E38)
            r2 = 12
            r0.put(r1, r2)
            r1 = 2131364249(0x7f0a0999, float:1.834833E38)
            r2 = 13
            r0.put(r1, r2)
            r1 = 2131361955(0x7f0a00a3, float:1.8343677E38)
            r2 = 14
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
            r2.f72822f0 = r0     // Catch: java.lang.Throwable -> L7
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
            long r0 = r4.f72822f0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72822f0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
