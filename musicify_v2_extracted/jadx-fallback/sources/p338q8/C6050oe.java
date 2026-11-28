package p338q8;

/* JADX INFO: renamed from: q8.oe, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6050oe extends p338q8.AbstractC5816b0 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final android.view.View f73154Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f73155a0;

    public C6050oe(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 1
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 0
            r5.<init>(r6, r7, r2)
            r3 = -1
            r5.f73155a0 = r3
            r6 = r0[r2]
            android.view.View r6 = (android.view.View) r6
            r5.f73154Z = r6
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
            r1 = 211(0xd3, float:2.96E-43)
            if (r1 != r5) goto L1c
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f71882X = r6
            monitor-enter(r4)
            long r5 = r4.f73155a0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f73155a0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 26
            if (r1 != r5) goto L37
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f71883Y = r6
            monitor-enter(r4)
            long r5 = r4.f73155a0     // Catch: java.lang.Throwable -> L34
            r2 = 2
            long r5 = r5 | r2
            r4.f73155a0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r8 = this;
            monitor-enter(r8)
            long r0 = r8.f73155a0     // Catch: java.lang.Throwable -> L1d
            r2 = 0
            r8.f73155a0 = r2     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r4 = r8.f71882X
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            java.lang.Object r5 = r8.f71883Y
            java.lang.Integer r5 = (java.lang.Integer) r5
            r6 = 7
            long r0 = r0 & r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L1c
            android.view.View r8 = r8.f73154Z
            p338q8.T1.f(r8, r4, r5)
        L1c:
            return
        L1d:
            r0 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L1d
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73155a0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73155a0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
