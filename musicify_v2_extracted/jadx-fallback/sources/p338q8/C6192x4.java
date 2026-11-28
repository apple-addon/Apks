package p338q8;

/* JADX INFO: renamed from: q8.x4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6192x4 extends p338q8.AbstractC6175w4 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73824d0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73825e0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f73826c0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 4
            r0.<init>(r1)
            p338q8.C6192x4.f73824d0 = r0
            java.lang.String r1 = "search_layout"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 1
            int[] r2 = new int[]{r2}
            r3 = 2131560214(0x7f0d0716, float:1.8745794E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6192x4.f73825e0 = r0
            r1 = 2131362814(0x7f0a03fe, float:1.834542E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131364185(0x7f0a0959, float:1.83482E38)
            r2 = 3
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L17
            if (r4 == r0) goto L6
            goto L28
        L6:
            q8.lc r6 = (p338q8.AbstractC5997lc) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f73826c0     // Catch: java.lang.Throwable -> L14
            r1 = 2
            long r4 = r4 | r1
            r3.f73826c0 = r4     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            return r0
        L14:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            throw r4
        L17:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f73826c0     // Catch: java.lang.Throwable -> L25
            r1 = 1
            long r4 = r4 | r1
            r3.f73826c0 = r4     // Catch: java.lang.Throwable -> L25
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            return r0
        L25:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            throw r4
        L28:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(androidx.lifecycle.C r1) {
            r0 = this;
            super.g0(r1)
            q8.lc r0 = r0.f73738Y
            r0.g0(r1)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 181(0xb5, float:2.54E-43)
            r1 = 1
            if (r0 != r3) goto La
            java.lang.Float r4 = (java.lang.Float) r4
            r2.f73741b0 = r4
            return r1
        La:
            r0 = 418(0x1a2, float:5.86E-43)
            if (r0 != r3) goto L14
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.q0(r4)
            return r1
        L14:
            r0 = 205(0xcd, float:2.87E-43)
            if (r0 != r3) goto L22
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.p0(r3)
            return r1
        L22:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r13 = this;
            monitor-enter(r13)
            long r0 = r13.f73826c0     // Catch: java.lang.Throwable -> L4c
            r2 = 0
            r13.f73826c0 = r2     // Catch: java.lang.Throwable -> L4c
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L4c
            androidx.lifecycle.H<java.lang.Integer> r4 = r13.f73740a0
            boolean r5 = r13.f73739Z
            r6 = 25
            long r8 = r0 & r6
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 32
            if (r8 == 0) goto L1f
            if (r8 == 0) goto L1f
            if (r5 == 0) goto L1e
            r11 = 64
            long r0 = r0 | r11
            goto L1f
        L1e:
            long r0 = r0 | r9
        L1f:
            long r8 = r0 & r9
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 0
            if (r8 == 0) goto L36
            if (r4 == 0) goto L2f
            java.lang.Object r4 = r4.getValue()
            java.lang.Integer r4 = (java.lang.Integer) r4
            goto L30
        L2f:
            r4 = 0
        L30:
            int r4 = androidx.databinding.ViewDataBinding.e0(r4)
            float r4 = (float) r4
            goto L37
        L36:
            r4 = r9
        L37:
            long r0 = r0 & r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L3e
            if (r5 == 0) goto L3f
        L3e:
            r4 = r9
        L3f:
            if (r0 == 0) goto L46
            android.widget.LinearLayout r0 = r13.f73737X
            p338q8.G0.A(r0, r4, r9)
        L46:
            q8.lc r13 = r13.f73738Y
            r13.m()
            return
        L4c:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L4c
            throw r0
    }

    @Override // p338q8.AbstractC6175w4
    public final void o0(java.lang.Float r1) {
            r0 = this;
            r0.f73741b0 = r1
            return
    }

    @Override // p338q8.AbstractC6175w4
    public final void p0(boolean r5) {
            r4 = this;
            r4.f73739Z = r5
            monitor-enter(r4)
            long r0 = r4.f73826c0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f73826c0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 205(0xcd, float:2.87E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6175w4
    public final void q0(androidx.lifecycle.H<java.lang.Integer> r5) {
            r4 = this;
            r0 = 0
            r4.m0(r0, r5)
            r4.f73740a0 = r5
            monitor-enter(r4)
            long r0 = r4.f73826c0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f73826c0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 418(0x1a2, float:5.86E-43)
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
            long r0 = r4.f73826c0     // Catch: java.lang.Throwable -> Lc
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
            q8.lc r4 = r4.f73738Y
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
            r2.f73826c0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.lc r0 = r2.f73738Y
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
