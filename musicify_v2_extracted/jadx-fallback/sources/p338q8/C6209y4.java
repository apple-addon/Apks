package p338q8;

/* JADX INFO: renamed from: q8.y4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6209y4 extends p338q8.AbstractC6175w4 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73913d0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73914e0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f73915c0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 4
            r0.<init>(r1)
            p338q8.C6209y4.f73913d0 = r0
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
            p338q8.C6209y4.f73914e0 = r0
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
            long r4 = r3.f73915c0     // Catch: java.lang.Throwable -> L14
            r1 = 2
            long r4 = r4 | r1
            r3.f73915c0 = r4     // Catch: java.lang.Throwable -> L14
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
            long r4 = r3.f73915c0     // Catch: java.lang.Throwable -> L25
            r1 = 1
            long r4 = r4 | r1
            r3.f73915c0 = r4     // Catch: java.lang.Throwable -> L25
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
            if (r0 != r3) goto Lb
            java.lang.Float r4 = (java.lang.Float) r4
            r2.o0(r4)
            return r1
        Lb:
            r0 = 418(0x1a2, float:5.86E-43)
            if (r0 != r3) goto L15
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.q0(r4)
            return r1
        L15:
            r0 = 205(0xcd, float:2.87E-43)
            if (r0 != r3) goto L23
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.p0(r3)
            return r1
        L23:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r14 = this;
            monitor-enter(r14)
            long r0 = r14.f73915c0     // Catch: java.lang.Throwable -> L66
            r2 = 0
            r14.f73915c0 = r2     // Catch: java.lang.Throwable -> L66
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L66
            java.lang.Float r4 = r14.f73741b0
            androidx.lifecycle.H<java.lang.Integer> r5 = r14.f73740a0
            boolean r6 = r14.f73739Z
            r7 = 25
            long r9 = r0 & r7
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            r10 = 32
            if (r9 == 0) goto L21
            if (r9 == 0) goto L21
            if (r6 == 0) goto L20
            r12 = 64
            long r0 = r0 | r12
            goto L21
        L20:
            long r0 = r0 | r10
        L21:
            long r9 = r0 & r10
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            r10 = 0
            if (r9 == 0) goto L44
            if (r5 == 0) goto L31
            java.lang.Object r5 = r5.getValue()
            java.lang.Integer r5 = (java.lang.Integer) r5
            goto L32
        L31:
            r5 = 0
        L32:
            int r5 = androidx.databinding.ViewDataBinding.e0(r5)
            float r5 = (float) r5
            android.view.View r9 = r14.f30564d
            android.content.Context r9 = r9.getContext()
            int r9 = com.apple.android.music.utils.f1.d(r9)
            float r9 = (float) r9
            float r5 = r5 + r9
            goto L45
        L44:
            r5 = r10
        L45:
            long r7 = r7 & r0
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L4c
            if (r6 == 0) goto L4d
        L4c:
            r5 = r10
        L4d:
            if (r7 == 0) goto L54
            android.widget.LinearLayout r6 = r14.f73737X
            p338q8.G0.A(r6, r5, r10)
        L54:
            r5 = 20
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L60
            q8.lc r0 = r14.f73738Y
            r0.o0(r4)
        L60:
            q8.lc r14 = r14.f73738Y
            r14.m()
            return
        L66:
            r0 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L66
            throw r0
    }

    @Override // p338q8.AbstractC6175w4
    public final void o0(java.lang.Float r5) {
            r4 = this;
            r4.f73741b0 = r5
            monitor-enter(r4)
            long r0 = r4.f73915c0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f73915c0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 181(0xb5, float:2.54E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6175w4
    public final void p0(boolean r5) {
            r4 = this;
            r4.f73739Z = r5
            monitor-enter(r4)
            long r0 = r4.f73915c0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f73915c0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f73915c0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f73915c0 = r0     // Catch: java.lang.Throwable -> L18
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
            long r0 = r4.f73915c0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73915c0 = r0     // Catch: java.lang.Throwable -> Lf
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
