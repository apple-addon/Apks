package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Da extends p338q8.Ca {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f69776Z;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            androidx.lifecycle.H r5 = (androidx.lifecycle.H) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f69776Z     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f69776Z = r3     // Catch: java.lang.Throwable -> L12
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
            r0 = 213(0xd5, float:2.98E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r4.getClass()
            return r1
        Lb:
            r0 = 441(0x1b9, float:6.18E-43)
            if (r0 != r3) goto L15
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.o0(r4)
            return r1
        L15:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r12 = this;
            monitor-enter(r12)
            long r0 = r12.f69776Z     // Catch: java.lang.Throwable -> L40
            r2 = 0
            r12.f69776Z = r2     // Catch: java.lang.Throwable -> L40
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L40
            androidx.lifecycle.H<java.lang.String> r4 = r12.f69720Y
            r5 = 5
            long r7 = r0 & r5
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r8 = 0
            r9 = 0
            if (r7 == 0) goto L30
            if (r4 == 0) goto L1d
            java.lang.Object r4 = r4.getValue()
            r9 = r4
            java.lang.String r9 = (java.lang.String) r9
        L1d:
            boolean r4 = android.text.TextUtils.isEmpty(r9)
            if (r7 == 0) goto L2c
            if (r4 == 0) goto L29
            r10 = 16
        L27:
            long r0 = r0 | r10
            goto L2c
        L29:
            r10 = 8
            goto L27
        L2c:
            if (r4 == 0) goto L30
            r8 = 8
        L30:
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L3f
            com.apple.android.music.common.views.CustomTextView r0 = r12.f69719X
            I2.e.a(r0, r9)
            com.apple.android.music.common.views.CustomTextView r12 = r12.f69719X
            r12.setVisibility(r8)
        L3f:
            return
        L40:
            r0 = move-exception
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L40
            throw r0
    }

    @Override // p338q8.Ca
    public final void o0(androidx.lifecycle.H<java.lang.String> r5) {
            r4 = this;
            r0 = 0
            r4.m0(r0, r5)
            r4.f69720Y = r5
            monitor-enter(r4)
            long r0 = r4.f69776Z     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f69776Z = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 441(0x1b9, float:6.18E-43)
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
            long r0 = r4.f69776Z     // Catch: java.lang.Throwable -> Lc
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
            r2.f69776Z = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
