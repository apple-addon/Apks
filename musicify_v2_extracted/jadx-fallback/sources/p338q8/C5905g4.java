package p338q8;

/* JADX INFO: renamed from: q8.g4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5905g4 extends p338q8.AbstractC5888f4 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72414c0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f72415b0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5905g4.f72414c0 = r0
            r1 = 2131362235(0x7f0a01bb, float:1.8344245E38)
            r2 = 1
            r0.put(r1, r2)
            r1 = 2131361986(0x7f0a00c2, float:1.834374E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131361989(0x7f0a00c5, float:1.8343746E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131361988(0x7f0a00c4, float:1.8343744E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131361987(0x7f0a00c3, float:1.8343742E38)
            r2 = 5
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
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 133(0x85, float:1.86E-43)
            r1 = 1
            if (r0 != r3) goto Lf
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.o0(r3)
            return r1
        Lf:
            r0 = 299(0x12b, float:4.19E-43)
            if (r0 != r3) goto L1d
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.p0(r3)
            return r1
        L1d:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r12 = this;
            monitor-enter(r12)
            long r0 = r12.f72415b0     // Catch: java.lang.Throwable -> L43
            r2 = 0
            r12.f72415b0 = r2     // Catch: java.lang.Throwable -> L43
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L43
            boolean r4 = r12.f72309a0
            boolean r5 = r12.f72308Z
            r6 = 7
            long r8 = r0 & r6
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 == 0) goto L1f
            if (r8 == 0) goto L1f
            if (r5 == 0) goto L1c
            r8 = 16
        L1a:
            long r0 = r0 | r8
            goto L1f
        L1c:
            r8 = 8
            goto L1a
        L1f:
            long r8 = r0 & r6
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 0
            if (r8 == 0) goto L38
            if (r5 == 0) goto L29
            r4 = 1
        L29:
            if (r8 == 0) goto L34
            if (r4 == 0) goto L31
            r10 = 64
        L2f:
            long r0 = r0 | r10
            goto L34
        L31:
            r10 = 32
            goto L2f
        L34:
            if (r4 == 0) goto L38
            r9 = 8
        L38:
            long r0 = r0 & r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L42
            androidx.constraintlayout.widget.ConstraintLayout r12 = r12.f72307Y
            r12.setVisibility(r9)
        L42:
            return
        L43:
            r0 = move-exception
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L43
            throw r0
    }

    @Override // p338q8.AbstractC5888f4
    public final void o0(boolean r5) {
            r4 = this;
            r4.f72309a0 = r5
            monitor-enter(r4)
            long r0 = r4.f72415b0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f72415b0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 133(0x85, float:1.86E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5888f4
    public final void p0(boolean r5) {
            r4 = this;
            r4.f72308Z = r5
            monitor-enter(r4)
            long r0 = r4.f72415b0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f72415b0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 299(0x12b, float:4.19E-43)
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
            long r0 = r4.f72415b0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72415b0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
