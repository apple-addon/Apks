package p338q8;

/* JADX INFO: renamed from: q8.rc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6098rc extends p338q8.AbstractC6082qc {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73385e0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final android.widget.LinearLayout f73386c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f73387d0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 3
            r0.<init>(r1)
            p338q8.C6098rc.f73385e0 = r0
            java.lang.String r1 = "listen_now_page_header_c2_profile"
            java.lang.String r2 = "search_layout"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r2 = 1
            r3 = 2
            int[] r2 = new int[]{r2, r3}
            r3 = 2131559433(0x7f0d0409, float:1.874421E38)
            r4 = 2131560214(0x7f0d0716, float:1.8745794E38)
            int[] r3 = new int[]{r3, r4}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    public C6098rc(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C6098rc.f73385e0
            r1 = 3
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r0, r2)
            r1 = 1
            r1 = r0[r1]
            q8.S8 r1 = (p338q8.S8) r1
            r3 = 2
            r3 = r0[r3]
            q8.lc r3 = (p338q8.AbstractC5997lc) r3
            r5.<init>(r6, r7, r1, r3)
            r3 = -1
            r5.f73387d0 = r3
            q8.S8 r6 = r5.f73300X
            if (r6 == 0) goto L1f
            r6.l = r5
        L1f:
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r5.f73386c0 = r6
            r6.setTag(r2)
            q8.lc r6 = r5.f73301Y
            if (r6 == 0) goto L2f
            r6.l = r5
        L2f:
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            r5.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L2b
            if (r4 == r0) goto L1a
            r1 = 2
            if (r4 == r1) goto L9
            goto L3c
        L9:
            q8.S8 r6 = (p338q8.S8) r6
            if (r5 != 0) goto L3c
            monitor-enter(r3)
            long r4 = r3.f73387d0     // Catch: java.lang.Throwable -> L17
            r1 = 4
            long r4 = r4 | r1
            r3.f73387d0 = r4     // Catch: java.lang.Throwable -> L17
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L17
            return r0
        L17:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L17
            throw r4
        L1a:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L3c
            monitor-enter(r3)
            long r4 = r3.f73387d0     // Catch: java.lang.Throwable -> L28
            r1 = 2
            long r4 = r4 | r1
            r3.f73387d0 = r4     // Catch: java.lang.Throwable -> L28
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            return r0
        L28:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L28
            throw r4
        L2b:
            q8.lc r6 = (p338q8.AbstractC5997lc) r6
            if (r5 != 0) goto L3c
            monitor-enter(r3)
            long r4 = r3.f73387d0     // Catch: java.lang.Throwable -> L39
            r1 = 1
            long r4 = r4 | r1
            r3.f73387d0 = r4     // Catch: java.lang.Throwable -> L39
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L39
            return r0
        L39:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L39
            throw r4
        L3c:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(androidx.lifecycle.C r2) {
            r1 = this;
            super.g0(r2)
            q8.S8 r0 = r1.f73300X
            r0.g0(r2)
            q8.lc r1 = r1.f73301Y
            r1.g0(r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 418(0x1a2, float:5.86E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.q0(r4)
            return r1
        Lb:
            r0 = 14
            if (r0 != r3) goto L19
            java.lang.Float r4 = (java.lang.Float) r4
            float r3 = r4.floatValue()
            r2.o0(r3)
            return r1
        L19:
            r0 = 176(0xb0, float:2.47E-43)
            if (r0 != r3) goto L27
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.p0(r3)
            return r1
        L27:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r15 = this;
            monitor-enter(r15)
            long r0 = r15.f73387d0     // Catch: java.lang.Throwable -> L85
            r2 = 0
            r15.f73387d0 = r2     // Catch: java.lang.Throwable -> L85
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L85
            androidx.lifecycle.H<java.lang.Integer> r4 = r15.f73302Z
            float r5 = r15.f73303a0
            boolean r6 = r15.f73304b0
            r7 = 42
            long r9 = r0 & r7
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            r10 = 0
            if (r9 == 0) goto L28
            if (r4 == 0) goto L20
            java.lang.Object r4 = r4.getValue()
            java.lang.Integer r4 = (java.lang.Integer) r4
            goto L21
        L20:
            r4 = 0
        L21:
            int r4 = androidx.databinding.ViewDataBinding.e0(r4)
            float r4 = (float) r4
            float r4 = r4 + r5
            goto L29
        L28:
            r4 = r10
        L29:
            r11 = 48
            long r13 = r0 & r11
            int r5 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            r9 = 0
            if (r5 == 0) goto L41
            if (r5 == 0) goto L3d
            if (r6 == 0) goto L3a
            r13 = 128(0x80, double:6.3E-322)
        L38:
            long r0 = r0 | r13
            goto L3d
        L3a:
            r13 = 64
            goto L38
        L3d:
            if (r6 == 0) goto L41
            r9 = 8
        L41:
            long r5 = r0 & r11
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 == 0) goto L4e
            q8.S8 r5 = r15.f73300X
            android.view.View r5 = r5.f30564d
            r5.setVisibility(r9)
        L4e:
            r5 = 32
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 == 0) goto L70
            q8.S8 r5 = r15.f73300X
            android.view.View r6 = r15.f30564d
            android.content.res.Resources r6 = r6.getResources()
            r9 = 2132019406(0x7f1408ce, float:1.9677146E38)
            java.lang.String r6 = r6.getString(r9)
            r5.p0(r6)
            q8.S8 r5 = r15.f73300X
            java.lang.Float r6 = java.lang.Float.valueOf(r10)
            r5.o0(r6)
        L70:
            long r0 = r0 & r7
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L7a
            android.widget.LinearLayout r0 = r15.f73386c0
            I2.f.f(r0, r4)
        L7a:
            q8.S8 r0 = r15.f73300X
            r0.m()
            q8.lc r15 = r15.f73301Y
            r15.m()
            return
        L85:
            r0 = move-exception
            monitor-exit(r15)     // Catch: java.lang.Throwable -> L85
            throw r0
    }

    @Override // p338q8.AbstractC6082qc
    public final void o0(float r5) {
            r4 = this;
            r4.f73303a0 = r5
            monitor-enter(r4)
            long r0 = r4.f73387d0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f73387d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 14
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6082qc
    public final void p0(boolean r5) {
            r4 = this;
            r4.f73304b0 = r5
            monitor-enter(r4)
            long r0 = r4.f73387d0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f73387d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 176(0xb0, float:2.47E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6082qc
    public final void q0(androidx.lifecycle.H<java.lang.Integer> r5) {
            r4 = this;
            r0 = 1
            r4.m0(r0, r5)
            r4.f73302Z = r5
            monitor-enter(r4)
            long r0 = r4.f73387d0     // Catch: java.lang.Throwable -> L18
            r2 = 2
            long r0 = r0 | r2
            r4.f73387d0 = r0     // Catch: java.lang.Throwable -> L18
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
            long r0 = r4.f73387d0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L23
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.S8 r0 = r4.f73300X
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.lc r4 = r4.f73301Y
            boolean r4 = r4.v()
            if (r4 == 0) goto L21
            return r1
        L21:
            r4 = 0
            return r4
        L23:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 32
            r2.f73387d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            q8.S8 r0 = r2.f73300X
            r0.x()
            q8.lc r0 = r2.f73301Y
            r0.x()
            r2.b0()
            return
        L14:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r0
    }
}
