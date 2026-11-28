package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H extends p338q8.G {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70059g0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f70060f0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.H.f70059g0 = r0
            r1 = 2131364469(0x7f0a0a75, float:1.8348776E38)
            r2 = 4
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
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 242(0xf2, float:3.39E-43)
            if (r1 != r5) goto L20
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f69968c0 = r5
            monitor-enter(r4)
            long r5 = r4.f70060f0     // Catch: java.lang.Throwable -> L1d
            r2 = 1
            long r5 = r5 | r2
            r4.f70060f0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 258(0x102, float:3.62E-43)
            if (r1 != r5) goto L2e
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.p0(r5)
            return r0
        L2e:
            r1 = 109(0x6d, float:1.53E-43)
            if (r1 != r5) goto L38
            java.lang.String r6 = (java.lang.String) r6
            r4.o0(r6)
            return r0
        L38:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r19 = this;
            r1 = r19
            monitor-enter(r19)
            long r2 = r1.f70060f0     // Catch: java.lang.Throwable -> L8d
            r4 = 0
            r1.f70060f0 = r4     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r19)     // Catch: java.lang.Throwable -> L8d
            boolean r0 = r1.f69968c0
            boolean r6 = r1.f69970e0
            java.lang.String r7 = r1.f69969d0
            r8 = 9
            long r10 = r2 & r8
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r11 = 0
            if (r10 == 0) goto L28
            if (r10 == 0) goto L24
            if (r0 == 0) goto L21
            r12 = 32
        L1f:
            long r2 = r2 | r12
            goto L24
        L21:
            r12 = 16
            goto L1f
        L24:
            if (r0 == 0) goto L28
            r11 = 8
        L28:
            r12 = 10
            long r14 = r2 & r12
            int r0 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r10 = 0
            if (r0 == 0) goto L52
            if (r0 == 0) goto L3c
            if (r6 == 0) goto L39
            r14 = 2688(0xa80, double:1.328E-320)
        L37:
            long r2 = r2 | r14
            goto L3c
        L39:
            r14 = 1344(0x540, double:6.64E-321)
            goto L37
        L3c:
            r0 = 1065353216(0x3f800000, float:1.0)
            r14 = 1056964608(0x3f000000, float:0.5)
            if (r6 == 0) goto L44
            r15 = r0
            goto L45
        L44:
            r15 = r14
        L45:
            if (r6 == 0) goto L48
            r0 = r14
        L48:
            if (r6 == 0) goto L4b
            goto L4c
        L4b:
            r10 = r14
        L4c:
            r18 = r10
            r10 = r0
            r0 = r18
            goto L54
        L52:
            r0 = r10
            r15 = r0
        L54:
            r16 = 12
            long r16 = r2 & r16
            int r6 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            long r8 = r8 & r2
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r8 == 0) goto L64
            androidx.compose.ui.platform.ComposeView r8 = r1.f69964Y
            r8.setVisibility(r11)
        L64:
            long r2 = r2 & r12
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L85
            androidx.compose.ui.platform.ComposeView r2 = r1.f69964Y
            java.lang.Float r3 = java.lang.Float.valueOf(r10)
            p338q8.T1.n(r2, r3)
            androidx.compose.ui.platform.ComposeView r2 = r1.f69964Y
            p338q8.T1.r(r2, r15)
            androidx.constraintlayout.widget.ConstraintLayout r2 = r1.f69966a0
            java.lang.Float r3 = java.lang.Float.valueOf(r10)
            p338q8.T1.n(r2, r3)
            androidx.constraintlayout.widget.ConstraintLayout r2 = r1.f69966a0
            p338q8.T1.r(r2, r0)
        L85:
            if (r6 == 0) goto L8c
            android.view.SurfaceView r0 = r1.f69967b0
            p338q8.G0.a(r0, r7)
        L8c:
            return
        L8d:
            r0 = move-exception
            monitor-exit(r19)     // Catch: java.lang.Throwable -> L8d
            throw r0
    }

    @Override // p338q8.G
    public final void o0(java.lang.String r5) {
            r4 = this;
            r4.f69969d0 = r5
            monitor-enter(r4)
            long r0 = r4.f70060f0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f70060f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 109(0x6d, float:1.53E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.G
    public final void p0(boolean r5) {
            r4 = this;
            r4.f69970e0 = r5
            monitor-enter(r4)
            long r0 = r4.f70060f0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f70060f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 258(0x102, float:3.62E-43)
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
            long r0 = r4.f70060f0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70060f0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
