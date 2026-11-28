package p338q8;

/* JADX INFO: renamed from: q8.zf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6237zf extends p338q8.AbstractC6220yf {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final android.util.SparseIntArray f74106k0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f74107j0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6237zf.f74106k0 = r0
            r1 = 2131361952(0x7f0a00a0, float:1.834367E38)
            r2 = 1
            r0.put(r1, r2)
            r1 = 2131361956(0x7f0a00a4, float:1.8343679E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131362419(0x7f0a0273, float:1.8344618E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131364595(0x7f0a0af3, float:1.8349032E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131363657(0x7f0a0749, float:1.834713E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131362277(0x7f0a01e5, float:1.834433E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131364179(0x7f0a0953, float:1.8348188E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131362004(0x7f0a00d4, float:1.8343776E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131363396(0x7f0a0644, float:1.83466E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131363399(0x7f0a0647, float:1.8346606E38)
            r2 = 10
            r0.put(r1, r2)
            r1 = 2131363397(0x7f0a0645, float:1.8346602E38)
            r2 = 11
            r0.put(r1, r2)
            r1 = 2131363398(0x7f0a0646, float:1.8346604E38)
            r2 = 12
            r0.put(r1, r2)
            r1 = 2131364596(0x7f0a0af4, float:1.8349034E38)
            r2 = 13
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            androidx.lifecycle.H r5 = (androidx.lifecycle.H) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f74107j0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f74107j0 = r3     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            r2 = 1
            return r2
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r2, java.lang.Object r3) {
            r1 = this;
            r0 = 418(0x1a2, float:5.86E-43)
            if (r0 != r2) goto Lb
            androidx.lifecycle.H r3 = (androidx.lifecycle.H) r3
            r1.o0(r3)
            r1 = 1
            return r1
        Lb:
            r1 = 0
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r8 = this;
            monitor-enter(r8)
            long r0 = r8.f74107j0     // Catch: java.lang.Throwable -> L4a
            r2 = 0
            r8.f74107j0 = r2     // Catch: java.lang.Throwable -> L4a
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L4a
            androidx.lifecycle.H<java.lang.Integer> r4 = r8.f74009i0
            r5 = 3
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 == 0) goto L20
            if (r4 == 0) goto L1a
            java.lang.Object r4 = r4.getValue()
            java.lang.Integer r4 = (java.lang.Integer) r4
            goto L1b
        L1a:
            r4 = 0
        L1b:
            int r4 = androidx.databinding.ViewDataBinding.e0(r4)
            goto L21
        L20:
            r4 = 0
        L21:
            r6 = 2
            long r0 = r0 & r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L40
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r1 = 14
            if (r0 < r1) goto L40
            com.google.android.material.appbar.AppBarLayout r0 = r8.f74000Z
            android.content.res.Resources r1 = r0.getResources()
            r2 = 2131034119(0x7f050007, float:1.7678747E38)
            boolean r1 = r1.getBoolean(r2)
            r1 = r1 ^ 1
            r0.setFitsSystemWindows(r1)
        L40:
            if (r5 == 0) goto L49
            com.google.android.material.appbar.AppBarLayout r8 = r8.f74000Z
            float r0 = (float) r4
            r1 = 0
            p338q8.G0.B(r8, r0, r1)
        L49:
            return
        L4a:
            r0 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L4a
            throw r0
    }

    @Override // p338q8.AbstractC6220yf
    public final void o0(androidx.lifecycle.H<java.lang.Integer> r5) {
            r4 = this;
            r0 = 0
            r4.m0(r0, r5)
            r4.f74009i0 = r5
            monitor-enter(r4)
            long r0 = r4.f74107j0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f74107j0 = r0     // Catch: java.lang.Throwable -> L18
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
            long r0 = r4.f74107j0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 2
            r2.f74107j0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
