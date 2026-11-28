package p338q8;

/* JADX INFO: renamed from: q8.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6137u0 extends p338q8.AbstractC6120t0 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f73592b0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 441(0x1b9, float:6.18E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            android.text.SpannableStringBuilder r4 = (android.text.SpannableStringBuilder) r4
            r2.q0(r4)
            return r1
        Lb:
            r0 = 211(0xd3, float:2.96E-43)
            if (r0 != r3) goto L15
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r2.p0(r4)
            return r1
        L15:
            r0 = 26
            if (r0 != r3) goto L1f
            java.lang.Integer r4 = (java.lang.Integer) r4
            r2.o0(r4)
            return r1
        L1f:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r10 = this;
            monitor-enter(r10)
            long r0 = r10.f73592b0     // Catch: java.lang.Throwable -> L2c
            r2 = 0
            r10.f73592b0 = r2     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L2c
            android.text.SpannableStringBuilder r4 = r10.f73498Y
            java.lang.Boolean r5 = r10.f73499Z
            java.lang.Integer r6 = r10.f73500a0
            r7 = 9
            long r7 = r7 & r0
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r8 = 14
            long r0 = r0 & r8
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 == 0) goto L1f
            com.apple.android.music.common.views.CustomTextView r1 = r10.f73497X
            I2.e.a(r1, r4)
        L1f:
            if (r0 == 0) goto L2b
            com.apple.android.music.common.views.CustomTextView r0 = r10.f73497X
            p338q8.T1.k(r0, r5, r6)
            com.apple.android.music.common.views.CustomTextView r10 = r10.f73497X
            p338q8.T1.h(r10, r5, r6)
        L2b:
            return
        L2c:
            r0 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L2c
            throw r0
    }

    @Override // p338q8.AbstractC6120t0
    public final void o0(java.lang.Integer r5) {
            r4 = this;
            r4.f73500a0 = r5
            monitor-enter(r4)
            long r0 = r4.f73592b0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f73592b0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 26
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6120t0
    public final void p0(java.lang.Boolean r5) {
            r4 = this;
            r4.f73499Z = r5
            monitor-enter(r4)
            long r0 = r4.f73592b0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f73592b0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 211(0xd3, float:2.96E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6120t0
    public final void q0(android.text.SpannableStringBuilder r5) {
            r4 = this;
            r4.f73498Y = r5
            monitor-enter(r4)
            long r0 = r4.f73592b0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f73592b0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 441(0x1b9, float:6.18E-43)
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
            long r0 = r4.f73592b0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73592b0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
