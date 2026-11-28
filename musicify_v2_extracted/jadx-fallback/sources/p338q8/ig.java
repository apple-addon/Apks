package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ig extends p338q8.AbstractC5816b0 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72663a0 = null;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f72664Z;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.ig.f72663a0 = r0
            r1 = 2131362228(0x7f0a01b4, float:1.834423E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131364326(0x7f0a09e6, float:1.8348486E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131362404(0x7f0a0264, float:1.8344588E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131363938(0x7f0a0862, float:1.8347699E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131363355(0x7f0a061b, float:1.8346516E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131363354(0x7f0a061a, float:1.8346514E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131363627(0x7f0a072b, float:1.8347068E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131364567(0x7f0a0ad7, float:1.8348975E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131363702(0x7f0a0776, float:1.834722E38)
            r2 = 10
            r0.put(r1, r2)
            r1 = 2131362236(0x7f0a01bc, float:1.8344247E38)
            r2 = 11
            r0.put(r1, r2)
            r1 = 2131363933(0x7f0a085d, float:1.8347689E38)
            r2 = 12
            r0.put(r1, r2)
            r1 = 2131361955(0x7f0a00a3, float:1.8343677E38)
            r2 = 13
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
            long r0 = r6.f72664Z     // Catch: java.lang.Throwable -> L18
            r2 = 0
            r6.f72664Z = r2     // Catch: java.lang.Throwable -> L18
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L18
            r4 = 1
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L17
            java.lang.Object r6 = r6.f71882X
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            r0 = 0
            r6.setDefaultBackgroundVisible(r0)
        L17:
            return
        L18:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L18
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72664Z     // Catch: java.lang.Throwable -> Lc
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
            r2.f72664Z = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
