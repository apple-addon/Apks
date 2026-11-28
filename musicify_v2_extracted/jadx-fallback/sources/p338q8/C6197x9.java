package p338q8;

/* JADX INFO: renamed from: q8.x9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6197x9 extends p338q8.AbstractC6180w9 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f73850c0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 249(0xf9, float:3.49E-43)
            r1 = 1
            if (r0 != r3) goto Lf
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.p0(r3)
            return r1
        Lf:
            r0 = 238(0xee, float:3.34E-43)
            if (r0 != r3) goto L1d
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.o0(r3)
            return r1
        L1d:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r14 = this;
            monitor-enter(r14)
            long r0 = r14.f73850c0     // Catch: java.lang.Throwable -> L55
            r2 = 0
            r14.f73850c0 = r2     // Catch: java.lang.Throwable -> L55
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L55
            boolean r4 = r14.f73780b0
            boolean r5 = r14.f73779a0
            r6 = 5
            long r8 = r0 & r6
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 0
            if (r8 == 0) goto L20
            if (r8 == 0) goto L21
            if (r4 == 0) goto L1d
            r10 = 16
        L1b:
            long r0 = r0 | r10
            goto L21
        L1d:
            r10 = 8
            goto L1b
        L20:
            r4 = r9
        L21:
            r10 = 6
            long r12 = r0 & r10
            int r8 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r8 == 0) goto L34
            if (r8 == 0) goto L35
            if (r5 == 0) goto L31
            r8 = 64
        L2f:
            long r0 = r0 | r8
            goto L35
        L31:
            r8 = 32
            goto L2f
        L34:
            r5 = r9
        L35:
            long r8 = r0 & r10
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 17
            if (r8 == 0) goto L46
            int r8 = androidx.databinding.ViewDataBinding.f30553L
            if (r8 < r9) goto L46
            android.widget.LinearLayout r8 = r14.f73777Y
            r8.setLayoutDirection(r5)
        L46:
            long r0 = r0 & r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L54
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            if (r0 < r9) goto L54
            android.widget.LinearLayout r14 = r14.f73778Z
            r14.setLayoutDirection(r4)
        L54:
            return
        L55:
            r0 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L55
            throw r0
    }

    @Override // p338q8.AbstractC6180w9
    public final void o0(boolean r5) {
            r4 = this;
            r4.f73779a0 = r5
            monitor-enter(r4)
            long r0 = r4.f73850c0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f73850c0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 238(0xee, float:3.34E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6180w9
    public final void p0(boolean r5) {
            r4 = this;
            r4.f73780b0 = r5
            monitor-enter(r4)
            long r0 = r4.f73850c0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f73850c0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 249(0xf9, float:3.49E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73850c0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73850c0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
