package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Cc extends p338q8.Bc {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final android.util.SparseIntArray f69726d0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f69727c0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Cc.f69726d0 = r0
            r1 = 2131361940(0x7f0a0094, float:1.8343647E38)
            r2 = 1
            r0.put(r1, r2)
            r1 = 2131362404(0x7f0a0264, float:1.8344588E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131364305(0x7f0a09d1, float:1.8348443E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131364308(0x7f0a09d4, float:1.834845E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131364307(0x7f0a09d3, float:1.8348447E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131362576(0x7f0a0310, float:1.8344936E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131364006(0x7f0a08a6, float:1.8347837E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131362577(0x7f0a0311, float:1.8344939E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131364105(0x7f0a0909, float:1.8348038E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131364106(0x7f0a090a, float:1.834804E38)
            r2 = 10
            r0.put(r1, r2)
            r1 = 2131364104(0x7f0a0908, float:1.8348036E38)
            r2 = 11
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
            r1 = 318(0x13e, float:4.46E-43)
            r0 = 1
            if (r1 != r2) goto L8
            java.lang.String r3 = (java.lang.String) r3
            return r0
        L8:
            r1 = 445(0x1bd, float:6.24E-43)
            if (r1 != r2) goto Lf
            java.lang.Integer r3 = (java.lang.Integer) r3
            return r0
        Lf:
            r1 = 317(0x13d, float:4.44E-43)
            if (r1 != r2) goto L16
            java.lang.String r3 = (java.lang.String) r3
            return r0
        L16:
            r1 = 62
            if (r1 != r2) goto L1d
            java.lang.String r3 = (java.lang.String) r3
            return r0
        L1d:
            r1 = 461(0x1cd, float:6.46E-43)
            if (r1 != r2) goto L24
            java.lang.String r3 = (java.lang.String) r3
            return r0
        L24:
            r1 = 0
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r2 = this;
            monitor-enter(r2)
            r0 = 0
            r2.f69727c0 = r0     // Catch: java.lang.Throwable -> L7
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
            long r0 = r4.f69727c0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 32
            r2.f69727c0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
