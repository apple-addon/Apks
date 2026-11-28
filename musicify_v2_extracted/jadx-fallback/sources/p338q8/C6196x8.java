package p338q8;

/* JADX INFO: renamed from: q8.x8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6196x8 extends p338q8.AbstractC5935i0 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73848b0 = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f73849a0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6196x8.f73848b0 = r0
            r1 = 2131363515(0x7f0a06bb, float:1.834684E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131363539(0x7f0a06d3, float:1.834689E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131363541(0x7f0a06d5, float:1.8346894E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131362814(0x7f0a03fe, float:1.834542E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131364099(0x7f0a0903, float:1.8348025E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131363537(0x7f0a06d1, float:1.8346886E38)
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
            r6 = this;
            monitor-enter(r6)
            long r0 = r6.f73849a0     // Catch: java.lang.Throwable -> L2b
            r2 = 0
            r6.f73849a0 = r2     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L2b
            r4 = 1
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L2a
            java.lang.Object r6 = r6.f72576Z
            com.google.android.material.tabs.TabLayout r6 = (com.google.android.material.tabs.TabLayout) r6
            android.content.res.Resources r0 = r6.getResources()
            r1 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r0 = r0.getDimension(r1)
            java.text.DateFormat r1 = p338q8.G0.f69971a
            r1 = 0
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 == 0) goto L2a
            int r0 = (int) r0
            r1 = 0
            r6.setPaddingRelative(r0, r1, r1, r1)
        L2a:
            return
        L2b:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L2b
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73849a0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73849a0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
