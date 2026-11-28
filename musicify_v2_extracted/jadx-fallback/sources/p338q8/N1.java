package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N1 extends p338q8.M1 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f70618e0;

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
            r4.f70469b0 = r6
            monitor-enter(r4)
            long r5 = r4.f70618e0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f70618e0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 211(0xd3, float:2.96E-43)
            if (r1 != r5) goto L37
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f70471d0 = r6
            monitor-enter(r4)
            long r5 = r4.f70618e0     // Catch: java.lang.Throwable -> L34
            r2 = 2
            long r5 = r5 | r2
            r4.f70618e0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r1 = 424(0x1a8, float:5.94E-43)
            if (r1 != r5) goto L52
            java.lang.String r6 = (java.lang.String) r6
            r4.f70470c0 = r6
            monitor-enter(r4)
            long r5 = r4.f70618e0     // Catch: java.lang.Throwable -> L4f
            r2 = 4
            long r5 = r5 | r2
            r4.f70618e0 = r5     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L4f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            throw r5
        L52:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r11 = this;
            monitor-enter(r11)
            long r0 = r11.f70618e0     // Catch: java.lang.Throwable -> L43
            r2 = 0
            r11.f70618e0 = r2     // Catch: java.lang.Throwable -> L43
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L43
            java.lang.String r4 = r11.f70469b0
            java.lang.Boolean r5 = r11.f70471d0
            java.lang.String r6 = r11.f70470c0
            r7 = 9
            long r7 = r7 & r0
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r8 = 10
            long r8 = r8 & r0
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 12
            long r0 = r0 & r9
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r8 == 0) goto L34
            androidx.constraintlayout.widget.ConstraintLayout r1 = r11.f70465X
            p338q8.T1.g(r1, r5)
            android.view.View r1 = r11.f70466Y
            p338q8.T1.i(r1, r5)
            com.apple.android.music.common.views.CustomTextView r1 = r11.f70467Z
            r2 = 0
            p338q8.T1.k(r1, r5, r2)
            com.apple.android.music.common.views.CustomTextView r1 = r11.f70468a0
            p338q8.T1.j(r1, r5)
        L34:
            if (r0 == 0) goto L3b
            com.apple.android.music.common.views.CustomTextView r0 = r11.f70467Z
            I2.e.a(r0, r6)
        L3b:
            if (r7 == 0) goto L42
            com.apple.android.music.common.views.CustomTextView r11 = r11.f70468a0
            I2.e.a(r11, r4)
        L42:
            return
        L43:
            r0 = move-exception
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L43
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70618e0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70618e0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
