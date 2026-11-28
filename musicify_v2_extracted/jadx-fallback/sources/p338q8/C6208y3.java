package p338q8;

/* JADX INFO: renamed from: q8.y3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6208y3 extends p338q8.AbstractC5935i0 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73911b0 = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f73912a0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6208y3.f73911b0 = r0
            r1 = 2131362572(0x7f0a030c, float:1.8344928E38)
            r2 = 1
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f73912a0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f73912a0 = r3     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            r2 = 1
            return r2
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 95
            r1 = 1
            if (r0 != r3) goto La
            com.apple.android.music.common.R0 r4 = (com.apple.android.music.common.R0) r4
            r2.f72576Z = r4
            return r1
        La:
            r0 = 336(0x150, float:4.71E-43)
            if (r0 != r3) goto L14
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            return r1
        L14:
            r0 = 92
            if (r0 != r3) goto L1d
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r2.f72575Y = r4
            return r1
        L1d:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r2 = this;
            monitor-enter(r2)
            r0 = 0
            r2.f73912a0 = r0     // Catch: java.lang.Throwable -> L7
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
            long r0 = r4.f73912a0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73912a0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
