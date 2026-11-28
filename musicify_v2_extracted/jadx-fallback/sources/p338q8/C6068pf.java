package p338q8;

/* JADX INFO: renamed from: q8.pf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6068pf extends p338q8.AbstractC6051of {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f73225d0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 219(0xdb, float:3.07E-43)
            r1 = 1
            if (r0 != r3) goto Lf
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.q0(r3)
            return r1
        Lf:
            r0 = 13
            if (r0 != r3) goto L1d
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.o0(r3)
            return r1
        L1d:
            r0 = 320(0x140, float:4.48E-43)
            if (r0 != r3) goto L2b
            java.lang.Long r4 = (java.lang.Long) r4
            long r3 = r4.longValue()
            r2.setPersistentId(r3)
            return r1
        L2b:
            r0 = 343(0x157, float:4.8E-43)
            if (r0 != r3) goto L39
            java.lang.Float r4 = (java.lang.Float) r4
            float r3 = r4.floatValue()
            r2.setProgress(r3)
            return r1
        L39:
            r0 = 56
            if (r0 != r3) goto L47
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.p0(r3)
            return r1
        L47:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r14 = this;
            monitor-enter(r14)
            long r0 = r14.f73225d0     // Catch: java.lang.Throwable -> L3a
            r2 = 0
            r14.f73225d0 = r2     // Catch: java.lang.Throwable -> L3a
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L3a
            boolean r6 = r14.f73157Y
            boolean r7 = r14.f73158Z
            long r4 = r14.f73161c0
            float r8 = r14.f73159a0
            int r9 = r14.f73160b0
            r10 = 63
            long r12 = r0 & r10
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            r13 = 0
            if (r12 == 0) goto L2f
            boolean r4 = com.apple.android.music.common.SwipingTrackActionButton.r(r4, r6, r7, r8, r9)
            if (r12 == 0) goto L2a
            if (r4 == 0) goto L27
            r5 = 128(0x80, double:6.3E-322)
        L25:
            long r0 = r0 | r5
            goto L2a
        L27:
            r5 = 64
            goto L25
        L2a:
            if (r4 == 0) goto L2d
            goto L2f
        L2d:
            r13 = 8
        L2f:
            long r0 = r0 & r10
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L39
            com.apple.android.music.common.views.TintableImageView r14 = r14.f73156X
            r14.setVisibility(r13)
        L39:
            return
        L3a:
            r0 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L3a
            throw r0
    }

    @Override // p338q8.AbstractC6051of
    public final void o0(boolean r5) {
            r4 = this;
            r4.f73158Z = r5
            monitor-enter(r4)
            long r0 = r4.f73225d0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f73225d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 13
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6051of
    public final void p0(int r5) {
            r4 = this;
            r4.f73160b0 = r5
            monitor-enter(r4)
            long r0 = r4.f73225d0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f73225d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 56
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6051of
    public final void q0(boolean r5) {
            r4 = this;
            r4.f73157Y = r5
            monitor-enter(r4)
            long r0 = r4.f73225d0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f73225d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 219(0xdb, float:3.07E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6051of
    public final void setPersistentId(long r3) {
            r2 = this;
            r2.f73161c0 = r3
            monitor-enter(r2)
            long r3 = r2.f73225d0     // Catch: java.lang.Throwable -> L14
            r0 = 4
            long r3 = r3 | r0
            r2.f73225d0 = r3     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            r3 = 320(0x140, float:4.48E-43)
            r2.notifyPropertyChanged(r3)
            r2.b0()
            return
        L14:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r3
    }

    @Override // p338q8.AbstractC6051of
    public final void setProgress(float r5) {
            r4 = this;
            r4.f73159a0 = r5
            monitor-enter(r4)
            long r0 = r4.f73225d0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f73225d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 343(0x157, float:4.8E-43)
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
            long r0 = r4.f73225d0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 32
            r2.f73225d0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
