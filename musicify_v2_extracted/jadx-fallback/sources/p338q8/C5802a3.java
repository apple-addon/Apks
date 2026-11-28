package p338q8;

/* JADX INFO: renamed from: q8.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5802a3 extends p338q8.Z2 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final android.view.View f71809Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f71810a0;

    public C5802a3(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 1
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 0
            r5.<init>(r6, r7, r2)
            r3 = -1
            r5.f71810a0 = r3
            r6 = r0[r2]
            android.view.View r6 = (android.view.View) r6
            r5.f71809Z = r6
            r6.setTag(r1)
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            r5.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 413(0x19d, float:5.79E-43)
            if (r1 != r5) goto L20
            java.lang.Float r6 = (java.lang.Float) r6
            float r5 = r6.floatValue()
            r4.f71679X = r5
            monitor-enter(r4)
            long r5 = r4.f71810a0     // Catch: java.lang.Throwable -> L1d
            r2 = 1
            long r5 = r5 | r2
            r4.f71810a0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 129(0x81, float:1.81E-43)
            if (r1 != r5) goto L3f
            java.lang.Float r6 = (java.lang.Float) r6
            float r5 = r6.floatValue()
            r4.f71680Y = r5
            monitor-enter(r4)
            long r5 = r4.f71810a0     // Catch: java.lang.Throwable -> L3c
            r2 = 2
            long r5 = r5 | r2
            r4.f71810a0 = r5     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L3c:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            throw r5
        L3f:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r9 = this;
            monitor-enter(r9)
            long r0 = r9.f71810a0     // Catch: java.lang.Throwable -> L25
            r2 = 0
            r9.f71810a0 = r2     // Catch: java.lang.Throwable -> L25
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L25
            float r4 = r9.f71679X
            float r5 = r9.f71680Y
            r6 = 5
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            r7 = 6
            long r0 = r0 & r7
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 == 0) goto L1d
            android.view.View r1 = r9.f71809Z
            p338q8.I8.z(r1, r4)
        L1d:
            if (r0 == 0) goto L24
            android.view.View r9 = r9.f71809Z
            p338q8.I8.y(r9, r5)
        L24:
            return
        L25:
            r0 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L25
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71810a0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 4
            r2.f71810a0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
