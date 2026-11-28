package p338q8;

/* JADX INFO: renamed from: q8.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6172w1 extends p338q8.AbstractC6155v1 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73727d0 = null;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final android.view.View f73728Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final android.widget.FrameLayout f73729a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final p338q8.AbstractC6121t1 f73730b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f73731c0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 4
            r0.<init>(r1)
            p338q8.C6172w1.f73727d0 = r0
            java.lang.String r1 = "button_group_play_shuffle_buttons"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 3
            int[] r2 = new int[]{r2}
            r3 = 2131558751(0x7f0d015f, float:1.8742827E38)
            int[] r3 = new int[]{r3}
            r4 = 2
            r0.a(r4, r1, r2, r3)
            return
    }

    public C6172w1(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C6172w1.f73727d0
            r1 = 4
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r0, r2)
            r1 = 0
            r5.<init>(r6, r7, r1)
            r3 = -1
            r5.f73731c0 = r3
            java.lang.Class<q8.w0> r6 = p338q8.InterfaceC6171w0.class
            r5.k(r6)
            r6 = r0[r1]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r6.setTag(r2)
            r6 = 1
            r6 = r0[r6]
            android.view.View r6 = (android.view.View) r6
            r5.f73728Z = r6
            r6.setTag(r2)
            r6 = 2
            r6 = r0[r6]
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r5.f73729a0 = r6
            r6.setTag(r2)
            r6 = 3
            r6 = r0[r6]
            q8.t1 r6 = (p338q8.AbstractC6121t1) r6
            r5.f73730b0 = r6
            if (r6 == 0) goto L3b
            r6.l = r5
        L3b:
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
            r1 = 95
            if (r1 != r5) goto L1c
            com.apple.android.music.common.R0 r6 = (com.apple.android.music.common.R0) r6
            r4.f73672X = r6
            monitor-enter(r4)
            long r5 = r4.f73731c0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f73731c0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r5) goto L3b
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f73673Y = r5
            monitor-enter(r4)
            long r5 = r4.f73731c0     // Catch: java.lang.Throwable -> L38
            r2 = 2
            long r5 = r5 | r2
            r4.f73731c0 = r5     // Catch: java.lang.Throwable -> L38
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L38:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            throw r5
        L3b:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r12 = this;
            monitor-enter(r12)
            long r0 = r12.f73731c0     // Catch: java.lang.Throwable -> L6d
            r2 = 0
            r12.f73731c0 = r2     // Catch: java.lang.Throwable -> L6d
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L6d
            com.apple.android.music.common.R0 r4 = r12.f73672X
            int r5 = r12.f73673Y
            r6 = 6
            long r8 = r0 & r6
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 0
            if (r8 == 0) goto L29
            if (r5 != 0) goto L19
            r5 = 1
            goto L1a
        L19:
            r5 = r9
        L1a:
            if (r8 == 0) goto L25
            if (r5 == 0) goto L22
            r10 = 16
        L20:
            long r0 = r0 | r10
            goto L25
        L22:
            r10 = 8
            goto L20
        L25:
            if (r5 == 0) goto L29
            r9 = 8
        L29:
            r10 = 4
            long r10 = r10 & r0
            int r5 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r5 == 0) goto L4b
            androidx.databinding.f r5 = r12.f30570k
            q8.W2 r5 = r5.p()
            android.view.View r8 = r12.f73728Z
            r5.x(r8)
            android.widget.FrameLayout r5 = r12.f73729a0
            android.content.res.Resources r8 = r5.getResources()
            r10 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r8 = r8.getDimension(r10)
            p338q8.G0.r(r5, r8, r8)
        L4b:
            long r5 = r0 & r6
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 == 0) goto L5b
            android.view.View r5 = r12.f73728Z
            r5.setVisibility(r9)
            q8.t1 r5 = r12.f73730b0
            r5.getClass()
        L5b:
            r5 = 5
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L67
            q8.t1 r0 = r12.f73730b0
            r0.o0(r4)
        L67:
            q8.t1 r12 = r12.f73730b0
            r12.m()
            return
        L6d:
            r0 = move-exception
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L6d
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73731c0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L1a
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.t1 r4 = r4.f73730b0
            boolean r4 = r4.v()
            if (r4 == 0) goto L18
            return r1
        L18:
            r4 = 0
            return r4
        L1a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 4
            r2.f73731c0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.t1 r0 = r2.f73730b0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
