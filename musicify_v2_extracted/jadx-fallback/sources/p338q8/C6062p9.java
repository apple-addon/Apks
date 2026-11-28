package p338q8;

/* JADX INFO: renamed from: q8.p9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6062p9 extends p338q8.AbstractC6045o9 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73196e0 = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f73197d0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6062p9.f73196e0 = r0
            r1 = 2131362131(0x7f0a0153, float:1.8344034E38)
            r2 = 2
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
            r0 = 178(0xb2, float:2.5E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r2.p0(r4)
            return r1
        Lb:
            r0 = 177(0xb1, float:2.48E-43)
            if (r0 != r3) goto L15
            java.lang.Float r4 = (java.lang.Float) r4
            r2.o0(r4)
            return r1
        L15:
            r0 = 304(0x130, float:4.26E-43)
            if (r0 != r3) goto L1f
            java.lang.Float r4 = (java.lang.Float) r4
            r2.q0(r4)
            return r1
        L1f:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r11 = this;
            monitor-enter(r11)
            long r0 = r11.f73197d0     // Catch: java.lang.Throwable -> L48
            r2 = 0
            r11.f73197d0 = r2     // Catch: java.lang.Throwable -> L48
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L48
            java.lang.Boolean r4 = r11.f73131a0
            java.lang.Float r5 = r11.f73132b0
            java.lang.Float r6 = r11.f73133c0
            r7 = 15
            long r9 = r0 & r7
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r9 == 0) goto L25
            boolean r4 = androidx.databinding.ViewDataBinding.f0(r4)
            if (r9 == 0) goto L26
            if (r4 == 0) goto L22
            r9 = 32
        L20:
            long r0 = r0 | r9
            goto L26
        L22:
            r9 = 16
            goto L20
        L25:
            r4 = 0
        L26:
            long r0 = r0 & r7
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L34
            if (r4 == 0) goto L2e
            goto L2f
        L2e:
            r5 = r6
        L2f:
            float r1 = androidx.databinding.ViewDataBinding.c0(r5)
            goto L35
        L34:
            r1 = 0
        L35:
            if (r0 == 0) goto L47
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r2 = 11
            if (r0 < r2) goto L47
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r0 = r11.f73129Y
            r0.setScaleX(r1)
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r11 = r11.f73129Y
            r11.setScaleY(r1)
        L47:
            return
        L48:
            r0 = move-exception
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L48
            throw r0
    }

    @Override // p338q8.AbstractC6045o9
    public final void o0(java.lang.Float r5) {
            r4 = this;
            r4.f73132b0 = r5
            monitor-enter(r4)
            long r0 = r4.f73197d0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f73197d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 177(0xb1, float:2.48E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6045o9
    public final void p0(java.lang.Boolean r5) {
            r4 = this;
            r4.f73131a0 = r5
            monitor-enter(r4)
            long r0 = r4.f73197d0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f73197d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 178(0xb2, float:2.5E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6045o9
    public final void q0(java.lang.Float r5) {
            r4 = this;
            r4.f73133c0 = r5
            monitor-enter(r4)
            long r0 = r4.f73197d0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f73197d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 304(0x130, float:4.26E-43)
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
            long r0 = r4.f73197d0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73197d0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
