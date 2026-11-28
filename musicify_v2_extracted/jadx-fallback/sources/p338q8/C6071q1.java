package p338q8;

/* JADX INFO: renamed from: q8.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6071q1 extends p338q8.AbstractC6054p1 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73237e0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final android.view.View f73238b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final p338q8.AbstractC6121t1 f73239c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f73240d0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 4
            r0.<init>(r1)
            p338q8.C6071q1.f73237e0 = r0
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

    public C6071q1(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C6071q1.f73237e0
            r1 = 4
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r0, r2)
            r1 = 0
            r5.<init>(r6, r7, r1)
            r3 = -1
            r5.f73240d0 = r3
            java.lang.Class<q8.w0> r6 = p338q8.InterfaceC6171w0.class
            r5.k(r6)
            r6 = r0[r1]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r6.setTag(r2)
            r6 = 1
            r6 = r0[r6]
            android.view.View r6 = (android.view.View) r6
            r5.f73238b0 = r6
            r6.setTag(r2)
            r6 = 2
            r6 = r0[r6]
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r6.setTag(r2)
            r6 = 3
            r6 = r0[r6]
            q8.t1 r6 = (p338q8.AbstractC6121t1) r6
            r5.f73239c0 = r6
            if (r6 == 0) goto L39
            r6.l = r5
        L39:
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
            r0 = 95
            r1 = 1
            if (r0 != r5) goto Lb
            com.apple.android.music.common.R0 r6 = (com.apple.android.music.common.R0) r6
            r4.o0(r6)
            return r1
        Lb:
            r0 = 211(0xd3, float:2.96E-43)
            if (r0 != r5) goto L26
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f73172Z = r6
            monitor-enter(r4)
            long r5 = r4.f73240d0     // Catch: java.lang.Throwable -> L23
            r2 = 2
            long r5 = r5 | r2
            r4.f73240d0 = r5     // Catch: java.lang.Throwable -> L23
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L23
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L23:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L23
            throw r5
        L26:
            r0 = 336(0x150, float:4.71E-43)
            if (r0 != r5) goto L34
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.setPosition(r5)
            return r1
        L34:
            r0 = 263(0x107, float:3.69E-43)
            if (r0 != r5) goto L53
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f73173a0 = r5
            monitor-enter(r4)
            long r5 = r4.f73240d0     // Catch: java.lang.Throwable -> L50
            r2 = 8
            long r5 = r5 | r2
            r4.f73240d0 = r5     // Catch: java.lang.Throwable -> L50
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L50
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L50:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L50
            throw r5
        L53:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r14 = this;
            monitor-enter(r14)
            long r0 = r14.f73240d0     // Catch: java.lang.Throwable -> L78
            r2 = 0
            r14.f73240d0 = r2     // Catch: java.lang.Throwable -> L78
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L78
            com.apple.android.music.common.R0 r4 = r14.f73170X
            java.lang.Boolean r5 = r14.f73172Z
            int r6 = r14.f73171Y
            boolean r7 = r14.f73173a0
            r8 = 20
            long r10 = r0 & r8
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            r11 = 0
            if (r10 == 0) goto L2d
            if (r6 != 0) goto L1d
            r6 = 1
            goto L1e
        L1d:
            r6 = r11
        L1e:
            if (r10 == 0) goto L29
            if (r6 == 0) goto L26
            r12 = 64
        L24:
            long r0 = r0 | r12
            goto L29
        L26:
            r12 = 32
            goto L24
        L29:
            if (r6 == 0) goto L2d
            r11 = 8
        L2d:
            r12 = 24
            long r12 = r12 & r0
            int r6 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            r12 = 16
            long r12 = r12 & r0
            int r10 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r10 == 0) goto L44
            androidx.databinding.f r10 = r14.f30570k
            q8.W2 r10 = r10.p()
            android.view.View r12 = r14.f73238b0
            r10.x(r12)
        L44:
            long r8 = r8 & r0
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 == 0) goto L53
            android.view.View r8 = r14.f73238b0
            r8.setVisibility(r11)
            q8.t1 r8 = r14.f73239c0
            r8.getClass()
        L53:
            r8 = 17
            long r8 = r8 & r0
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 == 0) goto L5f
            q8.t1 r8 = r14.f73239c0
            r8.o0(r4)
        L5f:
            r8 = 18
            long r0 = r0 & r8
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L6b
            q8.t1 r0 = r14.f73239c0
            r0.p0(r5)
        L6b:
            if (r6 == 0) goto L72
            q8.t1 r0 = r14.f73239c0
            r0.q0(r7)
        L72:
            q8.t1 r14 = r14.f73239c0
            r14.m()
            return
        L78:
            r0 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L78
            throw r0
    }

    @Override // p338q8.AbstractC6054p1
    public final void o0(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f73170X = r5
            monitor-enter(r4)
            long r0 = r4.f73240d0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f73240d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 95
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6054p1
    public final void setPosition(int r5) {
            r4 = this;
            r4.f73171Y = r5
            monitor-enter(r4)
            long r0 = r4.f73240d0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f73240d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 336(0x150, float:4.71E-43)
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
            long r0 = r4.f73240d0     // Catch: java.lang.Throwable -> Lc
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
            q8.t1 r4 = r4.f73239c0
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
            r0 = 16
            r2.f73240d0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.t1 r0 = r2.f73239c0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
