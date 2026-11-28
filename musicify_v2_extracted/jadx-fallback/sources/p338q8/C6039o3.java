package p338q8;

/* JADX INFO: renamed from: q8.o3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6039o3 extends p338q8.AbstractC6022n3 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f73105c0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 125(0x7d, float:1.75E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.String r4 = (java.lang.String) r4
            r2.o0(r4)
            return r1
        Lb:
            r0 = 160(0xa0, float:2.24E-43)
            if (r0 != r3) goto L15
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r2.p0(r4)
            return r1
        L15:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r12 = this;
            monitor-enter(r12)
            long r0 = r12.f73105c0     // Catch: java.lang.Throwable -> L40
            r2 = 0
            r12.f73105c0 = r2     // Catch: java.lang.Throwable -> L40
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L40
            java.lang.String r4 = r12.f73033a0
            java.lang.Boolean r5 = r12.f73034b0
            r6 = 6
            long r8 = r0 & r6
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 0
            if (r8 == 0) goto L29
            boolean r5 = androidx.databinding.ViewDataBinding.f0(r5)
            if (r8 == 0) goto L24
            if (r5 == 0) goto L21
            r10 = 16
        L1f:
            long r0 = r0 | r10
            goto L24
        L21:
            r10 = 8
            goto L1f
        L24:
            if (r5 == 0) goto L27
            goto L29
        L27:
            r9 = 8
        L29:
            r10 = 5
            long r10 = r10 & r0
            int r5 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r5 == 0) goto L35
            com.apple.android.music.common.views.CustomTextView r5 = r12.f73031Y
            I2.e.a(r5, r4)
        L35:
            long r0 = r0 & r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L3f
            android.widget.ImageView r12 = r12.f73032Z
            r12.setVisibility(r9)
        L3f:
            return
        L40:
            r0 = move-exception
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L40
            throw r0
    }

    @Override // p338q8.AbstractC6022n3
    public final void o0(java.lang.String r5) {
            r4 = this;
            r4.f73033a0 = r5
            monitor-enter(r4)
            long r0 = r4.f73105c0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f73105c0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 125(0x7d, float:1.75E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6022n3
    public final void p0(java.lang.Boolean r5) {
            r4 = this;
            r4.f73034b0 = r5
            monitor-enter(r4)
            long r0 = r4.f73105c0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f73105c0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 160(0xa0, float:2.24E-43)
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
            long r0 = r4.f73105c0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73105c0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
