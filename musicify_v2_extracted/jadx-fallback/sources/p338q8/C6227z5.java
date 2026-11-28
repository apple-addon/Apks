package p338q8;

/* JADX INFO: renamed from: q8.z5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6227z5 extends p338q8.AbstractC6136u {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final android.util.SparseIntArray f74029Y = null;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public long f74030X;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6227z5.f74029Y = r0
            r1 = 2131364199(0x7f0a0967, float:1.8348228E38)
            r2 = 1
            r0.put(r1, r2)
            r1 = 2131364338(0x7f0a09f2, float:1.834851E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131364328(0x7f0a09e8, float:1.834849E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131363654(0x7f0a0746, float:1.8347123E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131364337(0x7f0a09f1, float:1.8348508E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131364336(0x7f0a09f0, float:1.8348506E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131364332(0x7f0a09ec, float:1.8348498E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131364331(0x7f0a09eb, float:1.8348496E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131364334(0x7f0a09ee, float:1.8348502E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131362429(0x7f0a027d, float:1.8344638E38)
            r2 = 10
            r0.put(r1, r2)
            r1 = 2131362428(0x7f0a027c, float:1.8344636E38)
            r2 = 11
            r0.put(r1, r2)
            r1 = 2131362430(0x7f0a027e, float:1.834464E38)
            r2 = 12
            r0.put(r1, r2)
            r1 = 2131364626(0x7f0a0b12, float:1.8349094E38)
            r2 = 13
            r0.put(r1, r2)
            r1 = 2131364625(0x7f0a0b11, float:1.8349092E38)
            r2 = 14
            r0.put(r1, r2)
            r1 = 2131364627(0x7f0a0b13, float:1.8349096E38)
            r2 = 15
            r0.put(r1, r2)
            r1 = 2131364327(0x7f0a09e7, float:1.8348488E38)
            r2 = 16
            r0.put(r1, r2)
            r1 = 2131364329(0x7f0a09e9, float:1.8348492E38)
            r2 = 17
            r0.put(r1, r2)
            r1 = 2131364155(0x7f0a093b, float:1.834814E38)
            r2 = 18
            r0.put(r1, r2)
            r1 = 2131362811(0x7f0a03fb, float:1.8345413E38)
            r2 = 19
            r0.put(r1, r2)
            r1 = 2131364333(0x7f0a09ed, float:1.83485E38)
            r2 = 20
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
            r2.f74030X = r0     // Catch: java.lang.Throwable -> L7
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
            long r0 = r4.f74030X     // Catch: java.lang.Throwable -> Lc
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
            r2.f74030X = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
