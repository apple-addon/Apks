package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Yf extends p338q8.Xf {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71661d0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f71662c0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Yf.f71661d0 = r0
            r1 = 2131363769(0x7f0a07b9, float:1.8347356E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131363760(0x7f0a07b0, float:1.8347338E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131363766(0x7f0a07b6, float:1.834735E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131363762(0x7f0a07b2, float:1.8347342E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131363763(0x7f0a07b3, float:1.8347344E38)
            r2 = 6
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
            r6 = this;
            monitor-enter(r6)
            long r0 = r6.f71662c0     // Catch: java.lang.Throwable -> L16
            r2 = 0
            r6.f71662c0 = r2     // Catch: java.lang.Throwable -> L16
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L16
            r4 = 1
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L15
            com.apple.android.music.player.PlayerTransitionImageView r6 = r6.f71591a0
            r0 = 0
            r6.setDefaultBackgroundVisible(r0)
        L15:
            return
        L16:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L16
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71662c0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71662c0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
