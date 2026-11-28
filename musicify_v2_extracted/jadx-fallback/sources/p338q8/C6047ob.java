package p338q8;

/* JADX INFO: renamed from: q8.ob, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6047ob extends p338q8.AbstractC6030nb {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73148b0 = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f73149a0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6047ob.f73148b0 = r0
            r1 = 2131364132(0x7f0a0924, float:1.8348092E38)
            r2 = 1
            r0.put(r1, r2)
            r1 = 2131363610(0x7f0a071a, float:1.8347034E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131363611(0x7f0a071b, float:1.8347036E38)
            r2 = 3
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L26
        L3:
            com.apple.android.music.player.Y0 r5 = (com.apple.android.music.player.Y0) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f73149a0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f73149a0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 275(0x113, float:3.85E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f73149a0     // Catch: java.lang.Throwable -> L23
            r0 = 4
            long r4 = r4 | r0
            r2.f73149a0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 330(0x14a, float:4.62E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            com.apple.android.music.player.Y0 r4 = (com.apple.android.music.player.Y0) r4
            r2.p0(r4)
            return r1
        Lb:
            r0 = 182(0xb6, float:2.55E-43)
            if (r0 != r3) goto L15
            java.lang.Float r4 = (java.lang.Float) r4
            r2.o0(r4)
            return r1
        L15:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r13 = this;
            monitor-enter(r13)
            long r0 = r13.f73149a0     // Catch: java.lang.Throwable -> L6f
            r2 = 0
            r13.f73149a0 = r2     // Catch: java.lang.Throwable -> L6f
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L6f
            com.apple.android.music.player.Y0 r4 = r13.f73067Y
            java.lang.Float r5 = r13.f73068Z
            r6 = 13
            long r8 = r0 & r6
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 0
            if (r8 == 0) goto L2b
            if (r4 == 0) goto L1a
            boolean r4 = r4.f46304a
            goto L1b
        L1a:
            r4 = r9
        L1b:
            if (r8 == 0) goto L26
            if (r4 == 0) goto L23
            r10 = 32
        L21:
            long r0 = r0 | r10
            goto L26
        L23:
            r10 = 16
            goto L21
        L26:
            if (r4 == 0) goto L29
            goto L2b
        L29:
            r9 = 8
        L2b:
            r10 = 10
            long r10 = r10 & r0
            int r4 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r4 == 0) goto L37
            float r5 = androidx.databinding.ViewDataBinding.c0(r5)
            goto L38
        L37:
            r5 = 0
        L38:
            if (r4 == 0) goto L64
            androidx.constraintlayout.widget.ConstraintLayout r4 = r13.f73066X
            int r8 = I2.f.a(r5)
            int r10 = r4.getPaddingTop()
            int r11 = r4.getPaddingRight()
            int r12 = r4.getPaddingBottom()
            r4.setPadding(r8, r10, r11, r12)
            androidx.constraintlayout.widget.ConstraintLayout r4 = r13.f73066X
            int r5 = I2.f.a(r5)
            int r8 = r4.getPaddingLeft()
            int r10 = r4.getPaddingTop()
            int r11 = r4.getPaddingBottom()
            r4.setPadding(r8, r10, r5, r11)
        L64:
            long r0 = r0 & r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L6e
            androidx.constraintlayout.widget.ConstraintLayout r13 = r13.f73066X
            r13.setVisibility(r9)
        L6e:
            return
        L6f:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L6f
            throw r0
    }

    @Override // p338q8.AbstractC6030nb
    public final void o0(java.lang.Float r5) {
            r4 = this;
            r4.f73068Z = r5
            monitor-enter(r4)
            long r0 = r4.f73149a0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f73149a0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 182(0xb6, float:2.55E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6030nb
    public final void p0(com.apple.android.music.player.Y0 r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f73067Y = r5
            monitor-enter(r4)
            long r0 = r4.f73149a0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f73149a0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 330(0x14a, float:4.62E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73149a0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73149a0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
