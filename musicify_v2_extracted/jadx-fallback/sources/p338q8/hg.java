package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class hg extends p338q8.gg {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f72569d0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.BaseContentItem r5 = (com.apple.android.music.model.BaseContentItem) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f72569d0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f72569d0 = r3     // Catch: java.lang.Throwable -> L12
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
            r0 = 343(0x157, float:4.8E-43)
            if (r0 != r3) goto L2b
            java.lang.Float r4 = (java.lang.Float) r4
            float r3 = r4.floatValue()
            r2.setProgress(r3)
            return r1
        L2b:
            r0 = 95
            if (r0 != r3) goto L34
            com.apple.android.music.common.R0 r4 = (com.apple.android.music.common.R0) r4
            r2.f72489Z = r4
            return r1
        L34:
            r0 = 344(0x158, float:4.82E-43)
            if (r0 != r3) goto L3e
            com.apple.android.music.model.BaseContentItem r4 = (com.apple.android.music.model.BaseContentItem) r4
            r2.r0(r4)
            return r1
        L3e:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r12 = this;
            monitor-enter(r12)
            long r0 = r12.f72569d0     // Catch: java.lang.Throwable -> L38
            r2 = 0
            r12.f72569d0 = r2     // Catch: java.lang.Throwable -> L38
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L38
            boolean r4 = r12.f72490a0
            boolean r5 = r12.f72491b0
            float r6 = r12.f72492c0
            com.apple.android.music.model.BaseContentItem r7 = r12.f72488Y
            r8 = 47
            long r10 = r0 & r8
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            r11 = 0
            if (r10 == 0) goto L2d
            boolean r4 = com.apple.android.music.common.TrackActionButton.k(r7, r4, r5, r6)
            if (r10 == 0) goto L28
            if (r4 == 0) goto L25
            r5 = 128(0x80, double:6.3E-322)
        L23:
            long r0 = r0 | r5
            goto L28
        L25:
            r5 = 64
            goto L23
        L28:
            if (r4 == 0) goto L2b
            goto L2d
        L2b:
            r11 = 8
        L2d:
            long r0 = r0 & r8
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L37
            com.apple.android.music.common.views.TintableImageView r12 = r12.f72487X
            r12.setVisibility(r11)
        L37:
            return
        L38:
            r0 = move-exception
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L38
            throw r0
    }

    @Override // p338q8.gg
    public final void o0(boolean r5) {
            r4 = this;
            r4.f72491b0 = r5
            monitor-enter(r4)
            long r0 = r4.f72569d0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f72569d0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.gg
    public final void p0(com.apple.android.music.common.R0 r1) {
            r0 = this;
            r0.f72489Z = r1
            return
    }

    @Override // p338q8.gg
    public final void q0(boolean r5) {
            r4 = this;
            r4.f72490a0 = r5
            monitor-enter(r4)
            long r0 = r4.f72569d0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f72569d0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.gg
    public final void r0(com.apple.android.music.model.BaseContentItem r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f72488Y = r5
            monitor-enter(r4)
            long r0 = r4.f72569d0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f72569d0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 344(0x158, float:4.82E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // p338q8.gg
    public final void setProgress(float r5) {
            r4 = this;
            r4.f72492c0 = r5
            monitor-enter(r4)
            long r0 = r4.f72569d0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f72569d0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f72569d0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72569d0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
