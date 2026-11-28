package p338q8;

/* JADX INFO: renamed from: q8.r3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6089r3 extends p338q8.AbstractC6035o {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f73353b0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 253(0xfd, float:3.55E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r2.p0(r4)
            return r1
        Lb:
            r0 = 126(0x7e, float:1.77E-43)
            if (r0 != r3) goto L15
            java.lang.String r4 = (java.lang.String) r4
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
            long r0 = r13.f73353b0     // Catch: java.lang.Throwable -> L4d
            r2 = 0
            r13.f73353b0 = r2     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L4d
            java.io.Serializable r4 = r13.f73095a0
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            java.lang.Object r5 = r13.f73094Z
            java.lang.String r5 = (java.lang.String) r5
            r6 = 5
            long r8 = r0 & r6
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 0
            if (r8 == 0) goto L32
            boolean r4 = androidx.databinding.ViewDataBinding.f0(r4)
            r10 = 1
            if (r4 != r10) goto L21
            goto L22
        L21:
            r10 = r9
        L22:
            if (r8 == 0) goto L2d
            if (r10 == 0) goto L2a
            r11 = 16
        L28:
            long r0 = r0 | r11
            goto L2d
        L2a:
            r11 = 8
            goto L28
        L2d:
            if (r10 == 0) goto L30
            goto L32
        L30:
            r9 = 8
        L32:
            r10 = 6
            long r10 = r10 & r0
            int r4 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r4 == 0) goto L40
            java.lang.Object r4 = r13.f73092X
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            I2.e.a(r4, r5)
        L40:
            long r0 = r0 & r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L4c
            java.lang.Object r13 = r13.f73093Y
            android.widget.ImageView r13 = (android.widget.ImageView) r13
            r13.setVisibility(r9)
        L4c:
            return
        L4d:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L4d
            throw r0
    }

    public final void o0(java.lang.String r5) {
            r4 = this;
            r4.f73094Z = r5
            monitor-enter(r4)
            long r0 = r4.f73353b0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f73353b0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 126(0x7e, float:1.77E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    public final void p0(java.lang.Boolean r5) {
            r4 = this;
            r4.f73095a0 = r5
            monitor-enter(r4)
            long r0 = r4.f73353b0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f73353b0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 253(0xfd, float:3.55E-43)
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
            long r0 = r4.f73353b0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73353b0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
