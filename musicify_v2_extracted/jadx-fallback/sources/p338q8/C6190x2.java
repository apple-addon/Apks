package p338q8;

/* JADX INFO: renamed from: q8.x2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6190x2 extends p338q8.AbstractC6173w2 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f73821a0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L1c
            java.lang.String r6 = (java.lang.String) r6
            r4.f73733Y = r6
            monitor-enter(r4)
            long r5 = r4.f73821a0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f73821a0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 406(0x196, float:5.69E-43)
            if (r1 != r5) goto L26
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            return r0
        L26:
            r1 = 211(0xd3, float:2.96E-43)
            if (r1 != r5) goto L41
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f73734Z = r6
            monitor-enter(r4)
            long r5 = r4.f73821a0     // Catch: java.lang.Throwable -> L3e
            r2 = 4
            long r5 = r5 | r2
            r4.f73821a0 = r5     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3e
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L3e:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3e
            throw r5
        L41:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r9 = this;
            monitor-enter(r9)
            long r0 = r9.f73821a0     // Catch: java.lang.Throwable -> L26
            r2 = 0
            r9.f73821a0 = r2     // Catch: java.lang.Throwable -> L26
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L26
            java.lang.String r4 = r9.f73733Y
            java.lang.Boolean r5 = r9.f73734Z
            r6 = 9
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            r7 = 12
            long r0 = r0 & r7
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 == 0) goto L1d
            com.apple.android.music.common.views.CustomTextView r1 = r9.f73732X
            I2.e.a(r1, r4)
        L1d:
            if (r0 == 0) goto L25
            com.apple.android.music.common.views.CustomTextView r9 = r9.f73732X
            r0 = 0
            p338q8.T1.k(r9, r5, r0)
        L25:
            return
        L26:
            r0 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L26
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73821a0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73821a0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
